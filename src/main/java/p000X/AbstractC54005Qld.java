package p000X;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* renamed from: X.Qld */
/* loaded from: classes10.dex */
public abstract class AbstractC54005Qld {
    public static final char[] A00;

    static {
        char[] cArr = new char[80];
        A00 = cArr;
        Arrays.fill(cArr, ' ');
    }

    public static String A00(InterfaceC56188Rxm interfaceC56188Rxm, String str) throws Throwable {
        StringBuilder sbA0q = AbstractC50866Og1.A0q(str);
        A01(interfaceC56188Rxm, sbA0q, 0);
        return sbA0q.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0144 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0062 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A01(InterfaceC56188Rxm interfaceC56188Rxm, StringBuilder sb, int i) throws Throwable {
        Object objA0E;
        boolean zA1U;
        Object obj;
        Method method;
        int length;
        HashSet hashSetA0x = AnonymousClass001.A0x();
        HashMap mapA0w = AnonymousClass001.A0w();
        TreeMap treeMap = new TreeMap();
        for (Method method2 : interfaceC56188Rxm.getClass().getDeclaredMethods()) {
            if (!Modifier.isStatic(method2.getModifiers()) && method2.getName().length() >= 3) {
                if (method2.getName().startsWith("set")) {
                    hashSetA0x.add(method2.getName());
                } else if (AbstractC50866Og1.A1Y(method2) && method2.getParameterTypes().length == 0) {
                    AbstractC50867Og2.A15(method2, mapA0w, treeMap);
                }
            }
        }
        Iterator itA10 = AnonymousClass001.A10(treeMap);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            String strSubstring = AnonymousClass001.A0j(entryA13).substring(3);
            if (strSubstring.endsWith("List") && !strSubstring.endsWith("OrBuilderList") && !strSubstring.equals("List") && (method = (Method) entryA13.getValue()) != null && method.getReturnType().equals(List.class)) {
                length = strSubstring.length() - 4;
            } else if (strSubstring.endsWith("Map") && !strSubstring.equals("Map") && (method = (Method) entryA13.getValue()) != null && method.getReturnType().equals(Map.class) && !method.isAnnotationPresent(Deprecated.class) && AbstractC50866Og1.A1Y(method)) {
                length = strSubstring.length() - 3;
            } else if (hashSetA0x.contains("set".concat(String.valueOf(strSubstring))) && (!strSubstring.endsWith("Bytes") || !treeMap.containsKey("get".concat(String.valueOf(strSubstring.substring(0, strSubstring.length() - 5)))))) {
                Method method3 = (Method) entryA13.getValue();
                Method method4 = (Method) mapA0w.get("has".concat(String.valueOf(strSubstring)));
                if (method3 != null) {
                    Object objA0E2 = PNC.A0E(interfaceC56188Rxm, method3, new Object[0]);
                    if (method4 != null) {
                        objA0E = PNC.A0E(interfaceC56188Rxm, method4, new Object[0]);
                    } else if (objA0E2 instanceof Boolean) {
                        objA0E = objA0E2;
                    } else {
                        if (objA0E2 instanceof Integer) {
                            zA1U = AnonymousClass001.A01(objA0E2);
                        } else if (objA0E2 instanceof Float) {
                            zA1U = Float.floatToRawIntBits(C18N.A00(objA0E2));
                        } else if (objA0E2 instanceof Double) {
                            zA1U = (Double.doubleToRawLongBits(AbstractC50863Ofy.A01(objA0E2)) > 0L ? 1 : (Double.doubleToRawLongBits(AbstractC50863Ofy.A01(objA0E2)) == 0L ? 0 : -1));
                        } else {
                            if (objA0E2 instanceof String) {
                                obj = "";
                            } else if (objA0E2 instanceof RKT) {
                                obj = RKT.A00;
                            } else {
                                if (objA0E2 instanceof InterfaceC56188Rxm) {
                                    if (objA0E2 != ((InterfaceC55748Rns) objA0E2).DOP()) {
                                    }
                                } else if (objA0E2 instanceof Enum) {
                                    zA1U = ((Enum) objA0E2).ordinal();
                                }
                                A02(objA0E2, strSubstring, sb, i);
                            }
                            if (!objA0E2.equals(obj)) {
                                A02(objA0E2, strSubstring, sb, i);
                            }
                        }
                        if (!zA1U) {
                            A02(objA0E2, strSubstring, sb, i);
                        }
                    }
                    zA1U = AnonymousClass001.A1U(objA0E);
                    if (!zA1U) {
                    }
                }
            }
            A02(PNC.A0E(interfaceC56188Rxm, method, new Object[0]), strSubstring.substring(0, length), sb, i);
        }
        C54067Qna c54067Qna = ((PNC) interfaceC56188Rxm).zzc;
        if (c54067Qna != null) {
            c54067Qna.A0B(sb, i);
        }
    }

    public static void A02(Object obj, String str, StringBuilder sb, int i) throws SecurityException {
        RKT c51906PMn;
        if (obj instanceof List) {
            Iterator itA10 = AbstractC22353AkE.A10(obj);
            while (itA10.hasNext()) {
                A02(itA10.next(), str, sb, i);
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator itA12 = AnonymousClass001.A12((Map) obj);
            while (itA12.hasNext()) {
                A02(itA12.next(), str, sb, i);
            }
            return;
        }
        sb.append('\n');
        A03(sb, i);
        if (!str.isEmpty()) {
            StringBuilder sbA0V = AbstractC50867Og2.A0V(str);
            for (int i2 = 1; i2 < str.length(); i2++) {
                sbA0V.append(Character.toLowerCase(AbstractC50866Og1.A00(str, sbA0V, i2)));
            }
            str = sbA0V.toString();
        }
        sb.append(str);
        if (obj instanceof String) {
            sb.append(": \"");
            RKT rkt = RKT.A00;
            c51906PMn = new C51906PMn(((String) obj).getBytes(Qlj.A03));
        } else {
            if (!(obj instanceof RKT)) {
                if (obj instanceof PNC) {
                    sb.append(" {");
                    A01((AbstractC54610RDs) obj, sb, i + 2);
                } else if (!(obj instanceof Map.Entry)) {
                    sb.append(": ");
                    sb.append(obj);
                    return;
                } else {
                    int i3 = i + 2;
                    sb.append(" {");
                    Map.Entry entry = (Map.Entry) obj;
                    A02(entry.getKey(), "key", sb, i3);
                    A02(entry.getValue(), "value", sb, i3);
                }
                sb.append("\n");
                A03(sb, i);
                sb.append("}");
                return;
            }
            sb.append(": \"");
            c51906PMn = (RKT) obj;
        }
        sb.append(AbstractC53273Q9z.A00(c51906PMn));
        sb.append('\"');
    }

    public static void A03(StringBuilder sb, int i) {
        while (i > 0) {
            int i2 = 80;
            if (i <= 80) {
                i2 = i;
            }
            i = AbstractC50866Og1.A0C(sb, A00, i2, i);
        }
    }
}
