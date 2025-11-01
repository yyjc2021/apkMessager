package p000X;

import android.os.LocaleList;
import android.text.Spannable;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.LocaleSpan;
import android.text.style.RelativeSizeSpan;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;

/* loaded from: classes11.dex */
public abstract class THo {
    public static final void A00(Spannable spannable, C59749Twk c59749Twk, int i, int i2) {
        if (c59749Twk != null) {
            ArrayList arrayListA1R = AnonymousClass177.A1R(c59749Twk);
            Iterator it = c59749Twk.iterator();
            while (it.hasNext()) {
                arrayListA1R.add(((C57303Skq) it.next()).A00);
            }
            Locale[] localeArr = (Locale[]) arrayListA1R.toArray(new Locale[0]);
            spannable.setSpan(new LocaleSpan(new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length))), i, i2, 33);
        }
    }

    public static final void A01(Spannable spannable, InterfaceC60178UCi interfaceC60178UCi, int i, int i2, long j) {
        Object relativeSizeSpan;
        long jA01 = C58567TSv.A01(j);
        if (jA01 == 4294967296L) {
            relativeSizeSpan = new AbsoluteSizeSpan(C09670Ly.A01(interfaceC60178UCi.DF9(j)), false);
        } else if (jA01 != 8589934592L) {
            return;
        } else {
            relativeSizeSpan = new RelativeSizeSpan(AbstractC56224RyX.A03(j));
        }
        spannable.setSpan(relativeSizeSpan, i, i2, 33);
    }
}
