package p000X;

import android.net.Uri;

/* renamed from: X.IlN, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39289IlN extends AbstractC187088rA {
    public Uri A00;
    public InterfaceC21902AcM A01;
    public String A02;
    public String A03;

    @Override // p000X.AbstractC187088rA
    public /* bridge */ /* synthetic */ AbstractC187598s8 A05() {
        C39288IlM c39288IlM = new C39288IlM(this);
        c39288IlM.A02 = this.A02;
        c39288IlM.A00 = this.A00;
        c39288IlM.A01 = this.A03;
        return c39288IlM;
    }

    @Override // p000X.AbstractC187088rA
    public boolean A06(Object obj) {
        C24750yX.A0G(obj, 0);
        return obj instanceof C39289IlN;
    }

    @Override // p000X.InterfaceC164647mX
    public InterfaceC21902AcM AzT() {
        return this.A01;
    }

    @Override // p000X.AbstractC187088rA
    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof C39289IlN) {
                C39289IlN c39289IlN = (C39289IlN) obj;
                if (!C24750yX.areEqual(this.A02, c39289IlN.A02) || !C24750yX.areEqual(this.A00, c39289IlN.A00) || !C24750yX.areEqual(this.A03, c39289IlN.A03) || !super.equals(obj)) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.AbstractC187088rA
    public int hashCode() {
        int iA03 = AnonymousClass002.A03(this.A00, ((super.hashCode() * 31) + C18P.A06(this.A02)) * 31);
        String str = this.A03;
        return iA03 + (str != null ? str.hashCode() : 0);
    }
}
