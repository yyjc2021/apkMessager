package p000X;

import android.os.Parcelable;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.payments.currency.CurrencyAmount;
import java.math.BigDecimal;

/* renamed from: X.LuO, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC46230LuO extends AbstractC1518678r {
    public ThreadSummary A00;

    public static CurrencyAmount A00(C58462jc c58462jc) {
        String strA0l;
        BigDecimal bigDecimal;
        Parcelable.Creator creator = CurrencyAmount.CREATOR;
        HT4 ht4A0J = C18N.A0J(c58462jc, C58462jc.class, -568548582, -1679994693);
        if (ht4A0J == null) {
            strA0l = "USD";
            bigDecimal = BigDecimal.ZERO;
        } else {
            strA0l = AbstractC44810L6p.A0l(ht4A0J);
            bigDecimal = new BigDecimal(ht4A0J.A0t(-1413853096));
        }
        return new CurrencyAmount(strA0l, bigDecimal);
    }
}
