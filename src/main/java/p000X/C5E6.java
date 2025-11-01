package p000X;

import com.facebook.messaging.search.constants.DataSourceIdentifier;

/* renamed from: X.5E6, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5E6 implements InterfaceC162267iS {
    public final DataSourceIdentifier A00;
    public final C51b A01;
    public final InterfaceC36423HSd A02;
    public final C2B8 A03;
    public final Boolean A04;
    public final Double A05;
    public final String A06;
    public final boolean A07;

    public C5E6(DataSourceIdentifier dataSourceIdentifier, C51b c51b, InterfaceC36423HSd interfaceC36423HSd, C2B8 c2b8, Boolean bool, Double d, String str, boolean z) {
        C18O.A1M(dataSourceIdentifier, 3, interfaceC36423HSd);
        this.A06 = str;
        this.A01 = c51b;
        this.A00 = dataSourceIdentifier;
        this.A02 = interfaceC36423HSd;
        this.A03 = c2b8;
        this.A05 = d;
        this.A07 = z;
        this.A04 = bool;
    }

    @Override // p000X.InterfaceC162267iS
    public boolean Bal(InterfaceC162267iS interfaceC162267iS) {
        C5E6 c5e6;
        C24750yX.A0G(interfaceC162267iS, 0);
        return (interfaceC162267iS instanceof C5E6) && (c5e6 = (C5E6) interfaceC162267iS) != null && this.A01 == c5e6.A01 && C24750yX.areEqual(this.A00, c5e6.A00) && C24750yX.areEqual(this.A02, c5e6.A02) && this.A03 == c5e6.A03 && this.A07 == c5e6.A07 && C24750yX.areEqual(this.A04, c5e6.A04);
    }
}
