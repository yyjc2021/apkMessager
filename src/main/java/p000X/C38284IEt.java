package p000X;

import android.net.Uri;

/* renamed from: X.IEt, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38284IEt extends C0JW {
    public Uri A00;
    public Float A01;
    public String A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C38284IEt) {
                C38284IEt c38284IEt = (C38284IEt) obj;
                if (!C24750yX.areEqual(this.A00, c38284IEt.A00) || !C24750yX.areEqual(this.A01, c38284IEt.A01) || !C24750yX.areEqual(this.A02, c38284IEt.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A02, (C18N.A06(this.A00) + AnonymousClass001.A00(this.A01)) * 31);
    }
}
