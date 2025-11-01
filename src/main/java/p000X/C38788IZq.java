package p000X;

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.messaging.photos.editing.InteractiveMentionStickerLayer;
import com.facebook.messaging.photos.editing.InteractiveStickerLayer;
import com.facebook.messaging.photos.editing.LayerEditText;
import com.facebook.user.model.User;
import com.facebook.widget.FbImageView;
import com.google.common.base.Preconditions;

/* renamed from: X.IZq, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38788IZq extends AbstractC38804IaJ implements CallerContextable {
    public static final String __redex_internal_original_name = "InteractiveMentionStickerLayerPresenter";
    public View A00;
    public FbUserSession A01;
    public InteractiveMentionStickerLayer A02;
    public InterfaceC44451Kwt A03;
    public LayerEditText A04;
    public C40854JVg A05;
    public User A06;
    public FbImageView A07;
    public Integer A08;
    public Integer A09;

    public static void A00(C38788IZq c38788IZq, Integer num) {
        if (c38788IZq.A08.equals(num)) {
            return;
        }
        c38788IZq.A08 = num;
        c38788IZq.A0O(c38788IZq.A01);
        c38788IZq.A0N();
        InterfaceC44451Kwt interfaceC44451Kwt = c38788IZq.A03;
        if (interfaceC44451Kwt != null) {
            interfaceC44451Kwt.CAB(num.equals(C0RG.A00));
        }
    }

    public static void A01(C38788IZq c38788IZq, Integer num) {
        int i;
        int i2 = -1;
        int i3 = -29399;
        if (num.equals(C0RG.A01)) {
            i = -1;
            i2 = -29399;
            i3 = 520093696;
        } else if (num.equals(C0RG.A0C)) {
            i3 = 352321535;
            i = -1;
            i2 = Integer.MIN_VALUE;
        } else {
            i = -16777216;
            if (num.equals(C0RG.A0N)) {
                i3 = 855638016;
                i = -1;
                i2 = 1476395007;
            }
        }
        c38788IZq.A09 = num;
        View view = c38788IZq.A00;
        if (view.getBackground() != null) {
            view.getBackground().setColorFilter(i2, PorterDuff.Mode.SRC);
        }
        c38788IZq.A04.setTextColor(i);
        FbImageView fbImageView = c38788IZq.A07;
        if (fbImageView.getBackground() != null) {
            fbImageView.getBackground().setColorFilter(i3, PorterDuff.Mode.SRC);
        }
    }

    @Override // p000X.AbstractC38804IaJ
    public void A0O(FbUserSession fbUserSession) {
        Window window;
        ((InteractiveStickerLayer) this.A02).A00 = A0P();
        super.A0O(fbUserSession);
        View view = ((AbstractC38804IaJ) this).A00;
        ViewGroup viewGroupA0j = AbstractC36435HSq.A0j(view);
        if (A0P()) {
            Preconditions.checkNotNull(viewGroupA0j);
            viewGroupA0j.invalidate();
            viewGroupA0j.requestLayout();
            viewGroupA0j.bringChildToFront(this.A00);
            return;
        }
        LayerEditText layerEditText = this.A04;
        AbstractC36441HSw.A0S(layerEditText, false);
        layerEditText.clearFocus();
        Context context = view.getContext();
        Object systemService = context.getSystemService("input_method");
        Preconditions.checkNotNull(systemService);
        ((InputMethodManager) systemService).hideSoftInputFromWindow(view.getWindowToken(), 0);
        if ((context instanceof Activity) && (window = ((Activity) context).getWindow()) != null) {
            window.addFlags(1024);
        }
        if (AbstractC36437HSs.A0J(layerEditText) == 0) {
            InterfaceC44451Kwt interfaceC44451Kwt = this.A03;
            if (interfaceC44451Kwt != null) {
                interfaceC44451Kwt.Bzr();
                return;
            }
            return;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        View view2 = this.A00;
        view2.measure(iMakeMeasureSpec, AbstractC22355AkG.A00(view2.getHeight()));
        if (view2.getMeasuredWidth() > AbstractC22356AkH.A0D().widthPixels) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            layoutParams.width = view2.getMeasuredWidth();
            view2.setLayoutParams(layoutParams);
        }
    }
}
