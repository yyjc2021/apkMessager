package p000X;

import com.google.common.base.Function;

/* loaded from: classes9.dex */
public final class M7R extends AbstractC49868O1u {
    public volatile MX4 A00;

    public static M7R A00(C0TY c0ty, C4JT c4jt, InterfaceC89604Fx interfaceC89604Fx, Function function, Function function2) {
        M7R m7r = new M7R();
        C49368Nms c49368Nms = new C49368Nms(m7r, function2, 3);
        c4jt.ASb(c49368Nms, new LF8(4, m7r, function, c49368Nms), interfaceC89604Fx);
        if (c0ty != null) {
            c0ty.A01(new C48869NcQ(m7r));
        }
        return m7r;
    }

    @Override // p000X.AbstractC49868O1u, p000X.OXD
    public void A6q(OVF ovf) {
        super.A6q(ovf);
        if (this.A00 != null) {
            ovf.CcJ(this.A00);
        }
    }
}
