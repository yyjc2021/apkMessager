package p000X;

import com.facebook.ipc.inspiration.config.InspirationStartReason;
import com.google.common.base.Enums;
import java.util.Locale;

/* loaded from: classes10.dex */
public abstract class QSo {
    public static final Pj7 A00(String str) {
        if (str == null) {
            return Pj7.A0W;
        }
        Locale locale = Locale.US;
        C24750yX.A0D(locale);
        Object objMo10or = Enums.getIfPresent(Pj7.class, AbstractC44810L6p.A0u(locale, str)).mo10or(Pj7.A0W);
        C24750yX.A0F(objMo10or);
        return (Pj7) objMo10or;
    }

    public static final InspirationStartReason A01(Pj7 pj7, EnumC52241Phl enumC52241Phl) {
        String strA00 = AbstractC36434HSp.A00(48);
        QR2 qr2 = new QR2();
        qr2.A00(pj7);
        qr2.A02(strA00);
        qr2.A01(enumC52241Phl);
        return new InspirationStartReason(qr2);
    }
}
