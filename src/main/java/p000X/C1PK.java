package p000X;

import java.util.Arrays;

/* renamed from: X.1PK */
/* loaded from: classes2.dex */
public class C1PK {
    public final String A00;
    public final String A01;
    public final String A02;
    public final boolean A03;

    public C1PK(String str, String str2, String str3, boolean z) {
        this.A00 = str;
        this.A02 = str2;
        this.A01 = str3;
        this.A03 = z;
    }

    public void A00(C58410TDq c58410TDq) {
        String str = this.A02;
        c58410TDq.A02 = str != null ? AbstractC18180ln.A0h(str, 10) : null;
        c58410TDq.A01 = str != null ? AbstractC18180ln.A0h(str, 10) : null;
        String str2 = this.A00;
        if (!C24750yX.areEqual(str, str2)) {
            c58410TDq.A01 = str2 != null ? AbstractC18180ln.A0h(str2, 10) : null;
        }
        String str3 = this.A01;
        if (str3 != null) {
            c58410TDq.A04.add(str3);
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                C1PK c1pk = (C1PK) obj;
                if (!C24750yX.areEqual(this.A00, c1pk.A00) || !C24750yX.areEqual(this.A02, c1pk.A02) || !C24750yX.areEqual(this.A01, c1pk.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str = this.A00;
        if (str == null) {
            str = "";
        }
        String str2 = this.A02;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = this.A01;
        return Arrays.hashCode(new Object[]{str, str2, "", str3 != null ? str3 : ""});
    }
}
