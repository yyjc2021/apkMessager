package p000X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import kotlin.Deprecated;

/* renamed from: X.Hj3, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37132Hj3 extends Drawable implements InterfaceC44452Kwu {
    public int A00;
    public Uri A01;
    public C1Ae A02;
    public C273418w A03;

    @Override // p000X.InterfaceC44452Kwu
    public void Bpd() {
        ((C53472Zx) C273418w.A0D(this.A03)).A04();
    }

    @Override // p000X.InterfaceC44452Kwu
    public void C0D() {
        ((C53472Zx) C273418w.A0D(this.A03)).A05();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        Drawable drawable = (Drawable) ((C53472Zx) C273418w.A0D(this.A03)).A0C;
        int i = this.A00;
        drawable.setBounds(0, 0, i, i);
        canvas.save();
        drawable.draw(canvas);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return ((Drawable) ((C53472Zx) C273418w.A0D(this.A03)).A0C).getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return ((Drawable) ((C53472Zx) C273418w.A0D(this.A03)).A0C).getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    @Deprecated(message = "Drawable::getOpacity() is deprecated")
    public int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
