package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes7.dex */
public abstract class GTE {
    public static String A00(InterfaceC36431HSl interfaceC36431HSl) {
        return A01(interfaceC36431HSl, 1, true);
    }

    public static String A01(InterfaceC36431HSl interfaceC36431HSl, int i, boolean z) {
        return A02(interfaceC36431HSl, AnonymousClass001.A0k(), i, z);
    }

    public static String A02(InterfaceC36431HSl interfaceC36431HSl, StringBuilder sb, int i, boolean z) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        String string;
        String string2;
        StringBuilder sbA0k;
        String str;
        if (interfaceC36431HSl == null) {
            return StrictModeDI.empty;
        }
        if (z) {
            StringBuilder sbA0k2 = AnonymousClass001.A0k();
            for (int i2 = 0; i2 < i; i2++) {
                sbA0k2.append("  ");
            }
            string = sbA0k2.toString();
        } else {
            string = "";
        }
        String str2 = z ? "\n" : "";
        String str3 = z ? " " : "";
        Class<?> cls = interfaceC36431HSl.getClass();
        sb.append(cls.getSimpleName());
        sb.append(str3);
        sb.append("(");
        sb.append(str2);
        try {
            boolean z2 = true;
            for (Field field : cls.getDeclaredFields()) {
                if (field.getType() == C58942lE.class) {
                    field.setAccessible(true);
                    C58942lE c58942lE = (C58942lE) field.get(interfaceC36431HSl);
                    String str4 = c58942lE.A01;
                    Object obj = cls.getDeclaredField(str4).get(interfaceC36431HSl);
                    if (!z2) {
                        sb.append(AbstractC10760Rg.A0Z(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, str2));
                    }
                    AnonymousClass001.A1F(string, str4, str3, sb);
                    sb.append(":");
                    sb.append(str3);
                    if (c58942lE.A02.containsKey("sensitive")) {
                        string2 = "<SENSITIVE FIELD>";
                    } else if (obj == null) {
                        string2 = StrictModeDI.empty;
                    } else {
                        if (obj instanceof Map) {
                            sb.append("{");
                            Iterator itA12 = AnonymousClass001.A12((Map) obj);
                            while (itA12.hasNext()) {
                                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                                Object key = entryA13.getKey();
                                Object value = entryA13.getValue();
                                sb.append(str2);
                                sb.append(string);
                                int i3 = i + 2;
                                AnonymousClass001.A1F(A03(key, i3, z), str3, ":", sb);
                                sb.append(str3);
                                sb.append(A03(value, i3, z));
                            }
                            sbA0k = AnonymousClass001.A0n(str2);
                            sbA0k.append(A04(string));
                            str = "}";
                        } else if (obj instanceof Collection) {
                            sb.append("[");
                            Iterator it = ((Collection) obj).iterator();
                            while (it.hasNext()) {
                                sb.append(AbstractC10760Rg.A0k(str2, string, A03(it.next(), i + 2, z)));
                            }
                            sbA0k = AnonymousClass001.A0n(str2);
                            sbA0k.append(A04(string));
                            str = "]";
                        } else if (obj instanceof H08) {
                            string2 = ((H08) obj).DFG(i, z);
                        } else {
                            if (obj instanceof InterfaceC36431HSl) {
                                A02((InterfaceC36431HSl) obj, sb, i, z);
                            } else if (!(obj instanceof String)) {
                                string2 = obj.toString();
                            } else if (z) {
                                sbA0k = AnonymousClass001.A0k();
                                str = "\"";
                                sbA0k.append("\"");
                                sbA0k.append(obj);
                            } else {
                                sb.append(obj);
                            }
                            z2 = false;
                        }
                        string2 = AnonymousClass001.A0e(str, sbA0k);
                    }
                    sb.append(string2);
                    z2 = false;
                }
            }
            sb.append(AbstractC10760Rg.A0Z(str2, A04(string)));
            sb.append(")");
        } catch (Exception e) {
            StringBuilder sbA0k3 = AnonymousClass001.A0k();
            AnonymousClass001.A1D(e, "Exception occurred :", sbA0k3);
            sbA0k3.append(" ");
            sb.append(AnonymousClass001.A0e(e.getMessage(), sbA0k3));
        }
        return sb.toString();
    }

    public static String A03(Object obj, int i, boolean z) {
        String string;
        if (obj == null) {
            return StrictModeDI.empty;
        }
        if (z) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            for (int i2 = 0; i2 < i; i2++) {
                sbA0k.append("  ");
            }
            string = sbA0k.toString();
        } else {
            string = "";
        }
        String str = z ? "\n" : "";
        String str2 = z ? " " : "";
        StringBuilder sbA0k2 = AnonymousClass001.A0k();
        try {
            if (obj instanceof Map) {
                sbA0k2.append("{");
                Iterator itA12 = AnonymousClass001.A12((Map) obj);
                while (itA12.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                    Object key = entryA13.getKey();
                    Object value = entryA13.getValue();
                    int i3 = i + 2;
                    sbA0k2.append(AbstractC10760Rg.A15(str, string, A03(key, i3, z), str2, ":", str2, A03(value, i3, z)));
                }
                sbA0k2.append(AbstractC10760Rg.A0k(str, A04(string), "}"));
            } else if (obj instanceof Collection) {
                sbA0k2.append("[");
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    sbA0k2.append(AbstractC10760Rg.A0k(str, string, A03(it.next(), i + 2, z)));
                }
                sbA0k2.append(AbstractC10760Rg.A0k(str, A04(string), "]"));
            } else if (obj instanceof InterfaceC36431HSl) {
                sbA0k2.append(((InterfaceC36431HSl) obj).DFG(i, z));
            } else if (!(obj instanceof String)) {
                sbA0k2.append(obj.toString());
            } else if (z) {
                StringBuilder sbA0n = AnonymousClass001.A0n("\"");
                sbA0n.append(obj);
                sbA0k2.append(AnonymousClass001.A0e("\"", sbA0n));
            } else {
                sbA0k2.append(obj);
            }
        } catch (RuntimeException e) {
            StringBuilder sbA0k3 = AnonymousClass001.A0k();
            AnonymousClass001.A1D(e, "Exception occurred :", sbA0k3);
            sbA0k2.append(AnonymousClass001.A0e(e.getMessage(), sbA0k3));
        }
        return sbA0k2.toString();
    }

    public static String A04(String str) {
        int length = str.length();
        return length > 1 ? str.substring(0, length - 2) : "";
    }

    public static boolean A05(InterfaceC36431HSl interfaceC36431HSl, InterfaceC36431HSl interfaceC36431HSl2, boolean z, boolean z2) {
        if (interfaceC36431HSl != interfaceC36431HSl2) {
            if (z2 ^ z) {
                return false;
            }
            if (z) {
                if (interfaceC36431HSl != null) {
                    return interfaceC36431HSl.equals(interfaceC36431HSl2);
                }
                if (interfaceC36431HSl2 != null) {
                    return false;
                }
            }
        }
        return true;
    }

    public static boolean A06(InterfaceC24470xs interfaceC24470xs, InterfaceC24470xs interfaceC24470xs2, boolean z, boolean z2) {
        if (interfaceC24470xs != interfaceC24470xs2) {
            if (z2 ^ z) {
                return false;
            }
            if (z) {
                if (interfaceC24470xs != null) {
                    return interfaceC24470xs.getValue() == interfaceC24470xs2.getValue();
                }
                if (interfaceC24470xs2 != null) {
                    return false;
                }
            }
        }
        return true;
    }

    public static boolean A07(Boolean bool, Boolean bool2, boolean z, boolean z2) {
        if (z2 ^ z) {
            return false;
        }
        if (z) {
            return bool == null ? bool2 == null : bool.equals(bool2);
        }
        return true;
    }

    public static boolean A08(Double d, Double d2, boolean z, boolean z2) {
        if (z2 ^ z) {
            return false;
        }
        if (z) {
            return d == null ? d2 == null : d.equals(d2);
        }
        return true;
    }

    public static boolean A09(Float f, Float f2, boolean z, boolean z2) {
        if (z2 ^ z) {
            return false;
        }
        if (z) {
            return f == null ? f2 == null : f.equals(f2);
        }
        return true;
    }

    public static boolean A0A(Integer num, Integer num2, boolean z, boolean z2) {
        if (z2 ^ z) {
            return false;
        }
        if (z) {
            return num == null ? num2 == null : num.equals(num2);
        }
        return true;
    }

    public static boolean A0B(Long l, Long l2, boolean z, boolean z2) {
        if (z2 ^ z) {
            return false;
        }
        if (z) {
            return l == null ? l2 == null : l.equals(l2);
        }
        return true;
    }

    public static boolean A0C(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if ((obj instanceof byte[]) && (obj2 instanceof byte[])) {
            byte[] bArr = (byte[]) obj;
            byte[] bArr2 = (byte[]) obj2;
            return bArr == null ? bArr2 == null : Arrays.equals(bArr, bArr2);
        }
        if ((obj.getClass() == obj2.getClass() && ((obj instanceof String) || (obj instanceof Boolean) || (obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Double) || (obj instanceof Float))) || (obj instanceof InterfaceC36431HSl) || (obj instanceof InterfaceC24470xs)) {
            return obj.equals(obj2);
        }
        if ((obj instanceof Map) && (obj2 instanceof Map)) {
            Map map = (Map) obj;
            if (map != null) {
                return map.equals(obj2);
            }
            return false;
        }
        if ((obj instanceof List) && (obj2 instanceof List)) {
            List list = (List) obj;
            if (list != null) {
                return list.equals(obj2);
            }
            return false;
        }
        if ((obj instanceof Set) && (obj2 instanceof Set)) {
            Set set = (Set) obj;
            if (set != null) {
                return set.equals(obj2);
            }
            return false;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Don't know how to compare ");
        sbA0k.append(obj);
        sbA0k.append(" and ");
        sbA0k.append(obj2);
        throw new IllegalAccessError(AnonymousClass001.A0e(" which is odd, because nothing should be calling me on types I don't understand", sbA0k));
    }

    public static boolean A0D(String str, String str2, boolean z, boolean z2) {
        if (z2 ^ z) {
            return false;
        }
        if (z) {
            return str == null ? str2 == null : str.equals(str2);
        }
        return true;
    }

    public static boolean A0E(List list, List list2, boolean z, boolean z2) {
        if (list == list2) {
            return true;
        }
        if (z2 ^ z) {
            return false;
        }
        if (!z) {
            return true;
        }
        if (list != null) {
            return list.equals(list2);
        }
        return false;
    }

    public static boolean A0F(Map map, Map map2, boolean z, boolean z2) {
        if (map != map2) {
            if (z2 ^ z) {
                return false;
            }
            if (z) {
                if (map != null) {
                    return map.equals(map2);
                }
                if (map2 != null) {
                    return false;
                }
            }
        }
        return true;
    }

    public static boolean A0G(Map map, Map map2, boolean z, boolean z2) {
        if (z2 ^ z) {
            return false;
        }
        if (z) {
            return map == null ? map2 == null : map.equals(map2);
        }
        return true;
    }

    public static boolean A0H(Set set, Set set2, boolean z, boolean z2) {
        if (set != set2) {
            if (z2 ^ z) {
                return false;
            }
            if (z) {
                if (set != null) {
                    return set.equals(set2);
                }
                if (set2 != null) {
                    return false;
                }
            }
        }
        return true;
    }
}
