package com.facebook.messaging.montage.viewer.reaction;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbui.widget.glyph.GlyphView;
import com.facebook.messaging.montage.viewer.animation.MontageViewerReactionsComposerEmojiView;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.user.tiles.UserTileView;
import com.google.common.collect.HashBiMap;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.WeakHashMap;
import p000X.AbstractC07540Bh;
import p000X.AbstractC165637oT;
import p000X.AbstractC272018e;
import p000X.AbstractC93764aE;
import p000X.C0DX;
import p000X.C0ID;
import p000X.C0RG;
import p000X.C0SN;
import p000X.C166507qN;
import p000X.C18N;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C2KC;
import p000X.C2Pl;
import p000X.EIA;
import p000X.EIB;
import p000X.EIC;
import p000X.EID;
import p000X.HOR;
import p000X.HWK;
import p000X.InterfaceC36375HQa;
import p000X.InterfaceC44218Kt0;
import p000X.ViewOnClickListenerC34510Gai;

/* loaded from: classes7.dex */
public final class MontageViewerReactionsComposerScrollView extends HorizontalScrollView {
    public ViewGroup A00;
    public InterfaceC36375HQa A01;
    public FbTextView A02;
    public HOR A03;
    public boolean A04;
    public ViewGroup A05;
    public GlyphView A06;
    public UserTileView A07;
    public final InterfaceC44218Kt0 A08;
    public final C273418w A09;
    public final EIB A0A;
    public final EIA A0B;
    public final HashBiMap A0C;
    public final WeakHashMap A0D;
    public final C2Pl A0E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MontageViewerReactionsComposerScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0H(context, 1, attributeSet);
        this.A04 = true;
        this.A0B = new EIA();
        this.A0A = new EIB();
        this.A0D = new WeakHashMap();
        this.A0C = HashBiMap.A00();
        this.A09 = C273318u.A00(68577);
        this.A0E = (C2Pl) C272118f.A01(98439);
        this.A08 = new EIC(this);
        FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context);
        EIA eia = this.A0B;
        this.A03 = eia;
        eia.A00.add(new EID(fbUserSessionA08, this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A03(FbUserSession fbUserSession, MontageViewerReactionsComposerScrollView montageViewerReactionsComposerScrollView) throws Resources.NotFoundException {
        boolean z;
        Resources resources = montageViewerReactionsComposerScrollView.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f1900a0);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190004);
        if (C2Pl.A01(fbUserSession)) {
            dimensionPixelSize = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19001a);
            dimensionPixelSize2 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190008);
        }
        C0SN c0sn = new C0SN(0);
        for (String str : montageViewerReactionsComposerScrollView.A0A.A00) {
            HashBiMap hashBiMap = montageViewerReactionsComposerScrollView.A0C;
            MontageViewerReactionsComposerEmojiView montageViewerReactionsComposerEmojiView = (MontageViewerReactionsComposerEmojiView) hashBiMap.get(str);
            if (montageViewerReactionsComposerEmojiView == null) {
                Context context = montageViewerReactionsComposerScrollView.getContext();
                C24750yX.A0C(context);
                montageViewerReactionsComposerEmojiView = new MontageViewerReactionsComposerEmojiView(context, null, 0);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize);
                ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = dimensionPixelSize2;
                ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = dimensionPixelSize2;
                montageViewerReactionsComposerEmojiView.setLayoutParams(layoutParams);
                HWK hwk = (HWK) AbstractC272018e.A05(147583);
                hwk.A00(montageViewerReactionsComposerEmojiView, montageViewerReactionsComposerScrollView.A08);
                ViewGroup viewGroup = montageViewerReactionsComposerScrollView.A00;
                if (viewGroup != null) {
                    viewGroup.addView(montageViewerReactionsComposerEmojiView);
                }
                HashBiMap.A01(hashBiMap, str, montageViewerReactionsComposerEmojiView, true);
                montageViewerReactionsComposerScrollView.A0D.put(montageViewerReactionsComposerEmojiView, hwk);
            }
            HWK hwk2 = (HWK) montageViewerReactionsComposerScrollView.A0D.get(montageViewerReactionsComposerEmojiView);
            if (hwk2 != null) {
                hwk2.A00 = 0.7f;
            }
            if (!montageViewerReactionsComposerScrollView.A04) {
                z = true;
                if (!((C166507qN) C273418w.A0D(montageViewerReactionsComposerScrollView.A09)).A01()) {
                    z = false;
                }
            }
            montageViewerReactionsComposerEmojiView.A01(str, z);
            c0sn.add(montageViewerReactionsComposerEmojiView);
        }
        C0SN c0sn2 = new C0SN(0);
        ViewGroup viewGroup2 = montageViewerReactionsComposerScrollView.A00;
        if (viewGroup2 != null) {
            int childCount = viewGroup2.getChildCount();
            for (int i = 0; i < childCount; i++) {
                ViewGroup viewGroup3 = montageViewerReactionsComposerScrollView.A00;
                C24750yX.A0F(viewGroup3);
                Object childAt = viewGroup3.getChildAt(i);
                if (childAt != montageViewerReactionsComposerScrollView.A02 && childAt != montageViewerReactionsComposerScrollView.A06 && childAt != montageViewerReactionsComposerScrollView.A07 && childAt != montageViewerReactionsComposerScrollView.A05 && !c0sn.contains(childAt)) {
                    C24750yX.A0F(childAt);
                    c0sn2.add(childAt);
                }
            }
            Iterator it = c0sn2.iterator();
            while (it.hasNext()) {
                View view = (View) it.next();
                montageViewerReactionsComposerScrollView.A0C.BUa().remove(view);
                ViewGroup viewGroup4 = montageViewerReactionsComposerScrollView.A00;
                C24750yX.A0F(viewGroup4);
                viewGroup4.removeView(view);
            }
        }
    }

    @NeverInline
    public final void A04() {
        C0ID.A00(ObjectAnimator.ofInt(this, "scrollX", 0).setDuration(250L));
    }

    @Override // android.view.View
    public void onFinishInflate() throws Resources.NotFoundException {
        int iA06 = C0DX.A06(51022888);
        super.onFinishInflate();
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(getContext());
        this.A00 = (ViewGroup) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0edf);
        this.A05 = (ViewGroup) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0ee0);
        if (C2Pl.A01(fbUserSessionA0G)) {
            ViewGroup viewGroup = this.A05;
            C24750yX.A0F(viewGroup);
            Resources resources = getResources();
            viewGroup.setLayoutParams(new LinearLayout.LayoutParams(resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190133), resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19001a)));
        }
        boolean zA1X = C18N.A1X(C1CO.A05(fbUserSessionA0G), 72340842839087085L);
        int i = R.id._name_removed__res_0x7f0b169b;
        if (zA1X) {
            i = R.id._name_removed__res_0x7f0b169c;
        }
        FbTextView fbTextView = (FbTextView) AbstractC07540Bh.A02(this, i);
        this.A02 = fbTextView;
        if (fbTextView == null) {
            C24750yX.A0F(fbTextView);
        }
        C2KC.A01(fbTextView, C0RG.A01);
        FbTextView fbTextView2 = this.A02;
        if (fbTextView2 == null) {
            C24750yX.A0F(fbTextView2);
        }
        ViewOnClickListenerC34510Gai.A01(fbTextView2, this, 85);
        Resources resources2 = getResources();
        if (resources2.getConfiguration().orientation == 2) {
            int i2 = resources2.getDisplayMetrics().widthPixels;
            TypedValue typedValue = new TypedValue();
            resources2.getValue(C01882._name_removed__res_0x7f1900e0, typedValue, true);
            int iRound = Math.round(typedValue.getFloat() * i2);
            FbTextView fbTextView3 = this.A02;
            if (fbTextView3 != null) {
                fbTextView3.setLayoutParams(new LinearLayout.LayoutParams(iRound, fbTextView3.getLayoutParams().height));
            }
        }
        GlyphView glyphView = (GlyphView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0dea);
        this.A06 = glyphView;
        if (glyphView != null) {
            ViewOnClickListenerC34510Gai.A01(glyphView, this, 86);
        }
        this.A07 = (UserTileView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1807);
        C0DX.A0C(-452417651, iA06);
    }

    @Override // android.view.View
    public void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        HOR hor = this.A03;
        if (hor != null) {
            hor.CRt(i, i2, i3, i4);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        int iA05 = C0DX.A05(-1658922512);
        C24750yX.A0G(motionEvent, 0);
        if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && (parent = getParent()) != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        C0DX.A0B(-1896644107, iA05);
        return zOnTouchEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MontageViewerReactionsComposerScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0H(context, 1, attributeSet);
        this.A04 = true;
        this.A0B = new EIA();
        this.A0A = new EIB();
        this.A0D = new WeakHashMap();
        this.A0C = HashBiMap.A00();
        this.A09 = C273318u.A00(68577);
        this.A0E = (C2Pl) C272118f.A01(98439);
        this.A08 = new EIC(this);
        FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context);
        EIA eia = this.A0B;
        this.A03 = eia;
        eia.A00.add(new EID(fbUserSessionA08, this));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MontageViewerReactionsComposerScrollView(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        this.A04 = true;
        this.A0B = new EIA();
        this.A0A = new EIB();
        this.A0D = new WeakHashMap();
        this.A0C = HashBiMap.A00();
        this.A09 = C273318u.A00(68577);
        this.A0E = (C2Pl) C272118f.A01(98439);
        this.A08 = new EIC(this);
        FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context);
        EIA eia = this.A0B;
        this.A03 = eia;
        eia.A00.add(new EID(fbUserSessionA08, this));
    }
}
