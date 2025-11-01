package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.io.Writer;

/* renamed from: X.0XZ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0XZ extends Writer {
    public StringBuilder A00 = AnonymousClass001.A0l(128);

    @Override // java.io.Writer
    public void write(char[] cArr, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            char c = cArr[i + i3];
            if (c == '\n') {
                StringBuilder sb = this.A00;
                if (sb.length() > 0) {
                    sb.delete(0, sb.length());
                }
            } else {
                this.A00.append(c);
            }
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        StringBuilder sb = this.A00;
        if (sb.length() > 0) {
            sb.delete(0, sb.length());
        }
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        StringBuilder sb = this.A00;
        if (sb.length() > 0) {
            sb.delete(0, sb.length());
        }
    }

    @NeverInline
    public C0XZ() {
    }
}
