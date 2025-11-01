package com.facebook.cameracore.mediapipeline.dataproviders.worldtracker.config;

import com.facebook.cameracore.mediapipeline.dataproviders.worldtracker.interfaces.DeviceConfig;
import java.lang.reflect.Method;
import java.util.HashMap;
import p000X.AbstractC56225RyY;
import p000X.AbstractC56226RyZ;
import p000X.AnonymousClass001;
import p000X.C18N;

/* loaded from: classes11.dex */
public class DeviceConfigCache {
    public static DeviceConfig A00(String str) {
        try {
            HashMap mapA0w = AnonymousClass001.A0w();
            AbstractC56225RyY.A1I("SM-G955U", "GalaxyS8Plus", mapA0w);
            AbstractC56225RyY.A1I("SM-G955F", "GalaxyS8Plus", mapA0w);
            AbstractC56225RyY.A1I("SM-G950U", "GalaxyS8", mapA0w);
            AbstractC56225RyY.A1I("SM-G950F", "GalaxyS8", mapA0w);
            AbstractC56225RyY.A1I("SM-G935FD", "GalaxyS7EdgeDual", mapA0w);
            AbstractC56225RyY.A1I("SM-G935V", "GalaxyS7Edge", mapA0w);
            AbstractC56225RyY.A1I("SM-G935T", "GalaxyS7Edge", mapA0w);
            AbstractC56225RyY.A1I("SM-G935P", "GalaxyS7Edge", mapA0w);
            AbstractC56225RyY.A1I("SM-G935F", "GalaxyS7Edge", mapA0w);
            AbstractC56225RyY.A1I("SAMSUNG-SM-G935A", "GalaxyS7Edge", mapA0w);
            AbstractC56225RyY.A1I("SM-G930V", "GalaxyS7", mapA0w);
            AbstractC56225RyY.A1I("SM-G930T", "GalaxyS7", mapA0w);
            AbstractC56225RyY.A1I("SM-G930S", "GalaxyS7", mapA0w);
            AbstractC56225RyY.A1I("SM-G930P", "GalaxyS7", mapA0w);
            AbstractC56225RyY.A1I("SM-G930F", "GalaxyS7", mapA0w);
            AbstractC56225RyY.A1I("SAMSUNG-SM-G930A", "GalaxyS7", mapA0w);
            AbstractC56225RyY.A1I("SAMSUNG-SM-G891A", "GalaxyS7", mapA0w);
            AbstractC56225RyY.A1I("SM-G928F", "GalaxyS6", mapA0w);
            AbstractC56225RyY.A1I("SM-G925I", "GalaxyS6", mapA0w);
            AbstractC56225RyY.A1I("SM-G925F", "GalaxyS6", mapA0w);
            AbstractC56225RyY.A1I("SM-G920W8", "GalaxyS6", mapA0w);
            AbstractC56225RyY.A1I("SM-G920V", "GalaxyS6", mapA0w);
            AbstractC56225RyY.A1I("SM-G920T", "GalaxyS6", mapA0w);
            AbstractC56225RyY.A1I("SM-G920P", "GalaxyS6", mapA0w);
            AbstractC56225RyY.A1I("SM-G920I", "GalaxyS6", mapA0w);
            AbstractC56225RyY.A1I("SM-G920F", "GalaxyS6", mapA0w);
            AbstractC56225RyY.A1I("SAMSUNG-SM-G920A", "GalaxyS6", mapA0w);
            AbstractC56225RyY.A1I("SAMSUNG-SM-G890A", "GalaxyS6", mapA0w);
            mapA0w.put("Pixel", DeviceConfigCache.class.getMethod("Pixel", null));
            AbstractC56225RyY.A1I("Pixel 2", "Pixel2", mapA0w);
            AbstractC56225RyY.A1I("Pixel XL", "PixelXL", mapA0w);
            AbstractC56225RyY.A1I("Pixel 2 XL", "Pixel2XL", mapA0w);
            if (mapA0w.containsKey(str)) {
                return (DeviceConfig) ((Method) mapA0w.get(str)).invoke(null, null);
            }
        } catch (Exception unused) {
        }
        return new DeviceConfig(0.0d, 0.0d, 0.8d, 0.5d, 0.5d, -2.221441469079183d, 2.221441469079183d, 0.0d, DeviceConfig.DEFAULT_SKIP_ATTITUDE_INPUT, 0.0d, DeviceConfig.DEFAULT_USE_VISION_ONLY_SLAM, DeviceConfig.DEFAULT_IS_SLAM_CAPABLE, "", DeviceConfig.DEFAULT_IS_CALIBRATED_DEVICE);
    }

    public static DeviceConfig GalaxyS6() {
        Boolean boolA0g = C18N.A0g();
        Boolean boolA0K = AnonymousClass001.A0K();
        return new DeviceConfig(0.08111d, -0.1908811d, 0.752428d, 0.49844d, 0.49858d, -2.221441469079183d, 2.221441469079183d, 0.0d, DeviceConfig.DEFAULT_SKIP_ATTITUDE_INPUT, 0.06d, boolA0g, boolA0K, "", boolA0K);
    }

    public static DeviceConfig GalaxyS7() {
        return AbstractC56226RyZ.A0Y(C18N.A0g(), AnonymousClass001.A0K());
    }

    public static DeviceConfig GalaxyS7Edge() {
        Boolean boolA0g = C18N.A0g();
        Boolean boolA0K = AnonymousClass001.A0K();
        return new DeviceConfig(0.293084d, -0.590881d, 0.773158d, 0.482379d, 0.4953d, 3.141592653589793d, 0.0d, 0.0d, DeviceConfig.DEFAULT_SKIP_ATTITUDE_INPUT, 0.02d, boolA0g, boolA0K, "", boolA0K);
    }

    public static DeviceConfig GalaxyS7EdgeDual() {
        return AbstractC56226RyZ.A0Y(C18N.A0g(), AnonymousClass001.A0K());
    }

    public static DeviceConfig GalaxyS8() {
        Boolean boolA0g = C18N.A0g();
        Boolean boolA0K = AnonymousClass001.A0K();
        return new DeviceConfig(0.126143d, -0.224788d, 0.769416d, 0.482374d, 0.521142d, 3.141592653589793d, 0.0d, 0.0d, DeviceConfig.DEFAULT_SKIP_ATTITUDE_INPUT, 0.0d, boolA0g, boolA0K, "", boolA0K);
    }

    public static DeviceConfig GalaxyS8Plus() {
        Boolean boolA0g = C18N.A0g();
        Boolean boolA0K = AnonymousClass001.A0K();
        return new DeviceConfig(0.128441d, -0.28389d, 0.774141d, 0.484119d, 0.536015d, 3.141592653589793d, 0.0d, 0.0d, DeviceConfig.DEFAULT_SKIP_ATTITUDE_INPUT, 0.0d, boolA0g, boolA0K, "", boolA0K);
    }

    public static DeviceConfig Pixel() {
        Boolean boolA0g = C18N.A0g();
        Boolean boolA0K = AnonymousClass001.A0K();
        return new DeviceConfig(0.0882626d, -0.361526d, 0.750342d, 0.499122d, 0.4986d, 3.141592653589793d, 0.0d, 0.0d, DeviceConfig.DEFAULT_SKIP_ATTITUDE_INPUT, 0.0d, boolA0g, boolA0K, "", boolA0K);
    }

    public static DeviceConfig Pixel2() {
        return AbstractC56226RyZ.A0X(C18N.A0g(), AnonymousClass001.A0K());
    }

    public static DeviceConfig Pixel2XL() {
        return AbstractC56226RyZ.A0X(C18N.A0g(), AnonymousClass001.A0K());
    }

    public static DeviceConfig PixelXL() {
        Boolean boolA0g = C18N.A0g();
        Boolean boolA0K = AnonymousClass001.A0K();
        return new DeviceConfig(0.0422881d, -0.115992d, 0.76217d, 0.50245d, 0.497736d, 3.141592653589793d, 0.0d, 0.0d, DeviceConfig.DEFAULT_SKIP_ATTITUDE_INPUT, 0.0d, boolA0g, boolA0K, "", boolA0K);
    }
}
