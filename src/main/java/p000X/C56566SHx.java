package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.animation.AnimationUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.widget.text.SimpleVariableTextLayoutView;
import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

/* renamed from: X.SHx */
/* loaded from: classes11.dex */
public final class C56566SHx extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;
    public C89744Gn A01;
    public C52052Sj A02;
    public C52052Sj A03;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A04;

    public C56566SHx() {
        super("AudioComponent");
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C56567SHy();
    }

    @Override // p000X.AbstractC63432tz
    public Object A0o(C52052Sj c52052Sj, Object obj, Object[] objArr) {
        String str;
        int i = c52052Sj.A02;
        if (i == -1629033042) {
            C41681s6 c41681s6 = c52052Sj.A00;
            double d = ((C206499qp) obj).A00;
            AtomicReference atomicReference = ((C56567SHy) c41681s6.A0I().A00()).A00;
            C24750yX.A0G(atomicReference, 1);
            C56629SMl c56629SMl = (C56629SMl) atomicReference.get();
            if (c56629SMl != null) {
                c56629SMl.A0E(d);
            }
        } else if (i == 1399940525) {
            C41681s6 c41681s62 = c52052Sj.A00;
            C4BA c4ba = c52052Sj.A01;
            Integer num = ((C206469qm) obj).A00;
            FbUserSession fbUserSession = ((C56566SHx) c4ba).A00;
            AtomicReference atomicReference2 = ((C56567SHy) c41681s62.A0I().A00()).A00;
            int iA04 = AbstractC93754aD.A04(fbUserSession, atomicReference2, 1);
            C56629SMl c56629SMl2 = (C56629SMl) atomicReference2.get();
            if (c56629SMl2 != null && num != null) {
                int iIntValue = num.intValue();
                if (iIntValue == 0) {
                    Integer num2 = c56629SMl2.A0T;
                    Integer num3 = C0RG.A01;
                    if (num2 == num3 || num2 == C0RG.A0C) {
                        C273418w.A0G(c56629SMl2.A0G);
                        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) C273418w.A0D(c56629SMl2.A0G);
                        C28051Cd c28051Cd = C56629SMl.A0h;
                        boolean zAc7 = fbSharedPreferences.Ac7(c28051Cd, true);
                        if (zAc7) {
                            C18N.A1I(C273418w.A0A(c56629SMl2.A0G), c28051Cd, false);
                        }
                        c56629SMl2.A0a = zAc7;
                        c56629SMl2.A0c = true;
                        c56629SMl2.A0T = num3;
                        c56629SMl2.A03 = AbstractC56226RyZ.A00(c56629SMl2, c56629SMl2.A0S.getMeasuredWidth());
                        UAL ual = (UAL) C273418w.A0D(c56629SMl2.A0E);
                        AbstractC56277RzT abstractC56277RzT = c56629SMl2.A0R;
                        if (abstractC56277RzT == null) {
                            str = "frameCallback";
                        } else {
                            ual.Chy(abstractC56277RzT);
                            c56629SMl2.A09.setVisibility(0);
                            C56629SMl.A03(c56629SMl2);
                            c56629SMl2.A0K.setTextColor(c56629SMl2.A05);
                            C113475Ty c113475Ty = c56629SMl2.A0O;
                            if (c113475Ty == null) {
                                str = "timerSpring";
                            } else {
                                c113475Ty.A06((c56629SMl2.A0S.getTop() - c56629SMl2.A0B.getHeight()) / 2.0f);
                                c113475Ty.A02();
                                C113475Ty c113475Ty2 = c56629SMl2.A0N;
                                if (c113475Ty2 == null) {
                                    str = "timerSizeSpring";
                                } else {
                                    AbstractC56224RyX.A1E(c113475Ty2);
                                    C113475Ty c113475Ty3 = c56629SMl2.A0L;
                                    str = "recordButtonSpring";
                                    if (c113475Ty3 != null) {
                                        c113475Ty3.A02();
                                        c113475Ty3.A07(0.8d);
                                        return null;
                                    }
                                }
                            }
                        }
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                } else if (iIntValue == iA04) {
                    Integer num4 = c56629SMl2.A0T;
                    if (num4 == C0RG.A0C) {
                        c56629SMl2.A0T = C0RG.A0Y;
                        C56629SMl.A04(c56629SMl2);
                        return null;
                    }
                    if (num4 == C0RG.A01) {
                        c56629SMl2.A0T = C0RG.A0N;
                        c56629SMl2.A0S.A09("");
                        C56629SMl.A05(c56629SMl2);
                        AbstractC49542Gf.A07(c56629SMl2, c56629SMl2.A0V);
                        return null;
                    }
                } else if (iIntValue == 3) {
                    C56629SMl.A06(c56629SMl2);
                    C56629SMl.A08(c56629SMl2);
                    FbTextView fbTextView = c56629SMl2.A0J;
                    C56629SMl.A01(fbTextView, c56629SMl2, 0);
                    FbTextView fbTextView2 = c56629SMl2.A0K;
                    C56629SMl.A01(fbTextView2, c56629SMl2, 0);
                    int i2 = c56629SMl2.A04;
                    fbTextView.setTextColor(i2);
                    fbTextView2.setTextColor(i2);
                    c56629SMl2.A0E(0.0d);
                    c56629SMl2.A09.setVisibility(8);
                    if (c56629SMl2.A0T == C0RG.A0j) {
                        FbTextView fbTextView3 = c56629SMl2.A0J;
                        fbTextView3.setText(c56629SMl2.A0X);
                        fbTextView3.setContentDescription(c56629SMl2.A0W);
                        c56629SMl2.A0B.setVisibility(4);
                        fbTextView3.setVisibility(0);
                    }
                    str = "recordButtonSpring";
                    switch (c56629SMl2.A0T.intValue()) {
                        case 0:
                        case 2:
                        case 4:
                        case 6:
                            C113475Ty c113475Ty4 = c56629SMl2.A0L;
                            if (c113475Ty4 != null) {
                                c113475Ty4.A06(1.2d);
                                c113475Ty4.A02();
                                C113475Ty c113475Ty5 = c56629SMl2.A0L;
                                if (c113475Ty5 != null) {
                                    c113475Ty5.A07(1.0d);
                                    c56629SMl2.A0T = C0RG.A00;
                                    return null;
                                }
                            }
                            C24750yX.A0O(str);
                            throw C0RU.createAndThrow();
                        case 1:
                        case 3:
                        case 5:
                            C113475Ty c113475Ty6 = c56629SMl2.A0L;
                            if (c113475Ty6 != null) {
                                c113475Ty6.A06(1.0d);
                                c113475Ty6.A02();
                                c56629SMl2.A0T = C0RG.A00;
                                return null;
                            }
                            C24750yX.A0O(str);
                            throw C0RU.createAndThrow();
                        default:
                            throw C18N.A16();
                    }
                }
            }
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public void A0q(C41681s6 c41681s6, C44501xT c44501xT) {
        C52052Sj c52052Sj = this.A02;
        if (c52052Sj != null) {
            c52052Sj.A00 = c41681s6;
            c52052Sj.A01 = this;
            c44501xT.A02(c52052Sj);
        }
        C52052Sj c52052Sj2 = this.A03;
        if (c52052Sj2 != null) {
            c52052Sj2.A00 = c41681s6;
            c52052Sj2.A01 = this;
            c44501xT.A02(c52052Sj2);
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0s(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C56629SMl c56629SMl = (C56629SMl) obj;
        C24750yX.A0I(c41681s6, c56629SMl);
        C1GB c1gb = c41681s6.A02;
        c56629SMl.A0I = c1gb == null ? null : ((C56566SHx) c1gb).A01;
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C56567SHy c56567SHy = (C56567SHy) c41681s6.A0I().A00();
        C56629SMl c56629SMl = (C56629SMl) obj;
        boolean z = this.A04;
        AtomicReference atomicReference = c56567SHy.A00;
        C18P.A1J(c56629SMl, atomicReference);
        atomicReference.set(c56629SMl);
        c56629SMl.A0b = z;
    }

    @Override // p000X.AbstractC63432tz
    public void A0u(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C56629SMl c56629SMl = (C56629SMl) obj;
        C24750yX.A0G(c56629SMl, 1);
        c56629SMl.A0I = null;
    }

    @Override // p000X.AbstractC63432tz
    public void A0v(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        AtomicReference atomicReference = ((C56567SHy) c41681s6.A0I().A00()).A00;
        C24750yX.A0G(atomicReference, 2);
        atomicReference.set(null);
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        ((C56567SHy) abstractC64162vT).A00 = new AtomicReference();
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x001c, code lost:
    
        if (r1.equals(r0) == false) goto L31;
     */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                C56566SHx c56566SHx = (C56566SHx) c1gb;
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = c56566SHx.A00;
                if (fbUserSession == null) {
                    if (fbUserSession2 != null) {
                        return false;
                    }
                }
                if (this.A04 != c56566SHx.A04) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.C1GB
    public EnumC472725y getMountType() {
        return EnumC472725y.VIEW;
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        String str;
        C24750yX.A0G(context, 0);
        C56629SMl c56629SMl = new C56629SMl(context);
        c56629SMl.A0F = C273518x.A00(131160);
        c56629SMl.A0E = C273518x.A00(114689);
        c56629SMl.A0H = C273318u.A00(49282);
        c56629SMl.A0G = C18N.A0L();
        c56629SMl.A0T = C0RG.A00;
        c56629SMl.A0g = new float[2];
        Resources resources = c56629SMl.getResources();
        c56629SMl.A02 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190051);
        c56629SMl.A01 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190050);
        c56629SMl.A0D(C01932._name_removed__res_0x7f1e0082);
        FbTextView fbTextView = (FbTextView) AbstractC07540Bh.A02(c56629SMl, R.id._name_removed__res_0x7f0b0174);
        c56629SMl.A0J = fbTextView;
        FbTextView fbTextView2 = (FbTextView) AbstractC07540Bh.A02(c56629SMl, R.id._name_removed__res_0x7f0b018a);
        c56629SMl.A0K = fbTextView2;
        c56629SMl.A0B = AbstractC07540Bh.A02(c56629SMl, R.id._name_removed__res_0x7f0b0189);
        SimpleVariableTextLayoutView simpleVariableTextLayoutView = (SimpleVariableTextLayoutView) AbstractC07540Bh.A02(c56629SMl, R.id._name_removed__res_0x7f0b0171);
        c56629SMl.A0S = simpleVariableTextLayoutView;
        c56629SMl.A0C = AbstractC07540Bh.A02(c56629SMl, R.id._name_removed__res_0x7f0b0187);
        c56629SMl.A0A = AbstractC07540Bh.A02(c56629SMl, R.id._name_removed__res_0x7f0b12ca);
        c56629SMl.A09 = AbstractC07540Bh.A02(c56629SMl, R.id._name_removed__res_0x7f0b018c);
        simpleVariableTextLayoutView.setOnTouchListener(new TXy(c56629SMl, 2));
        C2KC.A01(simpleVariableTextLayoutView, C0RG.A01);
        c56629SMl.A0R = new C56620SLv(c56629SMl, 2);
        c56629SMl.A0Y = context.getString(2132018790);
        c56629SMl.A0V = context.getString(2132018791);
        c56629SMl.A0Z = context.getString(2132018771);
        c56629SMl.A0X = context.getString(2132018795);
        c56629SMl.A0W = context.getString(2132018796);
        c56629SMl.A0U = context.getString(2132018794);
        c56629SMl.A05 = context.getColor(C01872._name_removed__res_0x7f180039);
        c56629SMl.A06 = -1;
        c56629SMl.A04 = context.getColor(C01872._name_removed__res_0x7f1802a6);
        FbUserSession fbUserSessionA08 = C1BN.A08(AbstractC272018e.A07(context, 65552));
        c56629SMl.A0M = C56629SMl.A00(c56629SMl);
        c56629SMl.A0Q = C56629SMl.A00(c56629SMl);
        c56629SMl.A0L = C56629SMl.A00(c56629SMl);
        c56629SMl.A0P = C56629SMl.A00(c56629SMl);
        c56629SMl.A0O = C56629SMl.A00(c56629SMl);
        c56629SMl.A0N = C56629SMl.A00(c56629SMl);
        C113475Ty c113475Ty = c56629SMl.A0M;
        if (c113475Ty == null) {
            str = "redSpring";
        } else {
            c113475Ty.A0A(new SLT(c56629SMl));
            C113475Ty c113475Ty2 = c56629SMl.A0Q;
            if (c113475Ty2 != null) {
                c113475Ty2.A0A(new SLW(c56629SMl));
                C113475Ty c113475Ty3 = c56629SMl.A0L;
                String str2 = "recordButtonSpring";
                if (c113475Ty3 != null) {
                    c113475Ty3.A0A(new SLY(fbUserSessionA08, c56629SMl));
                    C113475Ty c113475Ty4 = c56629SMl.A0P;
                    if (c113475Ty4 == null) {
                        str2 = "volumeIndicatorSpring";
                    } else {
                        c113475Ty4.A0A(new SLV(c56629SMl));
                        C113475Ty c113475Ty5 = c56629SMl.A0O;
                        if (c113475Ty5 == null) {
                            str2 = "timerSpring";
                        } else {
                            c113475Ty5.A0A(new SLd(c56629SMl));
                            C113475Ty c113475Ty6 = c56629SMl.A0N;
                            str = "timerSizeSpring";
                            if (c113475Ty6 != null) {
                                c113475Ty6.A0A(new SLU(c56629SMl));
                                C113475Ty c113475Ty7 = c56629SMl.A0N;
                                if (c113475Ty7 != null) {
                                    AbstractC56224RyX.A1E(c113475Ty7);
                                    C113475Ty c113475Ty8 = c56629SMl.A0L;
                                    if (c113475Ty8 != null) {
                                        c113475Ty8.A03();
                                        c113475Ty8.A02();
                                        c56629SMl.A0D = AnimationUtils.loadAnimation(c56629SMl.getContext(), android.R.anim.fade_in);
                                        C56629SMl.A01(fbTextView2, c56629SMl, 0);
                                        C56629SMl.A01(fbTextView, c56629SMl, 0);
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        return c56629SMl;
                                    }
                                }
                            }
                        }
                    }
                }
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            }
            str = "whiteSpring";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
