package p000X;

import com.facebook.common.util.TriState;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.FfL */
/* loaded from: classes7.dex */
public final class C32930FfL {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;

    public final void A00(ThreadKey threadKey, long j) {
        TriState triState;
        C33850Fwt c33850Fwt = (C33850Fwt) C273418w.A0D(this.A05);
        boolean zA02 = ECH.A0Q(this.A04).A02(threadKey).A02();
        boolean z = !((GCE) C273418w.A0D(this.A03)).A01(threadKey);
        if (ThreadKey.A0q(threadKey)) {
            triState = TriState.UNSET;
        } else {
            FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(this.A02);
            C28051Cd c28051Cd = C1DM.A08;
            triState = !C18N.A1W(fbSharedPreferencesA0B, C5S3.A03(threadKey)) ? TriState.YES : TriState.NO;
        }
        C35291fi c35291fiA08 = ECH.A08(c33850Fwt.A00);
        if (EPj.A00 == null) {
            synchronized (EPj.class) {
                if (EPj.A00 == null) {
                    EPj.A00 = new EPj(c35291fiA08);
                }
            }
        }
        AbstractC62122ri abstractC62122riA0G = ECF.A0G(EPj.A00, C18M.A00(1761));
        if (abstractC62122riA0G.A0C()) {
            abstractC62122riA0G.A08("thread_id", threadKey.A0w());
            abstractC62122riA0G.A09("thread_notif", zA02 ? "on" : "off");
            abstractC62122riA0G.A09("reaction_notif", z ? "on" : "off");
            if (triState != TriState.UNSET) {
                abstractC62122riA0G.A09("mention_notif", triState == TriState.YES ? "on" : "off");
            }
            if (j >= 0) {
                abstractC62122riA0G.A09("duration_notif", AbstractC10760Rg.A0K(j, "min"));
            }
            abstractC62122riA0G.A03();
        }
    }
}
