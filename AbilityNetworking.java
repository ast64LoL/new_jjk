package com.ultimatesorcery.jjk.network;

import com.ultimatesorcery.jjk.UltimateSorcery;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public final class AbilityNetworking {
    public static final Identifier CAST = new Identifier(UltimateSorcery.MOD_ID, "cast_technique");
    public static void registerServer() {
        ServerPlayNetworking.registerGlobalReceiver(CAST, (server, player, handler, buf, responseSender) -> {
            int ability = buf.readVarInt();
            server.execute(() -> cast(player, ability));
        });
    }
    private static void cast(ServerPlayerEntity p, int id) {
        if (p.isSpectator() || p.getWorld().isClient) return;
        World w = p.getWorld(); Vec3d pos = p.getPos(); Vec3d look = p.getRotationVec(1.0F);
        if (id < 0 || id > 11) return;
        // Signature techniques: area damage and particles are server-authoritative.
        switch (id) {
            case 0 -> { // Blue: pull-like implosion
                burst(w,p,ParticleTypes.SOUL_FIRE_FLAME, pos.add(look.multiply(3)), 2.2, 5.0, 5.0);
                affect(w,p,pos.add(look.multiply(3)),5,5,4.0f, false);
            }
            case 1 -> { // Red: repulsive blast
                Vec3d c=pos.add(look.multiply(4)); burst(w,p,ParticleTypes.FLAME,c,3.0,4.0,4.0); affect(w,p,c,4,4,6.0f,true);
            }
            case 2 -> { // Hollow Purple
                Vec3d c=pos.add(look.multiply(6)); burst(w,p,ParticleTypes.PORTAL,c,4.0,6.0,7.0); affect(w,p,c,6,6,10.0f,true);
            }
            case 3 -> { // Infinity guard
                ring(w,p,ParticleTypes.END_ROD,3.2,64); p.addStatusEffect(new StatusEffectInstance(StatusEffects.RESISTANCE,160,3)); p.addStatusEffect(new StatusEffectInstance(StatusEffects.SPEED,100,1));
            }
            case 4 -> { // Dismantle
                Vec3d c=pos.add(look.multiply(5)); burst(w,p,ParticleTypes.CRIT,c,1.8,2.0,2.0); affect(w,p,c,2,2,7.0f,false);
            }
            case 5 -> { // Cleave
                Vec3d c=pos.add(look.multiply(2.5)); burst(w,p,ParticleTypes.SWEEP_ATTACK,c,3.0,2.0,3.0); affect(w,p,c,3,2,8.0f,false);
            }
            case 6 -> { // Flame arrow
                Vec3d c=pos.add(look.multiply(7)); burst(w,p,ParticleTypes.FLAME,c,2.0,3.0,3.0); affect(w,p,c,3,3,8.0f,true);
            }
            case 7 -> { // Malevolent Shrine
                ring(w,p,ParticleTypes.CRIMSON_SPORE,9.0,120); affect(w,p,pos,9,5,5.0f,false);
            }
            case 8 -> { // Black Flash
                Vec3d c=pos.add(look.multiply(3)); burst(w,p,ParticleTypes.ELECTRIC_SPARK,c,1.6,2.0,2.0); affect(w,p,c,2,2,9.0f,false);
            }
            case 9 -> { // Cursed energy reinforcement
                ring(w,p,ParticleTypes.SOUL,2.0,48); p.addStatusEffect(new StatusEffectInstance(StatusEffects.STRENGTH,240,1)); p.addStatusEffect(new StatusEffectInstance(StatusEffects.RESISTANCE,240,1));
            }
            case 10 -> { // Mahoraga-style summon aura (prototype visual + buff)
                ring(w,p,ParticleTypes.ENCHANT,4.0,96); p.addStatusEffect(new StatusEffectInstance(StatusEffects.REGENERATION,200,1)); p.addStatusEffect(new StatusEffectInstance(StatusEffects.STRENGTH,200,1));
            }
            case 11 -> { // Domain pulse
                ring(w,p,ParticleTypes.REVERSE_PORTAL,7.0,100); affect(w,p,pos,7,5,6.0f,false);
            }
        }
        p.getItemCooldownManager().set(com.ultimatesorcery.jjk.registry.ModItems.CURSED_TALISMAN, id==2||id==7?100:35);
    }
    private static void burst(World w, ServerPlayerEntity p, net.minecraft.particle.ParticleEffect type, Vec3d c, double radius, int count, double speed) { w.spawnParticles(type,c.x,c.y+1,c.z,count,radius/3.0,radius/3.0,radius/3.0,speed/10.0); w.spawnParticles(ParticleTypes.FLASH,c.x,c.y+1,c.z,1,0,0,0,0); }
    private static void ring(World w, ServerPlayerEntity p, net.minecraft.particle.ParticleEffect type,double r,int n) { for(int i=0;i<n;i++){ double a=2*Math.PI*i/n; w.spawnParticles(type,p.getX()+Math.cos(a)*r,p.getY()+0.3,p.getZ()+Math.sin(a)*r,2,0.12,0.25,0.12,0.01); } }
    private static void affect(World w, ServerPlayerEntity p, Vec3d c,double r,double y,float damage,boolean knock) {
        for(LivingEntity e:w.getEntitiesByClass(LivingEntity.class,new Box(c.x-r,c.y-y,c.z-r,c.x+r,c.y+y,c.z+r),e->e!=p && e.isAlive())) {
            if(e.squaredDistanceTo(c)>r*r*1.5) continue; e.damage(w.getDamageSources().playerAttack(p),damage);
            if(knock){ Vec3d d=e.getPos().subtract(c).normalize().multiply(1.15).add(0,0.45,0); e.addVelocity(d.x,d.y,d.z); e.velocityModified=true; }
        }
    }
}
