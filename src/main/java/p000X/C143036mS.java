package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.nux.AiBotMentionsNuxForBlockingCountryFragment;
import com.facebook.messaging.aibot.nux.AiBotMentionsNuxFragmentV2;
import com.facebook.messaging.aibot.nux.Air131InvocationNuxFragment;
import com.facebook.messaging.aibot.nux.CommunityAiBotMentionsNuxForBlockingCountryFragment;
import com.facebook.messaging.aibot.nux.CommunityAiBotMentionsNuxFragment;
import com.facebook.messaging.aibot.nux.MetaAiMessageSharingFeatureNuxFragment;
import com.facebook.messaging.aibot.nux.WriteWithAiComposerNuxFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.aibot.repository.MetaAiRepository;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R$drawable.C01914;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import com.facebook.xapp.messaging.browser.model.MessengerInAppBrowserLaunchParam;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.6mS */
/* loaded from: classes4.dex */
public final class C143036mS {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C0K4 A07;
    public final C1Ae A08;
    public final C273418w A0B;
    public final C273418w A09 = C273518x.A00(67762);
    public final C273418w A06 = C273518x.A00(68070);
    public final C273418w A0A = C273518x.A00(67779);

    public C143036mS(C1Ae c1Ae) {
        this.A08 = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        this.A01 = C273318u.A03(interfaceC76673fl, 66203);
        this.A03 = C273318u.A03(interfaceC76673fl, 101105);
        this.A00 = C273318u.A03(interfaceC76673fl, 69308);
        this.A05 = C273318u.A03(interfaceC76673fl, 83266);
        C273418w c273418wA00 = C273518x.A00(66011);
        this.A02 = c273418wA00;
        this.A0B = AbstractC29061Hl.A01(interfaceC76673fl, ((C19p) c273418wA00.A00.get()).A02(), 82700);
        this.A07 = AnonymousClass016.A00(C0RG.A0C, C143046mT.A00);
        this.A04 = C273318u.A03(interfaceC76673fl, 82525);
    }

    private final SpannableString A00(Context context, FbUserSession fbUserSession) {
        return A0E(context, fbUserSession, null, new SgI[]{SI4.A00, SI9.A00, SI7.A00, SI8.A00, SI5.A00, SI6.A00, SIA.A00}, 2132018165);
    }

    public static final SpannableString A01(Context context, FbUserSession fbUserSession, C143036mS c143036mS, CKV ckv) {
        SpannableString spannableStringA0E = c143036mS.A0E(context, fbUserSession, ckv, new SgI[]{SIH.A00, SIE.A00, SIG.A00, SIC.A00}, 2132026373);
        SpannableString spannableStringA0E2 = c143036mS.A0E(context, fbUserSession, ckv, new SgI[]{SIA.A00}, 2132018180);
        C0DK c0dk = new C0DK(C18N.A0F(context));
        c0dk.A03(spannableStringA0E);
        c0dk.A03("\n\n");
        c0dk.A03(spannableStringA0E2);
        return c0dk.A00();
    }

    public static C0DK A02(Context context, Object[] objArr, int i) {
        String string = context.getString(i, objArr);
        C24750yX.A0C(string);
        Resources resources = context.getResources();
        C24750yX.A0C(resources);
        C0DK c0dk = new C0DK(resources);
        c0dk.A03(string);
        return c0dk;
    }

    public static final C34781ei A03(C143036mS c143036mS) {
        return (C34781ei) C273418w.A0D(c143036mS.A09);
    }

    public static final C45401z8 A04(C143036mS c143036mS) {
        return (C45401z8) C273418w.A0D(c143036mS.A0A);
    }

    public static final MetaAiRepository A05(C143036mS c143036mS) {
        return (MetaAiRepository) C273418w.A0D(c143036mS.A0B);
    }

    private final BT7 A06(FbUserSession fbUserSession, C41681s6 c41681s6, CKV ckv, Function1 function1, Function1 function12) {
        String strA0P = c41681s6.A0P(2132018179);
        return new BT7(new ViewOnClickListenerC21093A7z(0, c41681s6, function1, this, fbUserSession, ckv), new A7x(1, c41681s6, fbUserSession, function12, this), strA0P, c41681s6.A0P(2132018185));
    }

    public static InterfaceC90164Io A07(C143036mS c143036mS) {
        A03(c143036mS);
        return C1CO.A08();
    }

    public static final AbstractC30254EFd A08(Context context, FbUserSession fbUserSession, C143036mS c143036mS, CKV ckv, String str) {
        return ((EFW) C273418w.A0D(c143036mS.A03)).A01(context, new ViewOnClickListenerC27918DEr(context, fbUserSession, c143036mS, ckv, str), (MigColorScheme) C273418w.A0D(c143036mS.A01), C0RG.A00);
    }

    public static final CharSequence A09(Context context, FbUserSession fbUserSession, BTR btr, C143036mS c143036mS, CKV ckv, CQ1 cq1) {
        int i;
        if (btr != null) {
            String str = btr.A01;
            List<C46116Lqj> list = (List) btr.A00;
            if (str != null && str.length() != 0 && !list.isEmpty()) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                for (C46116Lqj c46116Lqj : list) {
                    int i2 = c46116Lqj.A01;
                    int i3 = c46116Lqj.A00;
                    String str2 = c46116Lqj.A02;
                    if (i2 >= 0 && i3 > 0 && (i = i2 + i3) <= str.length() && str2 != null && str2.length() != 0) {
                        spannableStringBuilder.setSpan(A08(context, fbUserSession, c143036mS, ckv, str2), i2, i, 33);
                    }
                }
                return spannableStringBuilder;
            }
        }
        return c143036mS.A0D(context, fbUserSession, ckv, cq1);
    }

    public static List A0A(EnumC34131dQ enumC34131dQ, C41681s6 c41681s6, CharSequence charSequence, CharSequence charSequence2) {
        C29V c29v = C29V.A09;
        C29T c29t = C29T.A0D;
        return AbstractC16250gj.A1H(new BSR(enumC34131dQ, c29v, c29t, charSequence, charSequence2, null), new BSR(EnumC34131dQ.A3Z, c29v, c29t, c41681s6.A0P(2132034743), c41681s6.A0P(2132034740), null));
    }

    private final void A0B(Context context, FbUserSession fbUserSession, C0DK c0dk, MigColorScheme migColorScheme) {
        C24750yX.A0G(migColorScheme, 2);
        String strA0t = C18N.A0t(context, 2132018157);
        A03(this);
        AbstractC93754aD.A13(C18N.A0D());
        AbstractC30254EFd abstractC30254EFdA08 = A08(context, fbUserSession, this, null, C18O.A0l(C1CO.A08(), C18M.A00(202), 36884002339358213L));
        String strA0t2 = C18N.A0t(context, 2132018224);
        A03(this);
        AbstractC30254EFd abstractC30254EFdA082 = A08(context, fbUserSession, this, null, C34781ei.A08());
        String strA0t3 = C18N.A0t(context, 2132018477);
        A03(this);
        AbstractC93764aE.A0h();
        AbstractC30254EFd abstractC30254EFdA083 = A08(context, fbUserSession, this, null, C18O.A0l(C1CO.A08(), C18M.A00(1388), 36884002339292676L));
        c0dk.A06(abstractC30254EFdA082, strA0t2, strA0t2, 33);
        c0dk.A06(abstractC30254EFdA08, strA0t, strA0t, 33);
        c0dk.A06(abstractC30254EFdA083, strA0t3, strA0t3, 33);
    }

    public static final void A0C(Context context, FbUserSession fbUserSession, C143036mS c143036mS, CKV ckv, String str, boolean z) {
        C2J8 c2j8;
        int i;
        C271918d c271918d = new C271918d(c143036mS.A08.A00.A00, 66261);
        try {
            Uri uriA04 = C0C4.A04(str);
            if (uriA04 != null) {
                C187228rQ c187228rQ = (C187228rQ) c271918d.get();
                EnumC93794aH enumC93794aH = MessengerInAppBrowserLaunchParam.A0H.A03;
                C24750yX.A0B(enumC93794aH);
                c187228rQ.A04(context, uriA04, fbUserSession, enumC93794aH);
                if (!z || ckv == null) {
                    return;
                }
                switch (ckv.ordinal()) {
                    case 0:
                    case 2:
                        ((C2J8) C273418w.A0D(c143036mS.A00)).A0g(C2ON.A0L, str, 1);
                        return;
                    case 1:
                        C2J8 c2j82 = (C2J8) C273418w.A0D(c143036mS.A00);
                        C2ON c2on = C2ON.A0L;
                        C24750yX.A0G(str, 2);
                        C2J8.A05(c2on, EnumC77263iL.A01, null, c2j82, false, str, null, null, 0, 15, 1);
                        return;
                    case 3:
                        ((C2J8) C273418w.A0D(c143036mS.A00)).A0g(C2ON.A0i, str, 0);
                        return;
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                    case 11:
                    default:
                        return;
                    case 5:
                        c2j8 = (C2J8) C273418w.A0D(c143036mS.A00);
                        C24750yX.A0G(str, 0);
                        i = 20;
                        break;
                    case 12:
                        c2j8 = (C2J8) C273418w.A0D(c143036mS.A00);
                        C24750yX.A0G(str, 0);
                        i = 71;
                        break;
                    case 13:
                        c2j8 = (C2J8) C273418w.A0D(c143036mS.A00);
                        C24750yX.A0G(str, 0);
                        i = 70;
                        break;
                    case 14:
                        c2j8 = (C2J8) C273418w.A0D(c143036mS.A00);
                        C24750yX.A0G(str, 0);
                        i = 87;
                        break;
                }
                C2J8.A0N(c2j8, str, i);
            }
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
    }

    public final SpannableString A0D(Context context, FbUserSession fbUserSession, CKV ckv, CQ1 cq1) {
        C24750yX.A0I(fbUserSession, context);
        C24750yX.A0G(cq1, 3);
        if (cq1.equals(C5On.A00)) {
            return A0E(context, fbUserSession, ckv, new SgI[]{SII.A00, SIB.A00}, 2132026781);
        }
        if (cq1.equals(C7Lr.A00)) {
            return A0E(context, fbUserSession, null, new SgI[]{SII.A00, SIB.A00, SIF.A00}, 2132026782);
        }
        if (!(cq1 instanceof C113505Ud)) {
            if (cq1 instanceof C5X2) {
                return A01(context, fbUserSession, this, ckv);
            }
            throw C18N.A16();
        }
        SpannableString spannableStringA0E = A0E(context, fbUserSession, ckv, new SgI[]{SID.A00, new SIK() { // from class: X.7L2
            {
                C18M.A00(202);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof C7L2);
            }

            public int hashCode() {
                return -1145895588;
            }

            public String toString() {
                return "LEARN_MORE";
            }
        }}, 2132026422);
        SpannableString spannableStringA0E2 = A0E(context, fbUserSession, ckv, new SgI[]{SIB.A00, SIE.A00, SIG.A00}, 2132026423);
        SpannableString spannableStringA0E3 = A0E(context, fbUserSession, ckv, new SgI[]{SII.A00}, 2132026424);
        C0DK c0dk = new C0DK(C18N.A0F(context));
        c0dk.A03(spannableStringA0E);
        c0dk.A03("\n\n");
        c0dk.A03(spannableStringA0E2);
        c0dk.A03("\n\n");
        c0dk.A03(spannableStringA0E3);
        return c0dk.A00();
    }

    public final SpannableString A0E(Context context, FbUserSession fbUserSession, CKV ckv, SgI[] sgIArr, int i) {
        C24750yX.A0G(fbUserSession, 0);
        ArrayList arrayListA0u = AnonymousClass001.A0u(sgIArr.length);
        for (SgI sgI : sgIArr) {
            arrayListA0u.add(sgI.A02);
        }
        String[] strArrA1b = C18N.A1b(arrayListA0u, 0);
        C0DK c0dkA02 = A02(context, Arrays.copyOf(strArrA1b, strArrA1b.length), i);
        for (SgI sgI2 : sgIArr) {
            c0dkA02.A06(A08(context, fbUserSession, this, ckv, sgI2.A01), sgI2.A02, context.getString(sgI2.A00), 33);
        }
        return c0dkA02.A00();
    }

    public final SpannableString A0F(Context context, FbUserSession fbUserSession, MigColorScheme migColorScheme) {
        C24750yX.A0G(fbUserSession, 0);
        C0DK c0dkA02 = A02(context, new Object[]{C18N.A0t(context, 2132018224)}, 2132018181);
        A0O(context, fbUserSession, c0dkA02, migColorScheme);
        return c0dkA02.A00();
    }

    public final C23947BRy A0G(Context context, FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        C45401z8 c45401z8A04 = A04(this);
        FbSharedPreferences fbSharedPreferencesA03 = C45401z8.A03(c45401z8A04);
        C29071Hm c29071HmA05 = C45401z8.A05(c45401z8A04);
        C1BN.A09();
        boolean zAc7 = fbSharedPreferencesA03.Ac7(c29071HmA05.A00(C18O.A0l(C1CO.A08(), "write_with_ai_nux_consent_accepted", 36885926464128652L)), false);
        return new C23947BRy(C5On.A00, A0E(context, fbUserSession, CKV.A0H, new SgI[]{SII.A00, SIB.A00}, 2132026781), zAc7, false);
    }

    public final C23947BRy A0H(Context context, FbUserSession fbUserSession, CKV ckv) {
        CQ1 cq1A04;
        CharSequence charSequenceA0D;
        C23947BRy c23947BRy;
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, context);
        BTJ btj = A05(this).A05;
        boolean zA0J = btj != null ? btj.A02 : A04(this).A0J();
        BTJ btj2 = A05(this).A05;
        if (btj2 == null || (cq1A04 = (CQ1) btj2.A01) == null) {
            A03(this);
            cq1A04 = C34781ei.A04(fbUserSession);
        }
        BTJ btj3 = A05(this).A05;
        A03(this);
        if (btj3 != null) {
            CQ1 cq1A042 = C34781ei.A04(fbUserSession);
            BTJ btj4 = A05(this).A05;
            if (btj4 == null) {
                c23947BRy = new C23947BRy(cq1A042, "", false, false);
            } else {
                CQ1 cq1 = (CQ1) btj4.A01;
                if (cq1 != null) {
                    cq1A042 = cq1;
                }
                c23947BRy = new C23947BRy(cq1A042, A09(context, fbUserSession, (BTR) btj4.A00, this, ckv, cq1A042), btj4.A02, zA0Q);
            }
            charSequenceA0D = (CharSequence) c23947BRy.A00;
        } else {
            charSequenceA0D = A0D(context, fbUserSession, ckv, C34781ei.A04(fbUserSession));
        }
        return new C23947BRy(cq1A04, charSequenceA0D, zA0J, AnonymousClass001.A1S(A05(this).A05));
    }

    public final BW5 A0I(FbUserSession fbUserSession, C41681s6 c41681s6, CKV ckv, MigColorScheme migColorScheme, Integer num, Function1 function1, Function1 function12) {
        SpannableString spannableStringA00;
        SpannableString spannableStringA002;
        SpannableString spannableStringA003;
        C24750yX.A0G(c41681s6, 0);
        int iA04 = AbstractC93754aD.A04(fbUserSession, migColorScheme, 1);
        C24750yX.A0G(ckv, 3);
        C24750yX.A0G(num, 4);
        if (AbstractC26275Cak.A00(ckv) != null) {
            if (ckv == CKV.A0G) {
                boolean zA12 = A03(this).A12(fbUserSession);
                boolean zA00 = AbstractC26274Caj.A00(num);
                CAW caw = new CAW(ImageView.ScaleType.CENTER_CROP, null, C01914.in_product_creative_assets_msgr_ai_tab_creative);
                EnumC34131dQ enumC34131dQ = EnumC34131dQ.A0F;
                String strA0P = c41681s6.A0P(2132034742);
                String strA0P2 = c41681s6.A0P(2132034739);
                C29V c29v = C29V.A09;
                C29T c29t = C29T.A0D;
                if (zA12) {
                    ArrayList arrayListA1E = AbstractC16250gj.A1E(new BSR(enumC34131dQ, c29v, c29t, strA0P, strA0P2, null));
                    if (!zA00) {
                        arrayListA1E.add(new BSR(EnumC34131dQ.A3u, c29v, c29t, c41681s6.A0P(2132023775), c41681s6.A0P(2132023774), null));
                    }
                    arrayListA1E.add(new BSR(EnumC34131dQ.A55, c29v, c29t, c41681s6.A0P(2132023779), c41681s6.A0P(2132023778), null));
                    BT7 bt7A06 = A06(fbUserSession, c41681s6, ckv, function1, function12);
                    Context context = c41681s6.A0C;
                    if (zA00) {
                        C24750yX.A0C(context);
                        spannableStringA003 = A00(context, fbUserSession);
                    } else {
                        C24750yX.A0C(context);
                        C0DK c0dkA02 = A02(context, new Object[]{C18N.A0t(context, 2132018466), C18N.A0t(context, 2132018224), C18N.A0t(context, 2132018157)}, 2132023777);
                        A0O(context, fbUserSession, c0dkA02, (MigColorScheme) C273418w.A0D(this.A01));
                        spannableStringA003 = c0dkA02.A00();
                    }
                    return new BW5(bt7A06, caw, null, spannableStringA003, c41681s6.A0P(2132023776), arrayListA1E, true, false);
                }
                List listA1H = AbstractC16250gj.A1H(new BSR(enumC34131dQ, c29v, c29t, strA0P, strA0P2, null), new BSR(EnumC34131dQ.A3u, c29v, c29t, c41681s6.A0P(2132023775), c41681s6.A0P(2132023774), null));
                if (!zA00) {
                    EnumC34131dQ enumC34131dQ2 = EnumC34131dQ.A2V;
                    String strA0P3 = c41681s6.A0P(2132034744);
                    Context contextA00 = C41681s6.A00(c41681s6);
                    C0DK c0dkA022 = A02(contextA00, new Object[]{C18N.A0t(contextA00, 2132018157)}, 2132034741);
                    A0O(contextA00, fbUserSession, c0dkA022, migColorScheme);
                    listA1H = AbstractC12100Xa.A0f(new BSR(enumC34131dQ2, c29v, c29t, strA0P3, c0dkA022.A00(), null), listA1H);
                }
                Context context2 = c41681s6.A0C;
                if (zA00) {
                    C24750yX.A0C(context2);
                    spannableStringA002 = A00(context2, fbUserSession);
                } else {
                    C24750yX.A0C(context2);
                    C0DK c0dkA023 = A02(context2, new Object[]{C18N.A0t(context2, 2132018466), C18N.A0t(context2, 2132018224)}, 2132023741);
                    A0O(context2, fbUserSession, c0dkA023, (MigColorScheme) C273418w.A0D(this.A01));
                    spannableStringA002 = c0dkA023.A00();
                }
                return new BW5(A06(fbUserSession, c41681s6, ckv, function1, function12), caw, null, spannableStringA002, c41681s6.A0P(2132023776), listA1H, true, false);
            }
            if (ckv == CKV.A0F) {
                boolean zA002 = AbstractC26274Caj.A00(num);
                EnumC34131dQ enumC34131dQ3 = EnumC34131dQ.A70;
                String strA0P4 = c41681s6.A0P(2132018360);
                String strA0P5 = c41681s6.A0P(2132018356);
                C29V c29v2 = C29V.A09;
                C29T c29t2 = C29T.A0D;
                List listA1H2 = AbstractC16250gj.A1H(new BSR(enumC34131dQ3, c29v2, c29t2, strA0P4, strA0P5, null), new BSR(EnumC34131dQ.A3e, c29v2, c29t2, c41681s6.A0P(2132018361), c41681s6.A0P(2132018357), null));
                if (!zA002) {
                    EnumC34131dQ enumC34131dQ4 = EnumC34131dQ.A71;
                    String strA0P6 = c41681s6.A0P(2132018362);
                    Context contextA002 = C41681s6.A00(c41681s6);
                    MigColorScheme migColorScheme2 = (MigColorScheme) C273418w.A0D(this.A01);
                    C24750yX.A0G(migColorScheme2, iA04);
                    C0DK c0dkA024 = A02(contextA002, new Object[]{C18N.A0t(contextA002, 2132018466)}, 2132018358);
                    A0O(contextA002, fbUserSession, c0dkA024, migColorScheme2);
                    listA1H2 = AbstractC12100Xa.A0f(new BSR(enumC34131dQ4, c29v2, c29t2, strA0P6, c0dkA024.A00(), null), listA1H2);
                }
                BT7 bt7A062 = A06(fbUserSession, c41681s6, ckv, function1, function12);
                if (zA002) {
                    spannableStringA00 = A00(C41681s6.A00(c41681s6), fbUserSession);
                } else {
                    boolean zA1W = C18O.A1W(num, C0RG.A0Y);
                    Context contextA003 = C41681s6.A00(c41681s6);
                    MigColorScheme migColorScheme3 = (MigColorScheme) C273418w.A0D(this.A01);
                    C24750yX.A0G(migColorScheme3, iA04);
                    if (zA1W) {
                        C0DK c0dkA025 = A02(contextA003, new Object[]{C18N.A0t(contextA003, 2132018224), C18N.A0t(contextA003, 2132018157), C18N.A0t(contextA003, 2132018477)}, 2132018349);
                        A0B(contextA003, fbUserSession, c0dkA025, migColorScheme3);
                        spannableStringA00 = c0dkA025.A00();
                    } else {
                        C0DK c0dkA026 = A02(contextA003, new Object[]{C18N.A0t(contextA003, 2132018224), C18N.A0t(contextA003, 2132018157)}, 2132018359);
                        A0O(contextA003, fbUserSession, c0dkA026, migColorScheme3);
                        spannableStringA00 = c0dkA026.A00();
                    }
                }
                return new BW5(bt7A062, null, null, spannableStringA00, c41681s6.A0P(2132034745), listA1H2, true, false);
            }
            C34781ei.A02(A03(this));
            if (C34801ek.A00(fbUserSession)) {
                int iIntValue = num.intValue();
                if (iIntValue == 3 || iIntValue == iA04) {
                    String strA0P7 = c41681s6.A0P(2132034748);
                    SpannableString spannableStringA004 = A00(C41681s6.A00(c41681s6), fbUserSession);
                    return new BW5(A06(fbUserSession, c41681s6, ckv, function1, function12), new CAX(CO9.A0D, 1.4395604f, true), null, spannableStringA004, strA0P7, A0A(EnumC34131dQ.A28, c41681s6, c41681s6.A0P(2132034742), c41681s6.A0P(2132034739)), true, false);
                }
                if (iIntValue == 4) {
                    String strA0P8 = c41681s6.A0P(2132034745);
                    Context contextA004 = C41681s6.A00(c41681s6);
                    C0DK c0dkA027 = A02(contextA004, new Object[]{C18N.A0t(contextA004, 2132018224), C18N.A0t(contextA004, 2132018157), C18N.A0t(contextA004, 2132018477)}, 2132018163);
                    A0B(contextA004, fbUserSession, c0dkA027, (MigColorScheme) C273418w.A0D(this.A01));
                    SpannableString spannableStringA005 = c0dkA027.A00();
                    return new BW5(A06(fbUserSession, c41681s6, ckv, function1, function12), new CAZ(COA.A0p, null), null, spannableStringA005, strA0P8, A0A(EnumC34131dQ.A28, c41681s6, c41681s6.A0P(2132034742), c41681s6.A0P(2132034739)), true, false);
                }
                if (iIntValue != 0 && iIntValue != 1) {
                    throw C18N.A16();
                }
                String strA0P9 = c41681s6.A0P(2132034745);
                Context contextA005 = C41681s6.A00(c41681s6);
                C0DK c0dkA028 = A02(contextA005, new Object[]{C18N.A0t(contextA005, 2132018224)}, 2132018164);
                A0O(contextA005, fbUserSession, c0dkA028, (MigColorScheme) C273418w.A0D(this.A01));
                SpannableString spannableStringA006 = c0dkA028.A00();
                CAZ caz = new CAZ(COA.A0p, null);
                EnumC34131dQ enumC34131dQ5 = EnumC34131dQ.A28;
                String strA0P10 = c41681s6.A0P(2132034742);
                String strA0P11 = c41681s6.A0P(2132034739);
                C29V c29v3 = C29V.A09;
                C29T c29t3 = C29T.A0D;
                BSR bsr = new BSR(enumC34131dQ5, c29v3, c29t3, strA0P10, strA0P11, null);
                EnumC34131dQ enumC34131dQ6 = EnumC34131dQ.A3u;
                BSR bsr2 = new BSR(enumC34131dQ6, c29v3, c29t3, c41681s6.A0P(2132034743), c41681s6.A0P(2132034740), null);
                String strA0P12 = c41681s6.A0P(2132034744);
                C0DK c0dkA029 = A02(contextA005, new Object[]{C18N.A0t(contextA005, 2132018157)}, 2132034741);
                A0O(contextA005, fbUserSession, c0dkA029, migColorScheme);
                return new BW5(A06(fbUserSession, c41681s6, ckv, function1, function12), caz, null, spannableStringA006, strA0P9, AbstractC16250gj.A1H(bsr, bsr2, new BSR(enumC34131dQ6, c29v3, c29t3, strA0P12, c0dkA029.A00(), null)), true, false);
            }
        }
        CAZ caz2 = new CAZ(COA.A0p, null);
        EnumC34131dQ enumC34131dQ7 = EnumC34131dQ.A3h;
        String strA0P13 = c41681s6.A0P(2132018182);
        String strA0P14 = c41681s6.A0P(2132018175);
        C29V c29v4 = C29V.A09;
        C29T c29t4 = C29T.A0D;
        List listA1H3 = AbstractC16250gj.A1H(new BSR(enumC34131dQ7, c29v4, c29t4, strA0P13, strA0P14, null), new BSR(EnumC34131dQ.A70, c29v4, c29t4, c41681s6.A0P(2132018183), c41681s6.A0P(2132018176), null), new BSR(EnumC34131dQ.A3v, c29v4, c29t4, c41681s6.A0P(2132018184), c41681s6.A0P(2132018177), null));
        String strA0P15 = c41681s6.A0P(2132018186);
        return new BW5(new BT7(new A7j(this, function1, 0), new A7x(0, c41681s6, fbUserSession, function12, this), strA0P15, c41681s6.A0P(2132018185)), caz2, null, A0F(C41681s6.A00(c41681s6), fbUserSession, migColorScheme), c41681s6.A0P(2132018187), listA1H3, true, false);
    }

    public final void A0J() {
        C45401z8 c45401z8A04 = A04(this);
        C48c c48cA02 = C45401z8.A02(c45401z8A04);
        C29071Hm c29071HmA05 = C45401z8.A05(c45401z8A04);
        C1BN.A09();
        C18N.A1I(c48cA02, c29071HmA05.A00(C18O.A0l(C1CO.A08(), "write_with_ai_nux_consent_accepted", 36885926464128652L)), true);
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0K(Context context, C0X0 c0x0, C2ON c2on, FbUserSession fbUserSession, EnumC25928CKa enumC25928CKa, ThreadKey threadKey, Function0 function0, Function1 function1) {
        Object objA07;
        long j;
        InterfaceC90164Io interfaceC90164IoA07;
        long j2;
        boolean zA0k;
        boolean zA0V = C24750yX.A0V(context, fbUserSession);
        switch (enumC25928CKa.ordinal()) {
            case 9:
                interfaceC90164IoA07 = A07(this);
                j2 = 36321052385232079L;
                zA0k = C18N.A1V(C1DO.A0A, interfaceC90164IoA07, j2);
                if (zA0k) {
                    if (!A0H(context, fbUserSession, null).A03) {
                        C22392Aks c22392Aks = new C22392Aks(function1, zA0V ? 1 : 0);
                        C160387fQ c160387fQ = C160387fQ.A00;
                        if (!A0H(context, fbUserSession, null).A03) {
                            AiBotMentionsNuxFragmentV2 aiBotMentionsNuxFragmentV2 = new AiBotMentionsNuxFragmentV2();
                            Bundle bundleA0G = C18N.A0G();
                            bundleA0G.putSerializable("AiBotMentionsNuxFragmentV2.entry_point", c2on);
                            bundleA0G.putParcelable("AiBotMentionsNuxFragmentV2.thread_key", threadKey);
                            bundleA0G.putBoolean(AbstractC22351AkC.A00(96), zA0V);
                            aiBotMentionsNuxFragmentV2.setArguments(bundleA0G);
                            Activity activity = c0x0.A05.A00;
                            if (activity == null || activity.isFinishing() != zA0V) {
                                Activity activity2 = c0x0.A05.A00;
                                if ((activity2 == null || activity2.isDestroyed() != zA0V) && !c0x0.A1S() && !c0x0.A0B) {
                                    aiBotMentionsNuxFragmentV2.A0x(c0x0, "AiBotMentionsNuxFragmentV2");
                                    String strA00 = AbstractC22351AkC.A00(126);
                                    C24750yX.A0G(c160387fQ, 7);
                                    AbstractC12000Wq.A01(aiBotMentionsNuxFragmentV2, strA00, new E4J(context, aiBotMentionsNuxFragmentV2, fbUserSession, this, enumC25928CKa, c22392Aks, c160387fQ));
                                    break;
                                }
                            }
                        } else {
                            c22392Aks.invoke();
                            break;
                        }
                    } else {
                        function1.invoke(Boolean.valueOf(zA0V));
                        break;
                    }
                }
                function0.invoke();
                break;
            case 10:
                A03(this);
                zA0k = C34781ei.A0k(zA0V);
                if (zA0k) {
                }
                function0.invoke();
                break;
            case 11:
                A03(this);
                C1BN.A0A();
                objA07 = C1CO.A08();
                j = 36321052385297616L;
                zA0k = C18N.A1X(objA07, j);
                if (zA0k) {
                }
                function0.invoke();
                break;
            case 12:
                objA07 = A07(this);
                j = 36321052387656931L;
                zA0k = C18N.A1X(objA07, j);
                if (zA0k) {
                }
                function0.invoke();
                break;
            case 13:
                objA07 = A07(this);
                j = 36321052387853542L;
                zA0k = C18N.A1X(objA07, j);
                if (zA0k) {
                }
                function0.invoke();
                break;
            case 14:
                objA07 = A07(this);
                j = 36321052387919079L;
                zA0k = C18N.A1X(objA07, j);
                if (zA0k) {
                }
                function0.invoke();
                break;
            case 15:
                objA07 = A07(this);
                j = 36321052387722468L;
                zA0k = C18N.A1X(objA07, j);
                if (zA0k) {
                }
                function0.invoke();
                break;
            case 16:
                interfaceC90164IoA07 = A07(this);
                j2 = 36321052387460321L;
                zA0k = C18N.A1V(C1DO.A0A, interfaceC90164IoA07, j2);
                if (zA0k) {
                }
                function0.invoke();
                break;
            case 17:
            default:
                function0.invoke();
                break;
            case 18:
                objA07 = A07(this);
                j = 36325665161763530L;
                zA0k = C18N.A1X(objA07, j);
                if (zA0k) {
                }
                function0.invoke();
                break;
            case 19:
                objA07 = A07(this);
                j = 36324475452675688L;
                zA0k = C18N.A1X(objA07, j);
                if (zA0k) {
                }
                function0.invoke();
                break;
            case 20:
                A03(this);
                objA07 = C1CO.A03();
                j = 72343595910178878L;
                zA0k = C18N.A1X(objA07, j);
                if (zA0k) {
                }
                function0.invoke();
                break;
            case 21:
                objA07 = A07(this);
                j = 36326549921750164L;
                zA0k = C18N.A1X(objA07, j);
                if (zA0k) {
                }
                function0.invoke();
                break;
            case 22:
                A03(this);
                objA07 = C1CO.A03();
                j = 72343591615211577L;
                zA0k = C18N.A1X(objA07, j);
                if (zA0k) {
                }
                function0.invoke();
                break;
            case 23:
                objA07 = C1CO.A03();
                j = 72342204340773294L;
                zA0k = C18N.A1X(objA07, j);
                if (zA0k) {
                }
                function0.invoke();
                break;
        }
    }

    public void A0L(Context context, C0X0 c0x0, C2ON c2on, FbUserSession fbUserSession, ThreadKey threadKey, EnumC170477xf enumC170477xf, Function0 function0, Function0 function02, Function1 function1, boolean z) {
        C24750yX.A0G(context, 0);
        C18O.A1M(c0x0, 2, function0);
        AbstractC93764aE.A14(function02, threadKey, c2on);
        C24750yX.A0G(enumC170477xf, 8);
        if (!A0V(enumC170477xf) || A04(this).A0Q(enumC170477xf)) {
            function1.invoke(true);
            return;
        }
        C22368AkU c22368AkU = new C22368AkU(15, fbUserSession, enumC170477xf, this, function1);
        if (!A0V(enumC170477xf) && !z) {
            c22368AkU.invoke();
            return;
        }
        CHG chg = MigBottomSheetDialogFragment.A00;
        C27265Crd c27265Crd = new C27265Crd(c22368AkU, function0, function02, z);
        MetaAiMessageSharingFeatureNuxFragment metaAiMessageSharingFeatureNuxFragment = new MetaAiMessageSharingFeatureNuxFragment();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putSerializable(AbstractC22351AkC.A00(HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH), c2on);
        bundleA0G.putSerializable("MetaAiMessageSharingFeatureNuxFragment.sharing_feature", enumC170477xf);
        bundleA0G.putParcelable(AbstractC22351AkC.A00(361), threadKey);
        metaAiMessageSharingFeatureNuxFragment.setArguments(bundleA0G);
        metaAiMessageSharingFeatureNuxFragment.A02 = c27265Crd;
        if (C0A8.A01(c0x0)) {
            metaAiMessageSharingFeatureNuxFragment.A0x(c0x0, "MetaAiFeatureNuxFragment");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:95:0x0112  */
    @Deprecated(message = "use maybeShowUnifiedMetaAiNux() instead")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0M(Context context, C0X0 c0x0, C2ON c2on, ThreadKey threadKey, Function0 function0, Function0 function02) {
        C4C1 aiBotMentionsNuxForBlockingCountryFragment;
        String str;
        C03R c03rA17;
        Activity activity;
        Activity activity2;
        String strA00;
        String strA002;
        AbstractC93764aE.A13(context, c0x0, function0);
        FbUserSession fbUserSessionA05 = C273418w.A05(this.A02);
        if ((threadKey != null && threadKey.A13()) || A04(this).A0P(threadKey)) {
            function0.invoke();
            return;
        }
        A03(this);
        C24750yX.A0G(fbUserSessionA05, 0);
        CQ1 cq1A04 = C34781ei.A04(fbUserSessionA05);
        if ((cq1A04 instanceof C5X2) || (cq1A04 instanceof C113505Ud)) {
            if (threadKey == null || !threadKey.A1H()) {
                aiBotMentionsNuxForBlockingCountryFragment = new AiBotMentionsNuxForBlockingCountryFragment();
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putSerializable("AiBotMentionsNuxForBlockingCountryFragment.entry_point", c2on);
                bundleA0G.putParcelable(AbstractC22351AkC.A00(251), threadKey);
                aiBotMentionsNuxForBlockingCountryFragment.setArguments(bundleA0G);
                str = "AiBotMentionsNuxForBlockingCountryFragment";
            } else {
                aiBotMentionsNuxForBlockingCountryFragment = new CommunityAiBotMentionsNuxForBlockingCountryFragment();
                Bundle bundleA0G2 = C18N.A0G();
                bundleA0G2.putSerializable("arg_entry_point", c2on);
                bundleA0G2.putParcelable(AbstractC22351AkC.A00(51), threadKey);
                aiBotMentionsNuxForBlockingCountryFragment.setArguments(bundleA0G2);
                str = "CommunityAiBotMentionsNuxForBlockingCountryFragment";
            }
        } else {
            if (threadKey == null || !threadKey.A1H()) {
                AiBotMentionsNuxFragmentV2 aiBotMentionsNuxFragmentV2 = new AiBotMentionsNuxFragmentV2();
                Bundle bundleA0G3 = C18N.A0G();
                bundleA0G3.putSerializable("AiBotMentionsNuxFragmentV2.entry_point", c2on);
                bundleA0G3.putParcelable("AiBotMentionsNuxFragmentV2.thread_key", threadKey);
                bundleA0G3.putBoolean(AbstractC22351AkC.A00(96), false);
                aiBotMentionsNuxFragmentV2.setArguments(bundleA0G3);
                c03rA17 = C18N.A17(aiBotMentionsNuxFragmentV2, "AiBotMentionsNuxFragmentV2");
                C09Z c09z = (C09Z) c03rA17.first;
                String str2 = (String) c03rA17.second;
                activity = c0x0.A05.A00;
                if (activity == null && activity.isFinishing()) {
                    return;
                }
                activity2 = c0x0.A05.A00;
                if ((activity2 == null && activity2.isDestroyed()) || c0x0.A1S() || c0x0.A0B) {
                    return;
                }
                c09z.A0x(c0x0, str2);
                if (threadKey == null && threadKey.A1H()) {
                    strA00 = "mc_ai_bot_mentions_nux_request_key";
                    strA002 = "mc_ai_bot_mentions_nux_accepted_key";
                } else {
                    strA00 = AbstractC22351AkC.A00(126);
                    strA002 = AbstractC22351AkC.A00(442);
                }
                AbstractC12000Wq.A01(c09z, strA00, new E4D(c09z, this, threadKey, strA002, strA00, function0, function02));
            }
            aiBotMentionsNuxForBlockingCountryFragment = new CommunityAiBotMentionsNuxFragment();
            Bundle bundleA0G4 = C18N.A0G();
            bundleA0G4.putSerializable("arg_entry_point", c2on);
            bundleA0G4.putParcelable(AbstractC22351AkC.A00(51), threadKey);
            aiBotMentionsNuxForBlockingCountryFragment.setArguments(bundleA0G4);
            str = "CommunityAiBotMentionsNuxFragment";
        }
        c03rA17 = C18N.A17(aiBotMentionsNuxForBlockingCountryFragment, str);
        C09Z c09z2 = (C09Z) c03rA17.first;
        String str22 = (String) c03rA17.second;
        activity = c0x0.A05.A00;
        if (activity == null) {
        }
        activity2 = c0x0.A05.A00;
        if (activity2 == null) {
        }
        c09z2.A0x(c0x0, str22);
        if (threadKey == null) {
            strA00 = AbstractC22351AkC.A00(126);
            strA002 = AbstractC22351AkC.A00(442);
        }
        AbstractC12000Wq.A01(c09z2, strA00, new E4D(c09z2, this, threadKey, strA002, strA00, function0, function02));
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0N(Context context, C0X0 c0x0, FbUserSession fbUserSession, ThreadKey threadKey, C70z c70z, String str, Function0 function0) {
        boolean z;
        C24750yX.A0G(c70z, 2);
        AnonymousClass804.A03(context, fbUserSession, threadKey, new HK9(c70z, C273418w.A0D(this.A05), threadKey, str, 7));
        CHG chg = MigBottomSheetDialogFragment.A00;
        C22392Aks c22392Aks = new C22392Aks(this, 2);
        C22392Aks c22392Aks2 = new C22392Aks(function0, 3);
        C29124DnX c29124DnX = new C29124DnX(this, c70z, threadKey, fbUserSession, context, str, 0);
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C273418w.A09(this.A06);
        if (!mobileConfigUnsafeContext.Ac4(36322976512101984L)) {
            z = mobileConfigUnsafeContext.Ac4(36322976513412720L);
        }
        WriteWithAiComposerNuxFragment writeWithAiComposerNuxFragment = new WriteWithAiComposerNuxFragment();
        writeWithAiComposerNuxFragment.setArguments(C18N.A0G());
        writeWithAiComposerNuxFragment.A04 = c22392Aks;
        writeWithAiComposerNuxFragment.A03 = c22392Aks2;
        writeWithAiComposerNuxFragment.A02 = c29124DnX;
        writeWithAiComposerNuxFragment.A05 = z;
        if (c0x0.A1S() || c0x0.A0B) {
            return;
        }
        writeWithAiComposerNuxFragment.A0x(c0x0, "WriteWithAiComposerNuxFragment");
    }

    public final void A0O(Context context, FbUserSession fbUserSession, C0DK c0dk, MigColorScheme migColorScheme) {
        AbstractC93754aD.A1K(fbUserSession, migColorScheme);
        String strA0t = C18N.A0t(context, 2132018157);
        A03(this);
        AbstractC30254EFd abstractC30254EFdA08 = A08(context, fbUserSession, this, null, C34781ei.A05());
        String strA0t2 = C18N.A0t(context, 2132018466);
        AbstractC30254EFd abstractC30254EFdA082 = A08(context, fbUserSession, this, null, A03(this).A0l());
        String strA0t3 = C18N.A0t(context, 2132018224);
        A03(this);
        c0dk.A06(A08(context, fbUserSession, this, null, C34781ei.A09()), strA0t3, strA0t3, 33);
        c0dk.A06(abstractC30254EFdA08, strA0t, strA0t, 33);
        c0dk.A06(abstractC30254EFdA082, strA0t2, strA0t2, 33);
    }

    public void A0P(Context context, FbUserSession fbUserSession, EnumC25928CKa enumC25928CKa, CQ1 cq1, boolean z, boolean z2) {
        C24750yX.A0G(fbUserSession, 0);
        C18Q.A0W(context, enumC25928CKa, cq1);
        C45401z8 c45401z8A04 = A04(this);
        C18N.A1I(C45401z8.A02(c45401z8A04), C45401z8.A05(c45401z8A04).A00(C45401z8.A07()), true);
        A0Q(context, enumC25928CKa, cq1, z, z2);
    }

    public final void A0Q(Context context, EnumC25928CKa enumC25928CKa, CQ1 cq1, boolean z, boolean z2) {
        AbstractC42681u7.A02(null, AbstractC43031uk.A02(C0RG.A01), new C44821L7c(context, this, enumC25928CKa, cq1, null, z, z2), (C4D0) this.A07.getValue(), 2);
    }

    public final void A0R(Context context, boolean z) {
        AbstractC42681u7.A02(null, AbstractC43031uk.A02(C0RG.A01), new C29039Dm1(context, this, null, 3, z), (C4D0) this.A07.getValue(), 2);
    }

    public void A0S(C0X0 c0x0, C2ON c2on, FbUserSession fbUserSession, ThreadKey threadKey, Function0 function0, boolean z) {
        C24750yX.A0G(fbUserSession, 0);
        C18Q.A0W(c0x0, function0, threadKey);
        C45401z8 c45401z8A04 = A04(this);
        C1BN.A09();
        if (C18N.A1W(C45401z8.A03(c45401z8A04), C45401z8.A05(c45401z8A04).A00(C18O.A0l(C1CO.A08(), "air131_summon_nux_accepted", 36884002333787649L)))) {
            function0.invoke();
            return;
        }
        CHG chg = MigBottomSheetDialogFragment.A00;
        C27216Cql c27216Cql = new C27216Cql(fbUserSession, this, function0);
        Air131InvocationNuxFragment air131InvocationNuxFragment = new Air131InvocationNuxFragment();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putSerializable("Air131InvocationNuxFragment.entry_point", c2on);
        bundleA0G.putParcelable(AbstractC22351AkC.A00(261), threadKey);
        bundleA0G.putBoolean("Air131InvocationNuxFragment.is_tee", z);
        air131InvocationNuxFragment.setArguments(bundleA0G);
        air131InvocationNuxFragment.A00 = c27216Cql;
        if (c0x0.A1S() || c0x0.A0B) {
            return;
        }
        air131InvocationNuxFragment.A0x(c0x0, "Air131InvocationNuxFragment");
    }

    public final void A0T(FbUserSession fbUserSession, Context context) {
        A0C(context, fbUserSession, this, null, C18O.A0l(A07(this), C18M.A00(457), 36884002317862386L), false);
    }

    public final boolean A0U(Context context, String str) {
        C24750yX.A0G(context, 0);
        return ((C27641CzB) C273418w.A0D(this.A04)).A02(context, str);
    }

    public final boolean A0V(EnumC170477xf enumC170477xf) {
        Object objA03;
        long j;
        InterfaceC90164Io interfaceC90164IoA07;
        long j2;
        switch (enumC170477xf.ordinal()) {
            case 0:
                objA03 = C1CO.A03();
                j = 72342204340773294L;
                return C18N.A1X(objA03, j);
            case 1:
            case 2:
                interfaceC90164IoA07 = A07(this);
                j2 = 36321052387460321L;
                return C18N.A1V(C1DO.A0A, interfaceC90164IoA07, j2);
            case 3:
                interfaceC90164IoA07 = A07(this);
                j2 = 36321052387591394L;
                return C18N.A1V(C1DO.A0A, interfaceC90164IoA07, j2);
            case 4:
                return C18N.A1X(A07(this), 36325665160780482L) || C18N.A1X(C1CO.A08(), 36325665159797432L);
            case 5:
                objA03 = A07(this);
                j = 36324475452675688L;
                return C18N.A1X(objA03, j);
            case 6:
                A03(this);
                objA03 = C1CO.A03();
                j = 72343595910178878L;
                return C18N.A1X(objA03, j);
            case 7:
                objA03 = A07(this);
                j = 36326549921750164L;
                return C18N.A1X(objA03, j);
            case 8:
                A03(this);
                objA03 = C1CO.A03();
                j = 72343591615211577L;
                return C18N.A1X(objA03, j);
            default:
                throw C18N.A16();
        }
    }
}
