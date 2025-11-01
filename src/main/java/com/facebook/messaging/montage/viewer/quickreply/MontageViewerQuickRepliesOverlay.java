package com.facebook.messaging.montage.viewer.quickreply;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbui.widget.glyph.GlyphButton;
import com.facebook.litho.LithoView;
import com.facebook.messaging.montage.viewer.contextualreplies.MontageViewerContextualRepliesView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbFrameLayout;
import com.facebook.widget.text.BetterTextView;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC165627oS;
import p000X.AbstractC165637oT;
import p000X.AbstractC165647oU;
import p000X.AbstractC18130li;
import p000X.AbstractC22362AkN;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.C06D;
import p000X.C0DX;
import p000X.C18M;
import p000X.C18N;
import p000X.C18O;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C24948Bo1;
import p000X.C25150BrH;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C30320EIb;
import p000X.C30321EIc;
import p000X.C30322EId;
import p000X.C45761zk;
import p000X.ECK;
import p000X.EnumC34131dQ;
import p000X.ViewOnClickListenerC34510Gai;

/* loaded from: classes7.dex */
public final class MontageViewerQuickRepliesOverlay extends FbFrameLayout {
    public Runnable A00;
    public Function1 A01;
    public Function1 A02;
    public Function1 A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public final C273418w A08;
    public final LithoView A09;
    public final LithoView A0A;
    public final LithoView A0B;
    public final LithoView A0C;
    public final MontageViewerContextualRepliesView A0D;
    public final MontageViewerContextualRepliesView A0E;
    public final View A0F;
    public final FbUserSession A0G;
    public final GlyphButton A0H;
    public final GlyphButton A0I;
    public final GlyphButton A0J;
    public final BetterTextView A0K;
    public final BetterTextView A0L;
    public final boolean A0M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MontageViewerQuickRepliesOverlay(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A08 = C273318u.A01(context, 66204);
        this.A0G = AbstractC22362AkN.A0B(context);
        boolean zA1X = C18N.A1X(C1CO.A03(), 72341018929863019L);
        this.A0M = zA1X;
        this.A03 = C30320EIb.A00;
        this.A01 = C30321EIc.A00;
        this.A02 = C30322EId.A00;
        View.inflate(context, C01932._name_removed__res_0x7f1e0457, this);
        this.A09 = (LithoView) findViewById(R.id._name_removed__res_0x7f0b01d2);
        this.A0A = (LithoView) findViewById(R.id._name_removed__res_0x7f0b01d3);
        this.A0B = (LithoView) findViewById(R.id._name_removed__res_0x7f0b0798);
        this.A0C = (LithoView) findViewById(R.id._name_removed__res_0x7f0b0799);
        this.A0D = (MontageViewerContextualRepliesView) findViewById(R.id._name_removed__res_0x7f0b05a3);
        this.A0E = (MontageViewerContextualRepliesView) findViewById(R.id._name_removed__res_0x7f0b05a4);
        this.A0F = findViewById(R.id._name_removed__res_0x7f0b0eb5);
        GlyphButton glyphButton = (GlyphButton) findViewById(R.id._name_removed__res_0x7f0b1514);
        this.A0J = glyphButton;
        GlyphButton glyphButton2 = (GlyphButton) findViewById(R.id._name_removed__res_0x7f0b01c2);
        this.A0H = glyphButton2;
        GlyphButton glyphButton3 = (GlyphButton) findViewById(R.id._name_removed__res_0x7f0b078d);
        this.A0I = glyphButton3;
        BetterTextView betterTextView = (BetterTextView) findViewById(R.id._name_removed__res_0x7f0b01d1);
        this.A0K = betterTextView;
        BetterTextView betterTextView2 = (BetterTextView) findViewById(R.id._name_removed__res_0x7f0b0797);
        this.A0L = betterTextView2;
        this.A04 = false;
        this.A06 = false;
        if (zA1X) {
            findViewById(R.id._name_removed__res_0x7f0b16a9).setVisibility(8);
            C45761zk c45761zkA0O = AbstractC93754aD.A0O();
            glyphButton.setImageDrawable(c45761zkA0O.A0A(EnumC34131dQ.A7a, AbstractC165627oS.A0o(this.A08).BOd()));
            glyphButton3.setImageDrawable(c45761zkA0O.A0A(EnumC34131dQ.A37, AbstractC165627oS.A0o(this.A08).Ask()));
            glyphButton2.setImageDrawable(c45761zkA0O.A0A(EnumC34131dQ.A0s, AbstractC165627oS.A0o(this.A08).Ask()));
            A08(this);
            ViewOnClickListenerC34510Gai.A01(glyphButton, this, 80);
            ViewOnClickListenerC34510Gai.A01(glyphButton3, this, 81);
            ViewOnClickListenerC34510Gai.A01(glyphButton2, this, 82);
        } else {
            findViewById(R.id._name_removed__res_0x7f0b0a0e).setVisibility(8);
            A07(this);
            ViewOnClickListenerC34510Gai.A01(betterTextView, this, 83);
            ViewOnClickListenerC34510Gai.A01(betterTextView2, this, 84);
            betterTextView.setPadding(25, 0, 25, 0);
            betterTextView2.setPadding(25, 0, 25, 0);
        }
        A0A();
    }

    private final void A00(int i) {
        if (i != 0 || this.A04) {
            this.A09.setVisibility(i);
            this.A0A.setVisibility(i);
        }
    }

    private final void A01(GlyphButton glyphButton) {
        findViewById(R.id._name_removed__res_0x7f0b16a9).setVisibility(8);
        findViewById(R.id._name_removed__res_0x7f0b0a0e).setVisibility(0);
        glyphButton.setBackgroundResource(C01903.msgr_montage_quick_reply_button_background);
        glyphButton.A02(AbstractC165627oS.A0o(this.A08).BOd());
    }

    private final void A02(GlyphButton glyphButton) {
        glyphButton.A02(AbstractC165627oS.A0o(this.A08).BOd());
        glyphButton.setBackground(null);
    }

    public static final void A03(LithoView lithoView, MontageViewerQuickRepliesOverlay montageViewerQuickRepliesOverlay, List list) {
        lithoView.A11(new C25150BrH(list, montageViewerQuickRepliesOverlay.A01));
    }

    public static final void A04(MontageViewerQuickRepliesOverlay montageViewerQuickRepliesOverlay) {
        montageViewerQuickRepliesOverlay.A00(0);
        montageViewerQuickRepliesOverlay.A0B.setVisibility(8);
        montageViewerQuickRepliesOverlay.A0C.setVisibility(8);
        montageViewerQuickRepliesOverlay.A0D.setVisibility(8);
        montageViewerQuickRepliesOverlay.A0E.setVisibility(8);
        montageViewerQuickRepliesOverlay.A01(montageViewerQuickRepliesOverlay.A0H);
        montageViewerQuickRepliesOverlay.A02(montageViewerQuickRepliesOverlay.A0I);
        montageViewerQuickRepliesOverlay.A02(montageViewerQuickRepliesOverlay.A0J);
    }

    public static final void A05(MontageViewerQuickRepliesOverlay montageViewerQuickRepliesOverlay) {
        montageViewerQuickRepliesOverlay.A00(0);
        montageViewerQuickRepliesOverlay.A0B.setVisibility(8);
        montageViewerQuickRepliesOverlay.A0C.setVisibility(8);
        montageViewerQuickRepliesOverlay.A09(montageViewerQuickRepliesOverlay.A0K);
        BetterTextView betterTextView = montageViewerQuickRepliesOverlay.A0L;
        betterTextView.setTextColor(AbstractC165627oS.A0o(montageViewerQuickRepliesOverlay.A08).BOd());
        betterTextView.setBackground(null);
    }

    public static final void A06(MontageViewerQuickRepliesOverlay montageViewerQuickRepliesOverlay) {
        montageViewerQuickRepliesOverlay.A00(8);
        montageViewerQuickRepliesOverlay.A0B.setVisibility(0);
        montageViewerQuickRepliesOverlay.A0C.setVisibility(0);
        montageViewerQuickRepliesOverlay.A0D.setVisibility(8);
        montageViewerQuickRepliesOverlay.A0E.setVisibility(8);
        montageViewerQuickRepliesOverlay.A01(montageViewerQuickRepliesOverlay.A0I);
        montageViewerQuickRepliesOverlay.A02(montageViewerQuickRepliesOverlay.A0J);
        montageViewerQuickRepliesOverlay.A02(montageViewerQuickRepliesOverlay.A0H);
        Runnable runnable = montageViewerQuickRepliesOverlay.A00;
        if (runnable != null) {
            runnable.run();
        }
    }

    public static final void A07(MontageViewerQuickRepliesOverlay montageViewerQuickRepliesOverlay) {
        montageViewerQuickRepliesOverlay.A00(8);
        montageViewerQuickRepliesOverlay.A0B.setVisibility(0);
        montageViewerQuickRepliesOverlay.A0C.setVisibility(0);
        montageViewerQuickRepliesOverlay.A09(montageViewerQuickRepliesOverlay.A0L);
        BetterTextView betterTextView = montageViewerQuickRepliesOverlay.A0K;
        betterTextView.setTextColor(AbstractC165627oS.A0o(montageViewerQuickRepliesOverlay.A08).BOd());
        betterTextView.setBackground(null);
        Runnable runnable = montageViewerQuickRepliesOverlay.A00;
        if (runnable != null) {
            runnable.run();
        }
    }

    public static final void A08(MontageViewerQuickRepliesOverlay montageViewerQuickRepliesOverlay) {
        montageViewerQuickRepliesOverlay.A00(8);
        montageViewerQuickRepliesOverlay.A0B.setVisibility(8);
        montageViewerQuickRepliesOverlay.A0C.setVisibility(8);
        if (montageViewerQuickRepliesOverlay.A06) {
            montageViewerQuickRepliesOverlay.A0D.setVisibility(0);
            montageViewerQuickRepliesOverlay.A0E.setVisibility(0);
        }
        montageViewerQuickRepliesOverlay.A01(montageViewerQuickRepliesOverlay.A0J);
        montageViewerQuickRepliesOverlay.A02(montageViewerQuickRepliesOverlay.A0I);
        montageViewerQuickRepliesOverlay.A02(montageViewerQuickRepliesOverlay.A0H);
    }

    private final void A09(BetterTextView betterTextView) {
        findViewById(R.id._name_removed__res_0x7f0b16a9).setVisibility(0);
        findViewById(R.id._name_removed__res_0x7f0b0a0e).setVisibility(8);
        betterTextView.setBackgroundResource(C01903.msgr_montage_quick_reply_button_background);
        betterTextView.setTextColor(AbstractC165627oS.A0o(this.A08).BOd());
    }

    public final void A0A() {
        this.A05 = false;
        this.A0F.setVisibility(8);
        this.A07 = false;
    }

    public final void A0B(FbUserSession fbUserSession) {
        List listA0M = AbstractC18130li.A0M(C18O.A0l(AbstractC93734aB.A0o(fbUserSession, 0), C18M.A00(663), 72903968883343674L), new char[]{','}, 0);
        C06D.A04(listA0M.size() == 6);
        this.A0B.A11(new C24948Bo1(fbUserSession, C18N.A0d(listA0M.subList(0, 3)), this.A02));
        this.A0C.A11(new C24948Bo1(fbUserSession, C18N.A0d(listA0M.subList(3, 6)), this.A02));
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0C(boolean z, boolean z2) {
        int i;
        int i2;
        this.A05 = true;
        this.A07 = z;
        Context context = getContext();
        AbstractC165637oT.A12(context);
        boolean z3 = C18N.A1X(C1CO.A03(), 72341018929994092L) && this.A04;
        if (z) {
            A07(this);
        } else if (this.A0M) {
            if (z3) {
                A04(this);
            } else if (this.A06) {
                A08(this);
            } else {
                A06(this);
            }
        } else if (z3) {
            A05(this);
        }
        GlyphButton glyphButton = this.A0J;
        int i3 = 8;
        if (this.A06) {
            i = z ? 8 : 0;
        }
        glyphButton.setVisibility(i);
        GlyphButton glyphButton2 = this.A0H;
        if (this.A04) {
            i2 = z ? 8 : 0;
        }
        glyphButton2.setVisibility(i2);
        BetterTextView betterTextView = this.A0K;
        if (this.A04 && !z) {
            i3 = 0;
        }
        betterTextView.setVisibility(i3);
        BetterTextView betterTextView2 = this.A0L;
        if (z) {
            betterTextView2.setText(context.getString(2132027370));
            MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(this.A08);
            betterTextView2.setTextColor(z2 ? migColorSchemeA0o.BOd() : migColorSchemeA0o.Abh());
            betterTextView2.setBackground(null);
            betterTextView2.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        } else {
            betterTextView2.setText(context.getString(2132027369));
        }
        this.A0F.setVisibility(0);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int iA05 = C0DX.A05(1352124034);
        if (this.A07) {
            this.A03.invoke(motionEvent);
            C0DX.A0B(-1736711081, iA05);
            return true;
        }
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        C0DX.A0B(-48520347, iA05);
        return zOnTouchEvent;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MontageViewerQuickRepliesOverlay(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ MontageViewerQuickRepliesOverlay(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MontageViewerQuickRepliesOverlay(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }
}
