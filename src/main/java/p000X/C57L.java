package p000X;

import java.util.HashMap;
import java.util.Map;

/* renamed from: X.57L, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C57L {
    public HashMap A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final Map A04;
    public final EnumC1081956b A05;
    public final EnumC1082056c A06;

    public C57L(String str, String str2, String str3, Map map, EnumC1081956b enumC1081956b, EnumC1082056c enumC1082056c) {
        C24750yX.A0G(str, 1);
        C24750yX.A0G(str2, 2);
        C24750yX.A0G(enumC1081956b, 4);
        C24750yX.A0G(enumC1082056c, 5);
        this.A03 = str;
        this.A02 = str2;
        this.A01 = str3;
        this.A05 = enumC1081956b;
        this.A06 = enumC1082056c;
        this.A04 = map;
        this.A00 = new HashMap();
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C57L) {
                C57L c57l = (C57L) obj;
                if (!C24750yX.areEqual(this.A03, c57l.A03) || !C24750yX.areEqual(this.A02, c57l.A02) || !C24750yX.areEqual(this.A01, c57l.A01) || this.A05 != c57l.A05 || this.A06 != c57l.A06 || !C24750yX.areEqual(this.A04, c57l.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A03(this.A06, AnonymousClass002.A03(this.A05, AnonymousClass001.A04(this.A01, AnonymousClass001.A04(this.A02, AbstractC93734aB.A03(this.A03))))) + AnonymousClass001.A00(this.A04);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("FXAccountItem(userId=");
        sbA0k.append(this.A03);
        sbA0k.append(", authToken=");
        sbA0k.append(this.A02);
        sbA0k.append(C18M.A00(259));
        sbA0k.append(this.A01);
        sbA0k.append(", appSource=");
        sbA0k.append(this.A05);
        sbA0k.append(", credentialSource=");
        sbA0k.append(this.A06);
        sbA0k.append(", genericData=");
        return AnonymousClass001.A0a(this.A04, sbA0k);
    }
}
