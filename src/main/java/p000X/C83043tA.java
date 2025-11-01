package p000X;

import java.io.IOException;
import java.io.Writer;

/* renamed from: X.3tA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C83043tA extends Writer implements InterfaceC39291nF {
    public final C96504fY A00;

    public C83043tA(C39311nH c39311nH) {
        this.A00 = new C96504fY(c39311nH);
    }

    @Override // p000X.InterfaceC39291nF
    public C39311nH ACO() {
        return this.A00.A0A;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence charSequence) {
        String string = charSequence.toString();
        this.A00.A0B(string, 0, string.length());
        return this;
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
    }

    @Override // java.io.Writer
    public void write(int i) {
        C96504fY c96504fY = this.A00;
        char c = (char) i;
        if (c96504fY.A02 >= 0) {
            C96504fY.A03(c96504fY, 16);
        }
        c96504fY.A04 = null;
        c96504fY.A09 = null;
        char[] cArr = c96504fY.A07;
        int i2 = c96504fY.A00;
        if (i2 >= cArr.length) {
            int i3 = c96504fY.A03 + i2 + 1;
            if (i3 < 0) {
                i3 = Integer.MAX_VALUE;
            }
            c96504fY.A0A(i3);
            C96504fY.A02(c96504fY);
            cArr = c96504fY.A07;
        }
        int i4 = c96504fY.A00;
        c96504fY.A00 = i4 + 1;
        cArr[i4] = c;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence charSequence, int i, int i2) {
        String string = charSequence.subSequence(i, i2).toString();
        this.A00.A0B(string, 0, string.length());
        return this;
    }

    @Override // java.io.Writer
    public void write(String str, int i, int i2) {
        this.A00.A0B(str, i, i2);
    }

    @Override // java.io.Writer, java.lang.Appendable
    public /* bridge */ /* synthetic */ Appendable append(CharSequence charSequence, int i, int i2) throws IOException {
        append(charSequence, i, i2);
        return this;
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i, int i2) {
        this.A00.A0C(cArr, i, i2);
    }

    @Override // java.io.Writer, java.lang.Appendable
    public /* bridge */ /* synthetic */ Appendable append(char c) throws IOException {
        write(c);
        return this;
    }

    @Override // java.io.Writer
    public void write(String str) {
        this.A00.A0B(str, 0, str.length());
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(char c) throws IOException {
        write(c);
        return this;
    }

    @Override // java.io.Writer
    public void write(char[] cArr) {
        this.A00.A0C(cArr, 0, cArr.length);
    }

    @Override // java.io.Writer, java.lang.Appendable
    public /* bridge */ /* synthetic */ Appendable append(CharSequence charSequence) throws IOException {
        append(charSequence);
        return this;
    }
}
