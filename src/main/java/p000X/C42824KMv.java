package p000X;

import android.graphics.Bitmap;

/* renamed from: X.KMv, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42824KMv implements InterfaceC44173KsH {
    public Bitmap A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C42824KMv) {
                C42824KMv c42824KMv = (C42824KMv) obj;
                if (!C24750yX.areEqual(this.A01, c42824KMv.A01) || !C24750yX.areEqual(this.A00, c42824KMv.A00)) {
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
