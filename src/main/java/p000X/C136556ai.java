package p000X;

import android.content.Context;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.systrace.Systrace;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.6ai */
/* loaded from: classes4.dex */
public final class C136556ai {
    public Object A00;
    public final Context A02;
    public final ViewGroup A03;
    public final FbUserSession A04;
    public final AbstractC90674Kz A06;
    public final C136536ag A07;
    public final C4H2 A05 = C1Y9.A02;
    public final C1YE A01 = C1YE.A01;

    public C136556ai(Context context, ViewGroup viewGroup, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, C136536ag c136536ag) {
        this.A04 = fbUserSession;
        this.A06 = abstractC90674Kz;
        this.A02 = context;
        this.A03 = viewGroup;
        this.A07 = c136536ag;
    }

    public static boolean A00(C136556ai c136556ai) {
        boolean zA00;
        Boolean bool;
        if (c136556ai.A00 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c136556ai.A01;
            c1ye.A02("messaging.copresence.threadheader.copresencetitlebar.CopresenceTitleBarImplementation");
            try {
                try {
                    Boolean boolBZU = c136556ai.A05.BZU("com.facebook.messaging.copresence.plugins.threadheader.ThreadheaderKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC136576ak.A00 != i || (bool = AbstractC136576ak.A01) == null) ? AbstractC136576ak.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        C272118f.A01(67898);
                    }
                    c136556ai.A00 = C1Y5.A03;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c136556ai.A00 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c136556ai.A00 != C1Y5.A03;
    }
}
