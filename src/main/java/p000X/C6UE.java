package p000X;

import android.content.Context;
import android.graphics.Rect;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.share.Share;

/* renamed from: X.6UE, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6UE implements InterfaceC22116Afy {
    public final C273418w A00 = C273518x.A00(100027);
    public final Context A01;
    public final FbUserSession A02;
    public final InterfaceC164467mE A03;
    public final InterfaceC165037nE A04;

    public C6UE(Context context, FbUserSession fbUserSession, InterfaceC164467mE interfaceC164467mE, InterfaceC165037nE interfaceC165037nE) {
        this.A01 = context;
        this.A03 = interfaceC164467mE;
        this.A04 = interfaceC165037nE;
        this.A02 = fbUserSession;
    }

    @Override // p000X.InterfaceC22116Afy
    public View CLt(Rect rect, View view) {
        ViewGroup viewGroupAzW = this.A04.AzW();
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        view.getLocationOnScreen(iArr);
        viewGroupAzW.getLocationOnScreen(iArr2);
        int i = iArr[0] - iArr2[0];
        int i2 = iArr[1] - iArr2[1];
        Rect rect2 = new Rect(rect.left + i, rect.top + i2, rect.right + i, rect.bottom + i2);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(rect.width(), rect.height());
        ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = rect2.left;
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = rect2.top;
        View view2 = new View(this.A03.getContext());
        view2.setBackgroundColor(0);
        view2.setLayoutParams(layoutParams);
        viewGroupAzW.addView(view2);
        return view2;
    }

    @Override // p000X.InterfaceC22116Afy
    public void CUA(Share share) throws NumberFormatException {
        Uri uriA0F;
        String str;
        String str2 = share.A0C;
        if (str2 == null || str2.length() == 0) {
            return;
        }
        String str3 = share.A09;
        C140926iV c140926iV = (C140926iV) C273418w.A0D(this.A00);
        FbUserSession fbUserSession = this.A02;
        Context context = this.A03.getContext();
        if (str3 != null) {
            uriA0F = AbstractC93734aB.A0F(str3);
            str = "MessageLinkClickListenerImpl.deepLinkURL";
        } else {
            uriA0F = AbstractC93734aB.A0F(str2);
            str = "MessageLinkClickListenerImpl.shareHref";
        }
        c140926iV.A0M(context, uriA0F, fbUserSession, str);
    }
}
