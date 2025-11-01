package p000X;

import android.os.LocaleList;
import java.util.ArrayList;
import java.util.Locale;
import redex.C$StoreFenceHelper;

/* renamed from: X.Sn4, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57425Sn4 {
    public static final C59749Twk A00() {
        C59749Twk c59749Twk;
        C58750Tc2 c58750Tc2 = (C58750Tc2) AbstractC57775Sux.A00;
        LocaleList localeList = LocaleList.getDefault();
        synchronized (c58750Tc2.A02) {
            c59749Twk = c58750Tc2.A01;
            if (c59749Twk == null || localeList != c58750Tc2.A00) {
                int size = localeList.size();
                ArrayList arrayListA0u = AnonymousClass001.A0u(size);
                for (int i = 0; i < size; i++) {
                    Locale locale = localeList.get(i);
                    C57303Skq c57303Skq = new C57303Skq();
                    c57303Skq.A00 = locale;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0u.add(c57303Skq);
                }
                c59749Twk = new C59749Twk();
                c59749Twk.A01 = arrayListA0u;
                c59749Twk.A00 = arrayListA0u.size();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c58750Tc2.A00 = localeList;
                c58750Tc2.A01 = c59749Twk;
            }
        }
        return c59749Twk;
    }
}
