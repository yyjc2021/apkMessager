package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.JWg, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40878JWg {
    public C1GB A00;
    public C1GB A01;
    public C28u A02 = C28u.CENTER;
    public EnumC49622Gn A03 = EnumC49622Gn.FLEX_START;

    public final JT8 A00() {
        C1GB c1gb = this.A00;
        C1GB c1gb2 = this.A01;
        C28u c28u = this.A02;
        EnumC49622Gn enumC49622Gn = this.A03;
        JT8 jt8 = new JT8();
        jt8.A00 = c1gb;
        jt8.A01 = c1gb2;
        jt8.A02 = c28u;
        jt8.A03 = enumC49622Gn;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return jt8;
    }
}
