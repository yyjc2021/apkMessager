package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.common.p034ui.widgets.text.RowReceiptTextView;
import com.facebook.messaging.montage.widget.tile.MontageTileView;
import com.facebook.messaging.threadview.messagelist.item.adminmessage.CoalescedAdminMessageGameUpdateView;
import com.facebook.messaging.xma.hscroll.HScrollAttachmentContainer;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.facebook.payments.p093ui.DollarIconEditText;
import com.facebook.payments.p2p.messenger.core.thread.PaymentBubbleMediaView;
import com.facebook.payments.p2p.messenger.core.thread.PaymentBubbleThemeView;
import com.facebook.user.tiles.UserTileView;
import com.facebook.widget.CustomLinearLayout;
import com.facebook.widget.RoundedCornersFrameLayout;
import com.facebook.widget.recyclerview.BetterRecyclerView;
import com.facebook.widget.text.BetterTextView;
import com.mapbox.mapboxsdk.C0424R;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class KAG implements InterfaceC51822Ri {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C6TK A01;

    public KAG(C6TK c6tk, int i) {
        this.A00 = i;
        this.A01 = c6tk;
    }

    @Override // p000X.InterfaceC51822Ri
    public View AMD(Context context) {
        int i;
        View view;
        EnumC182458iJ enumC182458iJ = EnumC182458iJ.A00[this.A00];
        C6TK c6tk = this.A01;
        C24750yX.A0G(enumC182458iJ, 0);
        C02M.A05("MessageListItemViewBinder#createView", 133869594);
        try {
            switch (enumC182458iJ.ordinal()) {
                case 6:
                    Context context2 = c6tk.A04;
                    C24750yX.A0G(context2, 1);
                    C39186IiB c39186IiB = new C39186IiB(context2);
                    c39186IiB.A06 = C273518x.A00(98437);
                    c39186IiB.A04 = AbstractC93734aB.A0d();
                    c39186IiB.A05 = AbstractC165607oQ.A0M();
                    c39186IiB.A07 = (C6GH) C28231Dh.A01(context2, 68048);
                    c39186IiB.A0T(C01932._name_removed__res_0x7f1e059a);
                    c39186IiB.A0B = (CustomLinearLayout) AbstractC07540Bh.A02(c39186IiB, R.id._name_removed__res_0x7f0b059e);
                    c39186IiB.A02 = ECG.A08(c39186IiB, R.id._name_removed__res_0x7f0b0de4);
                    c39186IiB.A08 = (MontageTileView) AbstractC07540Bh.A02(c39186IiB, R.id._name_removed__res_0x7f0b0eb8);
                    c39186IiB.A03 = ECG.A08(c39186IiB, R.id._name_removed__res_0x7f0b0faa);
                    c39186IiB.A01 = C0DE.A02(context2, R.attr._name_removed__res_0x7f0409dd, 0);
                    c39186IiB.A00 = C0DE.A02(context2, R.attr._name_removed__res_0x7f0409dc, 0);
                    CustomLinearLayout customLinearLayout = c39186IiB.A0B;
                    if (customLinearLayout == null) {
                        C24750yX.A0O("contentsContainer");
                        throw C0RU.createAndThrow();
                    }
                    K07.A01(customLinearLayout, c39186IiB, 4);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c39186IiB.A09 = c6tk.A02;
                    i = 634254412;
                    view = c39186IiB;
                    C02M.A00(i);
                    return view;
                case 8:
                    Context context3 = c6tk.A04;
                    FbUserSession fbUserSession = c6tk.A06;
                    C24750yX.A0G(context3, 1);
                    C39190IiF c39190IiF = new C39190IiF(context3);
                    KBX kbx = new KBX(c39190IiF, 0);
                    c39190IiF.A06 = kbx;
                    c39190IiF.A05 = new C6T7(kbx, null);
                    c39190IiF.A02 = fbUserSession;
                    c39190IiF.A03 = AbstractC29061Hl.A02(fbUserSession, 16671);
                    c39190IiF.A07 = (C8WW) AbstractC272018e.A05(67534);
                    c39190IiF.A09 = (C2VJ) C28231Dh.A01(context3, 68519);
                    c39190IiF.A0T(C01932._name_removed__res_0x7f1e05b3);
                    c39190IiF.A04 = (RowReceiptTextView) AbstractC07540Bh.A02(c39190IiF, R.id._name_removed__res_0x7f0b12ac);
                    c39190IiF.A01 = AbstractC36436HSr.A0O(c39190IiF, R.id._name_removed__res_0x7f0b12a7);
                    c39190IiF.A00 = AbstractC36436HSr.A09(c39190IiF.getResources());
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c39190IiF.A05.A02(c6tk.A01);
                    i = -156125609;
                    view = c39190IiF;
                    C02M.A00(i);
                    return view;
                case 12:
                    Context context4 = c6tk.A04;
                    C24750yX.A0G(context4, 1);
                    View c38996IeI = new C38996IeI(new C5Z2(context4, C01942._name_removed__res_0x7f1f0013), null, 0);
                    AbstractC36438HSt.A1C(c38996IeI, c38996IeI.getPaddingLeft(), C0DE.A02(AbstractC93734aB.A0B(c38996IeI), R.attr._name_removed__res_0x7f0409dd, 0));
                    i = 1078297960;
                    view = c38996IeI;
                    C02M.A00(i);
                    return view;
                case 24:
                    Context context5 = c6tk.A04;
                    FbUserSession fbUserSession2 = c6tk.A06;
                    C24750yX.A0G(context5, 1);
                    C39204IjA c39204IjA = new C39204IjA(context5, null);
                    c39204IjA.A01 = fbUserSession2;
                    c39204IjA.A05 = C273518x.A00(68334);
                    c39204IjA.A03 = C273518x.A00(67268);
                    c39204IjA.A02 = AbstractC29061Hl.A02(fbUserSession2, 68317);
                    c39204IjA.A04 = AbstractC29061Hl.A02(fbUserSession2, 16785);
                    C02M.A05("MessageHScrollAttachmentView.ctor", 2086016754);
                    try {
                        c39204IjA.A09 = (C181358gA) C1C7.A02(null, fbUserSession2, 68326);
                        c39204IjA.A08 = new C40786JSg();
                        c39204IjA.A0T(C01932._name_removed__res_0x7f1e0592);
                        c39204IjA.A0B = (HScrollAttachmentContainer) AbstractC07540Bh.A02(c39204IjA, R.id._name_removed__res_0x7f0b0de9);
                        c39204IjA.A0C = (UserTileView) AbstractC07540Bh.A02(c39204IjA, R.id._name_removed__res_0x7f0b0e1e);
                        C39204IjA.A00(c39204IjA, (C181488gO) null);
                        HScrollAttachmentContainer hScrollAttachmentContainer = c39204IjA.A0B;
                        C24750yX.A0F(hScrollAttachmentContainer);
                        hScrollAttachmentContainer.A02 = new C40682JNz(c39204IjA);
                        C02M.A00(-1823668442);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c39204IjA.A0A = c6tk.A0A;
                        c39204IjA.A06 = c6tk.A02;
                        i = 1061771700;
                        view = c39204IjA;
                        C02M.A00(i);
                        return view;
                    } catch (Throwable th) {
                        C02M.A00(-2101365350);
                        throw th;
                    }
                case 36:
                    CallerContext callerContext = IYN.A0L;
                    Context context6 = c6tk.A04;
                    FbUserSession fbUserSession3 = c6tk.A06;
                    C24750yX.A0G(context6, 1);
                    IYN iyn = new IYN(context6);
                    iyn.A0B = C273318u.A00(114982);
                    iyn.A0C = C273518x.A00(65723);
                    iyn.A09 = AbstractC22354AkF.A0D();
                    iyn.A07 = fbUserSession3;
                    iyn.setContentView(C01932._name_removed__res_0x7f1e054c);
                    iyn.A0A = C273318u.A01(context6, 69265);
                    iyn.A05 = AbstractC07540Bh.A02(iyn, R.id._name_removed__res_0x7f0b00c1);
                    iyn.A06 = AbstractC07540Bh.A02(iyn, R.id._name_removed__res_0x7f0b00c7);
                    iyn.A04 = AbstractC07540Bh.A02(iyn, R.id._name_removed__res_0x7f0b00bf);
                    iyn.A0H = AbstractC93764aE.A0P(iyn, R.id._name_removed__res_0x7f0b1081);
                    iyn.A08 = AbstractC36436HSr.A0S(iyn, R.id._name_removed__res_0x7f0b1083);
                    iyn.A0I = AbstractC93764aE.A0P(iyn, R.id._name_removed__res_0x7f0b00c0);
                    iyn.A0J = AbstractC93764aE.A0P(iyn, R.id._name_removed__res_0x7f0b00c3);
                    iyn.A0K = AbstractC93764aE.A0P(iyn, R.id._name_removed__res_0x7f0b00c5);
                    iyn.A0G = (BetterRecyclerView) AbstractC07540Bh.A02(iyn, R.id._name_removed__res_0x7f0b00c4);
                    Resources resources = iyn.getResources();
                    iyn.A03 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190036);
                    iyn.A02 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190035);
                    iyn.A01 = C0CS.A06(resources, C01882._name_removed__res_0x7f19005e);
                    float fA06 = C0CS.A06(resources, C01882._name_removed__res_0x7f190030);
                    iyn.A00 = fA06;
                    BetterTextView betterTextView = iyn.A0I;
                    if (betterTextView != null) {
                        betterTextView.setTextSize(fA06);
                    }
                    BetterTextView betterTextView2 = iyn.A0J;
                    if (betterTextView2 != null) {
                        betterTextView2.setTextSize(iyn.A01);
                    }
                    View view2 = iyn.A06;
                    C06D.A02(view2);
                    C24750yX.A0C(view2);
                    View view3 = iyn.A04;
                    C06D.A02(view3);
                    C24750yX.A0C(view3);
                    BetterTextView betterTextView3 = iyn.A0I;
                    C06D.A02(betterTextView3);
                    C24750yX.A0C(betterTextView3);
                    BetterTextView betterTextView4 = iyn.A0J;
                    C06D.A02(betterTextView4);
                    C24750yX.A0C(betterTextView4);
                    View view4 = iyn.A05;
                    C06D.A02(view4);
                    C24750yX.A0C(view4);
                    int i2 = iyn.A03;
                    int i3 = iyn.A02;
                    float f = iyn.A01;
                    float f2 = iyn.A00;
                    JYJ jyj = new JYJ();
                    jyj.A05 = view4;
                    jyj.A06 = view2;
                    jyj.A04 = view3;
                    jyj.A07 = betterTextView3;
                    jyj.A08 = betterTextView4;
                    jyj.A03 = i2;
                    jyj.A02 = i3;
                    jyj.A01 = f;
                    jyj.A00 = f2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    iyn.A0E = jyj;
                    C6TK.A00(iyn, c6tk);
                    i = 630621205;
                    view = iyn;
                    C02M.A00(i);
                    return view;
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                    CallerContext callerContext2 = IYM.A0A;
                    Context context7 = c6tk.A04;
                    C24750yX.A0G(context7, 1);
                    IYM iym = new IYM(context7);
                    iym.A04 = (C34411GQb) C28231Dh.A01(context7, 101205);
                    iym.setContentView(C01932._name_removed__res_0x7f1e054d);
                    iym.A01 = AbstractC07540Bh.A02(iym, R.id._name_removed__res_0x7f0b00c1);
                    iym.A07 = AbstractC93764aE.A0P(iym, R.id._name_removed__res_0x7f0b00c6);
                    iym.A02 = AbstractC07540Bh.A02(iym, R.id._name_removed__res_0x7f0b00c7);
                    iym.A00 = AbstractC07540Bh.A02(iym, R.id._name_removed__res_0x7f0b00bf);
                    iym.A09 = AbstractC93764aE.A0P(iym, R.id._name_removed__res_0x7f0b1081);
                    iym.A03 = AbstractC36436HSr.A0S(iym, R.id._name_removed__res_0x7f0b1083);
                    iym.A08 = AbstractC93764aE.A0P(iym, R.id._name_removed__res_0x7f0b00c2);
                    C6TK.A00(iym, c6tk);
                    i = -2022646738;
                    view = iym;
                    C02M.A00(i);
                    return view;
                case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                    Context context8 = c6tk.A04;
                    C24750yX.A0G(context8, 1);
                    IYL iyl = new IYL(context8);
                    iyl.A00 = C27791Ba.A00(context8, 101205);
                    iyl.setContentView(C01932._name_removed__res_0x7f1e054b);
                    iyl.A01 = AbstractC93764aE.A0P(iyl, R.id._name_removed__res_0x7f0b00c6);
                    C6TK.A00(iyl, c6tk);
                    i = -608888092;
                    view = iyl;
                    C02M.A00(i);
                    return view;
                case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                    Context context9 = c6tk.A04;
                    C24750yX.A0G(context9, 1);
                    C39245IkL c39245IkL = new C39245IkL(context9);
                    c39245IkL.A02 = (C48663NFh) C272118f.A01(132092);
                    c39245IkL.A03 = (C6UO) C272118f.A01(49324);
                    c39245IkL.A04 = (C40863JVp) C272118f.A01(115120);
                    c39245IkL.A06 = (C41711JmG) C272118f.A01(115118);
                    Context contextA0B = AbstractC93734aB.A0B(c39245IkL);
                    c39245IkL.A05 = (J7Q) AbstractC272018e.A07(contextA0B, 115121);
                    c39245IkL.A01 = (C41659JlI) AbstractC272018e.A05(114985);
                    c39245IkL.setContentView(C01932._name_removed__res_0x7f1e054f);
                    c39245IkL.A08 = (RoundedCornersFrameLayout) AbstractC07540Bh.A02(c39245IkL, R.id._name_removed__res_0x7f0b0de7);
                    C39228Iju c39228Iju = new C39228Iju(contextA0B);
                    c39228Iju.A03 = AbstractC36440HSv.A0J();
                    c39228Iju.A04 = C271818c.A00(65723);
                    c39228Iju.A0E(C01932._name_removed__res_0x7f1e05da);
                    c39228Iju.A01 = AbstractC36436HSr.A0O(c39228Iju, R.id._name_removed__res_0x7f0b0d2c);
                    c39228Iju.A02 = AbstractC36436HSr.A0O(c39228Iju, R.id._name_removed__res_0x7f0b1447);
                    c39228Iju.A00 = AbstractC36436HSr.A0O(c39228Iju, R.id._name_removed__res_0x7f0b0471);
                    c39228Iju.A07 = (DollarIconEditText) AbstractC07540Bh.A02(c39228Iju, R.id._name_removed__res_0x7f0b032e);
                    c39228Iju.A08 = AbstractC93764aE.A0P(c39228Iju, R.id._name_removed__res_0x7f0b0a6f);
                    c39228Iju.A0B = AbstractC93764aE.A0P(c39228Iju, R.id._name_removed__res_0x7f0b154d);
                    c39228Iju.A0C = AbstractC93764aE.A0P(c39228Iju, R.id._name_removed__res_0x7f0b154c);
                    c39228Iju.A09 = AbstractC93764aE.A0P(c39228Iju, R.id._name_removed__res_0x7f0b1209);
                    c39228Iju.A0A = AbstractC93764aE.A0P(c39228Iju, R.id._name_removed__res_0x7f0b13f0);
                    c39228Iju.A06 = (PaymentBubbleThemeView) AbstractC07540Bh.A02(c39228Iju, R.id._name_removed__res_0x7f0b10c7);
                    c39228Iju.A05 = (PaymentBubbleMediaView) AbstractC07540Bh.A02(c39228Iju, R.id._name_removed__res_0x7f0b10c5);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c39245IkL.A07 = c39228Iju;
                    RoundedCornersFrameLayout roundedCornersFrameLayout = c39245IkL.A08;
                    if (roundedCornersFrameLayout != null) {
                        roundedCornersFrameLayout.addView(c39228Iju, AbstractC36438HSt.A0T());
                    }
                    c39245IkL.A09 = AbstractC93764aE.A0P(c39245IkL, R.id._name_removed__res_0x7f0b00c9);
                    int dimensionPixelOffset = c39245IkL.getResources().getDimensionPixelOffset(C01882._name_removed__res_0x7f19000a);
                    C64X c64x = new C64X(0);
                    c64x.Cwh(contextA0B.getColor(C01872._name_removed__res_0x7f1800d2), r7.getDimensionPixelSize(C01882._name_removed__res_0x7f19002f));
                    float f3 = dimensionPixelOffset;
                    c64x.D3p(f3);
                    RoundedCornersFrameLayout roundedCornersFrameLayout2 = c39245IkL.A08;
                    C24750yX.A0F(roundedCornersFrameLayout2);
                    roundedCornersFrameLayout2.setCornerRadius(f3);
                    RoundedCornersFrameLayout roundedCornersFrameLayout3 = c39245IkL.A08;
                    C24750yX.A0F(roundedCornersFrameLayout3);
                    roundedCornersFrameLayout3.setForeground(c64x);
                    C39245IkL.A00(c39245IkL);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C6TK.A00(c39245IkL, c6tk);
                    i = 1887663238;
                    view = c39245IkL;
                    C02M.A00(i);
                    return view;
                case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                    View viewInflate = c6tk.A05.inflate(C01932._name_removed__res_0x7f1e055d, (ViewGroup) null, false);
                    C24750yX.A0K(viewInflate, "null cannot be cast to non-null type com.facebook.messaging.threadview.messagelist.item.adminmessage.CoalescedAdminMessageGameUpdateView");
                    CoalescedAdminMessageGameUpdateView coalescedAdminMessageGameUpdateView = (CoalescedAdminMessageGameUpdateView) viewInflate;
                    coalescedAdminMessageGameUpdateView.A07.A02(c6tk.A01);
                    coalescedAdminMessageGameUpdateView.A05 = c6tk.A08;
                    i = -1826490833;
                    view = coalescedAdminMessageGameUpdateView;
                    C02M.A00(i);
                    return view;
                case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                    CallerContext callerContext3 = IYO.A0N;
                    Context context10 = c6tk.A04;
                    FbUserSession fbUserSession4 = c6tk.A06;
                    C24750yX.A0G(context10, 1);
                    IYO iyo = new IYO(context10, null, 0);
                    KBX kbx2 = new KBX(iyo, 2);
                    ((AbstractC39236Ik6) iyo).A01 = kbx2;
                    ((AbstractC39236Ik6) iyo).A00 = new C6T7(kbx2, null);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    iyo.A0B = fbUserSession4;
                    iyo.A0C = (C1D3) C272118f.A01(16469);
                    Context contextA0B2 = AbstractC93734aB.A0B(iyo);
                    iyo.A0F = C273318u.A01(contextA0B2, 69265);
                    iyo.A0H = (C32737FaW) AbstractC272018e.A07(contextA0B2, 100455);
                    iyo.A0G = (C33756FvA) AbstractC272018e.A05(100454);
                    iyo.A01 = new K07(iyo, 3);
                    iyo.A00 = new K07(iyo, 2);
                    iyo.A0I = new C40681JNy(iyo);
                    iyo.setContentView(C01932._name_removed__res_0x7f1e05aa);
                    iyo.A05 = AbstractC07540Bh.A02(iyo, R.id._name_removed__res_0x7f0b11bd);
                    iyo.A04 = AbstractC07540Bh.A02(iyo, R.id._name_removed__res_0x7f0b11bb);
                    iyo.A02 = AbstractC07540Bh.A02(iyo, R.id._name_removed__res_0x7f0b11b8);
                    iyo.A06 = (ViewStub) AbstractC07540Bh.A02(iyo, R.id._name_removed__res_0x7f0b11b4);
                    iyo.A0D = AbstractC36436HSr.A0S(iyo, R.id._name_removed__res_0x7f0b11b9);
                    iyo.A08 = ECG.A08(iyo, R.id._name_removed__res_0x7f0b11ba);
                    iyo.A07 = ECG.A08(iyo, R.id._name_removed__res_0x7f0b11b6);
                    iyo.A0L = AbstractC36439HSu.A0d(iyo, R.id._name_removed__res_0x7f0b0dff);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C6TK.A00(iyo, c6tk);
                    i = 2142094007;
                    view = iyo;
                    C02M.A00(i);
                    return view;
                default:
                    C02M.A00(1548911729);
                    throw AnonymousClass002.A05(enumC182458iJ, "Unknown row type ", AnonymousClass001.A0k());
            }
        } catch (Throwable th2) {
            C02M.A00(166732153);
            throw th2;
        }
    }
}
