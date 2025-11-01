package com.facebook.video.subtitles.views;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.accessibility.CaptioningManager;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomLinearLayout;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC07540Bh;
import p000X.AbstractC165617oR;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C103434sb;
import p000X.C115545c3;
import p000X.C138336ds;
import p000X.C18N;
import p000X.C18P;
import p000X.C19p;
import p000X.C1BC;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C40798JSx;
import p000X.C58377TCd;
import p000X.C58402TDf;
import p000X.C59245Tko;
import p000X.ECF;
import p000X.RunnableC59618Ttx;
import p000X.RunnableC59619Tty;
import p000X.RunnableC59620Ttz;
import p000X.RunnableC59621Tu2;
import p000X.SeY;
import p000X.T9F;
import p000X.TC6;
import p000X.TFL;
import p000X.Tu0;
import p000X.Tu1;
import p000X.TvD;
import p000X.U8P;
import p000X.U8Q;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class FbSubtitleView extends CustomLinearLayout {
    public int A00;
    public long A01;
    public TFL A02;
    public U8P A03;
    public C58402TDf A04;
    public String A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public C138336ds A09;
    public Runnable A0A;
    public final TextView A0B;
    public final TextView A0C;
    public final C0M4 A0D;
    public final C103434sb A0E;
    public final Runnable A0F;
    public final AtomicBoolean A0G;
    public final C58377TCd A0H;
    public final C59245Tko A0I;
    public final Runnable A0J;
    public final Runnable A0K;
    public final Runnable A0L;
    public final Runnable A0M;
    public final Runnable A0N;
    public final List A0O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FbSubtitleView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        C59245Tko c59245Tko = new C59245Tko();
        c59245Tko.A00 = this;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0I = c59245Tko;
        this.A0N = new RunnableC59621Tu2(this);
        this.A0J = new Tu1(this);
        this.A0G = AbstractC93744aC.A10();
        this.A0O = AnonymousClass001.A0t();
        A0E(C01932._name_removed__res_0x7f1e076d);
        this.A0D = C273518x.A00(16424);
        this.A0H = (C58377TCd) C272118f.A01(163936);
        this.A0E = (C103434sb) C272118f.A01(147566);
        this.A0C = (TextView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b15d7);
        this.A0B = (TextView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b07f9);
        this.A0F = new RunnableC59618Ttx(this);
        this.A06 = true;
        this.A0L = new RunnableC59619Tty(this);
        this.A0M = new RunnableC59620Ttz(this);
        this.A0K = new Tu0(this);
    }

    public static final void A00(FbSubtitleView fbSubtitleView, String str) {
        TextView textView;
        C138336ds c138336ds = fbSubtitleView.A09;
        if (c138336ds == null || !c138336ds.A00.A09) {
            if (str == null || str.length() == 0) {
                textView = fbSubtitleView.A0C;
                textView.setText("");
                textView.setVisibility(4);
            } else {
                textView = fbSubtitleView.A0C;
                textView.setText(str);
                textView.setVisibility(0);
            }
            if (!fbSubtitleView.A08 && textView.getVisibility() == 0) {
                fbSubtitleView.A08 = true;
            }
            if (str != null) {
                fbSubtitleView.A0O.add(str);
            }
        }
    }

    public final void A0F() {
        A0G();
        A00(this, null);
        this.A07 = false;
        this.A04 = null;
        if (this.A0A != null) {
            ECF.A0M(this.A0D).A05(this.A0A);
        }
        C0M4 c0m4 = this.A0D;
        ECF.A0M(c0m4).A05(this.A0F);
        ECF.A0M(c0m4).A05(this.A0N);
        ECF.A0M(c0m4).A05(this.A0L);
        this.A0A = null;
        this.A03 = null;
    }

    public final void A0G() {
        TFL tfl;
        if (!this.A07 || (tfl = this.A02) == null) {
            return;
        }
        tfl.A01();
    }

    public final void A0H(FbUserSession fbUserSession) {
        TFL tfl;
        C24750yX.A0G(fbUserSession, 0);
        if (!this.A07 || (tfl = this.A02) == null) {
            throw C18N.A0k();
        }
        C138336ds c138336ds = this.A09;
        if (c138336ds == null || c138336ds.A00.A09) {
            return;
        }
        if (tfl.A09 == null) {
            tfl.A0D = true;
        } else {
            TFL.A00(tfl);
        }
    }

    public final void A0I(C138336ds c138336ds, U8P u8p, U8Q u8q, C40798JSx c40798JSx, C58402TDf c58402TDf) {
        C24750yX.A0G(u8q, 4);
        this.A03 = u8p;
        this.A09 = c138336ds;
        TFL tfl = this.A02;
        if (tfl != null) {
            tfl.A01();
        }
        C58377TCd c58377TCd = this.A0H;
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA04 = C273418w.A04(c58377TCd.A02);
        C1BC c1bc = (C1BC) C273418w.A0D(c58377TCd.A00);
        boolean zA1X = C18N.A1X(C1CO.A08(), 36315924173105608L);
        SeY seY = new SeY();
        seY.A00 = zA1X;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C115545c3 c115545c3 = (C115545c3) C273418w.A0D(c58377TCd.A01);
        C18P.A1I(fbUserSessionA04, c1bc);
        C24750yX.A0G(c115545c3, 4);
        TFL tfl2 = new TFL();
        tfl2.A03 = fbUserSessionA04;
        tfl2.A04 = c1bc;
        tfl2.A06 = seY;
        tfl2.A05 = c115545c3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = tfl2;
        C59245Tko c59245Tko = this.A0I;
        boolean z = false;
        C24750yX.A0G(c59245Tko, 0);
        tfl2.A07 = c59245Tko;
        TFL tfl3 = this.A02;
        if (tfl3 != null) {
            tfl3.A0A = c59245Tko;
            tfl3.A09 = c40798JSx;
            if (c40798JSx != null && tfl3.A0D) {
                tfl3.A0D = false;
                TFL.A00(tfl3);
            }
        }
        TFL tfl4 = this.A02;
        if (tfl4 != null) {
            tfl4.A08 = u8q;
        }
        A00(this, null);
        this.A07 = true;
        this.A0G.set(false);
        this.A04 = c58402TDf;
        if (c58402TDf != null) {
            this.A06 = false;
        }
        if (C18N.A1X(C103434sb.A01(this.A0E), 36311629224349210L)) {
            TextView textView = this.A0C;
            if (textView == null) {
                throw AnonymousClass001.A0O();
            }
            Context contextA0B = AbstractC93734aB.A0B(textView);
            CaptioningManager captioningManager = T9F.A00;
            if (captioningManager == null) {
                Object systemService = contextA0B.getApplicationContext().getSystemService("captioning");
                C24750yX.A0K(systemService, "null cannot be cast to non-null type android.view.accessibility.CaptioningManager");
                captioningManager = (CaptioningManager) systemService;
                T9F.A00 = captioningManager;
            }
            if (captioningManager != null && captioningManager.isEnabled()) {
                if (T9F.A01 == null) {
                    C58402TDf c58402TDf2 = new C58402TDf();
                    T9F.A01 = c58402TDf2;
                    c58402TDf2.A02 = textView.getTextSize();
                    c58402TDf2.A01 = textView.getTextScaleX();
                    c58402TDf2.A00 = textView.getLineSpacingExtra();
                    c58402TDf2.A03 = textView.getTextColors().getDefaultColor();
                    c58402TDf2.A05 = textView.getTypeface();
                    c58402TDf2.A06 = contextA0B.getApplicationContext().getDrawable(C01903.subtitle_view_rounded_bg);
                    c58402TDf2.A04 = textView.getTextAlignment();
                }
                textView.setTextScaleX(captioningManager.getFontScale());
                CaptioningManager.CaptionStyle userStyle = captioningManager.getUserStyle();
                C24750yX.A0C(userStyle);
                textView.setTextColor(userStyle.foregroundColor);
                AbstractC165617oR.A11(textView, userStyle.backgroundColor);
                textView.setTypeface(userStyle.getTypeface());
            } else {
                if (this.A06) {
                    return;
                }
                C58402TDf c58402TDf3 = this.A04;
                if (c58402TDf3 == null && (c58402TDf3 = T9F.A01) == null) {
                    return;
                }
                textView.setTextSize(0, c58402TDf3.A02);
                textView.setTextScaleX(c58402TDf3.A01);
                textView.setLineSpacing(c58402TDf3.A00, 1.0f);
                textView.setTextColor(c58402TDf3.A03);
                textView.setTypeface(c58402TDf3.A05);
                textView.setTextAlignment(c58402TDf3.A04);
                Drawable drawable = c58402TDf3.A06;
                if (drawable != null) {
                    textView.setBackground(drawable);
                }
                z = true;
            }
            this.A06 = z;
        }
    }

    public final void A0J(TC6 tc6) {
        String str = this.A05;
        if (str != null && str.length() != 0 && !this.A08) {
            this.A0G.set(true);
            C0M4 c0m4 = this.A0D;
            ECF.A0M(c0m4).A04(this.A0N);
            ECF.A0M(c0m4).A07(this.A0J, this.A01);
            ECF.A0M(c0m4).A08(this.A0L, this.A01);
        }
        if (this.A0G.get()) {
            return;
        }
        this.A0A = new TvD(tc6, this);
        ECF.A0M(this.A0D).A04(this.A0A);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(860810029);
        this.A08 = false;
        super.onDetachedFromWindow();
        C0DX.A0C(-1507137120, iA06);
    }

    public /* synthetic */ FbSubtitleView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FbSubtitleView(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FbSubtitleView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
