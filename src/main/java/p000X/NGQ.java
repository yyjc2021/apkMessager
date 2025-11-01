package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* loaded from: classes9.dex */
public final class NGQ {
    public String A00;
    public String A01;
    public String A02;
    public List A03;

    @NeverInline
    public NGQ(String str, String str2, String str3, List list) {
        AbstractC22363AkO.A1U(str, str2, str3, list);
        this.A00 = str;
        this.A01 = str2;
        this.A02 = str3;
        this.A03 = list;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof NGQ) {
                NGQ ngq = (NGQ) obj;
                if (!C24750yX.areEqual(this.A00, ngq.A00) || !C24750yX.areEqual(this.A01, ngq.A01) || !C24750yX.areEqual(this.A02, ngq.A02) || !C24750yX.areEqual(this.A03, ngq.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A03, AnonymousClass001.A04(this.A02, AnonymousClass001.A04(this.A01, AbstractC93734aB.A03(this.A00))));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("FxIdentity(identityId=");
        sbA0k.append(this.A00);
        sbA0k.append(", identityType=");
        sbA0k.append(this.A01);
        sbA0k.append(", obfuscatedId=");
        sbA0k.append(this.A02);
        sbA0k.append(", surfaceToXpostEligibilities=");
        return AnonymousClass001.A0a(this.A03, sbA0k);
    }

    public NGQ() {
        this("", "", "", C17700kr.A00);
    }
}
