package com.ultimatesorcery.jjk.client;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import net.minecraft.util.math.MathHelper;
import org.lwjgl.glfw.GLFW;

public class TechniqueWheelScreen extends Screen {
    private static final String[] NAMES={"Голубой: Притяжение","Красный: Отталкивание","Пустотный Фиолетовый","Бесконечность","Рассекающий удар","Расчленение","Огненная стрела","Зловещий храм","Чёрная вспышка","Проклятая энергия","Призыв Махораги*","Расширение территории"};
    private static final int[] COLORS={0xff39aaff,0xffff493d,0xffa45bff,0xffd9f4ff,0xffd8d8ff,0xffff5555,0xffffa12b,0xffa52a5a,0xff161616,0xff36e0c2,0xffb7d46a,0xff8c62ff};
    public TechniqueWheelScreen(){super(Text.literal("Technique Wheel"));}
    @Override public boolean shouldPause(){return false;}
    @Override public void render(DrawContext ctx,int mouseX,int mouseY,float delta){
        renderBackground(ctx); int cx=width/2,cy=height/2; ctx.fill(cx-91,cy-91,cx+91,cy+91,0xb9101020);
        ctx.drawCenteredTextWithShadow(textRenderer,"JUJUTSU TECHNIQUES",cx,cy-13,0xfff4eaff);
        for(int i=0;i<12;i++){ double a=-Math.PI/2+i*Math.PI/6; int x=cx+(int)(Math.cos(a)*112),y=cy+(int)(Math.sin(a)*112); int col=COLORS[i];
            boolean hover=Math.hypot(mouseX-x,mouseY-y)<28; int r=hover?25:21; ctx.fill(x-r,y-r,x+r,y+r,hover?0xfff5e6ff:0xff20243a); ctx.fill(x-r+3,y-r+3,x+r-3,y+r-3,col);
            ctx.drawCenteredTextWithShadow(textRenderer,String.valueOf(i+1),x,y-4,0xffffffff);
        }
        ctx.drawCenteredTextWithShadow(textRenderer,"Нажми на технику или клавишу 1–9",cx,cy+145,0xffdddddd);
        ctx.drawCenteredTextWithShadow(textRenderer,"V — закрыть меню",cx,cy+158,0xffaaaaaa);
        super.render(ctx,mouseX,mouseY,delta);
    }
    @Override public boolean mouseClicked(double mx,double my,int button){ if(button==0){ int cx=width/2,cy=height/2; for(int i=0;i<12;i++){double a=-Math.PI/2+i*Math.PI/6;int x=cx+(int)(Math.cos(a)*112),y=cy+(int)(Math.sin(a)*112); if(Math.hypot(mx-x,my-y)<27){UltimateSorceryClient.cast(i); close(); return true;}} } return super.mouseClicked(mx,my,button); }
    @Override public boolean keyPressed(int key,int scan,int mods){ if(key==GLFW.GLFW_KEY_ESCAPE||key==GLFW.GLFW_KEY_V){close();return true;} if(key>=GLFW.GLFW_KEY_1&&key<=GLFW.GLFW_KEY_9){UltimateSorceryClient.cast(key-GLFW.GLFW_KEY_1);close();return true;} if(key==GLFW.GLFW_KEY_0){UltimateSorceryClient.cast(9);close();return true;} return super.keyPressed(key,scan,mods); }
}
