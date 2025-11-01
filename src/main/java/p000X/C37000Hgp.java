package p000X;

import java.util.Map;
import java.util.Set;

/* renamed from: X.Hgp, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37000Hgp {
    public final InterfaceC44543KyP A00;
    public final InterfaceC44543KyP A01;
    public final InterfaceC44543KyP A02;
    public final InterfaceC44543KyP A03;
    public final String A04;
    public final Map A05;
    public final Set A06;
    public final boolean A07;
    public final boolean A08;

    public C37000Hgp(InterfaceC44543KyP interfaceC44543KyP, InterfaceC44543KyP interfaceC44543KyP2, InterfaceC44543KyP interfaceC44543KyP3, InterfaceC44543KyP interfaceC44543KyP4, String str, Map map, Set set, boolean z, boolean z2) {
        this.A04 = str;
        this.A00 = interfaceC44543KyP;
        this.A03 = interfaceC44543KyP2;
        this.A02 = interfaceC44543KyP3;
        this.A06 = set;
        this.A05 = map;
        this.A01 = interfaceC44543KyP4;
        this.A07 = z;
        this.A08 = z2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C37000Hgp) {
                C37000Hgp c37000Hgp = (C37000Hgp) obj;
                if (!C24750yX.areEqual(this.A04, c37000Hgp.A04) || !C24750yX.areEqual(this.A00, c37000Hgp.A00) || !C24750yX.areEqual(this.A03, c37000Hgp.A03) || !C24750yX.areEqual(this.A02, c37000Hgp.A02) || !C24750yX.areEqual(this.A06, c37000Hgp.A06) || !C24750yX.areEqual(this.A05, c37000Hgp.A05) || !C24750yX.areEqual(this.A01, c37000Hgp.A01) || this.A07 != c37000Hgp.A07 || this.A08 != c37000Hgp.A08) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AbstractC56782gY.A01((((((((((AnonymousClass002.A03(this.A00, AbstractC93734aB.A03(this.A04)) + AnonymousClass001.A00(this.A03)) * 31) + AnonymousClass001.A00(this.A02)) * 31) + AnonymousClass001.A00(this.A06)) * 31) + AnonymousClass001.A00(this.A05)) * 31) + AbstractC93734aB.A02(this.A01)) * 31, this.A07), this.A08);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ScopedBloksComponentQueryDefinition(id=");
        sbA0k.append(this.A04);
        sbA0k.append(", appIdExpression=");
        sbA0k.append(this.A00);
        sbA0k.append(", paramsExpression=");
        sbA0k.append(this.A03);
        sbA0k.append(", clientParamsExpression=");
        sbA0k.append(this.A02);
        sbA0k.append(", dependencies=");
        sbA0k.append(this.A06);
        sbA0k.append(", targets=");
        sbA0k.append(this.A05);
        sbA0k.append(", cacheTTLExpression=");
        sbA0k.append(this.A01);
        sbA0k.append(", isDiskCacheEnabled=");
        sbA0k.append(this.A07);
        sbA0k.append(", isScoped=");
        return AbstractC36440HSv.A0i(sbA0k, this.A08);
    }
}
