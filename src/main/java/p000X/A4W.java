package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes5.dex */
public final class A4W {
    public FbUserSession A00;
    public C4H2 A01;
    public C1YE A02;
    public C200949g7 A03;
    public Object A04;
    public Object A05;
    public Object A06;
    public Object A07;
    public Object A08;

    /* JADX WARN: Removed duplicated region for block: B:18:0x0037 A[Catch: Exception -> 0x004d, all -> 0x0053, TryCatch #1 {Exception -> 0x004d, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:19:0x003a, B:21:0x0048, B:22:0x004a, B:18:0x0037, B:10:0x0021, B:12:0x0027, B:14:0x002b, B:15:0x0030), top: B:34:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A00(A4W a4w) {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (a4w.A06 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = a4w.A02;
            c1ye.A02("messaging.powerups.celebration.previewwrapper.CelebrationPowerupPreviewWrapper");
            try {
                try {
                    C4H2 c4h2 = a4w.A01;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.powerups.plugins.celebration.PowerupsCelebrationKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC136216a3.A00 != i || (bool = AbstractC136216a3.A01) == null) ? AbstractC136216a3.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        C200949g7 c200949g7 = a4w.A03;
                        C24750yX.A0G(c200949g7, 0);
                        Object obj = c200949g7.A00() == EnumC113145Sj.A0B ? C1Y5.A02 : C1Y5.A03;
                        a4w.A06 = obj;
                    }
                } catch (Exception e) {
                    a4w.A06 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return a4w.A06 != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0037 A[Catch: Exception -> 0x004d, all -> 0x0053, TryCatch #1 {Exception -> 0x004d, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x001c, B:19:0x003a, B:21:0x0048, B:22:0x004a, B:18:0x0037, B:10:0x0021, B:12:0x0027, B:14:0x002b, B:15:0x0030), top: B:34:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A01(A4W a4w) {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (a4w.A07 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = a4w.A02;
            c1ye.A02("messaging.powerups.fire.previewwrapper.FirePowerupPreviewWrapper");
            try {
                try {
                    C4H2 c4h2 = a4w.A01;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.powerups.plugins.fire.PowerupsFireKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC181558gX.A00 != i || (bool = AbstractC181558gX.A01) == null) ? AbstractC181558gX.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        C200949g7 c200949g7 = a4w.A03;
                        C24750yX.A0G(c200949g7, 0);
                        Object obj = c200949g7.A00() == EnumC113145Sj.A0C ? C1Y5.A02 : C1Y5.A03;
                        a4w.A07 = obj;
                    }
                } catch (Exception e) {
                    a4w.A07 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return a4w.A07 != C1Y5.A03;
    }

    public static boolean A02(A4W a4w) {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (a4w.A08 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = a4w.A02;
            c1ye.A02("messaging.powerupsavatar.common.preview.AvatarPowerUpPreview");
            try {
                try {
                    C4H2 c4h2 = a4w.A01;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.powerupsavatar.plugins.common.CommonAvatarPowerUpKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (C6X5.A00 != i || (bool = C6X5.A01) == null) ? C6X5.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    a4w.A08 = zA00 ? C1Y5.A02 : C1Y5.A03;
                } catch (Exception e) {
                    a4w.A08 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return a4w.A08 != C1Y5.A03;
    }
}
