package p000X;

import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.style.ImageSpan;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;

/* loaded from: classes8.dex */
public final class KEO implements InterfaceC44454Kww {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ C37870HzK A03;
    public final /* synthetic */ String A04;

    public KEO(C37870HzK c37870HzK, String str, int i, int i2, int i3) {
        this.A03 = c37870HzK;
        this.A02 = i;
        this.A00 = i2;
        this.A01 = i3;
        this.A04 = str;
    }

    @Override // p000X.InterfaceC44454Kww
    public void CjA(KEM kem) {
        C37870HzK c37870HzK = this.A03;
        Drawable drawableA00 = kem.A00();
        C24750yX.A0C(drawableA00);
        Rect rectA0J = AbstractC36436HSr.A0J(drawableA00);
        rectA0J.right = rectA0J.left + this.A02;
        rectA0J.bottom = rectA0J.top + this.A00;
        drawableA00.setBounds(rectA0J);
        ImageSpan imageSpan = new ImageSpan(drawableA00, 1);
        int i = this.A01;
        c37870HzK.insert(i, (CharSequence) "\u200c ");
        int i2 = i + 1;
        c37870HzK.setSpan(imageSpan, i, i2, 33);
        String str = this.A04;
        if (str != null) {
            C37165Hjj c37165Hjj = new C37165Hjj();
            c37165Hjj.A00 = str;
            c37870HzK.setSpan(c37165Hjj, i, i2, 33);
        }
    }

    @Override // p000X.InterfaceC44454Kww
    public void CjQ(KEL kel) {
        C37870HzK c37870HzK = this.A03;
        String str = this.A04;
        int i = this.A01;
        int i2 = i + 1;
        if (str != null) {
            C37165Hjj c37165Hjj = new C37165Hjj();
            c37165Hjj.A00 = str;
            c37870HzK.setSpan(c37165Hjj, i, i2, 33);
        }
        C118825ig c118825ig = c37870HzK.A02;
        int i3 = this.A02;
        int i4 = this.A00;
        C38915IcL c38915IcL = (C38915IcL) kel;
        String str2 = c38915IcL.A05;
        if (str2 != null) {
            C41662JlL c41662JlL = (C41662JlL) c38915IcL.A00.get();
            FbUserSession fbUserSessionA00 = AbstractC36939Hfp.A00(c118825ig);
            Uri uriA04 = C0C4.A04(str2);
            C40924JYd c40924JYd = new C40924JYd(i, 0);
            CallerContext callerContextA00 = C38915IcL.A00(null, c38915IcL);
            C127185yz c127185yzA01 = C38915IcL.A01(c38915IcL.A02, c118825ig);
            C24750yX.A0G(fbUserSessionA00, 0);
            c41662JlL.A00(uriA04, fbUserSessionA00, callerContextA00, c40924JYd, c127185yzA01, c37870HzK, i3, i4, 1, true);
        }
    }
}
