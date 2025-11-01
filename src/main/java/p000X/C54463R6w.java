package p000X;

import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;

/* renamed from: X.R6w */
/* loaded from: classes10.dex */
public final class C54463R6w implements InterfaceC55688Rmp {

    /* renamed from: $t */
    public final int f3173$t;
    public final Object A00;

    public C54463R6w(Object obj, int i) {
        this.f3173$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC55688Rmp
    public final void CIt(int i, int i2, int i3, int i4) {
        switch (this.f3173$t) {
            case 0:
                ((C51667OxK) this.A00).A00 = i4 + i3;
                return;
            case 1:
                int i5 = ((((i4 + 45) + HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH) / 90) % 4) * 90;
                R8R r8r = ((C51670OxN) this.A00).A03;
                if (r8r == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                r8r.A03 = i;
                r8r.A01 = i2;
                r8r.A02 = i3;
                r8r.A00 = i5;
                return;
            case 2:
                P2V p2v = (P2V) this.A00;
                p2v.A03 = i;
                p2v.A01 = i2;
                p2v.A02 = i3;
                p2v.A00 = i4;
                return;
            default:
                C51770P2b c51770P2b = (C51770P2b) this.A00;
                c51770P2b.A03 = i;
                c51770P2b.A01 = i2;
                c51770P2b.A02 = i4;
                return;
        }
    }
}
