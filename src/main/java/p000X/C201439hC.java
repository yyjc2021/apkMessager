package p000X;

import com.facebook.xapp.messaging.threadview.model.photo.Photo;

/* renamed from: X.9hC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C201439hC {
    public Photo A00;
    public String A01;
    public boolean A02;

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0020, code lost:
    
        if (r1.equals(r0) == false) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && (obj instanceof C201439hC)) {
                C201439hC c201439hC = (C201439hC) obj;
                if (C24750yX.areEqual(this.A01, c201439hC.A01)) {
                    Photo photo = this.A00;
                    Photo photo2 = c201439hC.A00;
                    if (photo == null) {
                        if (photo2 != null) {
                            return false;
                        }
                    }
                    if (this.A02 != c201439hC.A02) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC165637oT.A08(this, this.A01, this.A00, Boolean.valueOf(this.A02), null);
    }
}
