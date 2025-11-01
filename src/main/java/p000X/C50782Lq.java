package p000X;

import java.util.StringTokenizer;

/* renamed from: X.2Lq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C50782Lq extends StringTokenizer {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public final String[] A04;

    public C50782Lq(String str) {
        super(str, " .,", true);
        this.A04 = new String[10];
        while (hasMoreTokens() && this.A02 < 10) {
            String strNextToken = nextToken();
            if (strNextToken.length() <= 0 || strNextToken.charAt(0) != ' ') {
                if (this.A02 > 0 && strNextToken.charAt(0) == '.') {
                    this.A01 |= 1 << (this.A02 - 1);
                } else if (this.A02 <= 0 || strNextToken.charAt(0) != ',') {
                    String[] strArr = this.A04;
                    int i = this.A02;
                    strArr[i] = strNextToken;
                    this.A02 = i + 1;
                } else {
                    this.A00 |= 1 << (this.A02 - 1);
                }
            }
        }
    }
}
