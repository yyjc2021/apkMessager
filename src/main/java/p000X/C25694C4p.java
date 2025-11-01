package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.DisplayMetrics;
import android.view.Choreographer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.litho.LithoView;
import com.facebook.messaging.analytics.perf.events.events.AIBotSuggestedPromptsQueryStart;
import com.facebook.messaging.analytics.perf.events.events.AIBotSuggestedPromptsRender;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.componentcreator.threadview.initparams.ThreadViewAiBotParamsMetadata;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbProgressBar;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.xapp.messaging.composer.aibot.event.AiBotPinThreadEvent;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.C4p */
/* loaded from: classes6.dex */
public final class C25694C4p extends AbstractC142366lK {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public ThreadKey A08;
    public C3HM A09;
    public C23064AwU A0A;
    public C23065AwW A0B;
    public ThreadViewAiBotParamsMetadata A0C;
    public C143526nJ A0D;
    public InterfaceC875945w A0E;
    public MailboxThreadSourceKey A0F;
    public InterfaceC90084Ig A0G;
    public List A0H;
    public C0K4 A0I;
    public InterfaceC880948m A0J;
    public boolean A0K;

    public static final void A00(C25694C4p c25694C4p) {
        InterfaceC880948m interfaceC880948m = c25694C4p.A0J;
        if (interfaceC880948m == null || !interfaceC880948m.BV1()) {
            c25694C4p.A0J = AbstractC22353AkE.A16(AbstractC43031uk.A02(C0RG.A01), new C22589Ao8(c25694C4p, null, 16), (C4D0) ((AbstractC142366lK) c25694C4p).A09.getValue());
        }
    }

    public static final void A01(C25694C4p c25694C4p) {
        C23065AwW c23065AwW = c25694C4p.A0B;
        if (c23065AwW != null) {
            c23065AwW.A0R(c25694C4p.A0H);
            ThreadKey threadKey = c25694C4p.A08;
            int size = c25694C4p.A0H.size();
            C24750yX.A0G(threadKey, 1);
            AIBotSuggestedPromptsRender aIBotSuggestedPromptsRender = new AIBotSuggestedPromptsRender(C18O.A03(threadKey));
            aIBotSuggestedPromptsRender.A01 = threadKey;
            aIBotSuggestedPromptsRender.A00 = size;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C25W.A02(aIBotSuggestedPromptsRender);
        }
    }

    @Override // p000X.AbstractC142366lK
    public AwE A02(ViewGroup viewGroup) {
        C24750yX.A0G(viewGroup, 0);
        AwE awE = super.A05;
        if (awE != null) {
            return awE;
        }
        C273418w.A0G(this.A02);
        FbUserSession fbUserSession = this.A01;
        boolean zA1X = C18N.A1X(C1CO.A0B(fbUserSession, 0), 36321052383069374L);
        Context context = this.A00;
        if (zA1X) {
            float f = NestedScrollView.A0T;
            C24750yX.A0G(context, 1);
            C23064AwU c23064AwU = new C23064AwU(context, null, 0);
            FrameLayout frameLayoutA08 = AbstractC22352AkD.A08(context);
            c23064AwU.A01 = frameLayoutA08;
            c23064AwU.A04 = AbstractC22354AkF.A0G();
            c23064AwU.A0C = new D5S(C25879CHz.A00, C17700kr.A00);
            c23064AwU.A0F = true;
            c23064AwU.A08 = new C27459CvT();
            c23064AwU.A06 = new C120855mo();
            c23064AwU.addView(frameLayoutA08, new FrameLayout.LayoutParams(-1, -2));
            View viewInflate = LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e0155, (ViewGroup) c23064AwU, false);
            c23064AwU.A00 = viewInflate;
            c23064AwU.A00.setLayoutParams(new FrameLayout.LayoutParams(-1, C18O.A08(context).heightPixels));
            frameLayoutA08.addView(viewInflate);
            c23064AwU.A0A = (FbTextView) viewInflate.findViewById(R.id._name_removed__res_0x7f0b00ca);
            c23064AwU.A09 = (FbProgressBar) viewInflate.findViewById(R.id._name_removed__res_0x7f0b15f7);
            LithoView lithoViewA0R = AbstractC22352AkD.A0R(viewInflate, R.id._name_removed__res_0x7f0b05b3);
            c23064AwU.A05 = lithoViewA0R;
            AnonymousClass209 anonymousClass209A0a = AbstractC22354AkF.A0a(lithoViewA0R);
            anonymousClass209A0a.A08 = AnonymousClass050.A00(null, AnonymousClass050.defaultInstance, null, null, null, null, null, null, null, null, null, -33, StringTreeSet.OFFSET_BASE_ENCODING, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false);
            AbstractC22354AkF.A1L(anonymousClass209A0a, lithoViewA0R);
            DFH.A02(viewInflate, c23064AwU, 43);
            c23064AwU.A02 = new C22862Asu(c23064AwU, 9);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC22356AkH.A15(c23064AwU, -1);
            C26945Cm9 c26945Cm9 = new C26945Cm9(this);
            c23064AwU.A03 = fbUserSession;
            c23064AwU.A07 = c26945Cm9;
            c23064AwU.A0B = JHN.A00(fbUserSession, null);
            boolean zA00 = c23064AwU.A08.A00();
            FbTextView fbTextView = c23064AwU.A0A;
            if (zA00) {
                fbTextView.setVisibility(8);
            } else {
                AbstractC210139zO.A01(fbTextView, C0RG.A1G, C0RG.A0e, false);
            }
            this.A0A = c23064AwU;
        } else {
            float f2 = NestedScrollView.A0T;
            C24750yX.A0G(context, 1);
            C23065AwW c23065AwW = new C23065AwW(context, null, 0);
            FrameLayout frameLayoutA082 = AbstractC22352AkD.A08(context);
            c23065AwW.A06 = frameLayoutA082;
            c23065AwW.A0B = C273318u.A00(68748);
            c23065AwW.A01 = 3;
            c23065AwW.A00 = 0.5f;
            c23065AwW.A0N = C17700kr.A00;
            c23065AwW.A04 = 10L;
            Integer num = C0RG.A0C;
            c23065AwW.A0O = C22382Aki.A07(num, c23065AwW, 1);
            c23065AwW.A0G = new C27459CvT();
            c23065AwW.A0J = new DH0(c23065AwW, 1);
            c23065AwW.A0C = C273318u.A01(context, 65552);
            c23065AwW.A0H = new C28169DOt(c23065AwW);
            c23065AwW.A03 = C01932._name_removed__res_0x7f1e053b;
            c23065AwW.A0D = AbstractC22359AkK.A0U();
            c23065AwW.addView(frameLayoutA082, new FrameLayout.LayoutParams(-1, -2));
            View viewInflate2 = LayoutInflater.from(context).inflate(c23065AwW.A03, (ViewGroup) c23065AwW, false);
            c23065AwW.A05 = viewInflate2;
            viewInflate2.setAlpha(0.0f);
            frameLayoutA082.addView(viewInflate2);
            Resources resources = c23065AwW.getResources();
            DisplayMetrics displayMetrics = resources.getDisplayMetrics();
            c23065AwW.A02 = ((float) displayMetrics.heightPixels) / displayMetrics.density > 780.0f ? 2 : 1;
            D33 d33 = new D33(resources);
            boolean zA1X2 = C18N.A1X(C1CO.A03(), 72340821361956756L);
            ImageView imageView = (ImageView) viewInflate2.findViewById(R.id._name_removed__res_0x7f0b06f2);
            c23065AwW.A07 = imageView;
            FbUserSession fbUserSession2 = C19p.A07;
            FbUserSession fbUserSessionA04 = C273418w.A04(c23065AwW.A0C);
            C24750yX.A0G(fbUserSessionA04, 0);
            c23065AwW.A09 = fbUserSessionA04;
            if (C34781ei.A0T()) {
                C50202Iy c50202Iy = C50202Iy.A01;
                C24750yX.A0C(c50202Iy);
                c23065AwW.A0P();
                imageView.setImageDrawable(context.getDrawable(c50202Iy.A00(C2J0.A0E)));
            } else {
                int i = C01892.meta_ai_tab_donut;
                if (zA1X2) {
                    i = C01892.meta_ai_new_tab_donut;
                }
                imageView.setImageResource(i);
            }
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            C24750yX.A0K(layoutParams, AbstractC93724aA.A00(0));
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            int i2 = d33.A01;
            marginLayoutParams.topMargin = i2;
            marginLayoutParams.bottomMargin = i2;
            c23065AwW.A0L = (FbTextView) viewInflate2.findViewById(R.id._name_removed__res_0x7f0b00ca);
            c23065AwW.A0M = (FbTextView) viewInflate2.findViewById(R.id._name_removed__res_0x7f0b171b);
            c23065AwW.A0K = (FbProgressBar) viewInflate2.findViewById(R.id._name_removed__res_0x7f0b15f7);
            c23065AwW.A08 = (RecyclerView) viewInflate2.findViewById(R.id._name_removed__res_0x7f0b15dc);
            DFH.A02(viewInflate2, c23065AwW, 44);
            viewInflate2.setImportantForAccessibility(2);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC22356AkH.A15(c23065AwW, -1);
            C84553wO c84553wO = (C84553wO) C273418w.A0D(this.A07);
            C55C c55c = (C55C) C273418w.A0D(this.A04);
            boolean z = this.A0K;
            c23065AwW.A0P();
            long jA0B = C18N.A0B(C1CO.A08(), 36602527346006297L);
            c23065AwW.A0P();
            boolean zA1X3 = C18N.A1X(C1CO.A08(), 36321052369568871L);
            c23065AwW.A0P();
            boolean zA1X4 = C18N.A1X(C1CO.A08(), 2342164061584376941L);
            c23065AwW.A0P();
            float fAkJ = (float) ((MobileConfigUnsafeContext) C1CO.A08()).AkJ(37165477300732570L);
            C26945Cm9 c26945Cm92 = new C26945Cm9(this);
            boolean zA1Q = c23065AwW.A0D.A1Q(this.A08, true);
            C24750yX.A0G(c84553wO, 0);
            C24750yX.A0G(c55c, 1);
            c23065AwW.A0F = c26945Cm92;
            c23065AwW.A0A = c84553wO;
            c23065AwW.A0E = c55c;
            c23065AwW.A0U = z;
            c23065AwW.A04 = jA0B;
            c23065AwW.A0V = zA1X3;
            c23065AwW.A0Q = zA1X4;
            c23065AwW.A00 = fAkJ;
            c23065AwW.A01 = 3;
            boolean zA002 = c23065AwW.A0G.A00();
            FbTextView fbTextView2 = c23065AwW.A0L;
            if (zA002) {
                if (fbTextView2 != null) {
                    fbTextView2.setVisibility(4);
                }
            } else if (fbTextView2 != null) {
                AbstractC210139zO.A01(fbTextView2, C0RG.A1G, C0RG.A0e, false);
            }
            AbstractC210139zO.A01(c23065AwW.A0M, num, C0RG.A0c, true);
            RecyclerView recyclerView = c23065AwW.A08;
            recyclerView.A1G((AbstractC882949k) c23065AwW.A0O.getValue());
            C22660ApM c22660ApMA00 = C22660ApM.A00(c26945Cm92, c23065AwW, 28);
            c23065AwW.A0B.get();
            Context contextA0B = AbstractC93734aB.A0B(c23065AwW);
            C33331bj c33331bj = C5NW.A01;
            boolean zBWL = C5NX.A00(contextA0B).BWL();
            C51723OzJ c51723OzJ = new C51723OzJ();
            c51723OzJ.A01 = c22660ApMA00;
            c51723OzJ.A02 = zBWL;
            c51723OzJ.A04 = zA1Q;
            c51723OzJ.A00 = AnonymousClass001.A0t();
            c51723OzJ.A03 = true;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c23065AwW.A0I = c51723OzJ;
            recyclerView.A19(c51723OzJ);
            if (!zA1X3 && !C34781ei.A0T()) {
                boolean zA1X5 = C18N.A1X(C1CO.A03(), 72340821361956756L);
                c23065AwW.A0P();
                int i3 = C01892.meta_ai_tab_donut;
                if (zA1X5) {
                    i3 = C01892.meta_ai_new_tab_donut;
                }
                C26946CmA c26946CmA = new C26946CmA(c23065AwW);
                c55c.A01 = c26946CmA;
                C6F9 c6f9 = c55c.A00;
                if (c6f9 != null) {
                    c26946CmA.A00.A07.setImageDrawable(c6f9);
                } else {
                    Object objAK9 = C1075053c.A01().AK9(null);
                    Uri uriA0F = AbstractC93734aB.A0F(((C54652c6) (C18N.A1X(C1CO.A03(), 72340821361956756L) ? C5NR.A01 : C5NR.A00)).A00.A02);
                    C53G c53gA0E = AbstractC165607oQ.A0E();
                    c53gA0E.A04(i3);
                    C1075753k c1075753kA04 = C1075053c.A03().A04(C18N.A0F(contextA0B), AbstractC22352AkD.A0G(c53gA0E), C5LL.A01(uriA0F, null));
                    InterfaceC164557mN interfaceC164557mNA01 = C1075053c.A01();
                    C24750yX.A0K(objAK9, "null cannot be cast to non-null type com.facebook.fresco.vito.core.FrescoDrawableInterface");
                    interfaceC164557mNA01.ATM(null, null, null, (C7n7) objAK9, c1075753kA04, null, c55c.A02, CallerContext.A0B(AbstractC93724aA.A00(575)));
                }
            }
            this.A0B = c23065AwW;
        }
        this.A0D.ARc(new AiBotPinThreadEvent());
        A05();
        A01(this);
        View view = this.A0A;
        if (view == null) {
            view = this.A0B;
        }
        C24750yX.A0K(view, C18M.A00(0));
        FbUserSession fbUserSession3 = this.A01;
        Context context2 = this.A00;
        int iA04 = AbstractC93754aD.A04(fbUserSession3, context2, 1);
        AwE awE2 = new AwE(context2, null, 0);
        awE2.A07 = fbUserSession3;
        awE2.A04 = new C0B7();
        awE2.A03 = new C07510Be(awE2);
        C175438Gx c175438GxA00 = new C175428Gw(new C175418Gv(Choreographer.getInstance())).A00();
        c175438GxA00.A06 = true;
        c175438GxA00.A05(new CEK(awE2, iA04));
        awE2.A09 = c175438GxA00;
        awE2.A01 = AbstractC81593qX.A04(C18N.A0F(context2), 120.0f);
        Float fA0o = AbstractC22355AkG.A0o();
        awE2.A0B = new C03R(fA0o, fA0o);
        awE2.A0A = C22382Aki.A07(C0RG.A0C, awE2, 0);
        awE2.getViewTreeObserver().addOnDrawListener((ViewTreeObserver.OnDrawListener) awE2.A0A.getValue());
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        boolean z2 = super.A0B;
        if (z2) {
            awE2.addView(view);
            awE2.addView(viewGroup);
        } else {
            awE2.addView(viewGroup);
            awE2.addView(view);
        }
        float fA0B = C18N.A0B(C273418w.A09(this.A02), 36602527346333978L);
        awE2.A08 = new C27283Crw(this);
        awE2.A01 = AbstractC81593qX.A04(C18N.A0F(awE2.getContext()), fA0B);
        AwE.A03(awE2, z2, false, true);
        RunnableC28621Ddw runnableC28621Ddw = new RunnableC28621Ddw(this);
        if (awE2.isLaidOut()) {
            runnableC28621Ddw.run();
        } else {
            awE2.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC36505HWd(awE2, runnableC28621Ddw, 3));
        }
        awE2.A0C = this.A0A != null;
        super.A05 = awE2;
        return awE2;
    }

    @Override // p000X.AbstractC142366lK
    public void A03() {
        super.A03();
        C273418w.A0G(this.A02);
        if (C18N.A1X(C1CO.A0A(this.A01), 36321052383069374L)) {
            A00(this);
            return;
        }
        InterfaceC880948m interfaceC880948m = this.A0J;
        if (interfaceC880948m == null || !interfaceC880948m.BV1()) {
            ThreadKey threadKey = this.A08;
            C24750yX.A0G(threadKey, 1);
            AIBotSuggestedPromptsQueryStart aIBotSuggestedPromptsQueryStart = new AIBotSuggestedPromptsQueryStart(C18O.A03(threadKey));
            aIBotSuggestedPromptsQueryStart.A00 = threadKey;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C25W.A02(aIBotSuggestedPromptsQueryStart);
            this.A0J = AbstractC22353AkE.A16(AbstractC43031uk.A02(C0RG.A01), new C22378Ake(this, null, 34), (C4D0) super.A09.getValue());
        }
    }

    @Override // p000X.AbstractC142366lK
    public void A04() {
        C23065AwW c23065AwW;
        super.A04();
        AwE awE = super.A05;
        if (awE == null || !awE.A0E || (c23065AwW = this.A0B) == null) {
            return;
        }
        c23065AwW.A0R = false;
        C23065AwW.A01(c23065AwW);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC142366lK
    public void A05() {
        int iIntValue;
        int iIntValue2;
        C23065AwW c23065AwW = this.A0B;
        if (c23065AwW != null) {
            Uri uri = super.A01;
            Integer num = super.A08;
            if (num != null && (iIntValue2 = num.intValue()) != 0) {
                AbstractC165617oR.A11(c23065AwW, iIntValue2);
            }
            if (uri != null) {
                Drawable drawableAK9 = C1075053c.A01().AK9(null);
                C1076553s c1076553sA03 = C1075053c.A03();
                Resources resources = c23065AwW.getResources();
                C24750yX.A0C(resources);
                C1075753k c1075753kA05 = c1076553sA03.A05(resources, C5LL.A01(uri, null));
                InterfaceC164557mN interfaceC164557mNA01 = C1075053c.A01();
                C24750yX.A0K(drawableAK9, "null cannot be cast to non-null type com.facebook.fresco.vito.core.FrescoDrawableInterface");
                interfaceC164557mNA01.ATM(null, null, null, (C7n7) drawableAK9, c1075753kA05, null, null, CallerContext.A0B("AiBotNullStateView"));
                c23065AwW.setBackground(drawableAK9);
            }
        }
        C23064AwU c23064AwU = this.A0A;
        if (c23064AwU != null) {
            Uri uri2 = super.A01;
            Integer num2 = super.A08;
            if (num2 != null && (iIntValue = num2.intValue()) != 0) {
                AbstractC165617oR.A11(c23064AwU, iIntValue);
            }
            if (uri2 != null) {
                Drawable drawableAK92 = C1075053c.A01().AK9(null);
                C1076553s c1076553sA032 = C1075053c.A03();
                Resources resources2 = c23064AwU.getResources();
                C24750yX.A0C(resources2);
                C1075753k c1075753kA052 = c1076553sA032.A05(resources2, C5LL.A01(uri2, null));
                InterfaceC164557mN interfaceC164557mNA012 = C1075053c.A01();
                C24750yX.A0K(drawableAK92, "null cannot be cast to non-null type com.facebook.fresco.vito.core.FrescoDrawableInterface");
                interfaceC164557mNA012.ATM(null, null, null, (C7n7) drawableAK92, c1075753kA052, null, null, CallerContext.A0B("AiBotConversationStarterView"));
                c23064AwU.setBackground(drawableAK92);
            }
        }
    }

    @Override // p000X.AbstractC142366lK
    public void A06(boolean z) {
        C23065AwW c23065AwW = this.A0B;
        if (c23065AwW != null) {
            C51723OzJ c51723OzJ = c23065AwW.A0I;
            if (c51723OzJ == null) {
                throw AnonymousClass001.A0P("Adapter is not yet initialized! Call initialize() first.");
            }
            boolean z2 = c51723OzJ.A03;
            c51723OzJ.A03 = z;
            if (z2 != z) {
                c51723OzJ.A07();
            }
        }
        C23064AwU c23064AwU = this.A0A;
        if (c23064AwU != null) {
            c23064AwU.A0F = z;
            if (c23064AwU.A0D) {
                C23064AwU.A00(c23064AwU);
            }
        }
    }
}
