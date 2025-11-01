package p000X;

import android.graphics.Bitmap;

/* loaded from: classes8.dex */
public final class KMJ implements InterfaceC44170KsE {
    public final Bitmap A00;
    public final String A01;

    public KMJ(String str, Bitmap bitmap) {
        C24750yX.A0G(str, 1);
        this.A01 = str;
        this.A00 = bitmap;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof KMJ) {
                KMJ kmj = (KMJ) obj;
                if (!C24750yX.areEqual(this.A01, kmj.A01) || !C24750yX.areEqual(this.A00, kmj.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A00, AbstractC93734aB.A03(this.A01));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AddBitmapToCache(imageId=");
        sbA0k.append(this.A01);
        sbA0k.append(", bitmap=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
