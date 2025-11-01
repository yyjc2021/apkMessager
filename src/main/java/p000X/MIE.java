package p000X;

import com.facebook.orca.R;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'A0B' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:372)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:337)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:322)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes9.dex */
public final class MIE {
    public static final /* synthetic */ MIE[] A00;
    public static final MIE A01;
    public static final MIE A02;
    public static final MIE A03;
    public static final MIE A04;
    public static final MIE A05;
    public static final MIE A06;
    public static final MIE A07;
    public static final MIE A08;
    public static final MIE A09;
    public static final MIE A0A;
    public static final MIE A0B;
    public static final MIE A0C;
    public static final MIE A0D;
    public static final MIE A0E;
    public static final MIE A0F;
    public static final MIE A0G;
    public static final MIE A0H;
    public static final MIE A0I;
    public static final MIE A0J;
    public static final MIE A0K;
    public static final MIE A0L;
    public static final MIE A0M;
    public static final MIE A0N;
    public static final MIE A0O;
    public static final MIE A0P;
    public final int mActionBarTitleResId;
    public final String mAnalyticsEvent;
    public final String mAuthFlowStepType;
    public final int mExplanationTextResId;
    public final MFD mFragmentProvider;
    public final int mHeaderTextResId;
    public final boolean mIsNuxFlow;
    public final int mPageId;
    public final String mPinFlowLoggingEvent;
    public final boolean mShowActionButton;
    public final boolean mShowForgotLink;
    public final boolean mShowSkipLink;

    static {
        MFD mfd = MFD.A03;
        A0B = new MIE(mfd, "CREATE_V2", "p2p_set_pin", null, "set_new_pin_page", 0, 2132022607, 2132030204, 2132030205, R.id._name_removed__res_0x7f0b1072, false, false, false, false);
        A0C = new MIE(mfd, "CREATE_V3", "p2p_set_pin", "CREATE_PIN", "set_new_pin_page", 1, 2132022607, 0, 2132022608, R.id._name_removed__res_0x7f0b1072, false, false, false, false);
        A0K = new MIE(mfd, "RESET_CREATE", "p2p_reset_pin", "CREATE_PIN", "set_new_pin_reset_page", 2, 2132022639, 0, 2132022610, R.id._name_removed__res_0x7f0b1079, false, false, false, false);
        A0A = new MIE(mfd, "CREATE_NUX", "p2p_set_pin", null, "set_new_pin_page", 3, 2132022607, 2132030204, 2132030205, R.id._name_removed__res_0x7f0b1072, true, false, false, true);
        A08 = new MIE(mfd, "CREATE_CONFIRMATION_V2", null, null, "reenter_new_pin_page", 4, 2132022599, 0, 2132030205, R.id._name_removed__res_0x7f0b1071, false, false, false, false);
        A09 = new MIE(mfd, "CREATE_CONFIRMATION_V3", null, "CONFIRM_PIN", "reenter_new_pin_page", 5, 2132022599, 0, 2132022608, R.id._name_removed__res_0x7f0b1071, false, false, false, false);
        A0L = new MIE(mfd, "RESET_CREATE_CONFIRMATION", null, "CONFIRM_PIN", "reenter_new_reset_pin_page", 6, 2132022598, 0, 2132022610, R.id._name_removed__res_0x7f0b107a, false, false, false, false);
        A07 = new MIE(mfd, "CREATE_CONFIRMATION_NUX", null, null, "reenter_new_pin_page", 7, 2132022599, 0, 2132030205, R.id._name_removed__res_0x7f0b1071, true, false, false, false);
        A05 = new MIE(mfd, "CHANGE_ENTER_OLD_V2", "p2p_confirm_pin", null, "reenter_new_pin_page", 8, 2132022678, 0, 2132030212, R.id._name_removed__res_0x7f0b106f, false, false, true, false);
        MIE mie = new MIE(mfd, "CHANGE_ENTER_OLD_V3", "p2p_confirm_pin", "VERIFY_PIN", "reenter_new_pin_page", 9, 2132022678, 0, NOo.A02() ? 2132026871 : 2132022679, R.id._name_removed__res_0x7f0b1070, false, false, true, false);
        A06 = mie;
        MIE mie2 = new MIE(mfd, "CHANGE_CREATE_NEW_V2", null, null, null, 10, 2132030196, 0, 2132030194, R.id._name_removed__res_0x7f0b106d, false, false, false, false);
        A03 = mie2;
        MIE mie3 = new MIE(mfd, "CHANGE_CREATE_NEW_V3", null, "CREATE_PIN", null, 11, 2132030197, 0, 2132030195, R.id._name_removed__res_0x7f0b106e, false, false, false, false);
        A04 = mie3;
        MIE mie4 = new MIE(mfd, "CHANGE_CREATE_NEW_CONFIRMATION_V2", null, null, null, 12, 2132030200, 0, 2132030198, R.id._name_removed__res_0x7f0b106b, false, false, false, false);
        A01 = mie4;
        MIE mie5 = new MIE(mfd, "CHANGE_CREATE_NEW_CONFIRMATION_V3", null, "CONFIRM_PIN", null, 13, 2132022598, 0, 2132030199, R.id._name_removed__res_0x7f0b106c, false, false, false, false);
        A02 = mie5;
        MIE mie6 = new MIE(mfd, "UPDATE_V2", "p2p_pin_status_update", null, "pin_status_update_page", 14, 2132022678, 0, 2132030211, R.id._name_removed__res_0x7f0b107c, false, false, true, false);
        A0O = mie6;
        MIE mie7 = new MIE(mfd, "DELETE_V2", "p2p_initiate_delete_pin", null, "initiate_delete_pin_page", 15, 2132022678, 0, 2132030230, R.id._name_removed__res_0x7f0b1073, false, false, true, false);
        A0D = mie7;
        MFD mfd2 = MFD.A01;
        MIE mie8 = new MIE(mfd2, "DELETE_WITH_PASSWORD_V2", null, null, null, 16, 2132030209, 2132030206, 2132030207, R.id._name_removed__res_0x7f0b1074, false, true, false, false);
        A0E = mie8;
        MFD mfd3 = MFD.A02;
        MIE mie9 = new MIE(mfd3, "DELETE_WITH_PASSWORD_V3", null, null, null, 17, 2132030208, 2132022641, 2132022642, R.id._name_removed__res_0x7f0b1075, false, true, false, false);
        A0F = mie9;
        MIE mie10 = new MIE(mfd, "VERIFY_V2", "p2p_enter_pin", "VERIFY_PIN", "verify_pin_page", 18, 2132022678, 0, 2132030231, R.id._name_removed__res_0x7f0b107d, false, false, true, false);
        A0P = mie10;
        MIE mie11 = new MIE(MFD.A04, "PIN_LOCKED", null, null, null, 19, 2132030192, 0, 2132030191, R.id._name_removed__res_0x7f0b1078, false, false, false, false);
        A0J = mie11;
        MIE mie12 = new MIE(mfd2, "RESET_V2", "p2p_reset_pin", null, "reset_pin_page", 20, 2132022639, 2132030220, 2132030223, R.id._name_removed__res_0x7f0b107b, false, true, false, false);
        A0M = mie12;
        MIE mie13 = new MIE(mfd3, "RESET_V3", "p2p_reset_pin", null, "reset_pin_page", 21, 2132022639, 2132022641, 2132022642, R.id._name_removed__res_0x7f0b107b, false, true, false, false);
        A0N = mie13;
        MIE mie14 = new MIE(mfd3, "FORGOT_PIN", "p2p_forgot_reset_pin", null, "forgot_reset_pin_page", 22, 2132030215, 2132022641, 2132022642, R.id._name_removed__res_0x7f0b1076, false, true, false, false);
        A0H = mie14;
        MIE mie15 = new MIE(MFD.A00, "PIN_CREATION_CONFIRMED_V2", "p2p_pin_set", null, "success", 23, 2132030226, 2132030224, 2132030225, R.id._name_removed__res_0x7f0b1077, false, true, false, false);
        A0I = mie15;
        MIE mie16 = new MIE(mfd, "DISABLE", "p2p_initiate_delete_pin", "VERIFY_PIN", "initiate_delete_pin_page", 24, 2132022678, 0, 2132030231, R.id._name_removed__res_0x7f0b1073, false, false, true, false);
        A0G = mie16;
        A00 = new MIE[]{A0B, A0C, A0K, A0A, A08, A09, A0L, A07, A05, mie, mie2, mie3, mie4, mie5, mie6, mie7, mie8, mie9, mie10, mie11, mie12, mie13, mie14, mie15, mie16, new MIE(MFD.A05, "RESET_PIN_BY_CVV_PAYPAL", "p2p_forgot_reset_pin", null, "forgot_reset_pin_page", 25, 2132030215, 0, 2132022642, R.id._name_removed__res_0x7f0b1076, false, false, false, false)};
    }

    public MIE(MFD mfd, String str, String str2, String str3, String str4, int i, int i2, int i3, int i4, int i5, boolean z, boolean z2, boolean z3, boolean z4) {
        this.mPageId = i5;
        this.mActionBarTitleResId = i2;
        this.mHeaderTextResId = i4;
        this.mExplanationTextResId = i3;
        this.mFragmentProvider = mfd;
        this.mAnalyticsEvent = str2;
        this.mShowForgotLink = z3;
        this.mShowSkipLink = z4;
        this.mShowActionButton = z2;
        this.mIsNuxFlow = z;
        this.mPinFlowLoggingEvent = str4;
        this.mAuthFlowStepType = str3;
    }

    public static MIE valueOf(String str) {
        return (MIE) Enum.valueOf(MIE.class, str);
    }

    public static MIE[] values() {
        return (MIE[]) A00.clone();
    }
}
