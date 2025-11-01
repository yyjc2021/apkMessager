package p000X;

import android.os.Process;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.0qL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C20680qL {
    public final StringBuilder A00;

    @NeverInline
    public static C20680qL A00(String str, char c) {
        C20680qL c20680qL = new C20680qL(c);
        c20680qL.A01(Process.myPid());
        c20680qL.A03(str);
        return c20680qL;
    }

    @NeverInline
    public void A01(int i) {
        StringBuilder sb = this.A00;
        sb.append('|');
        sb.append(i);
    }

    @NeverInline
    public void A03(String str) {
        this.A00.append('|');
        A02(str);
    }

    public void A04(String[] strArr, int i) {
        StringBuilder sb = this.A00;
        sb.append('|');
        for (int i2 = 1; i2 < i; i2 += 2) {
            String str = strArr[i2 - 1];
            String str2 = strArr[i2];
            sb.append(str);
            sb.append('=');
            sb.append(str2);
            if (i2 < i - 1) {
                sb.append(';');
            }
        }
    }

    public String toString() {
        return this.A00.toString();
    }

    public C20680qL(char c) {
        StringBuilder sbA0l = AnonymousClass001.A0l(1024);
        this.A00 = sbA0l;
        sbA0l.append(c);
    }

    public void A02(String str) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            StringBuilder sb = this.A00;
            char cCharAt = str.charAt(i);
            if (cCharAt == 0 || cCharAt == '\r' || cCharAt == ';' || cCharAt == '|' || cCharAt == '\t' || cCharAt == '\n') {
                cCharAt = ' ';
            }
            sb.append(cCharAt);
        }
    }
}
