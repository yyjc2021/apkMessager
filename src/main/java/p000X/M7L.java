package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class M7L extends M7M {
    public final String buttonText;
    public final EnumC46639MIv ctaType;
    public final String exceptionDescription;
    public final int exceptionErrorCode;
    public final String exceptionErrorTitle;

    public M7L(EnumC46639MIv enumC46639MIv, String str, String str2, String str3) {
        C24750yX.A0J(str, str2);
        C46718MMy c46718MMy = new C46718MMy();
        super(0, str, str2);
        this.paymentErrorCode = 0;
        this.paymentErrorTitle = str;
        this.paymentErrorDescription = str2;
        this.primaryCta = c46718MMy;
        this.secondaryCta = null;
        this.errorFormFieldId = null;
        this.extraData = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.exceptionErrorCode = 0;
        this.exceptionErrorTitle = str;
        this.exceptionDescription = str2;
        this.buttonText = str3;
        this.ctaType = enumC46639MIv;
    }
}
