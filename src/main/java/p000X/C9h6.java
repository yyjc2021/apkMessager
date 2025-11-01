package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.9h6, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9h6 {
    public MigColorScheme A00;
    public C142566lf A01;
    public String A02;

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0020, code lost:
    
        if (r1.equals(r0) == false) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && (obj instanceof C9h6)) {
                C9h6 c9h6 = (C9h6) obj;
                if (C24750yX.areEqual(this.A02, c9h6.A02)) {
                    C142566lf c142566lf = this.A01;
                    C142566lf c142566lf2 = c9h6.A01;
                    if (c142566lf == null) {
                        if (c142566lf2 != null) {
                            return false;
                        }
                    }
                    MigColorScheme migColorScheme = this.A00;
                    MigColorScheme migColorScheme2 = c9h6.A00;
                    if (migColorScheme != null) {
                        if (!migColorScheme.equals(migColorScheme2)) {
                            return false;
                        }
                    } else if (migColorScheme2 != null) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC165637oT.A07(this, this.A02, this.A01, this.A00);
    }
}
