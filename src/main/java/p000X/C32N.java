package p000X;

import android.graphics.drawable.Drawable;

/* renamed from: X.32N, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C32N extends C4FN {
    public Drawable A00;

    @Override // p000X.C4LQ, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Drawable drawable = this.A00;
        if (drawable != null) {
            drawable.setVisible(false, false);
            this.A00 = null;
        }
    }

    @Override // p000X.C4LQ, p000X.C4LF
    public int getHeight() {
        Drawable drawable = this.A00;
        if (drawable == null) {
            return 0;
        }
        return drawable.getIntrinsicHeight();
    }

    @Override // p000X.C4LQ, p000X.C4LF
    public int getSizeInBytes() {
        return 0;
    }

    @Override // p000X.C4LQ, p000X.C4LF
    public int getWidth() {
        Drawable drawable = this.A00;
        if (drawable == null) {
            return 0;
        }
        return drawable.getIntrinsicWidth();
    }

    @Override // p000X.C4LQ
    public boolean isClosed() {
        return this.A00 == null;
    }
}
