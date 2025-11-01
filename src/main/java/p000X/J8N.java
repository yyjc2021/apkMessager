package p000X;

import java.util.Arrays;

/* loaded from: classes8.dex */
public final class J8N {
    public C40334JAd A00;
    public CharSequence A01;
    public String A02;

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0020, code lost:
    
        if (r1.equals(r0) == false) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && (obj instanceof J8N)) {
                J8N j8n = (J8N) obj;
                if (C24750yX.areEqual(this.A02, j8n.A02)) {
                    C40334JAd c40334JAd = this.A00;
                    C40334JAd c40334JAd2 = j8n.A00;
                    if (c40334JAd == null) {
                        if (c40334JAd2 != null) {
                            return false;
                        }
                    }
                    CharSequence charSequence = this.A01;
                    CharSequence charSequence2 = j8n.A01;
                    if (charSequence != null) {
                        if (!charSequence.equals(charSequence2)) {
                            return false;
                        }
                    } else if (charSequence2 != null) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A02, this.A00, this.A01, getClass()});
    }
}
