package p000X;

import android.graphics.drawable.GradientDrawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;

/* loaded from: classes8.dex */
public final class K9A implements InterfaceC44430KwY {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C2D2 A01;
    public final /* synthetic */ K4Y A02;

    public K9A(FbUserSession fbUserSession, C2D2 c2d2, K4Y k4y) {
        this.A02 = k4y;
        this.A00 = fbUserSession;
        this.A01 = c2d2;
    }

    @Override // p000X.InterfaceC44430KwY
    public void CXc(int i, int i2) {
        K4Y k4y = this.A02;
        int[] iArr = {i, i2};
        CallerContext callerContext = K4Y.A0Q;
        k4y.A0P = iArr;
        k4y.A07.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, iArr));
        C2D2.A04(this.A01);
    }

    @Override // p000X.InterfaceC44430KwY
    public void onFailure(Exception exc) {
        K4Y k4y = this.A02;
        CallerContext callerContext = K4Y.A0Q;
        k4y.A0P = null;
        AbstractC165617oR.A11(k4y.A07, 251658240);
        C2D2.A04(this.A01);
    }
}
