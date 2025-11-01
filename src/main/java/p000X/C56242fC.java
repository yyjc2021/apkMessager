package p000X;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.List;
import java.util.ListIterator;

/* renamed from: X.2fC */
/* loaded from: classes2.dex */
public final class C56242fC {
    public final C273418w A00 = C273518x.A00(65727);

    public static final C56262fE A00(C56242fC c56242fC, String str) {
        List listA0p;
        int length = str.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            int i2 = length;
            if (!z) {
                i2 = i;
            }
            boolean z2 = C24750yX.A00(str.charAt(i2), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                }
                length--;
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        if (str.subSequence(i, length + 1).toString().length() == 0) {
            return new C56262fE();
        }
        List listA04 = new C03L(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1).A04(str, 0);
        if (listA04.isEmpty()) {
            listA0p = C17700kr.A00;
        } else {
            ListIterator listIterator = listA04.listIterator(listA04.size());
            while (listIterator.hasPrevious()) {
                if (((String) listIterator.previous()).length() != 0) {
                    listA0p = AbstractC12100Xa.A0p(listA04, listIterator.nextIndex() + 1);
                    break;
                }
            }
            listA0p = C17700kr.A00;
        }
        String[] strArr = (String[]) listA0p.toArray(new String[0]);
        C56262fE c56262fE = new C56262fE(strArr.length);
        for (String str2 : strArr) {
            int length2 = str2.length() - 1;
            int i3 = 0;
            boolean z3 = false;
            while (i3 <= length2) {
                int i4 = length2;
                if (!z3) {
                    i4 = i3;
                }
                boolean z4 = C24750yX.A00(str2.charAt(i4), 32) <= 0;
                if (z3) {
                    if (!z4) {
                        break;
                    }
                    length2--;
                } else if (z4) {
                    i3++;
                } else {
                    z3 = true;
                }
            }
            String string = str2.subSequence(i3, length2 + 1).toString();
            if (string.length() != 0) {
                try {
                    c56262fE.A00.A08(Integer.parseInt(string), c56262fE);
                } catch (NumberFormatException e) {
                    C273418w.A06(c56242fC.A00).softReport("SiblingSessionLogger", AbstractC10760Rg.A0Z("Parse error for QPL id: ", string), e);
                }
            }
        }
        return c56262fE;
    }
}
