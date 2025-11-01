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

/* renamed from: X.Qgl */
/* loaded from: classes10.dex */
public abstract class AbstractC53822Qgl {
    public static final char[] A00;

    static {
        char[] cArr = new char[80];
        A00 = cArr;
        Arrays.fill(cArr, ' ');
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0144 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0062 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A00(InterfaceC55564RkX interfaceC55564RkX, StringBuilder sb, int i) throws SecurityException {
        Object objA00;
        boolean zA1U;
        Object obj;
        Method method;
        int length;
        HashSet hashSetA0x = AnonymousClass001.A0x();
        HashMap mapA0w = AnonymousClass001.A0w();
        TreeMap treeMap = new TreeMap();
        for (Method method2 : interfaceC55564RkX.getClass().getDeclaredMethods()) {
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
                    Object objA002 = PMK.A00(interfaceC55564RkX, method3, new Object[0]);
                    if (method4 != null) {
                        objA00 = PMK.A00(interfaceC55564RkX, method4, new Object[0]);
                    } else if (objA002 instanceof Boolean) {
                        objA00 = objA002;
                    } else {
                        if (objA002 instanceof Integer) {
                            zA1U = AnonymousClass001.A01(objA002);
                        } else if (objA002 instanceof Float) {
                            zA1U = Float.floatToRawIntBits(C18N.A00(objA002));
                        } else if (objA002 instanceof Double) {
                            zA1U = (Double.doubleToRawLongBits(AbstractC50863Ofy.A01(objA002)) > 0L ? 1 : (Double.doubleToRawLongBits(AbstractC50863Ofy.A01(objA002)) == 0L ? 0 : -1));
                        } else {
                            if (objA002 instanceof String) {
                                obj = "";
                            } else if (objA002 instanceof RKQ) {
                                obj = RKQ.A00;
                            } else {
                                if (objA002 instanceof InterfaceC55564RkX) {
                                    if (objA002 != PMJ.zzb) {
                                    }
                                } else if (objA002 instanceof Enum) {
                                    zA1U = ((Enum) objA002).ordinal();
                                }
                                A01(objA002, strSubstring, sb, i);
                            }
                            if (!objA002.equals(obj)) {
                                A01(objA002, strSubstring, sb, i);
                            }
                        }
                        if (!zA1U) {
                            A01(objA002, strSubstring, sb, i);
                        }
                    }
                    zA1U = AnonymousClass001.A1U(objA00);
                    if (!zA1U) {
                    }
                }
            }
            A01(PMK.A00(interfaceC55564RkX, method, new Object[0]), strSubstring.substring(0, length), sb, i);
        }
        C53993Qkp c53993Qkp = ((PMK) interfaceC55564RkX).zzc;
        if (c53993Qkp != null) {
            for (int i2 = 0; i2 < c53993Qkp.A00; i2++) {
                A01(c53993Qkp.A03[i2], String.valueOf(c53993Qkp.A02[i2] >>> 3), sb, i);
            }
        }
    }

    public static void A01(Object obj, String str, StringBuilder sb, int i) throws SecurityException {
        RKQ pmi;
        if (obj instanceof List) {
            Iterator itA10 = AbstractC22353AkE.A10(obj);
            while (itA10.hasNext()) {
                A01(itA10.next(), str, sb, i);
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator itA12 = AnonymousClass001.A12((Map) obj);
            while (itA12.hasNext()) {
                A01(itA12.next(), str, sb, i);
            }
            return;
        }
        sb.append('\n');
        int iA0C = i;
        while (iA0C > 0) {
            int i2 = 80;
            if (iA0C <= 80) {
                i2 = iA0C;
            }
            iA0C = AbstractC50866Og1.A0C(sb, A00, i2, iA0C);
        }
        if (!str.isEmpty()) {
            StringBuilder sbA0V = AbstractC50867Og2.A0V(str);
            for (int i3 = 1; i3 < str.length(); i3++) {
                sbA0V.append(Character.toLowerCase(AbstractC50866Og1.A00(str, sbA0V, i3)));
            }
            str = sbA0V.toString();
        }
        sb.append(str);
        if (obj instanceof String) {
            sb.append(": \"");
            RKQ rkq = RKQ.A00;
            pmi = new PMI(((String) obj).getBytes(AbstractC53327QCj.A00));
        } else {
            if (!(obj instanceof RKQ)) {
                if (obj instanceof PMK) {
                    sb.append(" {");
                    A00((AbstractC54595RDc) obj, sb, i + 2);
                } else if (!(obj instanceof Map.Entry)) {
                    sb.append(": ");
                    sb.append(obj);
                    return;
                } else {
                    int i4 = i + 2;
                    sb.append(" {");
                    Map.Entry entry = (Map.Entry) obj;
                    A01(entry.getKey(), "key", sb, i4);
                    A01(entry.getValue(), "value", sb, i4);
                }
                sb.append("\n");
                while (i > 0) {
                    int i5 = 80;
                    if (i <= 80) {
                        i5 = i;
                    }
                    i = AbstractC50866Og1.A0C(sb, A00, i5, i);
                }
                sb.append("}");
                return;
            }
            sb.append(": \"");
            pmi = (RKQ) obj;
        }
        sb.append(AbstractC53268Q9u.A00(pmi));
        sb.append('\"');
    }
}
