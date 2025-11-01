package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.systrace.Systrace;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.6dL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C138036dL {
    public Object A00;
    public final Context A02;
    public final FbUserSession A03;
    public final AbstractC90674Kz A05;
    public final C4H2 A04 = C1Y9.A02;
    public final C1YE A01 = C1YE.A01;

    public C138036dL(Context context, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz) {
        this.A03 = fbUserSession;
        this.A05 = abstractC90674Kz;
        this.A02 = context;
    }

    public static boolean A00(C138036dL c138036dL) {
        boolean zA00;
        Boolean bool;
        if (c138036dL.A00 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c138036dL.A01;
            c1ye.A02("messaging.copresence.threadheader.profileimage.ProfileImageImplementation");
            try {
                try {
                    Boolean boolBZU = c138036dL.A04.BZU("com.facebook.messaging.copresence.plugins.threadheader.ThreadheaderKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC136576ak.A00 != i || (bool = AbstractC136576ak.A01) == null) ? AbstractC136576ak.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        C272118f.A01(67898);
                    }
                    c138036dL.A00 = C1Y5.A03;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c138036dL.A00 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c138036dL.A00 != C1Y5.A03;
    }
}
