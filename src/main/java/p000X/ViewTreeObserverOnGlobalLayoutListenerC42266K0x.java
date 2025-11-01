package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.ViewTreeObserver;
import java.util.List;

/* renamed from: X.K0x */
/* loaded from: classes8.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC42266K0x implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C37380HpD A01;
    public final /* synthetic */ JRD A02;

    public ViewTreeObserverOnGlobalLayoutListenerC42266K0x(C37380HpD c37380HpD, JRD jrd, int i) {
        this.A01 = c37380HpD;
        this.A02 = jrd;
        this.A00 = i;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        List list;
        C37380HpD c37380HpD = this.A01;
        AbstractC36436HSr.A1B(c37380HpD, this);
        JAU jau = this.A02.A02;
        if (jau != null && (list = jau.A04) != null) {
            c37380HpD.A03(list);
        }
        Drawable progressDrawable = c37380HpD.getProgressDrawable();
        int i = c37380HpD.getProgressDrawable().getBounds().left;
        int i2 = c37380HpD.getProgressDrawable().getBounds().left;
        Context contextA0B = AbstractC93734aB.A0B(c37380HpD);
        int iA00 = i2 + C37380HpD.A00(contextA0B, 4);
        int i3 = c37380HpD.getProgressDrawable().getBounds().right;
        int i4 = this.A00;
        progressDrawable.setBounds(i, iA00, i3, i4 == 0 ? c37380HpD.getProgressDrawable().getBounds().bottom : i4 - C37380HpD.A00(contextA0B, 4));
    }
}
