package p000X;

import com.facebook.messaging.rtc.incall.plugins.notification.feature.coplay.CoplayImplementation;
import kotlin.jvm.functions.Function0;

/* renamed from: X.9hh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC201719hh {
    public void A00() {
        if (!(this instanceof AnonymousClass921)) {
            C9RI c9ri = (C9RI) this;
            switch (c9ri.f692$t) {
                case 0:
                    C197359Ri c197359Ri = (C197359Ri) c9ri.A00;
                    C197359Ri.A00(c197359Ri.A01, c197359Ri);
                    break;
                case 1:
                    C176248Ks.A03((C176248Ks) c9ri.A00);
                    break;
                case 2:
                    C197389Rl.A03((C197389Rl) c9ri.A00);
                    break;
            }
        }
        AnonymousClass921 anonymousClass921 = (AnonymousClass921) this;
        switch (anonymousClass921.f629$t) {
            case 0:
                C176158Ke.A02((C176158Ke) anonymousClass921.A00);
                break;
            case 1:
                C197379Rk c197379Rk = (C197379Rk) anonymousClass921.A00;
                C197379Rk.A00(c197379Rk, AbstractC165637oT.A0k(c197379Rk.A0F));
                break;
            case 2:
                C8HT.A00((C8HT) anonymousClass921.A00);
                break;
            case 3:
                C8GW c8gw = (C8GW) anonymousClass921.A00;
                C8GW.A01(c8gw, c8gw.A02);
                InterfaceC22250AiV interfaceC22250AiV = ((C8QT) C273418w.A0D(c8gw.A0E)).A01;
                if (interfaceC22250AiV != null) {
                    interfaceC22250AiV.AEn();
                    break;
                }
                break;
            default:
                C176138Kc.A06((C176138Kc) anonymousClass921.A00);
                break;
        }
    }

    public void A01() {
        if (this instanceof C9RI) {
            C9RI c9ri = (C9RI) this;
            if (3 - c9ri.f692$t == 0) {
                CoplayImplementation coplayImplementation = (CoplayImplementation) c9ri.A00;
                AbstractC93754aD.A0I(coplayImplementation.A07).post(new AQM(coplayImplementation));
            }
        }
    }

    public void A02(Long l, String str, String str2, Function0 function0) {
        if (this instanceof C9RI) {
            C9RI c9ri = (C9RI) this;
            if (3 - c9ri.f692$t == 0) {
                C209299xJ c209299xJ = (str2 == null || function0 == null) ? null : new C209299xJ(A8B.A00(function0, 57), str2);
                CoplayImplementation coplayImplementation = (CoplayImplementation) c9ri.A00;
                AbstractC93754aD.A0I(coplayImplementation.A07).post(new RunnableC21636AUi(c209299xJ, coplayImplementation, l, str));
            }
        }
    }

    public void A03(String str) {
        if (this instanceof C9RI) {
            C9RI c9ri = (C9RI) this;
            switch (c9ri.f692$t) {
                case 1:
                    ((C176248Ks) c9ri.A00).A0c(null);
                    break;
                case 3:
                    if (str != null) {
                        CoplayImplementation coplayImplementation = (CoplayImplementation) c9ri.A00;
                        AbstractC93754aD.A0I(coplayImplementation.A07).post(new ASH(coplayImplementation, str));
                        break;
                    }
                    break;
            }
        }
    }
}
