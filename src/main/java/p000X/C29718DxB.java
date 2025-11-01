package p000X;

import java.text.NumberFormat;
import java.util.Currency;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.DxB, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29718DxB extends C0RQ implements Function1 {
    public final /* synthetic */ C28538DcS $controller;
    public final /* synthetic */ Currency $currency;
    public final /* synthetic */ NumberFormat $currencyFormatter;
    public final /* synthetic */ Function2 $internallyUpdateText;
    public final /* synthetic */ double $maxValueAdjusted;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29718DxB(C28538DcS c28538DcS, NumberFormat numberFormat, Currency currency, Function2 function2, double d) {
        super(1);
        this.$internallyUpdateText = function2;
        this.$currency = currency;
        this.$maxValueAdjusted = d;
        this.$controller = c28538DcS;
        this.$currencyFormatter = numberFormat;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        String str;
        Function2 function2;
        C27484Cvt c27484Cvt = (C27484Cvt) obj;
        C24750yX.A0G(c27484Cvt, 0);
        String strA00 = c27484Cvt.A00();
        if (strA00.length() != 0) {
            String strA01 = AbstractC22352AkD.A0y("\\D").A01(strA00, "");
            if (strA01.length() != 0) {
                double d = Double.parseDouble(strA01) / Math.pow(10.0d, this.$currency.getDefaultFractionDigits());
                if (d >= this.$maxValueAdjusted) {
                    function2 = this.$internallyUpdateText;
                    str = this.$controller.A03;
                } else if (d > 0.0d) {
                    str = this.$currencyFormatter.format(d);
                    if (strA00.equals(str)) {
                        AbstractC22354AkF.A1Y(strA00, this.$internallyUpdateText, false);
                    } else {
                        C28538DcS c28538DcS = this.$controller;
                        C24750yX.A0G(str, 0);
                        c28538DcS.A03 = str;
                        function2 = this.$internallyUpdateText;
                    }
                } else {
                    this.$controller.A03 = "";
                    AbstractC22354AkF.A1Y("", this.$internallyUpdateText, true);
                }
                AbstractC22354AkF.A1Y(str, function2, true);
            } else {
                AbstractC22354AkF.A1Y("", this.$internallyUpdateText, true);
            }
        }
        return C0Es.A00;
    }
}
