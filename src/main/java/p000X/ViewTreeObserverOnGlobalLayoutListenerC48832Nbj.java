package p000X;

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import com.facebook.browser.lite.BrowserLiteActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Nbj */
/* loaded from: classes9.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC48832Nbj implements ViewTreeObserver.OnGlobalLayoutListener {
    public double A00;
    public int A01;
    public Point A02 = null;
    public boolean A03;
    public boolean A04;
    public final /* synthetic */ View A05;
    public final /* synthetic */ BrowserLiteActivity A06;
    public final /* synthetic */ List A07;

    public ViewTreeObserverOnGlobalLayoutListenerC48832Nbj(View view, BrowserLiteActivity browserLiteActivity, List list) {
        this.A06 = browserLiteActivity;
        this.A05 = view;
        this.A07 = list;
        this.A00 = browserLiteActivity.A00;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        Rect rect = new Rect();
        View view = this.A05;
        view.getWindowVisibleDisplayFrame(rect);
        Point point = new Point();
        BrowserLiteActivity browserLiteActivity = this.A06;
        browserLiteActivity.getWindowManager().getDefaultDisplay().getSize(point);
        if (this.A02 == null) {
            this.A02 = point;
            return;
        }
        boolean zA1P = AnonymousClass001.A1P(browserLiteActivity.A01.getConfiguration().orientation, 2);
        boolean z = rect.height() < point.y + (-100);
        int height = view.getRootView().getHeight() - ((int) (rect.height() * this.A00));
        if (z != this.A03 || zA1P != this.A04 || height != this.A01) {
            for (C47900MqA c47900MqA : this.A07) {
                boolean z2 = this.A03;
                boolean z3 = this.A04;
                BrowserLiteActivity browserLiteActivity2 = c47900MqA.A01;
                LLK llk = browserLiteActivity2.A02;
                if (llk != null) {
                    if (z) {
                        browserLiteActivity2.A04.A07(llk.A0A, c47900MqA.A00);
                    }
                    LLK llk2 = browserLiteActivity2.A02;
                    MOO moo = llk2.A1O;
                    ArrayList arrayList = llk2.A0o;
                    if (arrayList != null) {
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        String strA0g = AbstractC44813L6s.A0g("onSoftKeyboardOrOrientationChanged", sbA0k);
                        long jA06 = AbstractC44812L6r.A06(strA0g);
                        OY0 oy0 = moo.A00;
                        AbstractC48721NNh.A03(oy0, sbA0k);
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            ((InterfaceC50584Ob0) it.next()).onSoftKeyboardOrOrientationChanged(z2, z, z3, zA1P, height);
                        }
                        AbstractC48721NNh.A02(oy0, strA0g, sbA0k, jA06);
                    }
                }
            }
        }
        this.A01 = height;
        this.A03 = z;
        this.A04 = zA1P;
    }
}
