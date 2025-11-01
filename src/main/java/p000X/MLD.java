package p000X;

import com.facebookpay.offsite.models.message.PaymentDetailChangeTypes$Companion;
import com.google.common.base.Preconditions;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'A03' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes9.dex */
public final class MLD implements InterfaceC50449OTe {
    public static final /* synthetic */ MLD[] A00;
    public static final MLD A01;
    public static final MLD A02;
    public static final MLD A03;
    public static final MLD A04;
    public static final MLD A05;
    public static final MLD A06;
    public static final MLD A07;
    public static final MLD A08;
    public static final MLD A09;
    public static final MLD A0A;
    public static final MLD A0B;
    public static final MLD A0C;
    public static final MLD A0D;
    public static final MLD A0E;
    public static final MLD A0F;
    public final EnumC46582MGm purchaseInfo;

    static {
        EnumC46582MGm enumC46582MGm = EnumC46582MGm.CONTACT_INFO;
        MLD mld = new MLD(enumC46582MGm, "CONTACT_EMAIL", 0);
        A03 = mld;
        MLD mld2 = new MLD(enumC46582MGm, "CONTACT_INFO", 1);
        A04 = mld2;
        MLD mld3 = new MLD(EnumC46582MGm.CONTACT_NAME, "CONTACT_NAME", 2);
        A05 = mld3;
        MLD mld4 = new MLD(enumC46582MGm, "CONTACT_PHONE", 3);
        A06 = mld4;
        MLD mld5 = new MLD(EnumC46582MGm.MEMO, "MEMO", 4);
        A08 = mld5;
        EnumC46582MGm enumC46582MGm2 = EnumC46582MGm.NOTE;
        MLD mld6 = new MLD(enumC46582MGm2, "NOTES", 5);
        A09 = mld6;
        MLD mld7 = new MLD(enumC46582MGm2, "COMMENT", 6);
        A02 = mld7;
        MLD mld8 = new MLD(EnumC46582MGm.COUPON_CODE, "COUPON_CODE", 7);
        A07 = mld8;
        MLD mld9 = new MLD(EnumC46582MGm.CHECKOUT_INFO, "CHECKOUT_INFO", 8);
        A01 = mld9;
        MLD mld10 = new MLD(EnumC46582MGm.CHECKOUT_OPTIONS, "OPTIONS", 9);
        A0A = mld10;
        MLD mld11 = new MLD(EnumC46582MGm.PAYMENT_METHOD, "PAYMENT_METHOD", 10);
        A0B = mld11;
        MLD mld12 = new MLD(EnumC46582MGm.AUTHENTICATION, "PIN_AND_FINGERPRINT", 11);
        A0C = mld12;
        MLD mld13 = new MLD(EnumC46582MGm.PRICE_AMOUNT_INPUT, "PRICE_AMOUNT_INPUT", 12);
        A0D = mld13;
        MLD mld14 = new MLD(EnumC46582MGm.PRICE_SELECTOR, "PRICE_SELECTOR", 13);
        A0E = mld14;
        MLD mld15 = new MLD(EnumC46582MGm.MAILING_ADDRESS, PaymentDetailChangeTypes$Companion.SHIPPING_ADDRESS, 14);
        A0F = mld15;
        A00 = new MLD[]{mld, mld2, mld3, mld4, mld5, mld6, mld7, mld8, mld9, mld10, mld11, mld12, mld13, mld14, mld15, new MLD(EnumC46582MGm.FREE_TRIAL, "FREE_TRIAL", 15)};
    }

    public MLD(EnumC46582MGm enumC46582MGm, String str, int i) {
        this.purchaseInfo = enumC46582MGm;
    }

    public static MLD A00(String str) {
        InterfaceC50449OTe interfaceC50449OTeA00 = AbstractC47124Mck.A00(str, values());
        Preconditions.checkNotNull(interfaceC50449OTeA00);
        return (MLD) interfaceC50449OTeA00;
    }

    public static MLD valueOf(String str) {
        return (MLD) Enum.valueOf(MLD.class, str);
    }

    public static MLD[] values() {
        return (MLD[]) A00.clone();
    }

    @Override // p000X.InterfaceC50449OTe
    public /* bridge */ /* synthetic */ Object getValue() {
        return AbstractC44814L6t.A0p(this);
    }

    @Override // java.lang.Enum
    public String toString() {
        return AbstractC44814L6t.A0p(this);
    }
}
