package p000X;

import java.lang.ref.WeakReference;
import java.util.List;

/* renamed from: X.0gw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C16350gw {
    public WeakReference A00;
    public List A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C16350gw) {
                C16350gw c16350gw = (C16350gw) obj;
                if (!C24750yX.areEqual(this.A00, c16350gw.A00) || !C24750yX.areEqual(this.A01, c16350gw.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iHashCode = this.A00.hashCode() * 31 * 31;
        List list = this.A01;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("FormatValidationParams(context=");
        sbA0k.append(this.A00);
        sbA0k.append(", enforcedExtensions=");
        sbA0k.append((Object) null);
        sbA0k.append(", enforcedMimeTypes=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
