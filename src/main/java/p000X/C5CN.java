package p000X;

import java.util.List;

/* renamed from: X.5CN, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5CN extends C1H4 {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public C1GB A07;
    public C1GB A08;
    public C1GB A09;
    public C29X A0A;
    public List A0B;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C2GI c2gi;
        C24750yX.A0G(c479229a, 0);
        C28u c28u = C28u.CENTER;
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(C61682qx.A00(null, C0RG.A1G, 0, this.A02 | 9221401712017801216L), C0RG.A02, 0, this.A04 | 9221401712017801216L);
        int i = this.A03;
        C29X c29xA002 = C61682qx.A00(c29xA00, C0RG.A0u, 0, i | 9221401712017801216L);
        Integer num = C0RG.A00;
        C29X c29xA01 = C61692qy.A01(C61672qw.A00(c29xA002, num, 100.0f, 0), C0RG.A08, "two_line_list_item", 2);
        Integer num2 = C0RG.A0C;
        int i2 = 0;
        C29X c29xA003 = C61692qy.A01(c29xA01, num2, false, 2).A00(this.A0A);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        C1GB c1gb = this.A09;
        AnonymousClass271 anonymousClass271A0W = null;
        if (c1gb != null) {
            C29X c29xA012 = C61692qy.A01(C61682qx.A00(C61672qw.A00(null, num2, 0.0f, 1), num2, 0, i | 9221401712017801216L), num, c28u, 1);
            C41681s6 c41681s62 = c2h4A00.A00;
            C2H4 c2h4A002 = C1GB.A00(c41681s62);
            c2h4A002.A00(c1gb);
            anonymousClass271A0W = C2H5.A0W(c41681s62, c2h4A002, c29xA012);
        }
        c2h4A00.A00(anonymousClass271A0W);
        long j = (c1gb == null ? 0 : this.A05) | 9221401712017801216L;
        List list = this.A0B;
        if (list != null && !list.isEmpty()) {
            i2 = this.A05;
        }
        C29X c29xA004 = C61672qw.A00(C61672qw.A00(C61682qx.A00(C61682qx.A00(C61682qx.A00(C61682qx.A00(null, C0RG.A09, 0, j), C0RG.A0B, 0, i2 | 9221401712017801216L), C0RG.A1O, 0, this.A06 | 9221401712017801216L), C0RG.A03, 0, 9221401712017801216L | this.A01), C0RG.A01, 1.0f, 1), num2, 1.0f, 1);
        C41681s6 c41681s63 = c2h4A00.A00;
        C2H4 c2h4A003 = C1GB.A00(c41681s63);
        C41681s6 c41681s64 = c2h4A003.A00;
        C2H4 c2h4A004 = C1GB.A00(c41681s64);
        c2h4A004.A00(this.A07);
        c2h4A003.A00(C2H5.A0T(c41681s64, c2h4A004));
        C2H4 c2h4A005 = C1GB.A00(c41681s64);
        c2h4A005.A00(this.A08);
        c2h4A003.A00(C2H5.A0T(c41681s64, c2h4A005));
        c2h4A00.A00(C2H5.A0F(c41681s63, c2h4A003, c29xA004));
        int i3 = this.A00;
        if (list == null || list.isEmpty()) {
            c2gi = null;
        } else {
            C2GK c2gkA05 = C2GI.A05(c41681s63);
            c2gkA05.A0L();
            c2gkA05.A2Q(list);
            c2gkA05.A01.A00 = i3;
            c2gkA05.A0D();
            c2gi = c2gkA05.A01;
        }
        c2h4A00.A00(c2gi);
        return C2H5.A0W(c41681s6, c2h4A00, c29xA003);
    }
}
