package p000X;

import androidx.media3.common.util.Util;

/* renamed from: X.7ZW, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C7ZW {
    public final String A00;
    public final String A01;

    public C7ZW(String str, String str2) {
        this.A00 = Util.A0K(str);
        this.A01 = str2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C7ZW c7zw = (C7ZW) obj;
                if (!AbstractC57752iI.A00(this.A00, c7zw.A00) || !AbstractC57752iI.A00(this.A01, c7zw.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A03(this.A01) + C18P.A06(this.A00);
    }
}
