package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.NotificationSetting;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.tiles.ThreadTileView;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;

/* loaded from: classes7.dex */
public final class EGS extends AbstractC56627SMd {
    public static final int[] A0U = {R.attr._name_removed__res_0x7f040c7c};
    public int A00;
    public long A01;
    public ThreadKey A02;
    public ThreadKey A03;
    public ThreadSummary A04;
    public EGW A05;
    public C125465vQ A06;
    public C56K A07;
    public Integer A08;
    public Long A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public FbUserSession A0G;
    public InterfaceC90234Iy A0H;
    public C0M4 A0I;
    public C0M4 A0J;
    public C113635Ur A0K;
    public C40321pS A0L;
    public C136096Zp A0M;
    public MigColorScheme A0N;
    public C60K A0O;
    public String A0P;
    public final TextView A0Q;
    public final C0M4 A0R;
    public final InterfaceC162027i4 A0S;
    public final ThreadTileView A0T;

    public EGS(Context context) {
        super(context);
        this.A0R = C271818c.A00(49159);
        this.A08 = C0RG.A00;
        this.A0P = "";
        this.A0A = true;
        this.A01 = -1L;
        this.A0C = false;
        this.A07 = C56K.A08;
        this.A09 = null;
        this.A0M = (C136096Zp) AbstractC272018e.A05(99973);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
        this.A0H = interfaceC90234Iy;
        FbUserSession fbUserSession = C19p.A07;
        this.A0G = C1BN.A06(interfaceC90234Iy);
        this.A05 = ((HTL) AbstractC272018e.A05(115490)).A15(context, this.A0G);
        this.A0I = C271918d.A00(147718);
        this.A0K = (C113635Ur) AbstractC272018e.A07(context, 98777);
        this.A06 = (C125465vQ) AbstractC272018e.A05(66391);
        this.A0O = (C60K) AbstractC272018e.A07(context, 100193);
        this.A0J = AbstractC22352AkD.A0J(context, 100192);
        this.A0L = (C40321pS) AbstractC272018e.A07(context, 16689);
        this.A0N = ECH.A0V(context);
        this.A0S = new C34688Gdg(context, this);
        ((C32810FcV) this.A0J.get()).A06 = new EGV(context, this);
        this.A0O.A01 = new H07(this);
        A0T(C01932._name_removed__res_0x7f1e0558);
        C2KC.A01(this, C0RG.A01);
        A03(this, context.getString(2132019974));
        ViewStub viewStub = (ViewStub) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b16de);
        this.A0I.get();
        viewStub.setLayoutResource(C01932._name_removed__res_0x7f1e055a);
        ThreadTileView threadTileView = (ThreadTileView) viewStub.inflate();
        this.A0T = threadTileView;
        int iBCT = this.A0N.BCT();
        C36492HVl c36492HVl = threadTileView.A02;
        Preconditions.checkNotNull(c36492HVl);
        if (iBCT != c36492HVl.A01) {
            c36492HVl.A01 = iBCT;
            C36492HVl.A02(c36492HVl);
        }
        int iA00 = AbstractC53852aZ.A00(this.A0N, this.A0N.AeB());
        C36492HVl c36492HVl2 = threadTileView.A02;
        Preconditions.checkNotNull(c36492HVl2);
        if (iA00 != c36492HVl2.A00) {
            c36492HVl2.A00 = iA00;
            C36492HVl.A02(c36492HVl2);
        }
        int iBHB = this.A0N.BHB();
        C36492HVl c36492HVl3 = threadTileView.A02;
        Preconditions.checkNotNull(c36492HVl3);
        if (iBHB != c36492HVl3.A02) {
            c36492HVl3.A02 = iBHB;
            C36492HVl.A02(c36492HVl3);
        }
        this.A0Q = ECG.A08(this, R.id._name_removed__res_0x7f0b01ef);
        int iB97 = this.A0N.B97();
        TextView textView = this.A0Q;
        if (textView != null) {
            Drawable background = textView.getBackground();
            Drawable gradientDrawable = background == null ? new GradientDrawable() : background.mutate();
            ((GradientDrawable) gradientDrawable).setColor(iB97);
            textView.setBackground(gradientDrawable);
        }
        A02(this, ((C36571hz) C1C7.A04(this.A0G, 16670)).A0D());
        this.A0E = C18N.A1X(AbstractC93734aB.A0o(this.A0G, 0), 72343677514688644L);
        A01(this);
        this.A05.A04 = new EGY(this.A0G, this, 0);
        ((C79H) this.A0M).A00 = new GvD(this, 0);
    }

    public static void A00(FbUserSession fbUserSession, EGS egs, ThreadSummary threadSummary) {
        if (threadSummary != null) {
            egs.A0B = AbstractC125395vI.A04(threadSummary, threadSummary.A1r);
            C60K c60k = egs.A0O;
            ThreadKey threadKey = threadSummary.A0i;
            C24750yX.A0G(threadKey, 0);
            c60k.A00 = threadKey;
            C32810FcV c32810FcV = (C32810FcV) egs.A0J.get();
            c32810FcV.A05 = threadKey;
            c32810FcV.A07 = ThreadKey.A0R(threadKey);
            egs.A09 = threadSummary.A1V;
        }
        if (!((C97074gd) egs.A0R.get()).A03()) {
            egs.A04 = threadSummary;
            return;
        }
        C5TN c5tnA04 = ((C5TM) C1C7.A04(fbUserSession, 65584)).A04(threadSummary);
        if (c5tnA04 != null) {
            A03(egs, C18O.A0f(egs.getContext(), egs.A06.A01(c5tnA04, -1), 2132019975));
            egs.A0M.A06(fbUserSession, c5tnA04);
        }
        if (threadSummary != null) {
            C40321pS c40321pS = egs.A0L;
            ThreadKey threadKey2 = threadSummary.A0i;
            NotificationSetting notificationSettingA02 = c40321pS.A02(threadKey2);
            if (egs.A0A || !threadKey2.A1L() || notificationSettingA02.A02() || egs.A0C) {
                A02(egs, ((C36571hz) C1C7.A04(fbUserSession, 16670)).A0P(threadSummary));
                egs.A0A = false;
            }
            egs.invalidate();
        }
    }

    public static void A01(EGS egs) {
        if (!egs.A0E || egs.A00 <= 0) {
            egs.A0Q.setVisibility(8);
        } else {
            TextView textView = egs.A0Q;
            textView.setVisibility(0);
            textView.setText(AbstractC139756gQ.A00(egs.getContext(), egs.A00));
            if (egs.A00 > 9) {
                int dimensionPixelSize = egs.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19001f);
                textView.setPadding(dimensionPixelSize, 0, dimensionPixelSize, 0);
            } else {
                textView.setPadding(0, 0, 0, 0);
            }
        }
        A03(egs, egs.A0P);
    }

    public static void A02(EGS egs, InterfaceC78183kB interfaceC78183kB) {
        ThreadTileView threadTileView = egs.A0T;
        C36492HVl c36492HVl = threadTileView.A02;
        if (c36492HVl == null) {
            Preconditions.checkNotNull(c36492HVl);
            throw C0RU.createAndThrow();
        }
        c36492HVl.A09.A05 = true;
        threadTileView.A01(interfaceC78183kB);
    }

    public static void A03(EGS egs, String str) {
        int i;
        egs.A0P = str;
        egs.setContentDescription(AbstractC10760Rg.A0k(egs.A0P, ". ", (!egs.A0E || (i = egs.A00) <= 0) ? "" : AbstractC22360AkL.A0r(egs.getResources(), i, R.plurals._name_removed__res_0x7f12001e)));
    }

    public static void A04(EGS egs, boolean z) {
        G5r g5r = new G5r();
        ThreadKey threadKey = egs.A03;
        if (threadKey == null) {
            Preconditions.checkNotNull(threadKey);
            throw C0RU.createAndThrow();
        }
        g5r.A04 = threadKey;
        g5r.A05 = FKI.THREAD_VIEW;
        g5r.A00 = 0;
        g5r.A09 = z;
        g5r.A03 = CallerContext.A0D("ChatHeadThreadButtonView", "chat_heads_refresh_data");
        egs.A05.A0K(new GKV(g5r));
    }

    public void A0X(ThreadKey threadKey) {
        Preconditions.checkArgument(C18O.A1W(threadKey, this.A02));
        this.A02 = null;
        if (Objects.equal(threadKey, this.A03)) {
            return;
        }
        FbUserSession fbUserSessionA0N = AbstractC22358AkJ.A0N(getContext());
        A02(this, ((C36571hz) C1C7.A04(fbUserSessionA0N, 16670)).A0D());
        this.A03 = threadKey;
        this.A05.AEA();
        ThreadSummary threadSummaryA05 = ECH.A0I(fbUserSessionA0N).A05(threadKey);
        if (threadSummaryA05 == null) {
            A04(this, false);
        } else {
            A00(fbUserSessionA0N, this, threadSummaryA05);
        }
    }

    public void A0Y(boolean z) {
        TextView textView = this.A0Q;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView.getLayoutParams();
        int i = z ? 3 : 5;
        if ((layoutParams.gravity & 7) != i) {
            layoutParams.gravity = i;
            textView.setLayoutParams(layoutParams);
        }
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(-1058031842);
        super.onAttachedToWindow();
        C60K c60k = this.A0O;
        if (!c60k.A02) {
            c60k.A02 = true;
            c60k.A03.Cm1();
        }
        ((C32810FcV) this.A0J.get()).A00.Cm1();
        ((C97074gd) this.A0R.get()).A01(this.A0S);
        C0DX.A0C(2146512736, iA06);
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 1);
        if (this.A08 == C0RG.A01) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, A0U);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-1686127505);
        super.onDetachedFromWindow();
        this.A0M.A07(this.A0G, false);
        C60K c60k = this.A0O;
        if (c60k.A02) {
            c60k.A02 = false;
            c60k.A03.DGl();
        }
        ((C32810FcV) this.A0J.get()).A00.DGl();
        ((C97074gd) this.A0R.get()).A02(this.A0S);
        C0DX.A0C(-1288926645, iA06);
    }
}
