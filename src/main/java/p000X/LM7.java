package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.fbui.widget.layout.SegmentedLinearLayout;
import com.facebook.messaging.business.informationidentify.model.PIIQuestion;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.FbImageView;
import com.facebook.widget.text.BetterEditTextView;
import com.facebook.widget.text.BetterTextView;
import com.google.android.material.textfield.TextInputLayout;
import com.google.common.collect.ImmutableList;
import java.util.HashMap;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LM7 extends C4K7 {
    public int A00;
    public int A01;
    public C58462jc A02;
    public C48342Mzd A03;
    public ImmutableList A04;
    public String A05;
    public boolean A09 = false;
    public final C47181Mdo A0B = (C47181Mdo) AbstractC272018e.A05(132709);
    public HashMap A07 = AnonymousClass001.A0w();
    public HashMap A06 = AnonymousClass001.A0w();
    public boolean A08 = false;
    public final C0M4 A0A = C271918d.A00(132705);

    public static void A00(View view, C0M4 c0m4, int i) {
        SegmentedLinearLayout segmentedLinearLayout = (SegmentedLinearLayout) view.findViewById(i);
        if (segmentedLinearLayout != null) {
            segmentedLinearLayout.A0I(new ColorDrawable(((MigColorScheme) c0m4.get()).Aw9()));
        }
    }

    public static void A01(View view, MigColorScheme migColorScheme, int i) {
        SegmentedLinearLayout segmentedLinearLayout = (SegmentedLinearLayout) view.findViewById(i);
        if (segmentedLinearLayout != null) {
            segmentedLinearLayout.A0I(new ColorDrawable(migColorScheme.Aw9()));
        }
    }

    public static void A02(TextView textView, C0M4 c0m4) {
        textView.setTextColor(((MigColorScheme) c0m4.get()).B7S());
        textView.setHintTextColor(((MigColorScheme) c0m4.get()).BCT());
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:80:? A[RETURN, SYNTHETIC] */
    @Override // p000X.C4K7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0E(C44C c44c) {
        String str;
        String strA17;
        HashMap map = this.A06;
        boolean z = c44c instanceof LMD;
        if (z) {
            LMD lmd = (LMD) c44c;
            str = lmd.A0A.A02;
            if (str != null && map.get(str) != null && (strA17 = AbstractC93734aB.A17(str, map)) != null) {
                lmd.A0D.A04();
                lmd.A0A(false, strA17);
            }
        } else {
            if (!(c44c instanceof LMB)) {
                if (c44c instanceof LMC) {
                    LMC lmc = (LMC) c44c;
                    str = lmc.A07.A02;
                    if (str != null && map.get(str) != null) {
                        lmc.A0B((HashMap) map.get(str));
                    }
                }
                if (this.A08) {
                    return;
                }
                if (z) {
                    ((LMD) c44c).A0B(true);
                    return;
                } else if (c44c instanceof LMB) {
                    ((LMB) c44c).A0C(true);
                    return;
                } else {
                    if (c44c instanceof LMC) {
                        ((LMC) c44c).A0C(true);
                        return;
                    }
                    return;
                }
            }
            LMB lmb = (LMB) c44c;
            str = lmb.A03.A02;
            if (str != null && map.get(str) != null) {
                lmb.A0B((HashMap) map.get(str));
            }
        }
        map.remove(str);
        if (this.A08) {
        }
    }

    @Override // p000X.C4K7
    public void A0H(C44C c44c) {
        HashMap map;
        String str;
        HashMap mapA0A;
        if (c44c instanceof LMD) {
            LMD lmd = (LMD) c44c;
            map = this.A07;
            if (!lmd.A0B(false)) {
                return;
            }
            str = lmd.A0A.A02;
            mapA0A = AnonymousClass001.A0w();
            mapA0A.put("type", "text");
            AbstractC93744aC.A1M(lmd.A0D.getText(), "text", mapA0A);
        } else if (c44c instanceof LMB) {
            LMB lmb = (LMB) c44c;
            map = this.A07;
            if (!lmb.A0C(false)) {
                return;
            }
            str = lmb.A03.A02;
            mapA0A = lmb.A0A();
        } else {
            if (!(c44c instanceof LMC)) {
                return;
            }
            LMC lmc = (LMC) c44c;
            map = this.A07;
            if (!lmc.A0C(false)) {
                return;
            }
            str = lmc.A07.A02;
            mapA0A = lmc.A0A();
        }
        map.put(str, mapA0A);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C4K7
    public void Bro(C44C c44c, int i) {
        BetterEditTextView betterEditTextView;
        TextWatcher c48783Nav;
        int i2;
        if (this.A09) {
            if (i == 0) {
                LME lme = (LME) c44c;
                String str = this.A05;
                C58462jc c58462jc = this.A02;
                int i3 = this.A00;
                int i4 = this.A01;
                if (str == null || c58462jc == null) {
                    return;
                }
                if (!TextUtils.isEmpty(str)) {
                    BetterTextView betterTextView = lme.A05;
                    AbstractC22355AkG.A16(betterTextView, ECF.A0v(lme.A03));
                    betterTextView.setText(str);
                    betterTextView.setVisibility(0);
                }
                String strA0n = c58462jc.A0n();
                boolean zIsEmpty = TextUtils.isEmpty(strA0n);
                FbDraweeView fbDraweeView = lme.A02;
                if (zIsEmpty) {
                    i2 = 4;
                } else {
                    Uri uriA04 = null;
                    try {
                        uriA04 = C0C4.A04(strA0n);
                    } catch (SecurityException | UnsupportedOperationException unused) {
                    }
                    fbDraweeView.A08(uriA04, LME.A07);
                    i2 = 0;
                }
                fbDraweeView.setVisibility(i2);
                C0M4 c0m4 = lme.A04;
                if (((C48174MvI) c0m4.get()).A00) {
                    View view = lme.A0I;
                    LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id._name_removed__res_0x7f0b0343);
                    View viewFindViewById = view.findViewById(R.id._name_removed__res_0x7f0b06e4);
                    View viewFindViewById2 = view.findViewById(R.id._name_removed__res_0x7f0b114c);
                    if (viewFindViewById != null) {
                        Resources resources = lme.A01;
                        viewFindViewById.setPadding(resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190066), 0, resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190066), 0);
                    }
                    if (viewFindViewById2 != null) {
                        viewFindViewById2.setVisibility(0);
                    }
                    if (linearLayout != null) {
                        linearLayout.setOrientation(0);
                    }
                    FbDraweeView fbDraweeView2 = lme.A02;
                    if (fbDraweeView2 != null && fbDraweeView2.getLayoutParams() != null) {
                        ViewGroup.LayoutParams layoutParams = fbDraweeView2.getLayoutParams();
                        Resources resources2 = lme.A01;
                        layoutParams.height = resources2.getDimensionPixelSize(C01882._name_removed__res_0x7f190015);
                        fbDraweeView2.getLayoutParams().width = resources2.getDimensionPixelSize(C01882._name_removed__res_0x7f190015);
                    }
                    BetterTextView betterTextView2 = lme.A05;
                    if (betterTextView2 != null) {
                        betterTextView2.setSingleLine(true);
                        Resources resources3 = lme.A01;
                        betterTextView2.setTextSize(resources3.getDimensionPixelSize(C01882._name_removed__res_0x7f190151));
                        betterTextView2.setPadding(resources3.getDimensionPixelSize(C01882._name_removed__res_0x7f19000d), resources3.getDimensionPixelSize(C01882._name_removed__res_0x7f190004), 0, 0);
                    }
                    if (((C48174MvI) c0m4.get()).A05) {
                        BetterTextView betterTextView3 = lme.A06;
                        if (betterTextView3 != null) {
                            betterTextView3.setTextColor(-7829368);
                            betterTextView3.setText(AbstractC36437HSs.A0S(view).getString(2132030508, AbstractC44813L6s.A1b(i3 + 1, i4)));
                            betterTextView3.setVisibility(0);
                        }
                        BetterTextView betterTextView4 = lme.A05;
                        if (betterTextView4 != null) {
                            Resources resources4 = lme.A01;
                            betterTextView4.setPadding(resources4.getDimensionPixelSize(C01882._name_removed__res_0x7f19000d), resources4.getDimensionPixelSize(C01882._name_removed__res_0x7f19002f), 0, 0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            i--;
        }
        ImmutableList immutableList = this.A04;
        if (immutableList != null) {
            PIIQuestion pIIQuestion = (PIIQuestion) immutableList.get(i);
            switch (c44c.A01) {
                case 0:
                case 2:
                case 3:
                case 4:
                case 5:
                    LMD lmd = (LMD) c44c;
                    lmd.A0A = pIIQuestion;
                    boolean zIsEmpty2 = TextUtils.isEmpty(pIIQuestion.A07);
                    int i5 = 8;
                    BetterTextView betterTextView5 = lmd.A0F;
                    if (zIsEmpty2) {
                        betterTextView5.setVisibility(8);
                    } else {
                        betterTextView5.setText(lmd.A0A.A07);
                        betterTextView5.setVisibility(0);
                    }
                    boolean zIsEmpty3 = TextUtils.isEmpty(lmd.A0A.A06);
                    BetterTextView betterTextView6 = lmd.A0E;
                    if (zIsEmpty3) {
                        betterTextView6.setVisibility(8);
                    } else {
                        betterTextView6.setText(lmd.A0A.A06);
                        betterTextView6.setVisibility(0);
                    }
                    if (!TextUtils.isEmpty(lmd.A0A.A05)) {
                        lmd.A0D.setHint(lmd.A0A.A05);
                    }
                    if (TextUtils.isEmpty(lmd.A0A.A04) || !Boolean.parseBoolean(lmd.A0A.A04)) {
                        lmd.A0C.setVisibility(8);
                    } else {
                        ((JW6) lmd.A08.get()).A00(lmd.A0C, lmd.A0D);
                    }
                    Integer num = lmd.A0A.A00;
                    if (num != null) {
                        lmd.A0D.setHint(TI3.A00(num));
                    }
                    Integer num2 = lmd.A0A.A01;
                    if (num2 != null) {
                        int iIntValue = num2.intValue();
                        if (iIntValue != 5) {
                            if (iIntValue == 6) {
                                LMD.A01(lmd, 3);
                                betterEditTextView = lmd.A0D;
                                i5 = 9;
                            } else if (iIntValue == 2) {
                                LMD.A01(lmd, 32);
                                FbUserSession fbUserSession = lmd.A02;
                                betterEditTextView = lmd.A0D;
                                c48783Nav = new C48776Nao(fbUserSession, lmd, 1);
                            } else if (iIntValue != 3) {
                                betterEditTextView = lmd.A0D;
                            } else {
                                LMD.A01(lmd, 2);
                                FbUserSession fbUserSession2 = lmd.A02;
                                Integer num3 = lmd.A0A.A00;
                                if (num3 == null) {
                                    num3 = C0RG.A0C;
                                }
                                betterEditTextView = lmd.A0D;
                                c48783Nav = new C48777Nap(0, num3, fbUserSession2, lmd);
                            }
                            c48783Nav = new C48778Naq(lmd, i5);
                        } else {
                            LMD.A01(lmd, 2);
                            FbUserSession fbUserSession3 = lmd.A02;
                            String str2 = lmd.A0A.A03;
                            int i6 = (str2 == null || Integer.parseInt(str2) <= 0) ? 30 : Integer.parseInt(str2);
                            betterEditTextView = lmd.A0D;
                            c48783Nav = new C48783Nav(fbUserSession3, lmd, i6);
                        }
                        betterEditTextView.addTextChangedListener(c48783Nav);
                    }
                    lmd.A09 = this.A03;
                    return;
                case 1:
                    LMB lmb = (LMB) c44c;
                    lmb.A03 = pIIQuestion;
                    boolean zIsEmpty4 = TextUtils.isEmpty(pIIQuestion.A07);
                    BetterTextView betterTextView7 = lmb.A0C;
                    if (zIsEmpty4) {
                        betterTextView7.setVisibility(8);
                    } else {
                        betterTextView7.setText(lmb.A03.A07);
                        betterTextView7.setVisibility(0);
                    }
                    boolean zIsEmpty5 = TextUtils.isEmpty(lmb.A03.A06);
                    BetterTextView betterTextView8 = lmb.A0B;
                    if (zIsEmpty5) {
                        betterTextView8.setVisibility(8);
                    } else {
                        betterTextView8.setText(lmb.A03.A06);
                        betterTextView8.setVisibility(0);
                    }
                    lmb.A09.setHint(2132030498);
                    if (lmb.A04.A03) {
                        lmb.A0A.setRawInputType(2);
                    }
                    lmb.A02 = this.A03;
                    return;
                case 6:
                    LMC lmc = (LMC) c44c;
                    lmc.A07 = pIIQuestion;
                    boolean zIsEmpty6 = TextUtils.isEmpty(pIIQuestion.A07);
                    BetterTextView betterTextView9 = lmc.A0F;
                    if (zIsEmpty6) {
                        betterTextView9.setVisibility(8);
                    } else {
                        betterTextView9.setText(lmc.A07.A07);
                        betterTextView9.setVisibility(0);
                    }
                    boolean zIsEmpty7 = TextUtils.isEmpty(lmc.A07.A06);
                    BetterTextView betterTextView10 = lmc.A0E;
                    if (zIsEmpty7) {
                        betterTextView10.setVisibility(8);
                    } else {
                        betterTextView10.setText(lmc.A07.A06);
                        betterTextView10.setVisibility(0);
                    }
                    if (!TextUtils.isEmpty(lmc.A07.A04) && Boolean.parseBoolean(lmc.A07.A04) && ((C48174MvI) lmc.A04.get()).A02) {
                        ((JW6) lmc.A05.get()).A00(lmc.A08, lmc.A0A);
                    } else {
                        lmc.A08.setVisibility(8);
                    }
                    if (((C48174MvI) lmc.A04.get()).A03) {
                        lmc.A0A.setRawInputType(2);
                        lmc.A09.setRawInputType(2);
                        lmc.A0B.setRawInputType(2);
                        lmc.A0D.setRawInputType(2);
                    }
                    lmc.A06 = this.A03;
                    return;
                default:
                    throw AnonymousClass001.A0P("Unsupported result view type");
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C4K7
    public C44C Byn(ViewGroup viewGroup, int i) {
        LMD lmd;
        FbUserSession fbUserSessionA06 = C1BN.A06(C18Q.A09());
        try {
            switch (i) {
                case 0:
                case 2:
                case 3:
                case 4:
                case 5:
                    Context context = viewGroup.getContext();
                    View viewInflate = LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e064d, viewGroup, false);
                    AbstractC272018e.A0F((C4MP) AbstractC272018e.A05(726));
                    LMD lmd2 = new LMD(viewInflate);
                    lmd2.A0H = true;
                    lmd2.A04 = C271818c.A00(16469);
                    lmd2.A08 = C271918d.A00(115392);
                    lmd2.A07 = C271918d.A00(132705);
                    lmd2.A06 = C271818c.A00(16710);
                    lmd2.A02 = fbUserSessionA06;
                    lmd2.A00 = context;
                    lmd2.A05 = AbstractC36437HSs.A0i(context);
                    lmd2.A01 = viewInflate.getContext();
                    lmd2.A0F = (BetterTextView) viewInflate.findViewById(R.id._name_removed__res_0x7f0b1174);
                    lmd2.A0E = (BetterTextView) viewInflate.findViewById(R.id._name_removed__res_0x7f0b1173);
                    lmd2.A0D = (BetterEditTextView) viewInflate.findViewById(R.id._name_removed__res_0x7f0b116a);
                    lmd2.A0G = (TextInputLayout) viewInflate.findViewById(R.id._name_removed__res_0x7f0b1697);
                    lmd2.A0C = (FbImageView) viewInflate.findViewById(R.id._name_removed__res_0x7f0b1166);
                    lmd2.A03 = (SegmentedLinearLayout) viewInflate.findViewById(R.id._name_removed__res_0x7f0b1172);
                    lmd2.A0B = (FbImageView) viewInflate.findViewById(R.id._name_removed__res_0x7f0b1165);
                    BetterTextView betterTextView = lmd2.A0F;
                    C0M4 c0m4 = lmd2.A05;
                    AbstractC22355AkG.A16(betterTextView, ECF.A0v(c0m4));
                    ECG.A1B(lmd2.A0E, ECF.A0v(c0m4));
                    A02(lmd2.A0D, c0m4);
                    lmd2.A0C.setColorFilter(ECF.A0v(c0m4).B7P());
                    SegmentedLinearLayout segmentedLinearLayout = lmd2.A03;
                    lmd = lmd2;
                    if (segmentedLinearLayout != null) {
                        segmentedLinearLayout.A0I(new ColorDrawable(ECF.A0v(c0m4).Aw9()));
                        lmd = lmd2;
                        break;
                    }
                    break;
                case 1:
                    View viewInflate2 = ECH.A06(viewGroup).inflate(C01932._name_removed__res_0x7f1e0647, viewGroup, false);
                    AbstractC272018e.A05(164256);
                    LMB lmb = new LMB(viewInflate2);
                    lmb.A01 = fbUserSessionA06;
                    lmb.A00 = viewInflate2.getResources();
                    Context context2 = viewInflate2.getContext();
                    lmb.A05 = (MigColorScheme) AbstractC272018e.A07(context2, 66203);
                    lmb.A04 = (C48174MvI) AbstractC272018e.A07(context2, 132705);
                    lmb.A0C = (BetterTextView) viewInflate2.findViewById(R.id._name_removed__res_0x7f0b1155);
                    lmb.A0B = (BetterTextView) viewInflate2.findViewById(R.id._name_removed__res_0x7f0b1154);
                    BetterEditTextView betterEditTextView = (BetterEditTextView) viewInflate2.findViewById(R.id._name_removed__res_0x7f0b1152);
                    lmb.A08 = betterEditTextView;
                    betterEditTextView.setFilters(new InputFilter[]{new InputFilter.LengthFilter(80)});
                    BetterEditTextView betterEditTextView2 = (BetterEditTextView) viewInflate2.findViewById(R.id._name_removed__res_0x7f0b1153);
                    lmb.A07 = betterEditTextView2;
                    betterEditTextView2.setFilters(new InputFilter[]{new InputFilter.LengthFilter(80)});
                    lmb.A06 = (BetterEditTextView) viewInflate2.findViewById(R.id._name_removed__res_0x7f0b115a);
                    lmb.A09 = (BetterEditTextView) viewInflate2.findViewById(R.id._name_removed__res_0x7f0b116f);
                    lmb.A0A = (BetterEditTextView) viewInflate2.findViewById(R.id._name_removed__res_0x7f0b1175);
                    lmb.A0E = (TextInputLayout) viewInflate2.findViewById(R.id._name_removed__res_0x7f0b116d);
                    lmb.A0D = (TextInputLayout) viewInflate2.findViewById(R.id._name_removed__res_0x7f0b116b);
                    lmb.A0F = (TextInputLayout) viewInflate2.findViewById(R.id._name_removed__res_0x7f0b115b);
                    lmb.A0G = (TextInputLayout) viewInflate2.findViewById(R.id._name_removed__res_0x7f0b1170);
                    lmb.A0H = (TextInputLayout) viewInflate2.findViewById(R.id._name_removed__res_0x7f0b1176);
                    C48778Naq.A00(lmb.A08, lmb, 3);
                    C48778Naq.A00(lmb.A07, lmb, 4);
                    C48778Naq.A00(lmb.A06, lmb, 5);
                    C48778Naq.A00(lmb.A09, lmb, 6);
                    C48778Naq.A00(lmb.A0A, lmb, 7);
                    BetterTextView betterTextView2 = lmb.A0C;
                    MigColorScheme migColorScheme = lmb.A05;
                    AbstractC22355AkG.A16(betterTextView2, migColorScheme);
                    ECG.A1B(lmb.A0B, migColorScheme);
                    BetterEditTextView betterEditTextView3 = lmb.A08;
                    AbstractC22355AkG.A16(betterEditTextView3, migColorScheme);
                    betterEditTextView3.setHintTextColor(migColorScheme.BCT());
                    BetterEditTextView betterEditTextView4 = lmb.A07;
                    AbstractC22355AkG.A16(betterEditTextView4, migColorScheme);
                    betterEditTextView4.setHintTextColor(migColorScheme.BCT());
                    BetterEditTextView betterEditTextView5 = lmb.A06;
                    AbstractC22355AkG.A16(betterEditTextView5, migColorScheme);
                    betterEditTextView5.setHintTextColor(migColorScheme.BCT());
                    BetterEditTextView betterEditTextView6 = lmb.A09;
                    AbstractC22355AkG.A16(betterEditTextView6, migColorScheme);
                    betterEditTextView6.setHintTextColor(migColorScheme.BCT());
                    BetterEditTextView betterEditTextView7 = lmb.A0A;
                    AbstractC22355AkG.A16(betterEditTextView7, migColorScheme);
                    betterEditTextView7.setHintTextColor(migColorScheme.BCT());
                    View view = lmb.A0I;
                    A01(view, migColorScheme, R.id._name_removed__res_0x7f0b116e);
                    A01(view, migColorScheme, R.id._name_removed__res_0x7f0b116c);
                    A01(view, migColorScheme, R.id._name_removed__res_0x7f0b115c);
                    A01(view, migColorScheme, R.id._name_removed__res_0x7f0b1171);
                    A01(view, migColorScheme, R.id._name_removed__res_0x7f0b1177);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return lmb;
                case 6:
                    Context context3 = viewGroup.getContext();
                    View viewInflate3 = LayoutInflater.from(context3).inflate(C01932._name_removed__res_0x7f1e064a, viewGroup, false);
                    AbstractC272018e.A0F((C4MP) AbstractC272018e.A05(727));
                    LMC lmc = new LMC(viewInflate3);
                    lmc.A0M = true;
                    lmc.A0L = true;
                    lmc.A0N = true;
                    lmc.A04 = C271918d.A00(132705);
                    lmc.A05 = C271918d.A00(115392);
                    lmc.A02 = fbUserSessionA06;
                    lmc.A00 = context3;
                    lmc.A03 = AbstractC36437HSs.A0i(context3);
                    lmc.A01 = viewInflate3.getContext();
                    lmc.A0F = (BetterTextView) viewInflate3.findViewById(R.id._name_removed__res_0x7f0b115e);
                    lmc.A0E = (BetterTextView) viewInflate3.findViewById(R.id._name_removed__res_0x7f0b115d);
                    lmc.A0C = (BetterEditTextView) viewInflate3.findViewById(R.id._name_removed__res_0x7f0b1167);
                    lmc.A0A = (BetterEditTextView) viewInflate3.findViewById(R.id._name_removed__res_0x7f0b1156);
                    lmc.A09 = (BetterEditTextView) viewInflate3.findViewById(R.id._name_removed__res_0x7f0b115f);
                    lmc.A0B = (BetterEditTextView) viewInflate3.findViewById(R.id._name_removed__res_0x7f0b1162);
                    lmc.A0D = (BetterEditTextView) viewInflate3.findViewById(R.id._name_removed__res_0x7f0b1175);
                    lmc.A0J = (TextInputLayout) viewInflate3.findViewById(R.id._name_removed__res_0x7f0b1168);
                    lmc.A0H = (TextInputLayout) viewInflate3.findViewById(R.id._name_removed__res_0x7f0b1157);
                    lmc.A0G = (TextInputLayout) viewInflate3.findViewById(R.id._name_removed__res_0x7f0b1160);
                    lmc.A0I = (TextInputLayout) viewInflate3.findViewById(R.id._name_removed__res_0x7f0b1163);
                    lmc.A0K = (TextInputLayout) viewInflate3.findViewById(R.id._name_removed__res_0x7f0b1176);
                    lmc.A08 = (FbImageView) viewInflate3.requireViewById(R.id._name_removed__res_0x7f0b1159);
                    C48778Naq.A00(lmc.A0C, lmc, 10);
                    C48778Naq.A00(lmc.A0A, lmc, 11);
                    C48778Naq.A00(lmc.A09, lmc, 12);
                    C48778Naq.A00(lmc.A0B, lmc, 13);
                    C48778Naq.A00(lmc.A0D, lmc, 14);
                    BetterTextView betterTextView3 = lmc.A0F;
                    C0M4 c0m42 = lmc.A03;
                    AbstractC22355AkG.A16(betterTextView3, ECF.A0v(c0m42));
                    ECG.A1B(lmc.A0E, ECF.A0v(c0m42));
                    A02(lmc.A0C, c0m42);
                    A02(lmc.A0A, c0m42);
                    A02(lmc.A09, c0m42);
                    A02(lmc.A0B, c0m42);
                    A02(lmc.A0D, c0m42);
                    lmc.A08.setColorFilter(ECF.A0v(c0m42).B7P());
                    View view2 = ((C44C) lmc).A0I;
                    A00(view2, c0m42, R.id._name_removed__res_0x7f0b1169);
                    A00(view2, c0m42, R.id._name_removed__res_0x7f0b1158);
                    A00(view2, c0m42, R.id._name_removed__res_0x7f0b1164);
                    A00(view2, c0m42, R.id._name_removed__res_0x7f0b1161);
                    A00(view2, c0m42, R.id._name_removed__res_0x7f0b1177);
                    lmd = lmc;
                    break;
                case 7:
                    View viewInflate4 = ECH.A06(viewGroup).inflate(C01932._name_removed__res_0x7f1e0648, viewGroup, false);
                    AbstractC272018e.A0F((C4MP) AbstractC272018e.A05(725));
                    LME lme = new LME(viewInflate4);
                    lme.A04 = C271918d.A00(132705);
                    Context context4 = viewInflate4.getContext();
                    lme.A00 = context4;
                    lme.A03 = AbstractC36437HSs.A0i(context4);
                    lme.A02 = (FbDraweeView) viewInflate4.findViewById(R.id._name_removed__res_0x7f0b114d);
                    lme.A05 = (BetterTextView) viewInflate4.findViewById(R.id._name_removed__res_0x7f0b114b);
                    lme.A06 = (BetterTextView) viewInflate4.findViewById(R.id._name_removed__res_0x7f0b117d);
                    lme.A01 = context4.getResources();
                    lmd = lme;
                    break;
                default:
                    throw AnonymousClass001.A0L(AbstractC36434HSp.A00(252));
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return lmd;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    @Override // p000X.C4K7
    public int getItemCount() {
        ImmutableList immutableList = this.A04;
        if (immutableList == null) {
            return 0;
        }
        return immutableList.size() + (this.A09 ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C4K7
    public int getItemViewType(int i) {
        Integer num;
        Integer num2;
        if (this.A09 && i - 1 == -1) {
            return 7;
        }
        ImmutableList immutableList = this.A04;
        if (immutableList == null || (num = ((PIIQuestion) immutableList.get(i)).A01) == null) {
            return -1;
        }
        switch (num.intValue()) {
            case 0:
                num2 = C0RG.A01;
                break;
            case 1:
                num2 = C0RG.A00;
                break;
            case 2:
                num2 = C0RG.A0C;
                break;
            case 3:
                num2 = C0RG.A0j;
                break;
            case 4:
                num2 = C0RG.A0u;
                break;
            case 5:
                num2 = C0RG.A0N;
                break;
            case 6:
                num2 = C0RG.A0Y;
                break;
            default:
                return -1;
        }
        switch (num2.intValue()) {
            case 0:
                return 0;
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 3;
            case 4:
                return 4;
            case 5:
                return 5;
            default:
                return 6;
        }
    }
}
