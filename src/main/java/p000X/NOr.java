package p000X;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import java.util.List;
import java.util.ListIterator;

/* loaded from: classes9.dex */
public final class NOr {
    public final C273418w A00 = AbstractC165607oQ.A0O();

    public static final ImmutableList A00(String str) {
        List listA0t;
        ImmutableList.Builder builder = ImmutableList.builder();
        if (str.length() != 0) {
            List listA04 = AbstractC22352AkD.A0y(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1).A04(AbstractC44812L6r.A15(str, "\\s+"), 0);
            if (listA04.isEmpty()) {
                listA0t = C17700kr.A00;
                String[] strArrA1b = C18N.A1b(listA0t, 0);
                builder.addAll(Arrays.asList(Arrays.copyOf(strArrA1b, strArrA1b.length)));
            } else {
                ListIterator listIteratorA0z = AbstractC93744aC.A0z(listA04);
                while (listIteratorA0z.hasPrevious()) {
                    if (C18P.A09(listIteratorA0z) != 0) {
                        listA0t = C18P.A0t(listA04, listIteratorA0z);
                        break;
                    }
                }
                listA0t = C17700kr.A00;
                String[] strArrA1b2 = C18N.A1b(listA0t, 0);
                builder.addAll(Arrays.asList(Arrays.copyOf(strArrA1b2, strArrA1b2.length)));
            }
        }
        return C1C4.A01(builder);
    }

    public static final boolean A01() {
        C1BN.A0A();
        return C18N.A1X(C1CO.A08(), 36310512526492047L);
    }

    public static final boolean A02() {
        C1BN.A0A();
        return C18N.A1X(C1CO.A08(), 36310512526033294L);
    }

    public static final boolean A03() {
        C1BN.A0A();
        return C18N.A1X(C1CO.A08(), 36318097426101622L);
    }

    public static boolean A04(C0M4 c0m4) {
        c0m4.get();
        return A01();
    }

    public final boolean A05() {
        C1BN.A0A();
        return A01() && C18N.A1X(C1CO.A08(), 36314450999648720L);
    }

    public final boolean A06(String str) {
        if (str == null) {
            C273418w.A06(this.A00).DBR("PaymentsGatingUtil", "isFbpayClientAuthToken encountered a null token");
        } else if (A05() && str.length() > 65) {
            return true;
        }
        return false;
    }
}
