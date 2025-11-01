package p000X;

import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* renamed from: X.0Ci, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC07810Ci {
    public static final C07830Cm A00;
    public static final C07840Cn A01;
    public static final Map A02;
    public static final Map A03;
    public static final Set A04;
    public static final Set A05;
    public static final Set A06;
    public static final Map A07;

    static {
        final int i = 0;
        A04 = new HashSet(i) { // from class: X.0WO

            /* renamed from: $t */
            public final int f3$t;

            {
                Object obj;
                this.f3$t = i;
                switch (i) {
                    case 0:
                        add("com.facebook.rti.fbnsdemo");
                        add("com.facebook.katana");
                        add("com.facebook.wakizashi");
                        add("com.facebook.lite");
                        add("com.facebook.orca");
                        add("com.instagram.android");
                        add("com.instagram.direct");
                        add("com.instagram.lite");
                        add("com.instagram.android.preload");
                        add("com.facebook.alohaservices.push");
                        add("com.facebook.mlite");
                        add("com.facebook.mlite_debug");
                        add("com.facebook.mlite_inhouse");
                        add("com.facebook.aloha.push");
                        add("com.whatsapp");
                        add("com.whatsapp.w4b");
                        add("com.facebook.pages.app");
                        add("com.facebook.workchat");
                        add("com.facebook.adsmanager");
                        add("com.oculus.facebook");
                        obj = "com.instagram.barcelona";
                        break;
                    case 1:
                        add(AbstractC061304u.A0j);
                        add(AbstractC061304u.A13);
                        add(AbstractC061304u.A14);
                        addAll(C0Cj.A0u);
                        add(AbstractC061304u.A2A);
                        add(AbstractC061304u.A1e);
                        add(AbstractC061304u.A08);
                        add(AbstractC061304u.A1I);
                        obj = AbstractC061304u.A1H;
                        break;
                    default:
                        add("android.permission.INTERNET");
                        add("android.permission.ACCESS_NETWORK_STATE");
                        add("android.permission.WAKE_LOCK");
                        add("android.permission.RECEIVE_BOOT_COMPLETED");
                        obj = "android.permission.CHANGE_DEVICE_IDLE_TEMP_WHITELIST";
                        break;
                }
                add(obj);
            }
        };
        A02 = new HashMap(i) { // from class: X.0aV

            /* renamed from: $t */
            public final int f5$t;

            {
                int i2;
                String str;
                this.f5$t = i;
                switch (i) {
                    case 0:
                        put("com.facebook.katana", 1);
                        put("com.facebook.wakizashi", 2);
                        put("com.facebook.orca", 3);
                        put("com.instagram.android", 4);
                        put("com.facebook.lite", 5);
                        put("com.facebook.rti.fbnsdemo", 6);
                        put("com.instagram.direct", 7);
                        put("com.facebook.alohaservices.push", 8);
                        put("com.facebook.mlite", 9);
                        put("com.facebook.mlite_debug", 10);
                        put("com.facebook.mlite_inhouse", 11);
                        put("com.facebook.aloha.push", 12);
                        put("com.whatsapp", 13);
                        put("com.whatsapp.w4b", 14);
                        put("com.instagram.lite", 15);
                        put("com.facebook.pages.app", 16);
                        put("com.facebook.workchat", 17);
                        put("com.facebook.adsmanager", 18);
                        put("com.oculus.facebook", 19);
                        i2 = 20;
                        str = "com.instagram.barcelona";
                        break;
                    case 1:
                        put("com.facebook.katana", 295);
                        put("com.facebook.wakizashi", 295);
                        i2 = 289;
                        put("com.facebook.orca", 289);
                        put("com.instagram.android", 166);
                        put("com.facebook.lite", 222);
                        put("com.facebook.rti.fbnsdemo", 0);
                        put("com.instagram.direct", 91);
                        put("com.facebook.alohaservices.push", 1);
                        put("com.facebook.mlite", 112);
                        put("com.facebook.mlite_debug", 112);
                        put("com.facebook.mlite_inhouse", 112);
                        put("com.facebook.aloha.push", 0);
                        put("com.whatsapp", 2);
                        put("com.whatsapp.w4b", 2);
                        put("com.instagram.lite", 223);
                        put("com.facebook.work", 295);
                        put("com.facebook.workdev", 295);
                        str = "com.facebook.workchat";
                        break;
                    default:
                        put(0, new C07820Ck());
                        put(1, new C0Cl());
                        return;
                }
                put(str, i2);
            }
        };
        final int i2 = 1;
        A06 = Collections.unmodifiableSet(new HashSet(i2) { // from class: X.0WO

            /* renamed from: $t */
            public final int f3$t;

            {
                Object obj;
                this.f3$t = i2;
                switch (i2) {
                    case 0:
                        add("com.facebook.rti.fbnsdemo");
                        add("com.facebook.katana");
                        add("com.facebook.wakizashi");
                        add("com.facebook.lite");
                        add("com.facebook.orca");
                        add("com.instagram.android");
                        add("com.instagram.direct");
                        add("com.instagram.lite");
                        add("com.instagram.android.preload");
                        add("com.facebook.alohaservices.push");
                        add("com.facebook.mlite");
                        add("com.facebook.mlite_debug");
                        add("com.facebook.mlite_inhouse");
                        add("com.facebook.aloha.push");
                        add("com.whatsapp");
                        add("com.whatsapp.w4b");
                        add("com.facebook.pages.app");
                        add("com.facebook.workchat");
                        add("com.facebook.adsmanager");
                        add("com.oculus.facebook");
                        obj = "com.instagram.barcelona";
                        break;
                    case 1:
                        add(AbstractC061304u.A0j);
                        add(AbstractC061304u.A13);
                        add(AbstractC061304u.A14);
                        addAll(C0Cj.A0u);
                        add(AbstractC061304u.A2A);
                        add(AbstractC061304u.A1e);
                        add(AbstractC061304u.A08);
                        add(AbstractC061304u.A1I);
                        obj = AbstractC061304u.A1H;
                        break;
                    default:
                        add("android.permission.INTERNET");
                        add("android.permission.ACCESS_NETWORK_STATE");
                        add("android.permission.WAKE_LOCK");
                        add("android.permission.RECEIVE_BOOT_COMPLETED");
                        obj = "android.permission.CHANGE_DEVICE_IDLE_TEMP_WHITELIST";
                        break;
                }
                add(obj);
            }
        });
        A03 = Collections.unmodifiableMap(new HashMap(i2) { // from class: X.0aV

            /* renamed from: $t */
            public final int f5$t;

            {
                int i22;
                String str;
                this.f5$t = i2;
                switch (i2) {
                    case 0:
                        put("com.facebook.katana", 1);
                        put("com.facebook.wakizashi", 2);
                        put("com.facebook.orca", 3);
                        put("com.instagram.android", 4);
                        put("com.facebook.lite", 5);
                        put("com.facebook.rti.fbnsdemo", 6);
                        put("com.instagram.direct", 7);
                        put("com.facebook.alohaservices.push", 8);
                        put("com.facebook.mlite", 9);
                        put("com.facebook.mlite_debug", 10);
                        put("com.facebook.mlite_inhouse", 11);
                        put("com.facebook.aloha.push", 12);
                        put("com.whatsapp", 13);
                        put("com.whatsapp.w4b", 14);
                        put("com.instagram.lite", 15);
                        put("com.facebook.pages.app", 16);
                        put("com.facebook.workchat", 17);
                        put("com.facebook.adsmanager", 18);
                        put("com.oculus.facebook", 19);
                        i22 = 20;
                        str = "com.instagram.barcelona";
                        break;
                    case 1:
                        put("com.facebook.katana", 295);
                        put("com.facebook.wakizashi", 295);
                        i22 = 289;
                        put("com.facebook.orca", 289);
                        put("com.instagram.android", 166);
                        put("com.facebook.lite", 222);
                        put("com.facebook.rti.fbnsdemo", 0);
                        put("com.instagram.direct", 91);
                        put("com.facebook.alohaservices.push", 1);
                        put("com.facebook.mlite", 112);
                        put("com.facebook.mlite_debug", 112);
                        put("com.facebook.mlite_inhouse", 112);
                        put("com.facebook.aloha.push", 0);
                        put("com.whatsapp", 2);
                        put("com.whatsapp.w4b", 2);
                        put("com.instagram.lite", 223);
                        put("com.facebook.work", 295);
                        put("com.facebook.workdev", 295);
                        str = "com.facebook.workchat";
                        break;
                    default:
                        put(0, new C07820Ck());
                        put(1, new C0Cl());
                        return;
                }
                put(str, i22);
            }
        });
        final int i3 = 2;
        Map mapUnmodifiableMap = Collections.unmodifiableMap(new HashMap(i3) { // from class: X.0aV

            /* renamed from: $t */
            public final int f5$t;

            {
                int i22;
                String str;
                this.f5$t = i3;
                switch (i3) {
                    case 0:
                        put("com.facebook.katana", 1);
                        put("com.facebook.wakizashi", 2);
                        put("com.facebook.orca", 3);
                        put("com.instagram.android", 4);
                        put("com.facebook.lite", 5);
                        put("com.facebook.rti.fbnsdemo", 6);
                        put("com.instagram.direct", 7);
                        put("com.facebook.alohaservices.push", 8);
                        put("com.facebook.mlite", 9);
                        put("com.facebook.mlite_debug", 10);
                        put("com.facebook.mlite_inhouse", 11);
                        put("com.facebook.aloha.push", 12);
                        put("com.whatsapp", 13);
                        put("com.whatsapp.w4b", 14);
                        put("com.instagram.lite", 15);
                        put("com.facebook.pages.app", 16);
                        put("com.facebook.workchat", 17);
                        put("com.facebook.adsmanager", 18);
                        put("com.oculus.facebook", 19);
                        i22 = 20;
                        str = "com.instagram.barcelona";
                        break;
                    case 1:
                        put("com.facebook.katana", 295);
                        put("com.facebook.wakizashi", 295);
                        i22 = 289;
                        put("com.facebook.orca", 289);
                        put("com.instagram.android", 166);
                        put("com.facebook.lite", 222);
                        put("com.facebook.rti.fbnsdemo", 0);
                        put("com.instagram.direct", 91);
                        put("com.facebook.alohaservices.push", 1);
                        put("com.facebook.mlite", 112);
                        put("com.facebook.mlite_debug", 112);
                        put("com.facebook.mlite_inhouse", 112);
                        put("com.facebook.aloha.push", 0);
                        put("com.whatsapp", 2);
                        put("com.whatsapp.w4b", 2);
                        put("com.instagram.lite", 223);
                        put("com.facebook.work", 295);
                        put("com.facebook.workdev", 295);
                        str = "com.facebook.workchat";
                        break;
                    default:
                        put(0, new C07820Ck());
                        put(1, new C0Cl());
                        return;
                }
                put(str, i22);
            }
        });
        A07 = mapUnmodifiableMap;
        A00 = new C07830Cm(mapUnmodifiableMap);
        A01 = new C07840Cn();
        A05 = Collections.unmodifiableSet(new HashSet(i3) { // from class: X.0WO

            /* renamed from: $t */
            public final int f3$t;

            {
                Object obj;
                this.f3$t = i3;
                switch (i3) {
                    case 0:
                        add("com.facebook.rti.fbnsdemo");
                        add("com.facebook.katana");
                        add("com.facebook.wakizashi");
                        add("com.facebook.lite");
                        add("com.facebook.orca");
                        add("com.instagram.android");
                        add("com.instagram.direct");
                        add("com.instagram.lite");
                        add("com.instagram.android.preload");
                        add("com.facebook.alohaservices.push");
                        add("com.facebook.mlite");
                        add("com.facebook.mlite_debug");
                        add("com.facebook.mlite_inhouse");
                        add("com.facebook.aloha.push");
                        add("com.whatsapp");
                        add("com.whatsapp.w4b");
                        add("com.facebook.pages.app");
                        add("com.facebook.workchat");
                        add("com.facebook.adsmanager");
                        add("com.oculus.facebook");
                        obj = "com.instagram.barcelona";
                        break;
                    case 1:
                        add(AbstractC061304u.A0j);
                        add(AbstractC061304u.A13);
                        add(AbstractC061304u.A14);
                        addAll(C0Cj.A0u);
                        add(AbstractC061304u.A2A);
                        add(AbstractC061304u.A1e);
                        add(AbstractC061304u.A08);
                        add(AbstractC061304u.A1I);
                        obj = AbstractC061304u.A1H;
                        break;
                    default:
                        add("android.permission.INTERNET");
                        add("android.permission.ACCESS_NETWORK_STATE");
                        add("android.permission.WAKE_LOCK");
                        add("android.permission.RECEIVE_BOOT_COMPLETED");
                        obj = "android.permission.CHANGE_DEVICE_IDLE_TEMP_WHITELIST";
                        break;
                }
                add(obj);
            }
        });
    }
}
