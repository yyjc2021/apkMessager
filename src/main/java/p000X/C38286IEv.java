package p000X;

import java.util.Map;

/* renamed from: X.IEv, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38286IEv extends C0JW {
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public Map A05;
    public Map A06;
    public boolean A07;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C38286IEv) {
                C38286IEv c38286IEv = (C38286IEv) obj;
                if (this.A07 != c38286IEv.A07 || !C24750yX.areEqual(this.A03, c38286IEv.A03) || !C24750yX.areEqual(this.A06, c38286IEv.A06) || !C24750yX.areEqual(this.A02, c38286IEv.A02) || !C24750yX.areEqual(this.A01, c38286IEv.A01) || !C24750yX.areEqual(this.A00, c38286IEv.A00) || !C24750yX.areEqual(this.A04, c38286IEv.A04) || !C24750yX.areEqual(this.A05, c38286IEv.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A05, AnonymousClass001.A04(this.A04, AnonymousClass001.A04(this.A00, AnonymousClass001.A04(this.A01, AnonymousClass001.A04(this.A02, AnonymousClass002.A03(this.A06, AnonymousClass001.A04(this.A03, AbstractC93734aB.A06(this.A07))))))));
    }
}
