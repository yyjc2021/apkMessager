package p000X;

import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.BRm, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23935BRm extends C0JW {
    public C22381Akh A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public boolean A07;

    public /* synthetic */ C23935BRm(String str, int i, boolean z) {
        C22381Akh c22381Akh = new C22381Akh((EnumC25983CMd) null, (String) null, (List) null, (List) null, (List) null, (List) null, (List) null, (Map) null, 511);
        String str2 = (i & 64) == 0 ? str : null;
        z = (i & 128) != 0 ? false : z;
        this.A01 = null;
        this.A05 = null;
        this.A04 = null;
        this.A02 = null;
        this.A06 = null;
        this.A00 = c22381Akh;
        this.A03 = str2;
        this.A07 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C23935BRm) {
                C23935BRm c23935BRm = (C23935BRm) obj;
                if (!C24750yX.areEqual(this.A01, c23935BRm.A01) || !C24750yX.areEqual(this.A05, c23935BRm.A05) || !C24750yX.areEqual(this.A04, c23935BRm.A04) || !C24750yX.areEqual(this.A02, c23935BRm.A02) || !C24750yX.areEqual(this.A06, c23935BRm.A06) || !C24750yX.areEqual(this.A00, c23935BRm.A00) || !C24750yX.areEqual(this.A03, c23935BRm.A03) || this.A07 != c23935BRm.A07) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00((AnonymousClass002.A03(this.A00, ((((((((C18P.A05(this.A01) * 31) + C18P.A05(this.A05)) * 31) + C18P.A05(this.A04)) * 31) + C18P.A05(this.A02)) * 31) + C18P.A05(this.A06)) * 31) + AbstractC93734aB.A04(this.A03)) * 31, this.A07);
    }

    public C23935BRm() {
        this(null, 255, false);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
