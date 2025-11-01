package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.0Eq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C08310Eq {
    public static C08310Eq A04;
    public Long A00;
    public Long A01;
    public String A02;
    public String A03;

    public synchronized Long A01() {
        Long lValueOf;
        lValueOf = this.A00;
        if (lValueOf == null) {
            lValueOf = Long.valueOf(AbstractC09130Jc.A00());
            this.A00 = lValueOf;
        }
        return lValueOf;
    }

    public synchronized Long A02(boolean z) {
        Long lValueOf;
        if (!z) {
            lValueOf = this.A01;
            if (lValueOf == null) {
            }
        }
        lValueOf = Long.valueOf(AbstractC09130Jc.A00());
        this.A01 = lValueOf;
        return lValueOf;
    }

    public synchronized String A03(boolean z) {
        String string;
        if (!z) {
            string = this.A02;
            if (string == null) {
            }
        }
        string = AbstractC066106z.A00().toString();
        this.A02 = string;
        return string;
    }

    @NeverInline
    public synchronized String A04(boolean z) {
        String string;
        if (!z) {
            string = this.A03;
            if (string == null) {
            }
        }
        string = AbstractC066106z.A00().toString();
        this.A03 = string;
        return string;
    }

    public static synchronized C08310Eq A00() {
        C08310Eq c08310Eq;
        c08310Eq = A04;
        if (c08310Eq == null) {
            c08310Eq = new C08310Eq();
            A04 = c08310Eq;
        }
        return c08310Eq;
    }
}
