package p000X;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public final class S3S extends View {
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public long A04;
    public C41617JkX A05;
    public Runnable A06;
    public List A07;
    public Function1 A08;

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        super.onDraw(canvas);
        for (C57164ShW c57164ShW : this.A07) {
            int iSave = canvas.save();
            try {
                c57164ShW.A03.A00(canvas);
                c57164ShW.A01.draw(canvas);
            } finally {
                canvas.restoreToCount(iSave);
            }
        }
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        C24750yX.A0G(view, 0);
        super.onVisibilityChanged(view, i);
        C41617JkX.A00(this.A05);
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        int iA06 = C0DX.A06(1778916225);
        super.onWindowVisibilityChanged(i);
        C41617JkX c41617JkX = this.A05;
        c41617JkX.A00 = i;
        C41617JkX.A00(c41617JkX);
        C0DX.A0C(-582269067, iA06);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean verifyDrawable(Drawable drawable) {
        C24750yX.A0G(drawable, 0);
        List list = this.A07;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (C24750yX.areEqual(((C57164ShW) it.next()).A01, drawable)) {
                    break;
                }
            }
            if (!super.verifyDrawable(drawable)) {
                break;
            }
            return false;
        }
        if (!super.verifyDrawable(drawable)) {
        }
        return true;
    }
}
