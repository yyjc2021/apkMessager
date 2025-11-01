package p000X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashMap;
import java.util.List;

/* renamed from: X.Hiw */
/* loaded from: classes8.dex */
public final class ViewOnTouchListenerC37125Hiw extends Drawable implements View.OnTouchListener {
    public int A00;
    public C2D2 A01;
    public InterfaceC44524Ky6 A02;
    public JQH A03;
    public JNX A04;
    public final Rect A05;
    public final C273418w A06;
    public final JNG A07 = new JNG(this);
    public final HashMap A08;
    public final List A09;
    public final Canvas A0A;
    public final Paint A0B;
    public final JNH A0C;
    public final ViewOnTouchListenerC42243K0a A0D;

    public ViewOnTouchListenerC37125Hiw() {
        JNH jnh = new JNH(this);
        this.A0C = jnh;
        this.A0A = new Canvas();
        this.A08 = AnonymousClass001.A0w();
        this.A09 = C18N.A11();
        this.A05 = AbstractC36435HSq.A0Y();
        ViewOnTouchListenerC42243K0a viewOnTouchListenerC42243K0a = new ViewOnTouchListenerC42243K0a();
        this.A0D = viewOnTouchListenerC42243K0a;
        this.A0B = AbstractC36437HSs.A0T();
        this.A06 = C273518x.A00(32821);
        viewOnTouchListenerC42243K0a.A00 = jnh;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Bitmap bitmapA0D;
        C2D2 c2d2;
        Bitmap bitmapA0D2;
        C24750yX.A0G(canvas, 0);
        C2D2 c2d22 = this.A01;
        if (c2d22 == null || !c2d22.A0A()) {
            this.A01 = ((C4KU) C273418w.A0D(this.A06)).A03(canvas.getClipBounds().width(), canvas.getClipBounds().height());
            this.A00 = 0;
        } else {
            C2D2 c2d23 = this.A01;
            if (c2d23 == null || (bitmapA0D = AbstractC22353AkE.A0D(c2d23)) == null || bitmapA0D.getWidth() != canvas.getClipBounds().width() || (c2d2 = this.A01) == null || (bitmapA0D2 = AbstractC22353AkE.A0D(c2d2)) == null || bitmapA0D2.getHeight() != canvas.getClipBounds().height()) {
                C2D2 c2d24 = this.A01;
                if (c2d24 != null) {
                    c2d24.close();
                }
                this.A01 = ((C4KU) C273418w.A0D(this.A06)).A03(canvas.getClipBounds().width(), canvas.getClipBounds().height());
                this.A00 = 0;
            }
        }
        C2D2 c2d25 = this.A01;
        Bitmap bitmapA0D3 = c2d25 != null ? AbstractC22353AkE.A0D(c2d25) : null;
        Canvas canvas2 = this.A0A;
        canvas2.setBitmap(bitmapA0D3);
        if (this.A00 == 0) {
            canvas2.drawColor(0, PorterDuff.Mode.CLEAR);
        }
        if (bitmapA0D3 != null) {
            canvas.drawBitmap(bitmapA0D3, 0.0f, 0.0f, this.A0B);
        }
        List list = this.A09;
        int size = list.size();
        for (int i = this.A00; i < size; i++) {
            C82663sU c82663sU = (C82663sU) list.get(i);
            C41675JlZ c41675JlZ = (C41675JlZ) c82663sU.A01;
            InterfaceC44524Ky6 interfaceC44524Ky6 = (InterfaceC44524Ky6) c82663sU.A00;
            C24750yX.A0F(c41675JlZ);
            interfaceC44524Ky6.APR(canvas, c41675JlZ);
            HashMap map = this.A08;
            if (!map.containsKey(c41675JlZ) || (map.containsKey(c41675JlZ) && map.get(c41675JlZ) == null)) {
                interfaceC44524Ky6.APR(canvas2, c41675JlZ);
                map.remove(c41675JlZ);
                this.A00++;
            }
        }
        this.A05.setEmpty();
    }

    @Override // android.graphics.drawable.Drawable
    public Rect getDirtyBounds() {
        return this.A05;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -1;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        C24750yX.A0I(view, motionEvent);
        return this.A0D.onTouch(view, motionEvent);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
