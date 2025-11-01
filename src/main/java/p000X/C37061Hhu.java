package p000X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Hhu, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37061Hhu extends Drawable {
    public Path A00;
    public Drawable A01;
    public FbUserSession A02;

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        AbstractC36437HSs.A1C(canvas);
        canvas.clipPath(this.A00);
        this.A01.draw(canvas);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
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
