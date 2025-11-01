package p000X;

import android.content.Context;
import android.text.SpannableString;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$drawable.C01925;
import com.facebook.user.model.UserKey;
import redex.C$StoreFenceHelper;

/* renamed from: X.DAf */
/* loaded from: classes6.dex */
public abstract class AbstractC27852DAf {
    public static final C33331bj A00;
    public static final C33331bj A01;
    public static final C33331bj A02;
    public static final C33331bj A03;
    public static final C33331bj A04;
    public static final UserKey A05;

    static {
        C33291be c33291beA0Z = AbstractC22352AkD.A0Z();
        Integer numValueOf = Integer.valueOf(C01925.rooms_intro_placeholder);
        c33291beA0Z.A01 = numValueOf;
        c33291beA0Z.A00 = numValueOf;
        A00 = c33291beA0Z.A00();
        C33291be c33291beA0Z2 = AbstractC22352AkD.A0Z();
        Integer numValueOf2 = Integer.valueOf(C01892.rooms_intro);
        c33291beA0Z2.A01 = numValueOf2;
        c33291beA0Z2.A00 = numValueOf2;
        A01 = c33291beA0Z2.A00();
        C33291be c33291beA0Z3 = AbstractC22352AkD.A0Z();
        AbstractC22353AkE.A1O(c33291beA0Z3, C01903.edge_to_edge_light);
        A03 = AbstractC22359AkK.A0S(c33291beA0Z3, C01903.edge_to_edge_dark);
        C33291be c33291beA0Z4 = AbstractC22352AkD.A0Z();
        AbstractC22353AkE.A1O(c33291beA0Z4, C01903.business_rtc_nux);
        A02 = AbstractC22359AkK.A0S(c33291beA0Z4, C01903.business_rtc_nux_dark);
        C33291be c33291beA0Z5 = AbstractC22352AkD.A0Z();
        c33291beA0Z5.A01 = numValueOf2;
        c33291beA0Z5.A00 = numValueOf2;
        A04 = c33291beA0Z5.A00();
        A05 = AbstractC93744aC.A0P(499600351L);
    }

    public static SpannableString A00(Context context, C0DK c0dk, MigColorScheme migColorScheme, CharSequence charSequence) {
        c0dk.A03(charSequence);
        c0dk.A03(" ");
        c0dk.A05(A04(context, migColorScheme), 33);
        c0dk.A03("Learn more");
        c0dk.A01();
        return c0dk.A00();
    }

    public static final BW5 A01(Context context, MigColorScheme migColorScheme, EnumC25948CKu enumC25948CKu, EnumC25959CLf enumC25959CLf) {
        C24750yX.A0G(migColorScheme, 1);
        int i = 2;
        switch (enumC25959CLf.ordinal()) {
            case 0:
                CAa cAa = new CAa(null, (Integer) migColorScheme.CsK(A01), (Integer) migColorScheme.CsK(A00), null);
                EnumC34131dQ enumC34131dQ = EnumC34131dQ.A70;
                C29V c29v = C29V.A09;
                C29T c29t = C29T.A0D;
                return new BW5(new BT7(DF5.A00, null, "Button", null), cAa, null, null, "The future of messaging is here", AbstractC22356AkH.A10(new BSR(enumC34131dQ, c29v, c29t, "Magic words", "Personalize your conversations with Magic Words, inside jokes have never looked so good.", null), new BSR(EnumC34131dQ.A37, c29v, c29t, "Thread stickers", "Nothing to download or install, others can simply click to join.", null), new BSR(EnumC34131dQ.A27, c29v, c29t, "Chat themes", A00(context, AbstractC165637oT.A0H(context), migColorScheme, "Change the look of your thread with one tap"), null)), true, true);
            case 1:
                return A02(migColorScheme, 1);
            case 2:
                break;
            case 3:
                i = 3;
                break;
            case 4:
                CAa cAa2 = new CAa(null, (Integer) migColorScheme.CsK(A01), (Integer) migColorScheme.CsK(A00), null);
                EnumC34131dQ enumC34131dQ2 = EnumC34131dQ.A70;
                C29V c29v2 = C29V.A09;
                C29T c29t2 = C29T.A0D;
                return new BW5(new BT7(DF7.A00, null, "Button", null), cAa2, null, null, "The future of messaging is here", AbstractC22356AkH.A10(new BSR(enumC34131dQ2, c29v2, c29t2, "Magic words for magic moments.", null, null), new BSR(EnumC34131dQ.A37, c29v2, c29t2, "Stickers are louder than words.", null, null), new BSR(EnumC34131dQ.A27, c29v2, c29t2, "Besties use chat themes.", null, null)), true, true);
            case 5:
                return new BW5(new BT7(DF8.A00, null, "Button", null), new CAa(null, (Integer) migColorScheme.CsK(A01), (Integer) migColorScheme.CsK(A00), null), A00(context, AbstractC165637oT.A0H(context), migColorScheme, "With a suite of expression tools, we\u2019re giving texting a well overdue makeover. Have closer conversations with your closest friends."), null, "The future of messaging is here", null, true, true);
            case 6:
                CAa cAa3 = new CAa(null, (Integer) migColorScheme.CsK(A01), (Integer) migColorScheme.CsK(A00), null);
                EnumC34131dQ enumC34131dQ3 = EnumC34131dQ.A1o;
                C29V c29v3 = C29V.A09;
                C29T c29t3 = C29T.A0D;
                return new BW5(new BT7(DFA.A00, null, "Button", null), cAa3, "You can now allow more people to start conversations with you. Or, adjust your settings to hide messages from certain groups, including:", null, "The future of messaging is here", AbstractC22356AkH.A10(BSR.A00(enumC34131dQ3, c29v3, c29t3, "Friends of your Facebook friends"), BSR.A00(enumC34131dQ3, c29v3, c29t3, "People with your phone number"), BSR.A00(enumC34131dQ3, c29v3, c29t3, "Others you\u2019re connected to outside of Messenger")), true, true);
            case 7:
                CAX cax = new CAX(CO9.A05, 1.588983f, C18O.A1W(enumC25948CKu, EnumC25948CKu.A02));
                EnumC34131dQ enumC34131dQ4 = EnumC34131dQ.A70;
                C29V c29v4 = C29V.A09;
                C29T c29t4 = C29T.A0D;
                return new BW5(new BT7(DF4.A00, null, "Button", null), cax, null, null, "The future of messaging is here", AbstractC22356AkH.A10(new BSR(enumC34131dQ4, c29v4, c29t4, "Magic words", "Personalize your conversations with Magic Words, inside jokes have never looked so good.", null), new BSR(EnumC34131dQ.A37, c29v4, c29t4, "Thread stickers", "Nothing to download or install, others can simply click to join.", null), new BSR(EnumC34131dQ.A27, c29v4, c29t4, "Chat themes", A00(context, AbstractC165637oT.A0H(context), migColorScheme, "Change the look of your thread with one tap"), null)), true, true);
            default:
                throw C18N.A16();
        }
        return A02(migColorScheme, i);
    }

    public static final BW5 A02(MigColorScheme migColorScheme, int i) {
        String str = i != 1 ? i != 2 ? "People with Instagram accounts Use chat themes to decorate threads This is awesome" : "People with Instagram accounts Use chat themes to decorate threads" : "People with Instagram accounts ";
        CAa cAa = new CAa(null, (Integer) migColorScheme.CsK(A01), (Integer) migColorScheme.CsK(A00), null);
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A70;
        C29V c29v = C29V.A09;
        C29T c29t = C29T.A0D;
        return new BW5(new BT7(DF6.A00, null, "Button", null), cAa, null, null, "The future of messaging is here", AbstractC22356AkH.A10(BSR.A00(enumC34131dQ, c29v, c29t, str), BSR.A00(EnumC34131dQ.A37, c29v, c29t, str), BSR.A00(EnumC34131dQ.A27, c29v, c29t, str)), true, true);
    }

    public static final BW6 A03(C0X0 c0x0, C41681s6 c41681s6, MigColorScheme migColorScheme, CLV clv) {
        C24750yX.A0G(migColorScheme, 1);
        if (clv.ordinal() != 0) {
            throw C18N.A16();
        }
        CAa cAa = new CAa(null, (Integer) migColorScheme.CsK(A01), (Integer) migColorScheme.CsK(A00), null);
        Context context = c41681s6.A0C;
        SpannableString spannableStringA00 = A00(context, AbstractC165637oT.A0H(context), migColorScheme, "With a suite of expression tools, we\u2019re giving texting a well overdue makeover. Have closer conversations with your closest friends.");
        C29Y c29y = C29X.A02;
        C29X c29xA0N = AbstractC22363AkO.A0N(null, EnumC45451zD.A07, 0, AbstractC22359AkK.A07());
        EnumC25925CJx enumC25925CJx = EnumC25925CJx.A04;
        C24777BlG c24777BlG = new C24777BlG();
        c24777BlG.A04 = migColorScheme;
        c24777BlG.A08 = "phoneNumber1";
        c24777BlG.A01 = c0x0;
        c24777BlG.A06 = "Mobile number";
        c24777BlG.A05 = "";
        c24777BlG.A09 = true;
        c24777BlG.A00 = 8388627;
        c24777BlG.A03 = enumC25925CJx;
        c24777BlG.A07 = "US";
        c24777BlG.A02 = c29xA0N;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new BW6(c24777BlG, new BT7(DF9.A00, null, "Button", null), null, cAa, "The future of messaging is here", spannableStringA00, null, null, null, null, true, true);
    }

    public static final AbstractC30254EFd A04(Context context, MigColorScheme migColorScheme) {
        return AbstractC165627oS.A0p().A00(context, DFB.A00, C29V.A07, migColorScheme, C0RG.A01, "Learn more");
    }
}
