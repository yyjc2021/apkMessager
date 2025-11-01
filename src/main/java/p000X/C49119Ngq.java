package p000X;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ViewSwitcher;
import com.facebook.browser.lite.chrome.container.BondiBrowserHeader;
import com.facebook.browser.lite.chrome.widgets.progressbar.BondiProgressBar;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbui.widget.glyph.GlyphButton;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.widget.FbImageView;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ngq, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49119Ngq implements OZ4 {
    public Context A00;
    public ViewStub A01;
    public InterfaceC44638Kzx A02;
    public C48210Mvz A03;
    public OZQ A04;
    public BondiBrowserHeader A05;
    public C49070Ng0 A06;
    public C47661Mm7 A07;
    public InterfaceC50561OYr A08;
    public InterfaceC50550OYb A09;
    public List A0A;
    public List A0B;
    public List A0C;
    public List A0D;
    public boolean A0E;

    public static void A00(Context context, GlyphButton glyphButton) {
        if (glyphButton != null) {
            C24750yX.A0C(context);
            glyphButton.A02(new C41601rw(context, null).A00(EnumC41571rt.A1U));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void A01(C49119Ngq c49119Ngq, boolean z) {
        List list;
        InterfaceC44638Kzx interfaceC44638Kzx;
        BondiBrowserHeader bondiBrowserHeader;
        GlyphButton glyphButton;
        BondiBrowserHeader bondiBrowserHeader2;
        GlyphButton glyphButton2;
        BondiBrowserHeader bondiBrowserHeader3;
        GlyphButton glyphButton3;
        C48210Mvz c48210Mvz = c49119Ngq.A03;
        InterfaceC44638Kzx interfaceC44638Kzx2 = c48210Mvz.A05;
        if (interfaceC44638Kzx2 != null && (bondiBrowserHeader3 = c49119Ngq.A05) != null && (glyphButton3 = bondiBrowserHeader3.A0G) != null) {
            AbstractC44815L6u.A12(bondiBrowserHeader3, glyphButton3, interfaceC44638Kzx2);
        }
        InterfaceC44638Kzx interfaceC44638Kzx3 = c48210Mvz.A06;
        if (interfaceC44638Kzx3 != null && (bondiBrowserHeader2 = c49119Ngq.A05) != null && (glyphButton2 = bondiBrowserHeader2.A0F) != null) {
            AbstractC44815L6u.A12(bondiBrowserHeader2, glyphButton2, interfaceC44638Kzx3);
        }
        if (z) {
            C48210Mvz.A00(c48210Mvz);
        }
        InterfaceC44638Kzx interfaceC44638Kzx4 = c48210Mvz.A02;
        if (interfaceC44638Kzx4 != null && (bondiBrowserHeader = c49119Ngq.A05) != null && (glyphButton = bondiBrowserHeader.A0E) != null) {
            bondiBrowserHeader.A0R.post(new OD9(interfaceC44638Kzx4, bondiBrowserHeader, glyphButton));
        }
        List list2 = c49119Ngq.A0C;
        InterfaceC44638Kzx interfaceC44638Kzx5 = null;
        if (list2 != null) {
            Iterator it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (AbstractC18130li.A0V(((InterfaceC44638Kzx) next).AkF(c49119Ngq.A00), "Copy link", true)) {
                    interfaceC44638Kzx5 = next;
                    break;
                }
            }
            interfaceC44638Kzx5 = interfaceC44638Kzx5;
        }
        InterfaceC44638Kzx interfaceC44638Kzx6 = c48210Mvz.A03;
        BondiBrowserHeader bondiBrowserHeader4 = c49119Ngq.A05;
        if (bondiBrowserHeader4 != null) {
            bondiBrowserHeader4.A06 = interfaceC44638Kzx5;
            bondiBrowserHeader4.A07 = interfaceC44638Kzx6;
        }
        List list3 = c49119Ngq.A0D;
        if (list3 == null || list2 == null || (list = c49119Ngq.A0B) == null || (interfaceC44638Kzx = c49119Ngq.A02) == null) {
            return;
        }
        InterfaceC44638Kzx c49088NgK = list3.size() == 1 ? (InterfaceC44638Kzx) C18N.A0p(list3) : new C49088NgK(interfaceC44638Kzx, c49119Ngq, list3, list2, list);
        BondiBrowserHeader bondiBrowserHeader5 = c49119Ngq.A05;
        if (bondiBrowserHeader5 != null) {
            C24750yX.A0G(c49088NgK, 0);
            GlyphButton glyphButton4 = bondiBrowserHeader5.A0I;
            if (glyphButton4 != null) {
                AbstractC44815L6u.A12(bondiBrowserHeader5, glyphButton4, c49088NgK);
            }
        }
    }

    @Override // p000X.OZ4
    public int ArS() {
        BondiBrowserHeader bondiBrowserHeader = this.A05;
        if (bondiBrowserHeader != null) {
            return bondiBrowserHeader.getHeight();
        }
        return 0;
    }

    @Override // p000X.OZ4
    public void BTl() {
        if (this.A07 != null) {
            BondiBrowserHeader bondiBrowserHeader = this.A05;
            if (bondiBrowserHeader == null) {
                return;
            }
            BondiProgressBar bondiProgressBar = bondiBrowserHeader.A08;
            if (bondiProgressBar != null) {
                bondiProgressBar.setProgress(0);
            }
            if (bondiBrowserHeader.A09 != null) {
                return;
            }
        }
        C24750yX.A0O("browserMobileConfig");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.OZ4
    public void BmZ() {
        FbTextView fbTextView;
        if (this.A07 == null) {
            C24750yX.A0O("browserMobileConfig");
            throw C0RU.createAndThrow();
        }
        BondiBrowserHeader bondiBrowserHeader = this.A05;
        if (bondiBrowserHeader != null) {
            FbTextView fbTextView2 = bondiBrowserHeader.A0L;
            if (fbTextView2 != null) {
                AbstractC36436HSr.A14(bondiBrowserHeader.getResources(), fbTextView2, R.string._name_removed__res_0x7f14005a);
            }
            AbstractC36438HSt.A1A(bondiBrowserHeader.A0L);
            GlyphButton glyphButton = bondiBrowserHeader.A0H;
            if (glyphButton == null || glyphButton.getVisibility() != 0 || (fbTextView = bondiBrowserHeader.A0L) == null) {
                return;
            }
            fbTextView.setVisibility(8);
        }
    }

    @Override // p000X.OZ4
    public void CHZ(LVK lvk) {
    }

    @Override // p000X.OZ4
    public void CRI(String str) {
        FbTextView fbTextView;
        if (this.A07 == null) {
            C24750yX.A0O("browserMobileConfig");
            throw C0RU.createAndThrow();
        }
        BondiBrowserHeader bondiBrowserHeader = this.A05;
        if (bondiBrowserHeader != null) {
            OZQ ozq = this.A04;
            if (str != null && !str.equals(bondiBrowserHeader.A0N) && (fbTextView = bondiBrowserHeader.A0K) != null) {
                fbTextView.setText(AbstractC47025Mas.A00(str));
            }
            bondiBrowserHeader.A01(ozq, C0RG.A0j, str);
            BondiProgressBar bondiProgressBar = bondiBrowserHeader.A08;
            if (bondiProgressBar != null) {
                bondiProgressBar.A02.cancel();
                bondiProgressBar.A01.cancel();
                bondiProgressBar.setProgress(0);
                bondiProgressBar.setAlpha(0.0f);
                bondiProgressBar.A00 = 0;
                bondiProgressBar.A03 = false;
            }
            bondiBrowserHeader.A0N = str;
        }
    }

    @Override // p000X.OZ4
    public void Ccp(String str) {
        LVK lvkBKL;
        FbTextView fbTextView;
        if (this.A07 == null) {
            C24750yX.A0O("browserMobileConfig");
            throw C0RU.createAndThrow();
        }
        BondiBrowserHeader bondiBrowserHeader = this.A05;
        if (bondiBrowserHeader != null) {
            if (str != null && !str.equals(bondiBrowserHeader.A0N) && (fbTextView = bondiBrowserHeader.A0K) != null) {
                fbTextView.setText(AbstractC47025Mas.A00(str));
            }
            Integer num = C0RG.A00;
            InterfaceC50550OYb interfaceC50550OYb = bondiBrowserHeader.A0C;
            if (interfaceC50550OYb != null && (lvkBKL = interfaceC50550OYb.BKL()) != null) {
                C24750yX.A0G(num, 0);
                lvkBKL.A0N = num;
            }
            bondiBrowserHeader.A0N = str;
        }
    }

    @Override // p000X.OZ4
    public void Clt() {
        A01(this, false);
    }

    @Override // p000X.OZ4
    public void CwC(boolean z, int i) {
        ValueAnimator valueAnimatorA00;
        int iA02 = AbstractC81593qX.A02(28.0f);
        BondiBrowserHeader bondiBrowserHeader = this.A05;
        if (bondiBrowserHeader != null) {
            View view = bondiBrowserHeader.A00;
            FbImageView fbImageView = bondiBrowserHeader.A0M;
            FbTextView fbTextView = bondiBrowserHeader.A0L;
            GlyphButton glyphButton = bondiBrowserHeader.A0G;
            GlyphButton glyphButton2 = bondiBrowserHeader.A0E;
            GlyphButton glyphButton3 = bondiBrowserHeader.A0I;
            Integer num = z ? C0RG.A00 : C0RG.A01;
            if (view != null) {
                C41953JsN c41953JsN = new C41953JsN(MapboxConstants.ANIMATION_DURATION_SHORT);
                C24750yX.A0G(num, 0);
                Integer num2 = C0RG.A00;
                if ((num == num2 ? num2 : C0RG.A01) != num2) {
                    i = iA02;
                }
                if (view.getHeight() != i && (valueAnimatorA00 = C41953JsN.A00(view, c41953JsN, i)) != null) {
                    C0ID.A00(valueAnimatorA00);
                }
            }
            if (fbImageView != null) {
                C41953JsN c41953JsN2 = new C41953JsN(MapboxConstants.ANIMATION_DURATION_SHORT);
                C24750yX.A0G(num, 0);
                Integer num3 = C0RG.A00;
                Integer num4 = num == num3 ? num3 : C0RG.A01;
                C24750yX.A0G(num4, 0);
                int iA022 = num4 == num3 ? AbstractC81593qX.A02(16.0f) : AbstractC81593qX.A01();
                if (fbImageView.getHeight() != iA022) {
                    int iA023 = num4 == num3 ? AbstractC81593qX.A02(16.0f) : AbstractC81593qX.A02(12.0f);
                    ValueAnimator valueAnimatorA01 = C41953JsN.A01(fbImageView, c41953JsN2, fbImageView.getHeight(), iA022, true);
                    ValueAnimator valueAnimatorA012 = C41953JsN.A01(fbImageView, c41953JsN2, fbImageView.getWidth(), iA023, false);
                    if (valueAnimatorA01 != null) {
                        C0ID.A00(valueAnimatorA01);
                    }
                    if (valueAnimatorA012 != null) {
                        C0ID.A00(valueAnimatorA012);
                    }
                }
            }
            if (fbTextView != null) {
                fbTextView.setVisibility(AbstractC165627oS.A01(z ? 1 : 0));
            }
            if (glyphButton != null) {
                glyphButton.setVisibility(AbstractC165627oS.A01(z ? 1 : 0));
            }
            if (glyphButton2 != null) {
                glyphButton2.setVisibility(AbstractC165627oS.A01(z ? 1 : 0));
            }
            if (glyphButton3 != null) {
                glyphButton3.setVisibility(z ? 0 : 8);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:133:0x03e4, code lost:
    
        if (r9.A09 == null) goto L134;
     */
    /* JADX WARN: Removed duplicated region for block: B:117:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x021a  */
    @Override // p000X.OZ4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void D3X(int i) {
        BondiBrowserHeader bondiBrowserHeader;
        boolean z;
        int i2;
        GlyphButton glyphButton;
        GlyphButton glyphButton2;
        int i3;
        ViewSwitcher viewSwitcher;
        Intent intent;
        Intent intent2;
        InterfaceC50561OYr interfaceC50561OYr;
        Intent intent3;
        View viewA04 = AbstractC44811L6q.A04(this.A01, i);
        if (!(viewA04 instanceof BondiBrowserHeader) || (bondiBrowserHeader = (BondiBrowserHeader) viewA04) == null) {
            return;
        }
        this.A05 = bondiBrowserHeader;
        InterfaceC50550OYb interfaceC50550OYb = this.A09;
        InterfaceC50561OYr interfaceC50561OYr2 = this.A08;
        boolean zA0V = C24750yX.A0V(interfaceC50550OYb, interfaceC50561OYr2);
        bondiBrowserHeader.A0C = interfaceC50550OYb;
        bondiBrowserHeader.A0B = interfaceC50561OYr2;
        C47661Mm7 c47661Mm7 = this.A07;
        if (c47661Mm7 != null) {
            OZQ ozq = this.A04;
            boolean z2 = this.A0E;
            C24750yX.A0G(C50336OMy.A00, 3);
            bondiBrowserHeader.A09 = c47661Mm7;
            boolean z3 = false;
            InterfaceC50561OYr interfaceC50561OYr3 = bondiBrowserHeader.A0B;
            Intent intent4 = interfaceC50561OYr3 != null ? interfaceC50561OYr3.getIntent() : null;
            if (z2 && intent4 != null && intent4.getBooleanExtra("xnb_enable_metadata_in_header", false) == zA0V) {
                z3 = true;
            }
            bondiBrowserHeader.A0P = z3;
            bondiBrowserHeader.A0O = z3;
            if (!z2 || (interfaceC50561OYr = bondiBrowserHeader.A0B) == null || (intent3 = interfaceC50561OYr.getIntent()) == null) {
                z = false;
                bondiBrowserHeader.A0Q = z;
                if (z) {
                    boolean z4 = bondiBrowserHeader.A0P;
                    i2 = C01932._name_removed__res_0x7f1e00ab;
                    if (z4) {
                        i2 = C01932._name_removed__res_0x7f1e00ad;
                    }
                } else {
                    i2 = C01932._name_removed__res_0x7f1e00ac;
                }
                if (bondiBrowserHeader.A09 != null) {
                    Context context = bondiBrowserHeader.getContext();
                    View.inflate(context, i2, bondiBrowserHeader);
                    bondiBrowserHeader.A00 = bondiBrowserHeader.requireViewById(R.id._name_removed__res_0x7f0b1115);
                    bondiBrowserHeader.A01 = bondiBrowserHeader.requireViewById(R.id._name_removed__res_0x7f0b0293);
                    bondiBrowserHeader.A0G = (GlyphButton) bondiBrowserHeader.requireViewById(R.id._name_removed__res_0x7f0b1118);
                    bondiBrowserHeader.A0F = (GlyphButton) bondiBrowserHeader.findViewById(R.id._name_removed__res_0x7f0b1119);
                    bondiBrowserHeader.A03 = bondiBrowserHeader.findViewById(R.id._name_removed__res_0x7f0b1113);
                    bondiBrowserHeader.A0H = (GlyphButton) bondiBrowserHeader.findViewById(R.id._name_removed__res_0x7f0b1117);
                    bondiBrowserHeader.A0E = (GlyphButton) bondiBrowserHeader.findViewById(R.id._name_removed__res_0x7f0b1110);
                    bondiBrowserHeader.A0J = AbstractC22352AkD.A0R(bondiBrowserHeader, R.id._name_removed__res_0x7f0b1111);
                    bondiBrowserHeader.A02 = bondiBrowserHeader.findViewById(R.id._name_removed__res_0x7f0b1112);
                    bondiBrowserHeader.A0I = (GlyphButton) bondiBrowserHeader.requireViewById(R.id._name_removed__res_0x7f0b111d);
                    bondiBrowserHeader.A08 = (BondiProgressBar) bondiBrowserHeader.requireViewById(R.id._name_removed__res_0x7f0b111c);
                    bondiBrowserHeader.A0L = AbstractC36435HSq.A0z(bondiBrowserHeader, R.id._name_removed__res_0x7f0b1121);
                    bondiBrowserHeader.A0M = (FbImageView) bondiBrowserHeader.requireViewById(R.id._name_removed__res_0x7f0b1120);
                    bondiBrowserHeader.A0K = AbstractC44813L6s.A0P(bondiBrowserHeader, R.id._name_removed__res_0x7f0b1122);
                    bondiBrowserHeader.A04 = bondiBrowserHeader.findViewById(R.id._name_removed__res_0x7f0b111f);
                    bondiBrowserHeader.A05 = (ViewSwitcher) bondiBrowserHeader.findViewById(R.id._name_removed__res_0x7f0b111e);
                    InterfaceC50561OYr interfaceC50561OYr4 = bondiBrowserHeader.A0B;
                    if (interfaceC50561OYr4 != null && (intent2 = interfaceC50561OYr4.getIntent()) != null) {
                        boolean zA1W = AbstractC44812L6r.A1W(intent2, "BrowserLiteIntent.IAB_UX_FEATURES_ENABLED", zA0V ? 1 : 0);
                        boolean zA1W2 = AbstractC44812L6r.A1W(intent2, "BrowserLiteIntent.EXTRA_IS_TABS_ENABLED", zA0V ? 1 : 0);
                        String strA01 = AbstractC48728NNx.A01(intent2, intent2.getStringExtra("BrowserLiteIntent.EXTRA_TRACKING_CODES"));
                        String stringExtra = intent2.getStringExtra("BrowserLiteIntent.IABLoggingExtras.IAB_SESSION_ID");
                        if (zA1W && !zA1W2) {
                            C24750yX.A0C(context);
                            boolean zA1S = AnonymousClass001.A1S(strA01);
                            if (stringExtra == null) {
                                stringExtra = "";
                            }
                            MW4 mw4 = new MW4();
                            mw4.A0B = zA1S;
                            mw4.A08 = stringExtra;
                            mw4.A01 = intent2;
                            mw4.A05 = C273318u.A00(131454);
                            mw4.A07 = C273318u.A00(131453);
                            mw4.A06 = C273318u.A00(132759);
                            C273418w c273418wA00 = C27791Ba.A00(context, 132756);
                            mw4.A04 = c273418wA00;
                            C273418w.A0G(c273418wA00);
                            mw4.A09 = C48171MvD.A00(intent2);
                            C41915Jre c41915Jre = new C41915Jre(context);
                            c41915Jre.A06(false);
                            c41915Jre.A04(EnumC39933IxG.A02);
                            c41915Jre.A05(C0RG.A01);
                            String string = context.getString(R.string._name_removed__res_0x7f14005c);
                            J6U j6u = c41915Jre.A00;
                            j6u.A07 = string;
                            j6u.A08 = context.getString(R.string._name_removed__res_0x7f14005b);
                            j6u.A03 = new OI8(mw4);
                            mw4.A03 = c41915Jre.A02(CallerContext.A0B("BondiBrowserHeader"));
                            mw4.A00 = (int) ((-1.0f) * context.getResources().getDimension(C01882._name_removed__res_0x7f19001f));
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            bondiBrowserHeader.A0A = mw4;
                        }
                    }
                    InterfaceC50561OYr interfaceC50561OYr5 = bondiBrowserHeader.A0B;
                    if (interfaceC50561OYr5 != null && (intent = interfaceC50561OYr5.getIntent()) != null) {
                        boolean zA1W3 = AbstractC44812L6r.A1W(intent, "BrowserLiteIntent.EXTRA_IS_TABS_ENABLED", zA0V ? 1 : 0);
                        boolean zA1W4 = AbstractC44812L6r.A1W(intent, "BrowserLiteIntent.EXTRA_SHOULD_SHOW_TABS_ICON_IN_HEADER", zA0V ? 1 : 0);
                        String stringExtra2 = intent.getStringExtra("BrowserLiteIntent.IABLoggingExtras.IAB_SESSION_ID");
                        boolean zA1X = C18N.A1X(AbstractC93744aC.A0L(AbstractC47559MkP.A01), 36320962173420583L);
                        if (zA1W3 && zA1W4 != zA0V && zA1X && stringExtra2 != null) {
                            String strA0Q = ((LLK) interfaceC50561OYr5).A0Q();
                            if (strA0Q != null) {
                                boolean z5 = strA0Q.isEmpty() ? false : true;
                                C24750yX.A0C(context);
                                NOT notA00 = NOT.A00();
                                C46911MVy c46911MVy = new C46911MVy();
                                c46911MVy.A0B = z5;
                                c46911MVy.A08 = "BondiBrowserHeader";
                                c46911MVy.A02 = notA00;
                                c46911MVy.A07 = stringExtra2;
                                c46911MVy.A01 = intent;
                                C41915Jre c41915Jre2 = new C41915Jre(context);
                                c41915Jre2.A06(false);
                                c41915Jre2.A04(EnumC39933IxG.A02);
                                c41915Jre2.A05(C0RG.A0N);
                                c41915Jre2.A03(R.string._name_removed__res_0x7f1401be);
                                String string2 = context.getString(R.string._name_removed__res_0x7f14005b);
                                J6U j6u2 = c41915Jre2.A00;
                                j6u2.A08 = string2;
                                j6u2.A03 = new OI9(c46911MVy);
                                c46911MVy.A03 = c41915Jre2.A02(CallerContext.A0B(c46911MVy.A08));
                                C273418w c273418wA002 = C27791Ba.A00(context, 132756);
                                c46911MVy.A04 = c273418wA002;
                                C273418w.A0G(c273418wA002);
                                c46911MVy.A09 = C48171MvD.A00(intent);
                                c46911MVy.A05 = AbstractC36436HSr.A0f(context);
                                c46911MVy.A00 = (int) ((-1.0f) * context.getResources().getDimension(C01882._name_removed__res_0x7f19001f));
                                c46911MVy.A06 = "overflow";
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                bondiBrowserHeader.A0D = c46911MVy;
                            }
                        }
                    }
                    FbTextView fbTextView = bondiBrowserHeader.A0K;
                    if (fbTextView != null) {
                        fbTextView.setEllipsize(TextUtils.TruncateAt.END);
                        Pattern pattern = AbstractC48728NNx.A01;
                        fbTextView.setTextAppearance(C01942._name_removed__res_0x7f1f0730);
                    }
                    FbTextView fbTextView2 = bondiBrowserHeader.A0L;
                    if (fbTextView2 != null) {
                        Pattern pattern2 = AbstractC48728NNx.A01;
                        fbTextView2.setTextAppearance(C01942._name_removed__res_0x7f1f072f);
                        AbstractC36436HSr.A14(bondiBrowserHeader.getResources(), fbTextView2, R.string._name_removed__res_0x7f140059);
                        fbTextView2.setVisibility(0);
                    }
                    View view = bondiBrowserHeader.A00;
                    if (view != null) {
                        C24750yX.A0C(context);
                        AbstractC44815L6u.A13(view, EnumC41571rt.A29, new C41601rw(context, null));
                    }
                    View view2 = bondiBrowserHeader.A01;
                    if (view2 != null) {
                        C24750yX.A0C(context);
                        AbstractC44815L6u.A13(view2, EnumC41571rt.A0f, new C41601rw(context, null));
                    }
                    A00(context, bondiBrowserHeader.A0G);
                    A00(context, bondiBrowserHeader.A0F);
                    FbTextView fbTextView3 = bondiBrowserHeader.A0L;
                    if (fbTextView3 != null) {
                        C24750yX.A0C(context);
                        AbstractC44815L6u.A0s(context, fbTextView3);
                    }
                    FbImageView fbImageView = bondiBrowserHeader.A0M;
                    if (fbImageView != null) {
                        C24750yX.A0C(context);
                        fbImageView.setImageTintList(ColorStateList.valueOf(new C41601rw(context, null).A00(EnumC41571rt.A1x)));
                    }
                    FbTextView fbTextView4 = bondiBrowserHeader.A0K;
                    if (fbTextView4 != null) {
                        C24750yX.A0C(context);
                        AbstractC44812L6r.A1L(fbTextView4, new C41601rw(context, null));
                    }
                    A00(context, bondiBrowserHeader.A0I);
                    View view3 = bondiBrowserHeader.A04;
                    if (view3 != null) {
                        ViewOnClickListenerC48816NbT.A00(view3, ozq, bondiBrowserHeader, 7);
                    }
                    GlyphButton glyphButton3 = bondiBrowserHeader.A0H;
                    if (glyphButton3 != null && (glyphButton = bondiBrowserHeader.A0G) != null) {
                        int i4 = C01892.fb_ic_app_facebook_circle_filled_24;
                        if (z2) {
                            i4 = C01892.fb_ic_app_facebook_circle_outline_16;
                        }
                        glyphButton3.setImageResource(i4);
                        if (bondiBrowserHeader.A09 != null) {
                            glyphButton.setVisibility(4);
                            boolean z6 = !z2;
                            GlyphButton glyphButton4 = bondiBrowserHeader.A0H;
                            if (glyphButton4 != null && (glyphButton2 = bondiBrowserHeader.A0G) != null) {
                                if (z6) {
                                    if (bondiBrowserHeader.A0P) {
                                        bondiBrowserHeader.A0R.removeCallbacksAndMessages(null);
                                        bondiBrowserHeader.A0O = false;
                                        ViewSwitcher viewSwitcher2 = bondiBrowserHeader.A05;
                                        if ((viewSwitcher2 == null || viewSwitcher2.getDisplayedChild() != 0) && (viewSwitcher = bondiBrowserHeader.A05) != null) {
                                            viewSwitcher.setDisplayedChild(0);
                                        }
                                        ViewGroup viewGroup = (ViewGroup) bondiBrowserHeader.findViewById(R.id._name_removed__res_0x7f0b1114);
                                        if (viewGroup != null) {
                                            viewGroup.setClipChildren(zA0V);
                                        }
                                        ViewSwitcher viewSwitcher3 = bondiBrowserHeader.A05;
                                        if (viewSwitcher3 != null) {
                                            viewSwitcher3.setClipChildren(zA0V);
                                        }
                                        BondiBrowserHeader.A00(bondiBrowserHeader, null, false);
                                    }
                                    glyphButton4.setVisibility(8);
                                    FbTextView fbTextView5 = bondiBrowserHeader.A0L;
                                    if (fbTextView5 != null) {
                                        fbTextView5.setVisibility(0);
                                    }
                                    i3 = C01882._name_removed__res_0x7f190043;
                                } else {
                                    glyphButton2.setVisibility(4);
                                    glyphButton4.setImageResource(C01892.fb_ic_app_facebook_circle_outline_16);
                                    glyphButton4.setVisibility(0);
                                    if (bondiBrowserHeader.A0Q) {
                                        FbTextView fbTextView6 = bondiBrowserHeader.A0L;
                                        if (fbTextView6 != null) {
                                            fbTextView6.setVisibility(8);
                                        }
                                        i3 = 2132344901;
                                    }
                                }
                                View view4 = bondiBrowserHeader.A00;
                                if (view4 != null) {
                                    ViewGroup.LayoutParams layoutParams = view4.getLayoutParams();
                                    layoutParams.height = view4.getResources().getDimensionPixelSize(i3);
                                    view4.setLayoutParams(layoutParams);
                                }
                            }
                            if (bondiBrowserHeader.A09 != null) {
                            }
                        }
                    } else if (bondiBrowserHeader.A09 != null) {
                        bondiBrowserHeader.bringToFront();
                        return;
                    }
                }
            } else {
                boolean booleanExtra = intent3.getBooleanExtra("xnb_enable_reduced_header", false);
                intent3.getBooleanExtra("watch_and_browse_is_in_watch_and_browse", false);
                if (booleanExtra) {
                    z = true;
                    bondiBrowserHeader.A0Q = z;
                    if (z) {
                    }
                    if (bondiBrowserHeader.A09 != null) {
                    }
                }
            }
        }
        C24750yX.A0O("browserMobileConfig");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.OZ4
    public void D3d(int i) {
    }

    @Override // p000X.OZ4
    public void DJd(String str, Integer num) {
        if (this.A07 == null) {
            C24750yX.A0O("browserMobileConfig");
            throw C0RU.createAndThrow();
        }
        BondiBrowserHeader bondiBrowserHeader = this.A05;
        if (bondiBrowserHeader != null) {
            bondiBrowserHeader.A01(this.A04, num, str);
        }
    }

    @Override // p000X.OZ4
    public void setProgress(int i) {
        if (this.A07 == null) {
            C24750yX.A0O("browserMobileConfig");
            throw C0RU.createAndThrow();
        }
        BondiBrowserHeader bondiBrowserHeader = this.A05;
        if (bondiBrowserHeader != null) {
            bondiBrowserHeader.setProgress(i);
        }
    }
}
