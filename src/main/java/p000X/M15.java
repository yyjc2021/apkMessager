package p000X;

import android.content.Context;
import android.view.MotionEvent;
import com.facebook.secure.securewebview.SecureWebView;

/* loaded from: classes9.dex */
public final class M15 extends SecureWebView {
    public boolean A00;
    public final M1C A01;

    public M15(Context context) {
        super(context);
        M1C m1c = new M1C();
        this.A01 = m1c;
        this.A00 = false;
        C21210rH c21210rH = new C21210rH();
        c21210rH.A02();
        C21180rE c21180rEA01 = c21210rH.A01();
        L6v.A06(this);
        A06(m1c);
        getSettings().setJavaScriptEnabled(true);
        super.A01 = c21180rEA01;
    }

    @Override // android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int iA05 = C0DX.A05(1058660271);
        if (this.A00) {
            requestDisallowInterceptTouchEvent(true);
        }
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        C0DX.A0B(-580636826, iA05);
        return zOnTouchEvent;
    }
}
