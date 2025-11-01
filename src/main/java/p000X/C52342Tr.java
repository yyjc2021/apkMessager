package p000X;

import java.util.List;

/* renamed from: X.2Tr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C52342Tr extends C0JW implements C44K {
    public final String A00;
    public final List A01;

    public C52342Tr(String str, List list) {
        this.A00 = str;
        this.A01 = list;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C52342Tr) {
                C52342Tr c52342Tr = (C52342Tr) obj;
                if (!C24750yX.areEqual(this.A00, c52342Tr.A00) || !C24750yX.areEqual(this.A01, c52342Tr.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, C18P.A05(this.A00) * 31);
    }
}
