package p000X;

/* renamed from: X.MbJ */
/* loaded from: classes9.dex */
public abstract class AbstractC47039MbJ {
    public static final void A00(C99544kt c99544kt, BTK btk, Boolean bool, Integer num) {
        String str;
        c99544kt.A00 = (EnumC99524kr) btk.A01;
        c99544kt.A01("prompt_view_type", 1 - AnonymousClass001.A01(btk.A03) != 0 ? "bottomsheet" : "softkeyboard");
        c99544kt.A01("is_bloks_screen", ECH.A10(null, bool));
        if (num != null) {
            switch (num.intValue()) {
                case 1:
                    str = "biometric";
                    break;
                case 2:
                    str = "ads_billing";
                    break;
                default:
                    str = "cvv";
                    break;
            }
        } else {
            str = null;
        }
        c99544kt.A01(AbstractC93724aA.A00(1691), str);
        Integer num2 = (Integer) btk.A02;
        c99544kt.A01("bottomsheet_variant", num2 != null ? N4b.A00(num2) : null);
    }
}
