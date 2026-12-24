package nimbus;
import java.util.*;
public class Modules {
    public static final Map<String, String[]> ALL = new LinkedHashMap<>();
    public static final Set<String> READY = Set.of("Fullbright","Always sprint","Toggle sneak","Static FOV","Steady camera","Menu blur","Zoom",
        "FPS counter","Coordinates","Direction","Clock","Memory","Ping","Server info","Biome","Speed","Clicks per second","Keystrokes","Armor status","Potion status");
    static void add(String cat, String list) { ALL.put(cat, list.split(",")); }
    static {
        add("Visual", "3D skins,Anti-leak,Block animation,Block outline,Borderless fullscreen,Chunk animation,Chunk borders,Clear glass,Clear water,Color saturation,Connected textures,Crosshair,Custom sky,Custom totem,Dynamic lights,Enhanced visuals,Fog,Free look,Fullbright,Glint color,Hand sway,Hide plants,Hit color,Item physics,Legacy visuals,Light levels,Lower detail,Menu blur,Motion blur,Nametags,No animations,No bedrock,No hand dip,No water effects,Pack editor,Particles,Player poses,Realistic capes,Shiny pots,Smooth outline,Sound filters,Static FOV,Steady camera,Stretched resolution,Swing speed,Sword on your hip,Time changer,Viewmodel,Your name,Zoom");
        add("Interface", "Armor status,Auto reconnect,Bedrock flight,Better F3,Biome,Boss bars,Game menu,Title screen,Click sounds,Clicks per second,Clips,Clock,Combo counter,Cooldowns,Coordinates,Custom font,Direction,Flight speed,Food preview,FPS counter,Inventory,Item counter,Keystrokes,Lyrics,Memory,Now playing,Pack display,Ping,Player profile,Pot counter,Potion status,Reach display,Scoreboard,Screenshots,Server info,Shulker & map preview,Smooth hotbar,Smooth swap,Smooth typing,Speed,Streamer mode,Tab list,Team view,Titles,TNT countdown,Voice overlay,Waypoints,World clock");
        add("Enhanced", "3D menu,Ambient particles,Auras,China hat,Clouds,Death animations,Explosions,Glass bodies,HD look,Hit effects,Item and body glow,Jump & land,Kill effects,Knives,Skeleton,Sky,Target,Trails,Viewmodel effects,Wet ground,World style");
        add("PvP", "Always sprint,Change weather,Crystal PvP,End crystals,Hitboxes,Low fire,Low health warning,Mouse tweaks,No vignette,Particle limiter,Snap look,Static sky,Toggle sneak,Zero delay");
        add("Social", "Better chat,Badges,Cosmetics,Chat heads,Friends,Nick hider,PvP tiers,Quick action,Voice chat");
        add("Performance", "Frame generation,Level of detail");
    }
}
