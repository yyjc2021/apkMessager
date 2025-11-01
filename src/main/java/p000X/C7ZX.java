package p000X;

import android.net.Uri;
import redex.C$StoreFenceHelper;

/* renamed from: X.7ZX */
/* loaded from: classes4.dex */
public final class C7ZX {
    public Uri A00;
    public boolean A01;

    public C7ZX(boolean z, Uri uri) {
        this.A00 = uri;
        this.A01 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (C24750yX.areEqual(getClass(), AbstractC93754aD.A0i(obj))) {
                C24750yX.A0K(obj, "null cannot be cast to non-null type androidx.work.Constraints.ContentUriTrigger");
                C7ZX c7zx = (C7ZX) obj;
                if (!C24750yX.areEqual(this.A00, c7zx.A00) || this.A01 != c7zx.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(C18N.A06(this.A00), this.A01);
    }
}
