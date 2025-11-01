package p000X;

import java.util.StringTokenizer;

/* renamed from: X.3bh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C74743bh extends StringTokenizer {
    public int A00;
    public String A01;
    public String A02;

    @Override // java.util.StringTokenizer
    public boolean hasMoreTokens() {
        return this.A02 != null || super.hasMoreTokens();
    }

    @Override // java.util.StringTokenizer
    public String nextToken() {
        String str = this.A02;
        if (str != null) {
            this.A02 = null;
            return str;
        }
        String strNextToken = super.nextToken();
        this.A00 += strNextToken.length();
        return strNextToken.trim();
    }
}
