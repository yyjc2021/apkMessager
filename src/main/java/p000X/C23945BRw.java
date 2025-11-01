package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.BRw, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23945BRw extends C0JW {
    public int A00 = 0;
    public String A03 = "";
    public String A01 = "";
    public String A02 = "";

    public C23945BRw() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static final C23945BRw A00(String str, String str2, String str3, int i) {
        C18Q.A0W(str, str2, str3);
        C23945BRw c23945BRw = new C23945BRw();
        c23945BRw.A00 = i;
        c23945BRw.A03 = str;
        c23945BRw.A01 = str2;
        c23945BRw.A02 = str3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c23945BRw;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C23945BRw) {
                C23945BRw c23945BRw = (C23945BRw) obj;
                if (this.A00 != c23945BRw.A00 || !C24750yX.areEqual(this.A03, c23945BRw.A03) || !C24750yX.areEqual(this.A01, c23945BRw.A01) || !C24750yX.areEqual(this.A02, c23945BRw.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A02, AnonymousClass001.A04(this.A01, AnonymousClass001.A04(this.A03, this.A00 * 31)));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CampusProfileData(graduationYear=");
        sbA0k.append(this.A00);
        sbA0k.append(", major=");
        sbA0k.append(this.A03);
        sbA0k.append(", dorm=");
        sbA0k.append(this.A01);
        sbA0k.append(", greekAffiliation=");
        return AbstractC22360AkL.A0t(this.A02, sbA0k);
    }
}
