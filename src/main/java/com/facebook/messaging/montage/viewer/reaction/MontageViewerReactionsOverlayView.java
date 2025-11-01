package com.facebook.messaging.montage.viewer.reaction;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.viewer.animation.MontageViewerReactionsComposerEmojiView;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomFrameLayout;
import java.util.LinkedList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC07540Bh;
import p000X.AbstractC165637oT;
import p000X.AbstractC165647oU;
import p000X.AbstractC22356AkH;
import p000X.AbstractC272018e;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass016;
import p000X.C113465Tw;
import p000X.C113475Ty;
import p000X.C166507qN;
import p000X.C18N;
import p000X.C1CO;
import p000X.C22387Akn;
import p000X.C24750yX;
import p000X.C273518x;
import p000X.C34011G0b;
import p000X.C39201Ij5;
import p000X.C56369S3o;
import p000X.C865641e;
import p000X.ECK;
import p000X.EGG;
import p000X.G9c;
import p000X.HN8;
import p000X.HQ4;
import p000X.ViewTreeObserverOnPreDrawListenerC34521Gat;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class MontageViewerReactionsOverlayView extends CustomFrameLayout {
    public HN8 A00;
    public final int A01;
    public final C34011G0b A02;
    public final C113475Ty A03;
    public final C113465Tw A04;
    public final C166507qN A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MontageViewerReactionsOverlayView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        C113465Tw c113465Tw = (C113465Tw) AbstractC272018e.A05(49282);
        this.A04 = c113465Tw;
        this.A01 = getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190039);
        this.A02 = new C34011G0b(this);
        C113475Ty c113475Ty = new C113475Ty(c113465Tw);
        c113475Ty.A09(C865641e.A01());
        c113475Ty.A05 = true;
        c113475Ty.A02();
        c113475Ty.A06(0.0d);
        c113475Ty.A0A(new EGG(this, 4));
        this.A03 = c113475Ty;
        this.A05 = (C166507qN) AbstractC272018e.A05(68577);
    }

    public static final boolean A00(FbUserSession fbUserSession, MontageMessageReactionViewModel montageMessageReactionViewModel, MontageViewerReactionsOverlayView montageViewerReactionsOverlayView) {
        int i = montageMessageReactionViewModel.A01;
        if (i == 0) {
            return montageViewerReactionsOverlayView.A05.A01();
        }
        if (i != 1) {
            return false;
        }
        AbstractC272018e.A05(68418);
        return C18N.A1X(C1CO.A05(fbUserSession), 72343394047764392L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2, types: [X.Ij5, android.view.View, com.facebook.widget.CustomFrameLayout] */
    /* JADX WARN: Type inference failed for: r5v5, types: [X.HQ4] */
    public final void A0U(MontageMessageReactionViewModel montageMessageReactionViewModel) {
        C56369S3o c56369S3o;
        C56369S3o c56369S3o2;
        ?? r5;
        C24750yX.A0G(montageMessageReactionViewModel, 0);
        if (getWidth() == 0 || getHeight() == 0) {
            ViewTreeObserver viewTreeObserver = getViewTreeObserver();
            ViewTreeObserverOnPreDrawListenerC34521Gat viewTreeObserverOnPreDrawListenerC34521Gat = new ViewTreeObserverOnPreDrawListenerC34521Gat();
            viewTreeObserverOnPreDrawListenerC34521Gat.A00 = montageMessageReactionViewModel;
            viewTreeObserverOnPreDrawListenerC34521Gat.A01 = AbstractC93734aB.A1C(this);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            viewTreeObserver.addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC34521Gat);
            return;
        }
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(getContext());
        if (montageMessageReactionViewModel.A01 == 0 && A00(fbUserSessionA0G, montageMessageReactionViewModel, this)) {
            this.A03.A07(178.0d);
        }
        C34011G0b c34011G0b = this.A02;
        C24750yX.A0G(fbUserSessionA0G, 1);
        LinkedList linkedList = c34011G0b.A00;
        if (linkedList.isEmpty() || (r5 = (HQ4) linkedList.pop()) == 0) {
            MontageViewerReactionsOverlayView montageViewerReactionsOverlayView = c34011G0b.A01;
            if (A00(fbUserSessionA0G, montageMessageReactionViewModel, montageViewerReactionsOverlayView)) {
                ?? c39201Ij5 = new C39201Ij5(AbstractC93734aB.A0B(montageViewerReactionsOverlayView), null, 0);
                c39201Ij5.A0T(C01932._name_removed__res_0x7f1e04dd);
                c39201Ij5.setWillNotDraw(false);
                c39201Ij5.A00 = (MontageViewerReactionsComposerEmojiView) AbstractC07540Bh.A02(c39201Ij5, R.id._name_removed__res_0x7f0b078c);
                c56369S3o = c39201Ij5;
            } else {
                C56369S3o c56369S3o3 = new C56369S3o(AbstractC93734aB.A0B(montageViewerReactionsOverlayView), null, 0);
                c56369S3o3.A00 = C273518x.A00(148476);
                c56369S3o3.A02 = AnonymousClass016.A01(new C22387Akn(c56369S3o3, 21));
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c56369S3o = c56369S3o3;
            }
            C56369S3o c56369S3o4 = c56369S3o;
            AbstractC22356AkH.A15(c56369S3o4, -1);
            montageViewerReactionsOverlayView.addView(c56369S3o4);
            c56369S3o2 = c56369S3o;
        } else {
            ((View) r5).setVisibility(0);
            c56369S3o2 = r5;
        }
        c56369S3o2.D0j(new G9c(c56369S3o2, this));
        c56369S3o2.D9O(montageMessageReactionViewModel.A02, montageMessageReactionViewModel.A04, montageMessageReactionViewModel.A00, getWidth(), getHeight());
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        canvas.drawColor(Color.argb((int) this.A03.A09.A00, 0, 0, 0));
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        int i = this.A01;
        return new FrameLayout.LayoutParams(i, i);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MontageViewerReactionsOverlayView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateDefaultLayoutParams() {
        int i = this.A01;
        return new FrameLayout.LayoutParams(i, i);
    }

    public /* synthetic */ MontageViewerReactionsOverlayView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MontageViewerReactionsOverlayView(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }
}
