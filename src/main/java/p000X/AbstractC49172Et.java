package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/* renamed from: X.2Et, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC49172Et {
    /* JADX WARN: Removed duplicated region for block: B:21:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C78283kM A00(C2Ee c2Ee, List list) {
        String str;
        Boolean bool;
        String str2;
        InterfaceC163507kZ interfaceC163507kZ;
        String str3;
        if (list == null || list.isEmpty()) {
            throw new C79383mU("Missing context in config");
        }
        int size = list.size();
        C110295Eu[] c110295EuArr = new C110295Eu[size];
        C110305Ev[] c110305EvArr = new C110305Ev[size];
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            C110265Er c110265Er = (C110265Er) it.next();
            String strA00 = C49182Eu.A00(c110265Er.A02);
            String str4 = c110265Er.A00;
            if (str4 == null || strA00 == null) {
                throw new C79383mU("Bad context identifier", str4);
            }
            C110305Ev c110305Ev = new C110305Ev();
            List<C110275Es> list2 = c110265Er.A03;
            if (list2 != null) {
                for (C110275Es c110275Es : list2) {
                    String str5 = c110275Es.A00;
                    final String str6 = c110275Es.A01;
                    final List list3 = c110275Es.A02;
                    if (str5 == null) {
                        throw new C79383mU("Missing bucket name");
                    }
                    if (str6 == null) {
                        throw new C79383mU("Missing bucket strategy", str5);
                    }
                    final String lowerCase = str5.toLowerCase(Locale.US);
                    int iHashCode = str6.hashCode();
                    switch (iHashCode) {
                        case 3392903:
                            str = StrictModeDI.empty;
                            if (str6.equals(str)) {
                                bool = true;
                                break;
                            } else {
                                bool = false;
                                break;
                            }
                        case 104980213:
                            str = "nnull";
                            if (str6.equals(str)) {
                            }
                            break;
                        case 1509016093:
                            str = "catch_all";
                            if (str6.equals(str)) {
                            }
                            break;
                    }
                    if (bool.booleanValue()) {
                        interfaceC163507kZ = new InterfaceC163507kZ(lowerCase, str6, list3) { // from class: X.5Ex
                            public final String A00;
                            public final String A01;

                            {
                                if (list3 != null && !list3.isEmpty()) {
                                    throw new C79383mU("Mismatching number of values", lowerCase);
                                }
                                this.A00 = lowerCase;
                                this.A01 = str6;
                            }

                            @Override // p000X.InterfaceC163507kZ
                            public boolean Bit(C49182Eu c49182Eu) {
                                switch (this.A01) {
                                    case "null":
                                        return "NULL".equals(c49182Eu.A01);
                                    case "nnull":
                                        return !"NULL".equals(c49182Eu.A01);
                                    case "catch_all":
                                        return true;
                                    default:
                                        return false;
                                }
                            }

                            @Override // p000X.InterfaceC163507kZ
                            public String getName() {
                                return this.A00;
                            }
                        };
                    } else if (!str6.equals("same")) {
                        switch (iHashCode) {
                            case 3244:
                                str2 = "eq";
                                if (str6.equals(str2)) {
                                    switch (iHashCode) {
                                        case -567445985:
                                            str3 = "contains";
                                            break;
                                        case 3365:
                                            str3 = "in";
                                            break;
                                        case 109075:
                                            str3 = "nin";
                                            break;
                                        case 108392519:
                                            str3 = "regex";
                                            break;
                                        default:
                                            throw new C79383mU("Unknown bucket definition", AbstractC10760Rg.A0k(lowerCase, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, str6));
                                    }
                                    if (!str6.equals(str3)) {
                                        throw new C79383mU("Unknown bucket definition", AbstractC10760Rg.A0k(lowerCase, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, str6));
                                    }
                                    interfaceC163507kZ = new InterfaceC163507kZ(lowerCase, str6, list3) { // from class: X.2wh
                                        public final String A00;
                                        public final List A01;
                                        public final Pattern A02;
                                        public final String A03;

                                        {
                                            this.A03 = lowerCase;
                                            this.A00 = str6;
                                            this.A01 = list3;
                                            switch (str6) {
                                                case "contains":
                                                    if (list3 == null || list3.size() != 1) {
                                                        throw new C79383mU("Mismatching number of values", lowerCase);
                                                    }
                                                    return;
                                                case "in":
                                                case "nin":
                                                    if (list3 == null || list3.isEmpty()) {
                                                        throw new C79383mU("Mismatching number of values", lowerCase);
                                                    }
                                                    return;
                                                case "regex":
                                                    if (list3 == null || list3.size() != 1) {
                                                        throw new C79383mU("Mismatching number of values", lowerCase);
                                                    }
                                                    try {
                                                        this.A02 = Pattern.compile(C18N.A0w(list3, 0));
                                                        return;
                                                    } catch (PatternSyntaxException unused) {
                                                        throw new C79383mU("Regex syntax error", lowerCase);
                                                    }
                                                default:
                                                    throw new C79383mU("Illegal string strategy", lowerCase);
                                            }
                                        }

                                        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                                        @Override // p000X.InterfaceC163507kZ
                                        public boolean Bit(C49182Eu c49182Eu) {
                                            String string = c49182Eu.toString();
                                            String str7 = this.A00;
                                            switch (str7.hashCode()) {
                                                case -567445985:
                                                    if (str7.equals("contains")) {
                                                        return string.contains((CharSequence) this.A01.get(0));
                                                    }
                                                    return false;
                                                case 3365:
                                                    if (str7.equals("in")) {
                                                        return this.A01.contains(string);
                                                    }
                                                    return false;
                                                case 109075:
                                                    if (str7.equals("nin")) {
                                                        return !this.A01.contains(string);
                                                    }
                                                    return false;
                                                case 108392519:
                                                    if (str7.equals("regex")) {
                                                        return C18O.A1V(string, this.A02);
                                                    }
                                                    return false;
                                                default:
                                                    return false;
                                            }
                                        }

                                        @Override // p000X.InterfaceC163507kZ
                                        public String getName() {
                                            return this.A03;
                                        }
                                    };
                                    break;
                                } else {
                                    interfaceC163507kZ = new InterfaceC163507kZ(lowerCase, str6, list3) { // from class: X.2wg
                                        public final double A00;
                                        public final double A01;
                                        public final String A02;
                                        public final String A03;

                                        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                                        {
                                            this.A03 = lowerCase;
                                            this.A02 = str6;
                                            char c = '\uffff';
                                            switch (str6.hashCode()) {
                                                case 98322:
                                                    if (str6.equals("ccr")) {
                                                        c = 0;
                                                        break;
                                                    }
                                                    break;
                                                case 98694:
                                                    if (str6.equals("cor")) {
                                                        c = 1;
                                                        break;
                                                    }
                                                    break;
                                                case 109854:
                                                    if (str6.equals("ocr")) {
                                                        c = 2;
                                                        break;
                                                    }
                                                    break;
                                                case 110226:
                                                    if (str6.equals("oor")) {
                                                        c = 3;
                                                        break;
                                                    }
                                                    break;
                                            }
                                            int size2 = list3.size();
                                            switch (c) {
                                                case 0:
                                                case 1:
                                                case 2:
                                                case 3:
                                                    if (size2 != 2) {
                                                        throw new C79383mU("Mismatching number of values", lowerCase);
                                                    }
                                                    try {
                                                        double d = Double.parseDouble(C18N.A0w(list3, 0));
                                                        this.A00 = d;
                                                        double d2 = Double.parseDouble(C18N.A0w(list3, 1));
                                                        this.A01 = d2;
                                                        if (d >= d2) {
                                                            throw new C79383mU("Bad values order", lowerCase);
                                                        }
                                                        return;
                                                    } catch (NumberFormatException unused) {
                                                        throw new C79383mU("Bad number format", lowerCase);
                                                    }
                                                default:
                                                    if (size2 != 1) {
                                                        throw new C79383mU("Mismatching number of values", lowerCase);
                                                    }
                                                    try {
                                                        this.A00 = Double.parseDouble(C18N.A0w(list3, 0));
                                                        return;
                                                    } catch (NumberFormatException unused2) {
                                                        throw new C79383mU("Bad number format", lowerCase);
                                                    }
                                            }
                                        }

                                        /* JADX WARN: Removed duplicated region for block: B:49:0x0094 A[RETURN] */
                                        /* JADX WARN: Removed duplicated region for block: B:57:0x00a9 A[RETURN] */
                                        /* JADX WARN: Removed duplicated region for block: B:74:? A[RETURN, SYNTHETIC] */
                                        /* JADX WARN: Removed duplicated region for block: B:77:? A[RETURN, SYNTHETIC] */
                                        @Override // p000X.InterfaceC163507kZ
                                        /*
                                            Code decompiled incorrectly, please refer to instructions dump.
                                        */
                                        public boolean Bit(C49182Eu c49182Eu) throws C79383mU {
                                            double d;
                                            double d2;
                                            double dA01 = c49182Eu.A01();
                                            String str7 = this.A02;
                                            switch (str7.hashCode()) {
                                                case 3244:
                                                    return str7.equals("eq") && dA01 == this.A00;
                                                case 3309:
                                                    return str7.equals("gt") && dA01 > this.A00;
                                                case 3464:
                                                    if (!str7.equals("lt")) {
                                                        return false;
                                                    }
                                                    d2 = this.A00;
                                                    return dA01 < d2;
                                                case 98322:
                                                    if (!str7.equals("ccr") || dA01 < this.A00) {
                                                        return false;
                                                    }
                                                    d = this.A01;
                                                    return dA01 <= d;
                                                case 98694:
                                                    if (!str7.equals("cor") || dA01 < this.A00) {
                                                        return false;
                                                    }
                                                    d2 = this.A01;
                                                    if (dA01 < d2) {
                                                    }
                                                    break;
                                                case 102680:
                                                    return str7.equals("gte") && dA01 >= this.A00;
                                                case 107485:
                                                    if (!str7.equals("lte")) {
                                                        return false;
                                                    }
                                                    d = this.A00;
                                                    if (dA01 <= d) {
                                                    }
                                                    break;
                                                case 108954:
                                                    return str7.equals("neq") && dA01 != this.A00;
                                                case 109854:
                                                    if (!str7.equals("ocr") || dA01 <= this.A00) {
                                                        return false;
                                                    }
                                                    d = this.A01;
                                                    if (dA01 <= d) {
                                                    }
                                                    break;
                                                case 110226:
                                                    if (!str7.equals("oor") || dA01 <= this.A00) {
                                                        return false;
                                                    }
                                                    d2 = this.A01;
                                                    if (dA01 < d2) {
                                                    }
                                                    break;
                                                default:
                                                    return false;
                                            }
                                        }

                                        @Override // p000X.InterfaceC163507kZ
                                        public String getName() {
                                            return this.A03;
                                        }
                                    };
                                    break;
                                }
                            case 3309:
                                str2 = "gt";
                                if (str6.equals(str2)) {
                                }
                                break;
                            case 3464:
                                str2 = "lt";
                                if (str6.equals(str2)) {
                                }
                                break;
                            case 98322:
                                str2 = "ccr";
                                if (str6.equals(str2)) {
                                }
                                break;
                            case 98694:
                                str2 = "cor";
                                if (str6.equals(str2)) {
                                }
                                break;
                            case 102680:
                                str2 = "gte";
                                if (str6.equals(str2)) {
                                }
                                break;
                            case 107485:
                                str2 = "lte";
                                if (str6.equals(str2)) {
                                }
                                break;
                            case 108954:
                                str2 = "neq";
                                if (str6.equals(str2)) {
                                }
                                break;
                            case 109854:
                                str2 = "ocr";
                                if (str6.equals(str2)) {
                                }
                                break;
                            case 110226:
                                str2 = "oor";
                                if (str6.equals(str2)) {
                                }
                                break;
                        }
                    } else {
                        interfaceC163507kZ = new InterfaceC163507kZ(lowerCase, list3) { // from class: X.5Ew
                            public final String A00;

                            {
                                if (list3 != null && !list3.isEmpty()) {
                                    throw new C79383mU("Mismatching number of values", lowerCase);
                                }
                                this.A00 = lowerCase;
                            }

                            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                            @Override // p000X.InterfaceC163507kZ
                            public boolean Bit(C49182Eu c49182Eu) throws C79383mU {
                                double dA02;
                                String str7 = c49182Eu.A01;
                                try {
                                    switch (str7.hashCode()) {
                                        case -1838656495:
                                            if (str7.equals("STRING")) {
                                                return this.A00.equals(c49182Eu.toString().toLowerCase(Locale.US));
                                            }
                                            return false;
                                        case 72655:
                                            if (str7.equals("INT")) {
                                                dA02 = c49182Eu.A02();
                                                break;
                                            }
                                            return false;
                                        case 2044650:
                                            if (str7.equals("BOOL")) {
                                                if (Boolean.parseBoolean(this.A00) == c49182Eu.A02) {
                                                    return true;
                                                }
                                            }
                                            return false;
                                        case 66988604:
                                            if (str7.equals("FLOAT")) {
                                                dA02 = c49182Eu.A01();
                                                break;
                                            }
                                            return false;
                                        default:
                                            return false;
                                    }
                                    if (Double.parseDouble(this.A00) == dA02) {
                                        return true;
                                    }
                                    return false;
                                } catch (NumberFormatException e) {
                                    AbstractC19000nL.A04("SameBucketMatcher", "Failed to parse name as double for matching", e);
                                    return false;
                                }
                            }

                            @Override // p000X.InterfaceC163507kZ
                            public String getName() {
                                return this.A00;
                            }
                        };
                    }
                    c110305Ev.A00.add(interfaceC163507kZ);
                }
            }
            c110305EvArr[i] = c110305Ev;
            String str7 = c110265Er.A01;
            c110295EuArr[i] = (str7 == null || str7.isEmpty()) ? new C110295Eu(c2Ee, c110265Er.A00) : new C110295Eu(new C49182Eu(strA00, str7), c110265Er.A00);
            i++;
        }
        return new C78283kM(c110305EvArr, c110295EuArr);
    }

    public static C49192Ev A01(List list) {
        String str;
        if (list == null || list.size() == 0) {
            throw new C79383mU("Missing outputs field definition");
        }
        int size = list.size();
        String[] strArr = new String[size];
        HashMap map = new HashMap(size);
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            C49142Eq c49142Eq = (C49142Eq) it.next();
            String str2 = c49142Eq.A02;
            if (str2 == null || (str = c49142Eq.A01) == null) {
                throw new C79383mU("Missing output field", c49142Eq.A01);
            }
            strArr[i] = C49182Eu.A00(str2);
            map.put(str, Integer.valueOf(i));
            if (strArr[i] == null) {
                throw new C79383mU("Bad output type", c49142Eq.A02);
            }
            i++;
        }
        return new C49192Ev(map, strArr);
    }

    public static C49182Eu[] A02(C49192Ev c49192Ev, List list) {
        int iIntValue;
        if (list != null) {
            int size = list.size();
            int i = c49192Ev.A00;
            if (size == i) {
                C49182Eu[] c49182EuArr = new C49182Eu[i];
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    C49152Er c49152Er = (C49152Er) it.next();
                    Number number = (Number) c49192Ev.A01.get(c49152Er.A00);
                    if (number == null || (iIntValue = number.intValue()) >= i) {
                        throw new C79383mU("Undeclared output param", c49152Er.A00);
                    }
                    c49182EuArr[iIntValue] = new C49182Eu(c49192Ev.A02[iIntValue], c49152Er.A01);
                }
                for (int i2 = 0; i2 < i; i2++) {
                    if (c49182EuArr[i2] == null) {
                        throw new C79383mU("Missing default value");
                    }
                }
                return c49182EuArr;
            }
        }
        throw new C79383mU("Missing default value");
    }
}
