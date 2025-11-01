package p000X;

/* renamed from: X.4er, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C96154er {
    public final Boolean A00;
    public final String A01;

    public C96154er(String str, Boolean bool) {
        this.A00 = bool;
        this.A01 = str;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.areEqual(getClass(), obj.getClass())) {
                C96154er c96154er = (C96154er) obj;
                Boolean bool = this.A00;
                Boolean bool2 = c96154er.A00;
                if (bool != null) {
                    if (bool.equals(bool2)) {
                    }
                } else if (bool2 != null) {
                    return false;
                }
                String str = this.A01;
                String str2 = c96154er.A01;
                if (str != null) {
                    return str.equals(str2);
                }
                if (str2 == null) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = AnonymousClass001.A03(this.A00) * 31;
        String str = this.A01;
        return iA03 + (str != null ? str.hashCode() : 0);
    }
}
