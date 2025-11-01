package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.systrace.Systrace;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.8Xm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C177908Xm {
    public int[] A01;
    public Object A02;
    public final int A03;
    public final FbUserSession A04;
    public final C127185yz A05;
    public final Context A07;
    public final ImageAttachmentData A09;
    public final C8W2 A0A;
    public final C181488gO A0B;
    public final C4H2 A08 = C1Y9.A02;
    public int A00 = -1;
    public final C1YE A06 = C1YE.A01;

    public C177908Xm(Context context, FbUserSession fbUserSession, C127185yz c127185yz, ImageAttachmentData imageAttachmentData, C8W2 c8w2, C181488gO c181488gO, int i) {
        this.A04 = fbUserSession;
        this.A07 = context;
        this.A0B = c181488gO;
        this.A0A = c8w2;
        this.A09 = imageAttachmentData;
        this.A03 = i;
        this.A05 = c127185yz;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x007c A[Catch: Exception -> 0x0093, all -> 0x0099, TRY_ENTER, TryCatch #3 {Exception -> 0x0093, blocks: (B:5:0x0013, B:7:0x001b, B:21:0x0050, B:23:0x005c, B:25:0x0060, B:26:0x0062, B:28:0x0066, B:36:0x007f, B:44:0x0092, B:38:0x0087, B:39:0x0089, B:35:0x007c, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f, B:19:0x0048, B:16:0x0035, B:18:0x0045, B:43:0x008f), top: B:60:0x0013, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A00(C177908Xm c177908Xm) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        long j;
        if (c177908Xm.A02 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c177908Xm.A06;
            c1ye.A02("messaging.threadview.photowrapperdecoration.cornersoverlay.CornersOverlayDecoration");
            try {
                try {
                    Boolean boolBZU = c177908Xm.A08.BZU("com.facebook.messaging.threadview.plugins.photowrapperdecoration.ThreadviewPhotowrapperdecorationKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC177918Xn.A00;
                        if (i2 != i || (bool = AbstractC177918Xn.A01) == null) {
                            if (AbstractC177918Xn.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.threadview.photowrapperdecoration.ThreadviewPhotowrapperdecorationKillSwitch");
                                try {
                                    try {
                                        AbstractC177918Xn.A01 = true;
                                        AbstractC177918Xn.A00 = i;
                                        c1ye.A01();
                                    } catch (Throwable th) {
                                        c1ye.A01();
                                        throw th;
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            }
                            zBooleanValue = AbstractC177918Xn.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        ImageAttachmentData imageAttachmentData = c177908Xm.A09;
                        C127185yz c127185yz = c177908Xm.A05;
                        C24750yX.A0G(imageAttachmentData, 1);
                        if (c127185yz == null) {
                            obj = C1Y5.A03;
                            c177908Xm.A02 = obj;
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, -1763805368);
                            }
                        } else {
                            MediaResource mediaResource = imageAttachmentData.A09;
                            if ((mediaResource != null ? mediaResource.A0R : null) != C5VO.A03 && !C24750yX.areEqual(EnumC118355hZ.A02.value, imageAttachmentData.A0D)) {
                                try {
                                    if (((AbstractC90794Lp) C272118f.A01(98397)).A0T()) {
                                    }
                                    c177908Xm.A02 = obj;
                                    j = c1ye.A00;
                                    if (Systrace.A0F(j)) {
                                    }
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                            obj = C1Y5.A02;
                            c177908Xm.A02 = obj;
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                            }
                        }
                    }
                } catch (Exception e2) {
                    c177908Xm.A02 = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th3) {
                C18P.A17(c1ye);
                throw th3;
            }
        }
        return c177908Xm.A02 != C1Y5.A03;
    }
}
