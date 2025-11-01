package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;

/* renamed from: X.58n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1086658n implements InterfaceC163557ke {
    public final long A00;
    public final InterfaceC162287iU A01;
    public final InterfaceC162297iV A02;
    public final E7D A03;
    public final InterfaceC165347no A04;
    public final CJ8 A05;
    public final MigColorScheme A06;
    public final CharSequence A07;
    public final Integer A08;
    public final boolean A09;

    public C1086658n(InterfaceC162287iU interfaceC162287iU, InterfaceC162297iV interfaceC162297iV, E7D e7d, InterfaceC165347no interfaceC165347no, CJ8 cj8, MigColorScheme migColorScheme, CharSequence charSequence, Integer num, long j, boolean z) {
        C0CO.A02(migColorScheme);
        this.A00 = j;
        this.A01 = interfaceC162287iU;
        this.A02 = interfaceC162297iV;
        this.A03 = e7d;
        this.A04 = interfaceC165347no;
        this.A05 = cj8;
        this.A08 = num;
        this.A06 = migColorScheme;
        this.A09 = z;
        this.A07 = charSequence;
    }

    @Override // p000X.InterfaceC163557ke
    public boolean Bak(InterfaceC163557ke interfaceC163557ke) {
        if (interfaceC163557ke == null || interfaceC163557ke.getClass() != C1086658n.class) {
            return false;
        }
        C1086658n c1086658n = (C1086658n) interfaceC163557ke;
        if (this.A00 != c1086658n.A00 || !C7Bt.A00(this.A01, c1086658n.A01) || !AbstractC152587Bu.A00(this.A02, c1086658n.A02) || !AbstractC22967Aue.A00(this.A03, c1086658n.A03)) {
            return false;
        }
        InterfaceC165347no interfaceC165347no = this.A04;
        InterfaceC165347no interfaceC165347no2 = c1086658n.A04;
        return (interfaceC165347no == interfaceC165347no2 || !(interfaceC165347no == null || interfaceC165347no2 == null || !interfaceC165347no.Bam(interfaceC165347no2))) && this.A05 == c1086658n.A05 && this.A08 == c1086658n.A08 && Objects.equal(this.A06, c1086658n.A06) && this.A09 == c1086658n.A09 && this.A07 == c1086658n.A07;
    }

    @Override // p000X.InterfaceC163557ke
    public long getId() {
        return this.A00;
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("id", this.A00);
        stringHelper.add("tile", this.A03);
        stringHelper.add("title", this.A01);
        stringHelper.add("subtitle", this.A02);
        stringHelper.add("accessory", this.A04);
        stringHelper.add("titleStyle", this.A05);
        stringHelper.add("isEnabled", this.A09);
        return stringHelper.toString();
    }
}
