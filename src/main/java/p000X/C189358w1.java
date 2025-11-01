package p000X;

import com.facebook.rsys.call.gen.CallModel;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.8w1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C189358w1 implements C8US, InterfaceC21885Ac4 {

    /* renamed from: $t */
    public final int f574$t;
    public final Object A00;

    @NeverInline
    public C189358w1(Object obj, int i) {
        this.f574$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C8US
    public final void BUh(C80023nd c80023nd) {
        CallModel callModelA01;
        switch (this.f574$t) {
            case 0:
                C8GI.A0E((C8GI) this.A00);
                break;
            case 1:
                C176178Kg.A01((C176178Kg) this.A00);
                break;
            case 2:
                C24750yX.A0G(c80023nd, 0);
                ((F3F) this.A00).A0d(c80023nd, null);
                break;
            case 3:
                C38816IaV.A00((C38816IaV) this.A00);
                break;
            case 4:
                C176268Kv.A00((C176268Kv) this.A00);
                break;
            case 5:
                C176158Ke.A02((C176158Ke) this.A00);
                break;
            case 6:
                C24750yX.A0G(c80023nd, 0);
                AbstractC186988qx abstractC186988qx = c80023nd.A00;
                boolean z = (abstractC186988qx == null || (callModelA01 = C8QN.A01(abstractC186988qx)) == null) ? false : callModelA01.inviteRequestedVideo;
                C176148Kd c176148Kd = (C176148Kd) this.A00;
                C207049rw c207049rwA00 = C176148Kd.A00(c176148Kd);
                c207049rwA00.A00 = AbstractC189448wA.A00(c80023nd) instanceof C197679Ty;
                c207049rwA00.A01 = z;
                c176148Kd.A0a(new C1928297w(c207049rwA00));
                break;
            case 7:
                C8Ki c8Ki = (C8Ki) this.A00;
                C8Ki.A04(c8Ki, ((C40561pr) c8Ki.A0E.A00.get()).A01());
                break;
            case 8:
                C176128Kb.A0H((C176128Kb) this.A00);
                break;
            case 9:
                ((C8KY) this.A00).A0d(null);
                break;
            case 10:
                C40521pm.A00((C40521pm) this.A00);
                break;
            case 11:
                ((C176238Kr) this.A00).A0b();
                break;
            default:
                C24750yX.A0G(c80023nd, 0);
                C185578o2 c185578o2 = (C185578o2) this.A00;
                AbstractC186988qx abstractC186988qx2 = c80023nd.A00;
                if (abstractC186988qx2 != null) {
                    C185578o2.A01(abstractC186988qx2, c185578o2, false, true);
                    break;
                }
                break;
        }
    }
}
