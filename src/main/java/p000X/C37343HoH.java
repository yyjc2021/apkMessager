package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.RoundedCornersFrameLayout;
import java.util.BitSet;

/* renamed from: X.HoH */
/* loaded from: classes8.dex */
public final class C37343HoH extends RelativeLayout {
    public View A00;
    public View A01;
    public LithoView A02;
    public LithoView A03;
    public LithoView A04;
    public RoundedCornersFrameLayout A05;
    public boolean A06;

    public static final void A00(C37343HoH c37343HoH) {
        Context context = c37343HoH.getContext();
        boolean z = c37343HoH.A06;
        int i = C01932._name_removed__res_0x7f1e0261;
        if (z) {
            i = C01932._name_removed__res_0x7f1e0260;
        }
        View.inflate(context, i, c37343HoH);
        c37343HoH.A02 = AbstractC22352AkD.A0R(c37343HoH, R.id._name_removed__res_0x7f0b06a8);
        c37343HoH.A04 = AbstractC22352AkD.A0R(c37343HoH, R.id._name_removed__res_0x7f0b09c4);
        c37343HoH.A03 = AbstractC22352AkD.A0R(c37343HoH, R.id._name_removed__res_0x7f0b08db);
        c37343HoH.A01 = c37343HoH.findViewById(R.id._name_removed__res_0x7f0b09c9);
        c37343HoH.A00 = c37343HoH.findViewById(R.id._name_removed__res_0x7f0b08e1);
        c37343HoH.A05 = (RoundedCornersFrameLayout) c37343HoH.findViewById(R.id._name_removed__res_0x7f0b1352);
    }

    public final void A01() throws Resources.NotFoundException {
        int iA0D = AbstractC36437HSs.A0D(this.A01);
        View view = this.A00;
        if (view != null) {
            view.setVisibility(iA0D);
        }
        RoundedCornersFrameLayout roundedCornersFrameLayout = this.A05;
        if (roundedCornersFrameLayout != null) {
            ViewGroup.LayoutParams layoutParams = roundedCornersFrameLayout.getLayoutParams();
            C24750yX.A0K(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            layoutParams2.addRule(13);
            RoundedCornersFrameLayout roundedCornersFrameLayout2 = this.A05;
            if (roundedCornersFrameLayout2 != null) {
                roundedCornersFrameLayout2.setLayoutParams(layoutParams2);
            }
        }
        LithoView lithoView = this.A02;
        if (lithoView != null) {
            int dimensionPixelOffset = getResources().getDimensionPixelOffset(C01882._name_removed__res_0x7f190002);
            C41681s6 c41681s6 = lithoView.A0A;
            AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
            anonymousClass273A00.A2V();
            anonymousClass273A00.A0T();
            anonymousClass273A00.A20(AnonymousClass277.TOP, dimensionPixelOffset);
            C1287364s c1287364sA05 = C1287264r.A05(c41681s6);
            c1287364sA05.A01.A01 = AbstractC22352AkD.A01(c1287364sA05, 40.0f);
            anonymousClass273A00.A2O(c1287364sA05);
            lithoView.A10(anonymousClass273A00.A00);
        }
    }

    public final void A02(FbUserSession fbUserSession, C124755u4 c124755u4, C124755u4 c124755u42, C124755u4 c124755u43, C36705Hbs c36705Hbs, boolean z) {
        String strA0q;
        boolean zA1Y = AbstractC22357AkI.A1Y(c36705Hbs);
        LithoView lithoView = this.A02;
        RoundedCornersFrameLayout roundedCornersFrameLayout = this.A05;
        if (lithoView == null || roundedCornersFrameLayout == null || c124755u4 == null || (strA0q = AbstractC36436HSr.A0q(c124755u4)) == null) {
            return;
        }
        LithoView lithoView2 = this.A04;
        View view = this.A01;
        if (view != null) {
            if (c124755u42 == null || lithoView2 == null) {
                view.setVisibility(8);
            } else {
                lithoView2.A10(C38393IJq.A06(lithoView2.A0A, c124755u42));
                View view2 = this.A01;
                if (view2 != null) {
                    view2.setVisibility(zA1Y ? 1 : 0);
                }
            }
        }
        LithoView lithoView3 = this.A03;
        View view3 = this.A00;
        if (view3 != null) {
            if (c124755u43 == null || lithoView3 == null) {
                view3.setVisibility(8);
            } else {
                lithoView3.A10(C38393IJq.A06(lithoView3.A0A, c124755u43));
                View view4 = this.A00;
                if (view4 != null) {
                    view4.setVisibility(zA1Y ? 1 : 0);
                }
            }
        }
        ViewGroup.LayoutParams layoutParams = roundedCornersFrameLayout.getLayoutParams();
        C24750yX.A0K(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        C40266J7h c40266J7hA01 = c36705Hbs.A01(fbUserSession, strA0q);
        Context context = lithoView.getContext();
        c40266J7hA01.A01 = context;
        C118825ig c118825igA00 = c40266J7hA01.A00(context);
        C41681s6 c41681s6 = lithoView.A0A;
        if (z) {
            IJX ijxA05 = C38675IUq.A05(c41681s6);
            C38675IUq c38675IUq = ijxA05.A01;
            c38675IUq.A01 = fbUserSession;
            BitSet bitSet = ijxA05.A02;
            bitSet.set(zA1Y ? 1 : 0);
            c38675IUq.A02 = c124755u4;
            bitSet.set(1);
            c38675IUq.A05 = c118825igA00;
            lithoView.A10(ijxA05.A2N());
            roundedCornersFrameLayout.A0U(40.0f, 40.0f, 0.0f, 0.0f);
            layoutParams2.removeRule(13);
        } else {
            C38393IJq c38393IJqA05 = C38677IUs.A05(c41681s6);
            c38393IJqA05.A2P(c124755u4);
            c38393IJqA05.A01.A03 = c118825igA00;
            LithoView lithoView4 = this.A02;
            if (lithoView4 != null) {
                lithoView4.A10(c38393IJqA05.A2N());
            }
            roundedCornersFrameLayout.setCornerRadius(40.0f);
            layoutParams2.addRule(13);
        }
        roundedCornersFrameLayout.setLayoutParams(layoutParams2);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        C0DX.A0B(-1728230206, C0DX.A05(-422318622));
        return true;
    }
}
