package com.facebook.browser.lite.chrome.container;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.browser.lite.chrome.widgets.progressbar.BondiProgressBar;
import com.facebook.common.util.StringLocaleUtil;
import com.facebook.fbui.widget.glyph.GlyphButton;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.privacy.zone.policy.ZonePolicy;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.widget.FbImageView;
import java.util.HashSet;
import java.util.concurrent.TimeUnit;
import p000X.AbstractC12100Xa;
import p000X.AbstractC165627oS;
import p000X.AbstractC18130li;
import p000X.AbstractC272018e;
import p000X.AbstractC36438HSt;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44812L6r;
import p000X.AbstractC47025Mas;
import p000X.AbstractC47072Mbq;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C18M;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C19p;
import p000X.C1BN;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C28051Cd;
import p000X.C46911MVy;
import p000X.C47661Mm7;
import p000X.C48010Ms1;
import p000X.C48333MzT;
import p000X.C48c;
import p000X.ECF;
import p000X.InterfaceC44638Kzx;
import p000X.InterfaceC50550OYb;
import p000X.InterfaceC50561OYr;
import p000X.InterfaceC90234Iy;
import p000X.LVK;
import p000X.MW4;
import p000X.NCm;
import p000X.NCn;
import p000X.NOT;
import p000X.O7O;
import p000X.OZQ;
import p000X.ViewOnClickListenerC48817NbU;

/* loaded from: classes9.dex */
public final class BondiBrowserHeader extends LinearLayout {
    public View A00;
    public View A01;
    public View A02;
    public View A03;
    public View A04;
    public ViewSwitcher A05;
    public InterfaceC44638Kzx A06;
    public InterfaceC44638Kzx A07;
    public BondiProgressBar A08;
    public C47661Mm7 A09;
    public MW4 A0A;
    public InterfaceC50561OYr A0B;
    public InterfaceC50550OYb A0C;
    public C46911MVy A0D;
    public GlyphButton A0E;
    public GlyphButton A0F;
    public GlyphButton A0G;
    public GlyphButton A0H;
    public GlyphButton A0I;
    public LithoView A0J;
    public FbTextView A0K;
    public FbTextView A0L;
    public FbImageView A0M;
    public String A0N;
    public boolean A0O;
    public boolean A0P;
    public boolean A0Q;
    public final Handler A0R;
    public final FbUserSession A0S;
    public final InterfaceC90234Iy A0T;
    public final HashSet A0U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BondiBrowserHeader(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        this.A0R = AnonymousClass001.A09();
        this.A0U = AnonymousClass001.A0x();
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(AbstractC93734aB.A0B(this), 65552);
        this.A0T = interfaceC90234Iy;
        FbUserSession fbUserSession = C19p.A07;
        this.A0S = C1BN.A06(interfaceC90234Iy);
    }

    public static final void A00(BondiBrowserHeader bondiBrowserHeader, String str, boolean z) {
        ViewSwitcher viewSwitcher;
        String stringExtra;
        Intent intent;
        if (!bondiBrowserHeader.A0P || (viewSwitcher = bondiBrowserHeader.A05) == null) {
            return;
        }
        InterfaceC50561OYr interfaceC50561OYr = bondiBrowserHeader.A0B;
        if (interfaceC50561OYr == null || (intent = interfaceC50561OYr.getIntent()) == null || (stringExtra = intent.getStringExtra("xnb_custom_metadata_text_in_header")) == null) {
            stringExtra = "";
        }
        if (!z || str == null || AbstractC18130li.A0Q(str)) {
            View view = bondiBrowserHeader.A04;
            if (view != null) {
                view.setImportantForAccessibility(0);
            }
            View viewFindViewById = bondiBrowserHeader.findViewById(R.id._name_removed__res_0x7f0b111b);
            if (viewFindViewById != null) {
                viewFindViewById.setImportantForAccessibility(0);
            }
            viewSwitcher.setImportantForAccessibility(2);
            return;
        }
        viewSwitcher.setContentDescription(StringLocaleUtil.A00("%s, %s", AbstractC47025Mas.A00(str), stringExtra));
        View view2 = bondiBrowserHeader.A04;
        if (view2 != null) {
            view2.setImportantForAccessibility(4);
        }
        View viewFindViewById2 = bondiBrowserHeader.findViewById(R.id._name_removed__res_0x7f0b111b);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setImportantForAccessibility(4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:134:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x03c9 A[PHI: r10 r11
      0x03c9: PHI (r10v1 java.lang.String) = (r10v0 java.lang.String), (r10v5 java.lang.String) binds: [B:148:0x03c7, B:89:0x01e1] A[DONT_GENERATE, DONT_INLINE]
      0x03c9: PHI (r11v1 java.lang.String) = (r11v0 java.lang.String), (r11v5 java.lang.String) binds: [B:148:0x03c7, B:89:0x01e1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x046a  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x046d  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0483  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x048d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A01(OZQ ozq, Integer num, String str) {
        Integer num2;
        LVK lvkBKL;
        TextView textViewA0D;
        Intent intent;
        String str2;
        String str3;
        LVK lvkBKL2;
        Uri uriA0D;
        FbImageView fbImageView;
        FbImageView fbImageView2;
        FbImageView fbImageView3;
        Uri uriA0D2;
        Integer numValueOf;
        FbImageView fbImageView4;
        View view;
        int iIntValue;
        int i;
        int iIntValue2;
        int i2;
        Integer numValueOf2;
        Integer num3 = num;
        C24750yX.A0G(num3, 1);
        Integer num4 = C0RG.A01;
        if ((num3 == num4 || num3 == C0RG.A0N) && AbstractC12100Xa.A15(this.A0U, str)) {
            num3 = C0RG.A0j;
        }
        if (num3 != C0RG.A0j) {
            if (num3 == num4 && C24750yX.areEqual(str, this.A0N)) {
                InterfaceC50550OYb interfaceC50550OYb = this.A0C;
                if (interfaceC50550OYb == null || (lvkBKL = interfaceC50550OYb.BKL()) == null || (num2 = lvkBKL.A0N) == null) {
                    num2 = C0RG.A00;
                }
                if (num2 != C0RG.A00) {
                    return;
                }
            }
            if (str != null) {
                uriA0D = AbstractC44812L6r.A0D(str);
                if (uriA0D != null) {
                    iIntValue2 = num3.intValue();
                    if (iIntValue2 != 1) {
                    }
                    numValueOf2 = Integer.valueOf(i2);
                    if (numValueOf2 != null) {
                    }
                }
                AbstractC36438HSt.A1A(this.A0M);
                fbImageView = this.A0M;
                if (fbImageView != null) {
                }
                fbImageView2 = this.A0M;
                if (fbImageView2 != null) {
                }
                fbImageView3 = this.A0M;
                if (fbImageView3 != null) {
                }
                uriA0D2 = AbstractC44812L6r.A0D(str);
                numValueOf = null;
                if (uriA0D2 != null) {
                    iIntValue = num3.intValue();
                    if (iIntValue != 1) {
                    }
                    numValueOf = Integer.valueOf(i);
                }
                fbImageView4 = this.A0M;
                if (fbImageView4 != null) {
                }
                FbTextView fbTextView = this.A0L;
                if (fbTextView == null) {
                }
                FbImageView fbImageView5 = this.A0M;
                if (fbImageView5 == null) {
                }
                FbTextView fbTextView2 = this.A0K;
                String strA00 = StringLocaleUtil.A00("%s, %s, %s", text, contentDescription, fbTextView2 != null ? fbTextView2.getText() : null);
                view = this.A04;
                if (view != null) {
                }
            }
        } else if (str != null) {
            this.A0U.add(str);
            uriA0D = AbstractC44812L6r.A0D(str);
            if (uriA0D != null && uriA0D.getHost() != null) {
                iIntValue2 = num3.intValue();
                if (iIntValue2 != 1) {
                    i2 = C01892.fb_ic_privacy_filled_16;
                } else if (iIntValue2 == 3) {
                    i2 = C01892.fb_ic_info_circle_filled_16;
                } else if (iIntValue2 == 5) {
                    i2 = C01892.fb_ic_caution_triangle_filled_16;
                }
                numValueOf2 = Integer.valueOf(i2);
                if (numValueOf2 != null) {
                    int iIntValue3 = numValueOf2.intValue();
                    FbImageView fbImageView6 = this.A0M;
                    if (fbImageView6 != null) {
                        fbImageView6.setImageResource(iIntValue3);
                    }
                }
            }
            AbstractC36438HSt.A1A(this.A0M);
            fbImageView = this.A0M;
            if (fbImageView != null) {
                ViewOnClickListenerC48817NbU.A00(fbImageView, num3, ozq, this, 0);
            }
            fbImageView2 = this.A0M;
            if (fbImageView2 != null) {
                fbImageView2.setImportantForAccessibility(1);
            }
            fbImageView3 = this.A0M;
            if (fbImageView3 != null) {
                fbImageView3.setFocusable(true);
            }
            uriA0D2 = AbstractC44812L6r.A0D(str);
            numValueOf = null;
            if (uriA0D2 != null && uriA0D2.getHost() != null) {
                iIntValue = num3.intValue();
                if (iIntValue != 1) {
                    i = R.string._name_removed__res_0x7f14018c;
                } else if (iIntValue == 3) {
                    i = R.string._name_removed__res_0x7f14018a;
                } else if (iIntValue == 5) {
                    i = R.string._name_removed__res_0x7f14018b;
                }
                numValueOf = Integer.valueOf(i);
            }
            fbImageView4 = this.A0M;
            if (fbImageView4 != null) {
                fbImageView4.setContentDescription(numValueOf == null ? "" : AbstractC93744aC.A0k(getResources(), numValueOf.intValue()));
            }
            FbTextView fbTextView3 = this.A0L;
            CharSequence text = fbTextView3 == null ? fbTextView3.getText() : null;
            FbImageView fbImageView52 = this.A0M;
            CharSequence contentDescription = fbImageView52 == null ? fbImageView52.getContentDescription() : null;
            FbTextView fbTextView22 = this.A0K;
            String strA002 = StringLocaleUtil.A00("%s, %s, %s", text, contentDescription, fbTextView22 != null ? fbTextView22.getText() : null);
            view = this.A04;
            if (view != null) {
                view.setContentDescription(strA002);
            }
        }
        InterfaceC50550OYb interfaceC50550OYb2 = this.A0C;
        if (interfaceC50550OYb2 != null && (lvkBKL2 = interfaceC50550OYb2.BKL()) != null) {
            lvkBKL2.A0N = num3;
        }
        FbUserSession fbUserSession = this.A0S;
        MW4 mw4 = this.A0A;
        if (mw4 != null) {
            GlyphButton glyphButton = this.A0E;
            C24750yX.A0K(glyphButton, C18M.A00(0));
            boolean zA1X = AbstractC165627oS.A1X(1, fbUserSession, glyphButton);
            mw4.A02 = glyphButton;
            if (!mw4.A0A) {
                C273418w.A0G(mw4.A04);
                boolean zA1X2 = C18N.A1X(C1CO.A0B("link_history", 1), 36319342969240806L);
                C0M4 c0m4 = mw4.A06.A00;
                if (zA1X2) {
                    C48010Ms1 c48010Ms1 = (C48010Ms1) c0m4.get();
                    if (mw4.A0B == zA1X) {
                        AbstractC44810L6p.A1K(C1CO.A08(), 36319342967602397L);
                        C0M4 c0m42 = c48010Ms1.A02.A00;
                        NCn nCn = (NCn) c0m42.get();
                        if (!C273418w.A0B(nCn.A00).Ac7(NCn.A00(nCn, "has_accessed_browser_history"), zA1X)) {
                            int iA08 = C18N.A08(C1CO.A08(), 36600817946138193L);
                            NCn nCn2 = (NCn) c0m42.get();
                            str2 = "times_tooltip_has_been_shown";
                            if (C273418w.A0B(nCn2.A00).Atr(NCn.A00(nCn2, "times_tooltip_has_been_shown"), zA1X ? 1 : 0) < iA08) {
                                long millis = TimeUnit.DAYS.toMillis(C18N.A0B(C1CO.A08(), 36600817946072656L));
                                NCn nCn3 = (NCn) c0m42.get();
                                str3 = "last_time_tooltip_was_shown_in_millis";
                                long jAxM = C273418w.A0B(nCn3.A00).AxM(NCn.A00(nCn3, "last_time_tooltip_was_shown_in_millis"), 0L);
                                C0M4 c0m43 = c48010Ms1.A00.A00;
                                if (C18P.A0F(c0m43) - jAxM >= millis) {
                                    C0M4 c0m44 = c48010Ms1.A01.A00;
                                    NCm nCm = (NCm) c0m44.get();
                                    if (C273418w.A0B(nCm.A00).BRj(NCm.A00(nCm, "opt_in_nux_last_seen"))) {
                                        long millis2 = TimeUnit.HOURS.toMillis(C18N.A0B(C1CO.A08(), 36600817946007119L));
                                        NCm nCm2 = (NCm) c0m44.get();
                                        if (C18P.A0F(c0m43) - C273418w.A0B(nCm2.A00).AxM(NCm.A00(nCm2, "opt_in_nux_last_seen"), 0L) >= millis2) {
                                            mw4.A03.A02(glyphButton, zA1X ? 1 : 0, mw4.A00);
                                            mw4.A0A = true;
                                            NCn nCn4 = (NCn) C273418w.A0D(mw4.A07);
                                            C0M4 c0m45 = nCn4.A00.A00;
                                            C18O.A1H(C18P.A0U(c0m45), NCn.A00(nCn4, str2), C18N.A0R(c0m45).Atr(NCn.A00(nCn4, str2), zA1X ? 1 : 0));
                                            C48c c48cA0U = C18P.A0U(c0m45);
                                            c48cA0U.CkB(NCn.A00(nCn4, str3), System.currentTimeMillis());
                                            c48cA0U.commit();
                                            C48c c48cA0U2 = C18P.A0U(c0m45);
                                            c48cA0U2.CkF(NCn.A00(nCn4, "last_nux_element_exposed"), "tooltip");
                                            c48cA0U2.commit();
                                            new C48333MzT(NOT.A00(), mw4.A08).A00(C0RG.A03);
                                            C273418w.A0G(mw4.A04);
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    c0m4.get();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    boolean z = mw4.A0B;
                    NCn nCn5 = (NCn) C273418w.A0D(mw4.A07);
                    str2 = "times_tooltip_has_been_shown";
                    int iAtr = C273418w.A0B(nCn5.A00).Atr(NCn.A00(nCn5, "times_tooltip_has_been_shown"), zA1X ? 1 : 0);
                    NCn nCn6 = (NCn) C273418w.A0D(mw4.A07);
                    str3 = "last_time_tooltip_was_shown_in_millis";
                    long jAxM2 = C273418w.A0B(nCn6.A00).AxM(NCn.A00(nCn6, "last_time_tooltip_was_shown_in_millis"), 0L);
                    NCn nCn7 = (NCn) C273418w.A0D(mw4.A07);
                    boolean zAc7 = C273418w.A0B(nCn7.A00).Ac7(NCn.A00(nCn7, "has_accessed_browser_history"), zA1X);
                    NCn nCn8 = (NCn) C273418w.A0D(mw4.A07);
                    C273418w.A0B(nCn8.A00).BGH(NCn.A00(nCn8, "last_nux_element_exposed"));
                    NCm nCm3 = (NCm) C273418w.A0D(mw4.A05);
                    int iAtr2 = C273418w.A0B(nCm3.A00).Atr(NCm.A00(nCm3, "opt_in_nux_count"), zA1X ? 1 : 0);
                    NCm nCm4 = (NCm) C273418w.A0D(mw4.A05);
                    long jAxM3 = C273418w.A0B(nCm4.A00).AxM(NCm.A00(nCm4, "opt_in_nux_last_seen"), 0L);
                    NCm nCm5 = (NCm) C273418w.A0D(mw4.A05);
                    C273418w.A0B(nCm5.A00).BGH(NCm.A00(nCm5, "opt_in_nux_last_seen_session"));
                    NCm nCm6 = (NCm) C273418w.A0D(mw4.A05);
                    C28051Cd c28051CdA00 = NCm.A00(nCm6, "opt_in_key");
                    C0M4 c0m46 = nCm6.A00.A00;
                    if (C18N.A0R(c0m46).BRj(c28051CdA00)) {
                        int iAtr3 = C18N.A0R(c0m46).Atr(NCm.A00(nCm6, "opt_in_key"), -1);
                        if (iAtr3 != -1) {
                            Boolean boolValueOf = Boolean.valueOf(iAtr3 == 1);
                            if (boolValueOf != null) {
                                num4 = boolValueOf.booleanValue() ? C0RG.A0C : C0RG.A0N;
                            }
                        }
                    } else {
                        num4 = C0RG.A00;
                    }
                    C24750yX.A0G(num4, 12);
                    if (jAxM3 > 0) {
                        boolean z2 = jCurrentTimeMillis - jAxM3 >= 360000;
                        boolean z3 = z2 && !zAc7 && C18O.A1T(((jCurrentTimeMillis - jAxM2) > 1209600000L ? 1 : ((jCurrentTimeMillis - jAxM2) == 1209600000L ? 0 : -1))) && (iAtr < 3);
                        if ((!z || num4 == C0RG.A0C || num4 == C0RG.A0N || iAtr2 >= 3) && z3) {
                        }
                    }
                }
            } else if (!mw4.A0C) {
                mw4.A03.A02(glyphButton, zA1X ? 1 : 0, mw4.A00);
                mw4.A0C = zA1X;
            }
        }
        C46911MVy c46911MVy = this.A0D;
        if (c46911MVy != null) {
            GlyphButton glyphButton2 = this.A0I;
            C24750yX.A0K(glyphButton2, C18M.A00(0));
            C24750yX.A0G(glyphButton2, 0);
            if (!c46911MVy.A0A) {
                FbUserSession fbUserSession2 = C19p.A07;
                AbstractC93754aD.A1E(c46911MVy.A05);
                C273418w.A0G(c46911MVy.A04);
                C24750yX.A0G(c46911MVy.A06, 1);
                boolean zAr9 = AbstractC47072Mbq.A00().Ar9();
                if (!c46911MVy.A0B && !zAr9) {
                    c46911MVy.A03.A02(glyphButton2, 0, c46911MVy.A00);
                    c46911MVy.A0A = true;
                    c46911MVy.A02.A06(C18N.A0G(), ZonePolicy.A03, "CALL_EXTENSION_TABS_IN_OVERFLOW_MENU_TOOLTIP_SHOWN", AbstractC93754aD.A0y("iaw_session_id", c46911MVy.A07, C18N.A17("action", "ACTION_TABS_IN_OVERFLOW_MENU_TOOLTIP_SHOWN")));
                    AbstractC47072Mbq.A00().DML();
                }
            }
        }
        if (this.A0P && this.A0O) {
            InterfaceC50561OYr interfaceC50561OYr = this.A0B;
            String stringExtra = null;
            if (interfaceC50561OYr != null && (intent = interfaceC50561OYr.getIntent()) != null) {
                stringExtra = intent.getStringExtra("xnb_custom_metadata_text_in_header");
            }
            A00(this, str, true);
            if (stringExtra == null || AbstractC18130li.A0Q(stringExtra) || (textViewA0D = ECF.A0D(this, R.id._name_removed__res_0x7f0b1116)) == null) {
                return;
            }
            textViewA0D.setText(stringExtra);
            ViewGroup viewGroup = (ViewGroup) findViewById(R.id._name_removed__res_0x7f0b1114);
            if (viewGroup != null) {
                viewGroup.setClipChildren(false);
            }
            ViewSwitcher viewSwitcher = this.A05;
            if (viewSwitcher != null) {
                viewSwitcher.setClipChildren(false);
            }
            ViewSwitcher viewSwitcher2 = this.A05;
            if (viewSwitcher2 != null) {
                viewSwitcher2.setInAnimation(getContext(), R.anim._name_removed__res_0x7f010081);
            }
            ViewSwitcher viewSwitcher3 = this.A05;
            if (viewSwitcher3 != null) {
                viewSwitcher3.setOutAnimation(getContext(), R.anim._name_removed__res_0x7f010092);
            }
            this.A0O = false;
            this.A0R.postDelayed(new O7O(this), 4000L);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-214015010);
        this.A0R.removeCallbacksAndMessages(null);
        super.onDetachedFromWindow();
        C0DX.A0C(1636634594, iA06);
    }

    public final void setProgress(int i) {
        BondiProgressBar bondiProgressBar = this.A08;
        if (bondiProgressBar != null) {
            bondiProgressBar.A00(i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BondiBrowserHeader(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A0R = AnonymousClass001.A09();
        this.A0U = AnonymousClass001.A0x();
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(AbstractC93734aB.A0B(this), 65552);
        this.A0T = interfaceC90234Iy;
        FbUserSession fbUserSession = C19p.A07;
        this.A0S = C1BN.A06(interfaceC90234Iy);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BondiBrowserHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        this.A0R = AnonymousClass001.A09();
        this.A0U = AnonymousClass001.A0x();
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(AbstractC93734aB.A0B(this), 65552);
        this.A0T = interfaceC90234Iy;
        FbUserSession fbUserSession = C19p.A07;
        this.A0S = C1BN.A06(interfaceC90234Iy);
    }
}
