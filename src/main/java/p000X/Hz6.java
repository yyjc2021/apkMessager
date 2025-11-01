package p000X;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;

@Deprecated
/* loaded from: classes8.dex */
public final class Hz6 extends C111655Li implements C4AR {
    public Drawable A00;
    public C37872HzM A01;

    @Override // p000X.C4AR
    public boolean Cad(View view, MotionEvent motionEvent) {
        return this.A01.A07(motionEvent);
    }

    @Override // p000X.C4AR
    public boolean D7t(MotionEvent motionEvent) {
        return true;
    }

    @Override // p000X.C111655Li, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) throws Exception {
        Object obj;
        this.A01.onDraw();
        try {
            super.draw(canvas);
        } catch (Exception e) {
            InterfaceC44505Kxn interfaceC44505Kxn = ((HWN) this.A01).A01;
            if (interfaceC44505Kxn != null && (interfaceC44505Kxn instanceof K5N) && (obj = ((K5N) interfaceC44505Kxn).A07) != null) {
                throw C18N.A0r(String.format("Exception in onDraw, callerContext=%s", obj.toString()), e);
            }
            throw e;
        }
    }
}
