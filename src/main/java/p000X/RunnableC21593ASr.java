package p000X;

import com.facebook.common.util.TriState;

/* renamed from: X.ASr, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21593ASr implements Runnable {
    public static final String __redex_internal_original_name = "MessengerWebrtcUiHandler$onVideoEscalationSuccess$1";
    public final /* synthetic */ C8BY A00;
    public final /* synthetic */ boolean A01;

    public RunnableC21593ASr(C8BY c8by, boolean z) {
        this.A00 = c8by;
        this.A01 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C78343kV.A03.A05("MessengerWebrtcUiHandler", "onVideoEscalationSuccess", new Object[0]);
        C8BY c8by = this.A00;
        C40531pn c40531pn = c8by.A1W;
        c40531pn.A0E(true);
        boolean z = this.A01;
        TriState triState = c40531pn.A04;
        TriState triStateValueOf = TriState.valueOf(z);
        if (triState != triStateValueOf) {
            c40531pn.A04 = triStateValueOf;
            for (AbstractC191298zS abstractC191298zS : c40531pn.A0g) {
                C24750yX.A0G(abstractC191298zS, 0);
                if (abstractC191298zS instanceof C191408zd) {
                    C191408zd c191408zd = (C191408zd) abstractC191298zS;
                    switch (c191408zd.f605$t) {
                        case 5:
                            C8J7.A03((C8J7) c191408zd.A00);
                            break;
                        case 14:
                            C176138Kc c176138Kc = (C176138Kc) c191408zd.A00;
                            C176138Kc.A05(c176138Kc);
                            C176138Kc.A06(c176138Kc);
                            break;
                        case 15:
                            C176128Kb.A0D((C176128Kb) c191408zd.A00);
                            break;
                    }
                }
            }
        }
        C4GG c4ggA0e = C18N.A0e(C8BY.A06(c8by));
        while (c4ggA0e.hasNext()) {
            C24750yX.A0C(c4ggA0e.next());
        }
    }
}
