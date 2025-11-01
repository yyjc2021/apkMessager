package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.0Pw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C10480Pw implements Cloneable {
    public long A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;
    public C04O A05;
    public C04O A06;
    public C04O A07;

    @NeverInline
    public C10480Pw() {
        C04O c04o = C04O.GREEN;
        this.A06 = c04o;
        this.A07 = c04o;
        this.A05 = c04o;
    }

    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public C10480Pw clone() {
        try {
            C10480Pw c10480Pw = (C10480Pw) super.clone();
            c10480Pw.A06 = this.A06;
            c10480Pw.A07 = this.A07;
            c10480Pw.A05 = this.A05;
            c10480Pw.A03 = this.A03;
            c10480Pw.A01 = this.A01;
            c10480Pw.A02 = this.A02;
            c10480Pw.A00 = this.A00;
            return c10480Pw;
        } catch (CloneNotSupportedException unused) {
            throw new AssertionError();
        }
    }
}
