package p000X;

import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.IhB, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39139IhB extends AbstractC1521779z {

    /* renamed from: $t */
    public final int f2267$t;
    public final Object A00;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C39139IhB(C41681s6 c41681s6, int i) {
        this(AbstractC22358AkJ.A1Z(i) ? 1 : 0);
        this.f2267$t = i;
        this.A00 = c41681s6;
    }

    @Override // p000X.HVH
    public Class A05() {
        switch (this.f2267$t) {
            case 0:
                return C6IJ.class;
            case 1:
                return C9VO.class;
            case 2:
                return C197809Vc.class;
            default:
                return null;
        }
    }

    @Override // p000X.HVH
    public /* bridge */ /* synthetic */ void A06(InterfaceC21871Abq interfaceC21871Abq) {
        C41681s6 c41681s6;
        C52122Sr c52122SrA0W;
        String str;
        switch (this.f2267$t) {
            case 0:
                C24750yX.A0G(interfaceC21871Abq, 0);
                c41681s6 = (C41681s6) this.A00;
                if (c41681s6.A02 != null) {
                    c52122SrA0W = AbstractC165627oS.A0W(interfaceC21871Abq, 1);
                    str = "updateState:PlayerErrorStatePluginComponent.updateRVPErrorEvent";
                    break;
                } else {
                    return;
                }
            case 1:
                C24750yX.A0G(interfaceC21871Abq, 0);
                c41681s6 = (C41681s6) this.A00;
                if (c41681s6.A02 != null) {
                    c52122SrA0W = AbstractC22352AkD.A0U(new Object[]{interfaceC21871Abq}, 2);
                    str = "updateState:PlayerErrorStatePluginComponent.updateVideoNonFatalIssueEvent";
                    break;
                } else {
                    return;
                }
            case 2:
                ((AtomicBoolean) this.A00).set(true);
                return;
            default:
                return;
        }
        c41681s6.A0S(c52122SrA0W, str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C39139IhB(AtomicBoolean atomicBoolean) {
        this(2);
        this.f2267$t = 2;
        this.A00 = atomicBoolean;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C39139IhB(int i) {
        super(false);
        this.f2267$t = i;
    }
}
