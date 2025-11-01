package p000X;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.5go, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC118025go {
    public static final String[] A00 = {"cache", "files", "databases"};

    public static final String A00(int i, String str) {
        C24750yX.A0G(str, 1);
        String strA02 = A02(str);
        if (strA02.length() == 0) {
            return null;
        }
        if (i == -1) {
            String[] strArr = A00;
            int i2 = 0;
            while (!strA02.equals(strArr[i2])) {
                i2++;
                if (i2 >= 3) {
                    String str2 = File.separator;
                    String strA0Z = AbstractC10760Rg.A0Z(strA02, str2);
                    if (!strA02.endsWith("__i_know_what_i_am_doing__")) {
                        return strA0Z;
                    }
                    String strA022 = A02(AbstractC18140lj.A0Y(strA02, "__i_know_what_i_am_doing__", ""));
                    if (strA022.length() != 0) {
                        return AbstractC10760Rg.A0Z(strA022, str2);
                    }
                    return null;
                }
            }
            return null;
        }
        String str3 = File.separator;
        C24750yX.A0D(str3);
        String[] strArrA1M = AbstractC93764aE.A1M(strA02, str3, 0);
        int length = strArrA1M.length;
        ArrayList arrayListA0u = AnonymousClass001.A0u(length);
        for (int i3 = 1; i3 < length; i3++) {
            String str4 = strArrA1M[i3];
            int length2 = str4.length() - 1;
            int i4 = 0;
            boolean z = false;
            while (i4 <= length2) {
                int i5 = length2;
                if (!z) {
                    i5 = i4;
                }
                boolean zA1J = AbstractC93764aE.A1J(str4, i5);
                if (z) {
                    if (!zA1J) {
                        break;
                    }
                    length2--;
                } else if (zA1J) {
                    i4++;
                } else {
                    z = true;
                }
            }
            String strA0o = AbstractC93754aD.A0o(length2, i4, str4);
            if (strA0o.length() != 0) {
                arrayListA0u.add(strA0o);
            }
        }
        String str5 = strArrA1M[0];
        int length3 = str5.length() - 1;
        int i6 = 0;
        boolean z2 = false;
        while (i6 <= length3) {
            int i7 = length3;
            if (!z2) {
                i7 = i6;
            }
            boolean zA1J2 = AbstractC93764aE.A1J(str5, i7);
            if (z2) {
                if (!zA1J2) {
                    break;
                }
                length3--;
            } else if (zA1J2) {
                i6++;
            } else {
                z2 = true;
            }
        }
        return AbstractC118035gp.A00(AbstractC93754aD.A0o(length3, i6, str5), arrayListA0u, i);
    }

    public static final String A01(String str) {
        C24750yX.A0G(str, 0);
        int length = str.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            int i2 = length;
            if (!z) {
                i2 = i;
            }
            boolean zA1K = AbstractC93764aE.A1K(str, i2);
            if (z) {
                if (!zA1K) {
                    break;
                }
                length--;
            } else if (zA1K) {
                i++;
            } else {
                z = true;
            }
        }
        String strA0o = AbstractC93754aD.A0o(length, i, str);
        return (strA0o == null || strA0o.length() == 0) ? "always" : strA0o;
    }

    public static final String A02(String str) {
        int length = str.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            int i2 = length;
            if (!z) {
                i2 = i;
            }
            boolean zA1J = AbstractC93764aE.A1J(str, i2);
            if (z) {
                if (!zA1J) {
                    break;
                }
                length--;
            } else if (zA1J) {
                i++;
            } else {
                z = true;
            }
        }
        String strA01 = new C03L("/+$").A01(new C03L("^/+").A01(AbstractC93754aD.A0o(length, i, str), ""), "");
        int length2 = strA01.length() - 1;
        int i3 = 0;
        boolean z2 = false;
        while (i3 <= length2) {
            int i4 = length2;
            if (!z2) {
                i4 = i3;
            }
            boolean zA1J2 = AbstractC93764aE.A1J(strA01, i4);
            if (z2) {
                if (!zA1J2) {
                    break;
                }
                length2--;
            } else if (zA1J2) {
                i3++;
            } else {
                z2 = true;
            }
        }
        return AbstractC93754aD.A0o(length2, i3, strA01);
    }

    public static final Map A03(String str, int i) {
        if (str != null) {
            int length = str.length() - 1;
            int i2 = 0;
            boolean z = false;
            while (i2 <= length) {
                int i3 = length;
                if (!z) {
                    i3 = i2;
                }
                boolean zA1J = AbstractC93764aE.A1J(str, i3);
                if (z) {
                    if (!zA1J) {
                        break;
                    }
                    length--;
                } else if (zA1J) {
                    i2++;
                } else {
                    z = true;
                }
            }
            String strA0o = AbstractC93754aD.A0o(length, i2, str);
            if (strA0o != null && strA0o.length() != 0) {
                HashMap mapA0w = AnonymousClass001.A0w();
                for (String str2 : AbstractC93764aE.A1M(str, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0)) {
                    String[] strArrA1M = AbstractC93764aE.A1M(str2, ":", 0);
                    int length2 = strArrA1M.length;
                    if (length2 != 0 && length2 <= 2) {
                        String str3 = strArrA1M[0];
                        int length3 = str3.length() - 1;
                        int i4 = 0;
                        boolean z2 = false;
                        while (i4 <= length3) {
                            int i5 = length3;
                            if (!z2) {
                                i5 = i4;
                            }
                            boolean zA1J2 = AbstractC93764aE.A1J(str3, i5);
                            if (z2) {
                                if (!zA1J2) {
                                    break;
                                }
                                length3--;
                            } else if (zA1J2) {
                                i4++;
                            } else {
                                z2 = true;
                            }
                        }
                        String strA00 = A00(i, AbstractC93754aD.A0o(length3, i4, str3));
                        if (strA00 != null) {
                            mapA0w.put(strA00, A01(length2 > 1 ? strArrA1M[1] : "always"));
                        }
                    }
                }
                return mapA0w;
            }
        }
        return C05A.A0E();
    }
}
