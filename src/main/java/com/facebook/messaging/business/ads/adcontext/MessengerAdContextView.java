package com.facebook.messaging.business.ads.adcontext;

import android.content.Context;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomLinearLayout;
import com.facebook.widget.hscrollrecyclerview.HScrollRecyclerView;
import com.facebook.widget.snaprecyclerview.SnapLinearLayoutManager;
import com.facebook.widget.text.BetterTextView;
import p000X.AbstractC07540Bh;
import p000X.AbstractC36436HSr;
import p000X.AbstractC93764aE;
import p000X.C4O8;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public class MessengerAdContextView extends CustomLinearLayout implements CallerContextable {
    public static final CallerContext A07 = CallerContext.A06(MessengerAdContextView.class);
    public FbUserSession A00;
    public FbDraweeView A01;
    public MessengerAdsContextExtensionInputParams A02;
    public HScrollRecyclerView A03;
    public BetterTextView A04;
    public BetterTextView A05;
    public BetterTextView A06;

    public MessengerAdContextView(final Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        A0E(C01932._name_removed__res_0x7f1e0057);
        setOrientation(1);
        setGravity(1);
        this.A06 = AbstractC93764aE.A0P(this, R.id._name_removed__res_0x7f0b0093);
        this.A04 = AbstractC93764aE.A0P(this, R.id._name_removed__res_0x7f0b0091);
        this.A01 = AbstractC36436HSr.A0S(this, R.id._name_removed__res_0x7f0b0090);
        this.A05 = AbstractC93764aE.A0P(this, R.id._name_removed__res_0x7f0b0092);
        this.A03 = (HScrollRecyclerView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b008c);
        final SnapLinearLayoutManager snapLinearLayoutManager = new SnapLinearLayoutManager(context, 0, false);
        snapLinearLayoutManager.A00 = new C4O8(context) { // from class: X.674
            @Override // p000X.C4O7
            public PointF A00(int i2) {
                return snapLinearLayoutManager.AHO(i2);
            }

            @Override // p000X.C4O8
            public float A06(DisplayMetrics displayMetrics) {
                return 50.0f / displayMetrics.densityDpi;
            }

            @Override // p000X.C4O8
            public int A07() {
                return -1;
            }

            @Override // p000X.C4O8
            public int A0B(View view, int i2) {
                int i3;
                View view2 = (View) view.getParent();
                if (view2 == null) {
                    i3 = 0;
                } else {
                    int width = view2.getWidth() - AbstractC882949k.A03(view);
                    i3 = i2 != 1 ? width / 2 : (-width) / 2;
                }
                return super.A0B(view, i2) + 0 + i3;
            }
        };
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        snapLinearLayoutManager.A0j();
        this.A03.A1G(snapLinearLayoutManager);
    }

    public MessengerAdContextView(Context context) {
        this(context, null, 0);
    }

    public MessengerAdContextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
