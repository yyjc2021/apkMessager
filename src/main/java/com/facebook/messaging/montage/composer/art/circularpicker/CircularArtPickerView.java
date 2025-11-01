package com.facebook.messaging.montage.composer.art.circularpicker;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.montage.composer.art.circularpicker.CircularArtPickerView;
import com.facebook.messaging.montage.model.art.ArtCategoryItem;
import com.facebook.messaging.montage.model.art.ArtPickerSection;
import com.facebook.messaging.montage.model.art.CompositionInfo;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.messaging.montage.model.art.PlaceholderItem;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.widget.CustomFrameLayout;
import com.facebook.widget.CustomLinearLayout;
import com.facebook.widget.recyclerview.BetterRecyclerView;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.RegularImmutableSet;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import p000X.AOX;
import p000X.AbstractC07540Bh;
import p000X.AbstractC209839ye;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC272018e;
import p000X.AbstractC31971Xk;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36438HSt;
import p000X.AbstractC36548HYb;
import p000X.AbstractC43441vY;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.AnonymousClass469;
import p000X.C09Z;
import p000X.C0DB;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C113465Tw;
import p000X.C113475Ty;
import p000X.C175498Hd;
import p000X.C186188pa;
import p000X.C18N;
import p000X.C197199Qs;
import p000X.C1C7;
import p000X.C1CO;
import p000X.C1E6;
import p000X.C201629hV;
import p000X.C24750yX;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C273418w;
import p000X.C29931Lm;
import p000X.C36749Hce;
import p000X.C37523HsI;
import p000X.C37806Hxo;
import p000X.C37831HyQ;
import p000X.C39033If5;
import p000X.C39199Iix;
import p000X.C40265J7g;
import p000X.C41690Jlr;
import p000X.C41733Jme;
import p000X.C41753Jmy;
import p000X.C41865Jql;
import p000X.C41910JrZ;
import p000X.C42022Jty;
import p000X.C42349K4c;
import p000X.C42554KCa;
import p000X.C42556KCc;
import p000X.C49W;
import p000X.C4CK;
import p000X.C4MP;
import p000X.C865641e;
import p000X.C868642i;
import p000X.C8I3;
import p000X.ECF;
import p000X.ECG;
import p000X.ECH;
import p000X.EnumC39767Iua;
import p000X.EnumC39797Iv4;
import p000X.EnumC39896Iwf;
import p000X.EnumC39923Ix6;
import p000X.EnumC84593wU;
import p000X.HTL;
import p000X.HXI;
import p000X.IYt;
import p000X.IYw;
import p000X.InterfaceC22095Afd;
import p000X.InterfaceC44600KzK;
import p000X.InterfaceC76013eM;
import p000X.J3K;
import p000X.J4M;
import p000X.J4N;
import p000X.J7k;
import p000X.JN7;
import p000X.JN8;
import p000X.JQD;
import p000X.JQE;
import p000X.JYI;
import p000X.JYU;
import p000X.JYV;
import p000X.K09;
import p000X.K14;
import p000X.K5U;
import p000X.Kb3;
import p000X.RunnableC21663AVj;
import p000X.ViewOnTouchListenerC42255K0m;
import p000X.ViewTreeObserverOnGlobalLayoutListenerC42262K0t;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public class CircularArtPickerView extends CustomFrameLayout implements InterfaceC22095Afd {
    public static final C865641e A0o = C865641e.A00();
    public float A00;
    public int A01;
    public View A02;
    public ViewTreeObserver.OnGlobalLayoutListener A03;
    public C09Z A04;
    public C4CK A05;
    public C4CK A06;
    public C0M4 A07;
    public C0M4 A08;
    public C0M4 A09;
    public C0M4 A0A;
    public C0M4 A0B;
    public JYU A0C;
    public JYU A0D;
    public C41865Jql A0E;
    public C37523HsI A0F;
    public C39199Iix A0G;
    public JYI A0H;
    public J7k A0I;
    public C42022Jty A0J;
    public InterfaceC44600KzK A0K;
    public ArtCategoryItem A0L;
    public CustomLinearLayout A0M;
    public boolean A0N;
    public boolean A0O;
    public boolean A0P;
    public boolean A0Q;
    public boolean A0R;
    public C0M4 A0S;
    public C0M4 A0T;
    public C0M4 A0U;
    public final int A0V;
    public final int A0W;
    public final int A0X;
    public final int A0Y;
    public final int A0Z;
    public final Context A0a;
    public final C0M4 A0b;
    public final C0M4 A0c;
    public final EnumC39923Ix6 A0d;
    public final CircularArtPickerCallToActionButton A0e;
    public final CircularArtPickerItemDescriptionView A0f;
    public final CircularArtPickerResetButton A0g;
    public final C113475Ty A0h;
    public final BetterRecyclerView A0i;
    public final boolean A0j;
    public final int A0k;
    public final int A0l;
    public final C0M4 A0m;
    public final boolean A0n;

    /* JADX WARN: Finally extract failed */
    public CircularArtPickerView(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        int i2;
        super(context, attributeSet, i);
        Resources resources = getResources();
        this.A0Z = AbstractC36435HSq.A0J(resources, C01882._name_removed__res_0x7f190043);
        this.A0V = resources.getDimensionPixelSize(2132344837);
        this.A0l = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19012b);
        this.A0k = resources.getDimensionPixelSize(2132344837);
        this.A0b = C271818c.A00(100815);
        this.A0m = C271818c.A00(114819);
        this.A0c = C271818c.A00(67301);
        this.A04 = null;
        this.A0O = false;
        this.A0a = context;
        this.A09 = C271918d.A00(537);
        this.A08 = C271918d.A00(114821);
        this.A0S = C271918d.A00(536);
        this.A0B = ECG.A0B();
        this.A07 = C271818c.A00(16406);
        this.A0U = C271918d.A00(49282);
        this.A0A = C271918d.A00(114839);
        this.A0T = ECF.A0U(context, 114881);
        A0T(C01932._name_removed__res_0x7f1e011d);
        BetterRecyclerView betterRecyclerView = (BetterRecyclerView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b12c7);
        this.A0i = betterRecyclerView;
        this.A0f = (CircularArtPickerItemDescriptionView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0696);
        this.A0e = (CircularArtPickerCallToActionButton) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0604);
        CircularArtPickerResetButton circularArtPickerResetButton = (CircularArtPickerResetButton) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b12f8);
        this.A0g = circularArtPickerResetButton;
        int iA0J = AbstractC36435HSq.A0J(resources, C01882._name_removed__res_0x7f190027);
        int dimensionPixelSize = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190040);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(2132344837);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A0I, i, 0);
        this.A0X = (int) typedArrayObtainStyledAttributes.getDimension(1, iA0J);
        this.A0W = (int) typedArrayObtainStyledAttributes.getDimension(0, dimensionPixelSize);
        this.A0Y = (int) typedArrayObtainStyledAttributes.getDimension(5, dimensionPixelSize2);
        this.A0n = typedArrayObtainStyledAttributes.getBoolean(2, false);
        this.A0j = typedArrayObtainStyledAttributes.getBoolean(3, false);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(6, false);
        this.A0R = typedArrayObtainStyledAttributes.getBoolean(4, false);
        typedArrayObtainStyledAttributes.recycle();
        C113475Ty c113475Ty = new C113475Ty((C113465Tw) this.A0U.get());
        c113475Ty.A09(A0o);
        c113475Ty.A05 = true;
        c113475Ty.A0A(new C39033If5(this));
        this.A0h = c113475Ty;
        if (AbstractC31971Xk.A00(context) || z) {
            this.A01 = AbstractC22358AkJ.A04(context);
        } else {
            this.A01 = 1;
        }
        this.A0d = ((C40265J7g) this.A0T.get()).A04;
        final int i3 = this.A01;
        View view = this.A0M;
        if (view != null) {
            removeView(view);
        }
        Context context2 = getContext();
        CustomLinearLayout customLinearLayout = (CustomLinearLayout) View.inflate(context2, R.layout._name_removed__res_0x7f0e0002, null);
        this.A0M = customLinearLayout;
        addView(customLinearLayout);
        this.A0M.setVisibility(8);
        boolean zA1T = AbstractC93754aD.A1T(i3, 1);
        CircularArtPickerLoadingView circularArtPickerLoadingView = (CircularArtPickerLoadingView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0896);
        CircularArtPickerLoadingView circularArtPickerLoadingView2 = (CircularArtPickerLoadingView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b13ea);
        Integer num = zA1T ? C0RG.A0C : C0RG.A00;
        C24750yX.A0G(num, 0);
        circularArtPickerLoadingView.A00 = num;
        Integer num2 = zA1T ? C0RG.A0N : C0RG.A01;
        C24750yX.A0G(num2, 0);
        circularArtPickerLoadingView2.A00 = num2;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.A0M.getLayoutParams();
        ((ViewGroup.LayoutParams) layoutParams).width = zA1T ? -1 : this.A0X;
        ((ViewGroup.LayoutParams) layoutParams).height = zA1T ? this.A0X : -1;
        if (!this.A0R) {
            layoutParams.gravity = zA1T ? 80 : 8388613;
        }
        if (this.A0j) {
            this.A0M.requireViewById(R.id._name_removed__res_0x7f0b0cd9).setVisibility(4);
        }
        this.A0M.setLayoutParams(layoutParams);
        BetterRecyclerView betterRecyclerView2 = this.A0i;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) betterRecyclerView2.getLayoutParams();
        BetterRecyclerView betterRecyclerView3 = this.A0i;
        if (((RecyclerView) betterRecyclerView3).A0K == null) {
            boolean z2 = !AnonymousClass001.A1P(i3, 1);
            betterRecyclerView3.A1G(new LinearLayoutManager(context2, z2 ? 1 : 0, z2));
        }
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) ((RecyclerView) betterRecyclerView2).A0K;
        int i4 = 1;
        if (i3 == 2) {
            Preconditions.checkNotNull(linearLayoutManager);
            linearLayoutManager.A1y(1);
            linearLayoutManager.A22(true);
            ((ViewGroup.LayoutParams) layoutParams2).height = -1;
            ((ViewGroup.LayoutParams) layoutParams2).width = this.A0X;
            if (!this.A0R) {
                i2 = 8388613;
                layoutParams2.gravity = i2;
            }
        } else if (i3 == 1) {
            Preconditions.checkNotNull(linearLayoutManager);
            linearLayoutManager.A1y(0);
            linearLayoutManager.A22(false);
            ((ViewGroup.LayoutParams) layoutParams2).height = this.A0X;
            ((ViewGroup.LayoutParams) layoutParams2).width = -1;
            if (!this.A0R) {
                i2 = 80;
                layoutParams2.gravity = i2;
            }
        }
        betterRecyclerView2.setLayoutParams(layoutParams2);
        this.A0i.post(new Runnable() { // from class: X.KUn
            public static final String __redex_internal_original_name = "CircularArtPickerView$$ExternalSyntheticLambda6";

            @Override // java.lang.Runnable
            public final void run() {
                C2S7 c2s7;
                CircularArtPickerView circularArtPickerView = this.A01;
                int i5 = i3;
                C4CK c4ck = circularArtPickerView.A05;
                if (c4ck != null) {
                    circularArtPickerView.A0i.A1F(c4ck);
                }
                C4CK c4ck2 = circularArtPickerView.A06;
                if (c4ck2 != null) {
                    circularArtPickerView.A0i.A1F(c4ck2);
                }
                boolean z3 = true;
                if (i5 == 1) {
                    int i6 = circularArtPickerView.A0V;
                    c2s7 = new C2S7(i6, i6, false, 0);
                } else {
                    z3 = false;
                    int i7 = circularArtPickerView.A0V;
                    c2s7 = new C2S7(i7, i7, false, 1);
                }
                circularArtPickerView.A05 = c2s7;
                C37543Hsc c37543Hsc = new C37543Hsc(circularArtPickerView, (circularArtPickerView.A0X - circularArtPickerView.A0Z) / 2, z3);
                circularArtPickerView.A06 = c37543Hsc;
                BetterRecyclerView betterRecyclerView4 = circularArtPickerView.A0i;
                betterRecyclerView4.A1E(c37543Hsc);
                betterRecyclerView4.A1E(circularArtPickerView.A05);
            }
        });
        CircularArtPickerResetButton circularArtPickerResetButton2 = this.A0g;
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) circularArtPickerResetButton2.getLayoutParams();
        int i5 = this.A0X;
        ((ViewGroup.LayoutParams) layoutParams3).height = i5;
        ((ViewGroup.LayoutParams) layoutParams3).width = i5;
        if (!this.A0R) {
            i4 = 21;
            if (i3 == 1) {
                i4 = 81;
            }
        } else if (i3 != 1) {
            i4 = 16;
        }
        layoutParams3.gravity = i4;
        circularArtPickerResetButton2.setLayoutParams(layoutParams3);
        ViewGroup.LayoutParams layoutParams4 = circularArtPickerResetButton2.A03.getLayoutParams();
        if (layoutParams4 == null) {
            throw AnonymousClass001.A0O();
        }
        layoutParams4.height = i5;
        layoutParams4.width = i5;
        K09.A01(circularArtPickerResetButton, this, EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1);
        betterRecyclerView.A0Y = true;
        ViewOnTouchListenerC42255K0m.A00(betterRecyclerView, this, 7);
        InterfaceC76013eM interfaceC76013eM = new InterfaceC76013eM() { // from class: X.KHb
            @Override // p000X.InterfaceC76013eM
            public final void CAM(View view2, final int i6) {
                final CircularArtPickerView circularArtPickerView = this.A00;
                circularArtPickerView.A0P = false;
                if (view2.isSelected() || circularArtPickerView.A0J == null || !(!(view2 instanceof C39184Ii9))) {
                    return;
                }
                circularArtPickerView.A0i.post(new Runnable() { // from class: X.KUo
                    public static final String __redex_internal_original_name = "CircularArtPickerView$$ExternalSyntheticLambda9";

                    @Override // java.lang.Runnable
                    public final void run() {
                        CircularArtPickerView circularArtPickerView2 = circularArtPickerView;
                        int i7 = i6;
                        C42022Jty c42022Jty = circularArtPickerView2.A0J;
                        Preconditions.checkNotNull(c42022Jty);
                        c42022Jty.A07(i7, true);
                    }
                });
            }
        };
        if (!betterRecyclerView.A05) {
            betterRecyclerView.A16.add(betterRecyclerView.A0B);
        }
        betterRecyclerView.A04 = interfaceC76013eM;
        betterRecyclerView.A05 = true;
        JN8 jn8 = new JN8(this);
        if (!betterRecyclerView.isLongClickable()) {
            betterRecyclerView.setLongClickable(true);
        }
        if (!betterRecyclerView.A06) {
            betterRecyclerView.A16.add(betterRecyclerView.A0C);
        }
        betterRecyclerView.A02 = jn8;
        betterRecyclerView.A06 = true;
        AbstractC93744aC.A17(context);
        C4MP c4mpA0t = AbstractC36435HSq.A0t(this.A0S);
        JQE jqe = new JQE(this, this);
        AbstractC272018e.A0F(c4mpA0t);
        try {
            J7k j7k = new J7k();
            j7k.A05 = C271818c.A00(100655);
            j7k.A09 = RegularImmutableSet.A05;
            j7k.A00 = context;
            j7k.A01 = C271918d.A00(100770);
            j7k.A02 = C271918d.A00(100772);
            j7k.A03 = C271918d.A00(66363);
            j7k.A06 = C271918d.A00(532);
            j7k.A04 = AbstractC36437HSs.A0h();
            j7k.A07 = C271918d.A00(69152);
            j7k.A08 = jqe;
            j7k.A0A = new LinkedBlockingQueue();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            this.A0I = j7k;
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }

    public static void A00(View view, FbUserSession fbUserSession, CircularArtPickerView circularArtPickerView, CompositionInfo compositionInfo, EffectItem effectItem) {
        JYV jyv;
        C41690Jlr c41690Jlr = (C41690Jlr) circularArtPickerView.A0m.get();
        C24750yX.A0G(effectItem, 1);
        Map map = c41690Jlr.A01;
        if (map != null) {
            AnonymousClass001.A1B(Long.valueOf(effectItem.A01()), -1L, map);
            C41690Jlr.A00(c41690Jlr, map);
        }
        ((C39199Iix) view).A07.setVisibility(8);
        JYU jyu = circularArtPickerView.A0D;
        if (jyu != null && (jyv = jyu.A00.A0T) != null) {
            C42349K4c c42349K4c = jyv.A00;
            CallerContext callerContext = C42349K4c.A1j;
            IYw iYw = (IYw) C41910JrZ.A00(c42349K4c.A1L.A0K.A09.A00);
            if (iYw.A1a()) {
                C273418w.A0G(iYw.A07);
                FbUserSession fbUserSession2 = iYw.A00;
                if (fbUserSession2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                if (!((C49W) C1C7.A05(fbUserSession2, 65713)).BYq()) {
                    J3K j3k = iYw.A02;
                    if (j3k == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    if (iYw.A00 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    J4N j4n = j3k.A00.A0Q;
                    synchronized (j4n) {
                        if (!j4n.A02) {
                            j4n.A02 = true;
                            ECH.A18(j4n.A01).execute(RunnableC21663AVj.A00);
                        }
                    }
                }
            }
        }
        Context context = circularArtPickerView.getContext();
        Integer num = C1C7.A00;
        C1E6.A0C(circularArtPickerView.A0B, new AOX(0, compositionInfo, fbUserSession, effectItem, view, circularArtPickerView), Kb3.A00((AnonymousClass469) circularArtPickerView.A07.get(), new C29931Lm(context, fbUserSession, 114903), effectItem, 6));
    }

    public static void A01(View view, FbUserSession fbUserSession, CircularArtPickerView circularArtPickerView, CompositionInfo compositionInfo, EffectItem effectItem, boolean z) {
        IYt iYt = (IYt) C1C7.A02(circularArtPickerView.getContext(), fbUserSession, 114903);
        if (z || !(view instanceof C39199Iix)) {
            iYt.A02(new C42556KCc(2, compositionInfo, circularArtPickerView, effectItem), effectItem);
            return;
        }
        C39199Iix c39199Iix = (C39199Iix) view;
        iYt.A07(new C37806Hxo(c39199Iix, circularArtPickerView), new C42554KCa(fbUserSession, iYt, c39199Iix, circularArtPickerView, compositionInfo), effectItem, false);
        A02(fbUserSession, c39199Iix, circularArtPickerView, effectItem);
    }

    public static void A02(FbUserSession fbUserSession, C39199Iix c39199Iix, CircularArtPickerView circularArtPickerView, EffectItem effectItem) {
        Context context = circularArtPickerView.getContext();
        Integer num = C1C7.A00;
        ListenableFuture listenableFutureA00 = Kb3.A00((AnonymousClass469) circularArtPickerView.A07.get(), new C29931Lm(context, fbUserSession, 114903), effectItem, 5);
        C1E6.A0C(circularArtPickerView.A0B, new HXI(6, c39199Iix, fbUserSession, circularArtPickerView), listenableFutureA00);
    }

    public static void A03(CircularArtPickerCallToActionButton circularArtPickerCallToActionButton, CircularArtPickerItemDescriptionView circularArtPickerItemDescriptionView, CircularArtPickerResetButton circularArtPickerResetButton, CircularArtPickerView circularArtPickerView, InterfaceC44600KzK interfaceC44600KzK, CustomLinearLayout customLinearLayout, BetterRecyclerView betterRecyclerView) {
        View viewBNo;
        float fBB7;
        int width;
        if (circularArtPickerView.A0R || (viewBNo = interfaceC44600KzK.BNo()) == null || ((RecyclerView) betterRecyclerView).A0K == null || circularArtPickerResetButton == null || customLinearLayout == null) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParamsA0i = AbstractC36435HSq.A0i(betterRecyclerView);
        ViewGroup.MarginLayoutParams marginLayoutParamsA0i2 = AbstractC36435HSq.A0i(customLinearLayout);
        ViewGroup.MarginLayoutParams marginLayoutParamsA0i3 = AbstractC36435HSq.A0i(circularArtPickerResetButton);
        ViewGroup.MarginLayoutParams marginLayoutParamsA0i4 = AbstractC36435HSq.A0i(circularArtPickerItemDescriptionView);
        ViewGroup.MarginLayoutParams marginLayoutParamsA0i5 = AbstractC36435HSq.A0i(circularArtPickerCallToActionButton);
        int i = ((LinearLayoutManager) ((RecyclerView) betterRecyclerView).A0K).A01;
        if (circularArtPickerView.A01 == 1) {
            fBB7 = interfaceC44600KzK.AcK();
            width = viewBNo.getHeight();
        } else {
            fBB7 = interfaceC44600KzK.BB7();
            width = viewBNo.getWidth();
        }
        float f = (fBB7 + (width / 2.0f)) - (circularArtPickerView.A0X / 2.0f);
        int i2 = 0;
        if (i == 0) {
            marginLayoutParamsA0i.rightMargin = 0;
            int i3 = (int) f;
            marginLayoutParamsA0i.bottomMargin = i3;
            marginLayoutParamsA0i2.rightMargin = 0;
            marginLayoutParamsA0i2.bottomMargin = i3;
            marginLayoutParamsA0i3.rightMargin = 0;
            marginLayoutParamsA0i3.bottomMargin = i3;
            marginLayoutParamsA0i4.rightMargin = 0;
            marginLayoutParamsA0i4.bottomMargin = circularArtPickerView.A0l;
            marginLayoutParamsA0i5.rightMargin = 0;
            i2 = circularArtPickerView.A0k;
        } else {
            int i4 = (int) f;
            marginLayoutParamsA0i.rightMargin = i4;
            marginLayoutParamsA0i.bottomMargin = 0;
            marginLayoutParamsA0i2.rightMargin = i4;
            marginLayoutParamsA0i2.bottomMargin = 0;
            marginLayoutParamsA0i3.rightMargin = i4;
            marginLayoutParamsA0i3.bottomMargin = 0;
            marginLayoutParamsA0i4.rightMargin = circularArtPickerView.A0l;
            marginLayoutParamsA0i4.bottomMargin = 0;
            marginLayoutParamsA0i5.rightMargin = circularArtPickerView.A0k;
        }
        marginLayoutParamsA0i5.bottomMargin = i2;
        betterRecyclerView.setLayoutParams(marginLayoutParamsA0i);
        customLinearLayout.setLayoutParams(marginLayoutParamsA0i2);
        circularArtPickerResetButton.setLayoutParams(marginLayoutParamsA0i3);
        circularArtPickerItemDescriptionView.setLayoutParams(marginLayoutParamsA0i4);
        circularArtPickerCallToActionButton.setLayoutParams(marginLayoutParamsA0i5);
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x004f, code lost:
    
        r1 = 0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A04(CircularArtPickerView circularArtPickerView) {
        int iA00;
        C37523HsI c37523HsI = circularArtPickerView.A0F;
        if (c37523HsI == null || circularArtPickerView.A0H == null || circularArtPickerView.A0J == null || c37523HsI.getItemCount() <= 0 || circularArtPickerView.A0N) {
            return;
        }
        circularArtPickerView.A0N = true;
        AbstractC93754aD.A17(circularArtPickerView.A0M);
        BetterRecyclerView betterRecyclerView = circularArtPickerView.A0i;
        betterRecyclerView.setVisibility(4);
        C42022Jty c42022Jty = circularArtPickerView.A0J;
        boolean z = circularArtPickerView.A0H.A07;
        C37523HsI c37523HsI2 = circularArtPickerView.A0F;
        if (z) {
            iA00 = 0;
            while (true) {
                ArtPickerSection artPickerSection = c37523HsI2.A0A;
                if (artPickerSection != null && iA00 < artPickerSection.A01.size()) {
                    if (!(c37523HsI2.A0A.A01.get(iA00) instanceof PlaceholderItem)) {
                        break;
                    } else {
                        iA00++;
                    }
                } else {
                    break;
                }
            }
        } else {
            iA00 = C37523HsI.A00(c37523HsI2);
        }
        c42022Jty.A07(iA00, false);
        betterRecyclerView.getViewTreeObserver().removeOnGlobalLayoutListener(circularArtPickerView.A03);
    }

    public static boolean A05(CircularArtPickerView circularArtPickerView) {
        View viewBNo;
        InterfaceC44600KzK interfaceC44600KzK = circularArtPickerView.A0K;
        return (interfaceC44600KzK == null || (viewBNo = interfaceC44600KzK.BNo()) == null || viewBNo.getVisibility() != 0 || circularArtPickerView.A0i.A00 == 8) ? false : true;
    }

    public void A0U() {
        int iA01;
        C42022Jty c42022Jty;
        if (this.A02 == null || this.A0F == null) {
            return;
        }
        BetterRecyclerView betterRecyclerView = this.A0i;
        if (betterRecyclerView.A0g() != 0) {
            betterRecyclerView.A0t();
        }
        int iA04 = RecyclerView.A04(this.A02);
        C37523HsI c37523HsI = this.A0F;
        if (c37523HsI.A0A == null || iA04 < 0) {
            iA01 = 0;
            if (iA04 == -1) {
                return;
            }
        } else {
            iA01 = (iA04 / C37523HsI.A01(c37523HsI)) * C37523HsI.A01(c37523HsI);
            int iA012 = ((iA04 / C37523HsI.A01(c37523HsI)) + 1) * C37523HsI.A01(c37523HsI);
            if (iA04 - iA01 > iA012 - iA04) {
                iA01 = iA012;
            }
        }
        if (this.A0F.getItemViewType(iA01) != 0 || (c42022Jty = this.A0J) == null) {
            return;
        }
        c42022Jty.A07(iA01, true);
    }

    public void A0V() {
        if (this.A0J != null) {
            AbstractC93744aC.A17(this.A0a);
            C42022Jty c42022Jty = this.A0J;
            View childAt = c42022Jty.A06.getChildAt(C42022Jty.A04(c42022Jty));
            if (childAt != null) {
                C42022Jty.A05(childAt, c42022Jty);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0W(FbUserSession fbUserSession, JYI jyi) {
        C201629hV c201629hVA01;
        J4M j4m;
        LinkedBlockingQueue linkedBlockingQueue;
        if (Objects.equal(jyi, this.A0H) && jyi.A05) {
            return;
        }
        this.A0H = jyi;
        C37523HsI c37523HsI = this.A0F;
        if (c37523HsI != null) {
            c37523HsI.A08 = jyi;
        }
        J7k j7k = this.A0I;
        Preconditions.checkNotNull(j7k);
        LinkedBlockingQueue linkedBlockingQueue2 = j7k.A0A;
        if (!linkedBlockingQueue2.isEmpty()) {
            return;
        }
        EnumC39797Iv4 enumC39797Iv4 = jyi.A00;
        EnumC39797Iv4 enumC39797Iv42 = EnumC39797Iv4.A02;
        if (enumC39797Iv42.equals(enumC39797Iv4) && (!C18N.A1X(AbstractC36438HSt.A0l(j7k.A04), 2342157112320467047L) || j7k.A09.contains(EnumC84593wU.A03))) {
            return;
        }
        C186188pa c186188pa = (C186188pa) j7k.A03.get();
        Context context = j7k.A00;
        C175498Hd c175498HdA05 = c186188pa.A05(context, fbUserSession);
        AbstractC36548HYb abstractC36548HYbA0k = ((HTL) j7k.A06.get()).A0k(context, fbUserSession);
        C37831HyQ c37831HyQ = new C37831HyQ(fbUserSession, j7k, this);
        if (enumC39797Iv4 != enumC39797Iv42) {
            j7k.A02.get();
            new C197199Qs(fbUserSession, j7k.A00).AEA();
        }
        if (enumC39797Iv4 != EnumC39797Iv4.A03 && enumC39797Iv4 != EnumC39797Iv4.A04) {
            abstractC36548HYbA0k.AEA();
        }
        if (enumC39797Iv4 != EnumC39797Iv4.A05) {
            c175498HdA05.AEA();
        }
        int iOrdinal = enumC39797Iv4.ordinal();
        if (iOrdinal == 0) {
            j7k.A02.get();
            abstractC36548HYbA0k = new C197199Qs(fbUserSession, context);
            C41733Jme c41733Jme = (C41733Jme) j7k.A01.get();
            j7k.A04.get();
            c201629hVA01 = c41733Jme.A01(((C868642i) j7k.A05.get()).A02(), false);
        } else if (iOrdinal != 1) {
            if (iOrdinal != 3) {
                if (iOrdinal == 2) {
                    j7k.A01.get();
                    j7k.A04.get();
                    c201629hVA01 = AbstractC209839ye.A01(EnumC39767Iua.A03, jyi.A02, null, null, ConstantsKt.CAMERA_ID_FRONT, null, C41733Jme.A00, C41733Jme.A01, ImmutableList.m411of((Object) C8I3.EFFECT), 100, false, false);
                }
                linkedBlockingQueue = j7k.A0A;
                if (linkedBlockingQueue.isEmpty()) {
                    return;
                }
                J4M j4m2 = (J4M) linkedBlockingQueue.poll();
                AbstractC36548HYb abstractC36548HYb = j4m2.A02;
                abstractC36548HYb.Cwp(j4m2.A00);
                abstractC36548HYb.A0A(j4m2.A01);
                return;
            }
            j7k.A07.get();
            C8I3 c8i3 = C18N.A1X(C1CO.A0B(fbUserSession, 0), 2342153766542247256L) ? C8I3.SELFIE_STICKERS : C8I3.SELFIE_STICKERS_LOW_END;
            j7k.A01.get();
            j7k.A04.get();
            String str = jyi.A02;
            ImmutableList immutableListM411of = ImmutableList.m411of((Object) c8i3);
            c201629hVA01 = AbstractC209839ye.A01(EnumC39767Iua.A03, str, null, null, ConstantsKt.CAMERA_ID_FRONT, ImmutableList.m411of((Object) "SELFIE_STICKERS"), C41733Jme.A00, C41733Jme.A01, immutableListM411of, 100, false, false);
            j4m = new J4M();
            j4m.A02 = c175498HdA05;
            j4m.A01 = c201629hVA01;
            j4m.A00 = c37831HyQ;
            linkedBlockingQueue2.add(j4m);
            linkedBlockingQueue = j7k.A0A;
            if (linkedBlockingQueue.isEmpty()) {
            }
        } else {
            ImmutableList immutableList = jyi.A01;
            Preconditions.checkArgument(C0DB.A00(immutableList));
            j7k.A01.get();
            Preconditions.checkNotNull(immutableList);
            String str2 = (String) immutableList.get(0);
            j7k.A04.get();
            c201629hVA01 = AbstractC209839ye.A00(EnumC39767Iua.A04, null, jyi.A02, null, null, jyi.A03, "NORMAL", str2, null, null, C41733Jme.A00, C41733Jme.A01, null, 0, 0, 100, 0, false, false, false, false, false, false);
        }
        j4m = new J4M();
        j4m.A02 = abstractC36548HYbA0k;
        j4m.A01 = c201629hVA01;
        j4m.A00 = c37831HyQ;
        linkedBlockingQueue2.add(j4m);
        linkedBlockingQueue = j7k.A0A;
        if (linkedBlockingQueue.isEmpty()) {
        }
    }

    /* JADX WARN: Finally extract failed */
    public void A0X(FbUserSession fbUserSession, InterfaceC44600KzK interfaceC44600KzK) {
        CustomLinearLayout customLinearLayout;
        View viewBNo = interfaceC44600KzK.BNo();
        if (viewBNo != null) {
            this.A0K = interfaceC44600KzK;
            C42022Jty c42022Jty = this.A0J;
            if (c42022Jty == null || c42022Jty.A0B == null) {
                C4MP c4mpA0W = AbstractC36436HSr.A0W(this.A09);
                CircularArtPickerResetButton circularArtPickerResetButton = this.A0g;
                BetterRecyclerView betterRecyclerView = this.A0i;
                AbstractC272018e.A0F(c4mpA0W);
                try {
                    C42022Jty c42022Jty2 = new C42022Jty();
                    c42022Jty2.A07 = fbUserSession;
                    c42022Jty2.A08 = C271918d.A00(114817);
                    c42022Jty2.A06 = betterRecyclerView;
                    c42022Jty2.A09 = circularArtPickerResetButton;
                    c42022Jty2.A04 = viewBNo;
                    c42022Jty2.A0C = this;
                    Resources resources = betterRecyclerView.getResources();
                    int i = this.A0Y;
                    c42022Jty2.A02 = i;
                    c42022Jty2.A01 = this.A0W - i;
                    c42022Jty2.A00 = (this.A0X / resources.getDimension(C01882._name_removed__res_0x7f190043)) - 1.0f;
                    c42022Jty2.A05 = new C36749Hce(c42022Jty2, 2);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC272018e.A0D();
                    this.A0J = c42022Jty2;
                    c42022Jty2.A0A = new JN7(this);
                    c42022Jty2.A0B = new JQD(fbUserSession, this);
                    c42022Jty2.A06.A1J(c42022Jty2.A05);
                } catch (Throwable th) {
                    AbstractC272018e.A0D();
                    throw th;
                }
            } else if (c42022Jty.A04 != viewBNo) {
                c42022Jty.A06.A1K(c42022Jty.A05);
                C4MP c4mpA0W2 = AbstractC36436HSr.A0W(this.A09);
                CircularArtPickerResetButton circularArtPickerResetButton2 = this.A0g;
                BetterRecyclerView betterRecyclerView2 = this.A0i;
                AbstractC272018e.A0F(c4mpA0W2);
                C42022Jty c42022Jty22 = new C42022Jty();
                c42022Jty22.A07 = fbUserSession;
                c42022Jty22.A08 = C271918d.A00(114817);
                c42022Jty22.A06 = betterRecyclerView2;
                c42022Jty22.A09 = circularArtPickerResetButton2;
                c42022Jty22.A04 = viewBNo;
                c42022Jty22.A0C = this;
                Resources resources2 = betterRecyclerView2.getResources();
                int i2 = this.A0Y;
                c42022Jty22.A02 = i2;
                c42022Jty22.A01 = this.A0W - i2;
                c42022Jty22.A00 = (this.A0X / resources2.getDimension(C01882._name_removed__res_0x7f190043)) - 1.0f;
                c42022Jty22.A05 = new C36749Hce(c42022Jty22, 2);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC272018e.A0D();
                this.A0J = c42022Jty22;
                c42022Jty22.A0A = new JN7(this);
                c42022Jty22.A0B = new JQD(fbUserSession, this);
                c42022Jty22.A06.A1J(c42022Jty22.A05);
            }
            BetterRecyclerView betterRecyclerView3 = this.A0i;
            if (betterRecyclerView3.A0Z) {
                this.A0N = false;
                CircularArtPickerResetButton circularArtPickerResetButton3 = this.A0g;
                CustomLinearLayout customLinearLayout2 = this.A0M;
                A03(this.A0e, this.A0f, circularArtPickerResetButton3, this, interfaceC44600KzK, customLinearLayout2, betterRecyclerView3);
                C37523HsI c37523HsI = this.A0F;
                if (c37523HsI != null && c37523HsI.getItemCount() == 0 && customLinearLayout2 != null && !this.A0n) {
                    customLinearLayout2.setVisibility(0);
                }
                A04(this);
                return;
            }
            View viewBNo2 = interfaceC44600KzK.BNo();
            if (viewBNo2 != null && (customLinearLayout = this.A0M) != null) {
                viewBNo2.getViewTreeObserver().addOnPreDrawListener(new K14(this.A0e, this.A0f, this.A0g, this, interfaceC44600KzK, customLinearLayout, betterRecyclerView3));
            }
            ViewTreeObserverOnGlobalLayoutListenerC42262K0t viewTreeObserverOnGlobalLayoutListenerC42262K0t = new ViewTreeObserverOnGlobalLayoutListenerC42262K0t();
            viewTreeObserverOnGlobalLayoutListenerC42262K0t.A00 = fbUserSession;
            viewTreeObserverOnGlobalLayoutListenerC42262K0t.A01 = AbstractC93734aB.A1C(this);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A03 = viewTreeObserverOnGlobalLayoutListenerC42262K0t;
            betterRecyclerView3.getViewTreeObserver().addOnGlobalLayoutListener(this.A03);
        }
    }

    @Override // p000X.InterfaceC22095Afd
    public boolean D8i() {
        C41753Jmy c41753Jmy = (C41753Jmy) ECG.A0t(this.A0A);
        C41753Jmy.A00(c41753Jmy);
        return C18N.A1X(C1CO.A08(), 36320004391583624L) && C41753Jmy.A00(c41753Jmy).A0B;
    }

    @Override // p000X.InterfaceC22095Afd
    public void DA2(EnumC39896Iwf enumC39896Iwf, Runnable runnable, Runnable runnable2) {
        this.A0O = true;
        this.A04 = ((C41753Jmy) ECG.A0t(this.A0A)).A01(getContext(), new K5U(this, runnable, runnable2), enumC39896Iwf, true);
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(382707738);
        super.onAttachedToWindow();
        C42022Jty c42022Jty = this.A0J;
        if (c42022Jty != null) {
            c42022Jty.A06.A1J(c42022Jty.A05);
        }
        C0DX.A0C(-1628080194, iA06);
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(1179071509);
        super.onDetachedFromWindow();
        this.A0P = false;
        this.A00 = 0.0f;
        FbUserSession fbUserSessionA0N = AbstractC93754aD.A0N(this.A0a);
        J7k j7k = this.A0I;
        Preconditions.checkNotNull(j7k);
        j7k.A00(fbUserSessionA0N);
        C42022Jty c42022Jty = this.A0J;
        if (c42022Jty != null) {
            c42022Jty.A0B = null;
            c42022Jty.A06.A1K(c42022Jty.A05);
        }
        C0DX.A0C(-928354496, iA06);
    }

    public CircularArtPickerView(Context context) {
        this(context, null);
    }

    public CircularArtPickerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
