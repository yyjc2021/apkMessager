package p000X;

import com.google.repack.protobuf.MessageLite;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* renamed from: X.Qgr, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53828Qgr {
    public static final char[] A00;

    static {
        char[] cArr = new char[80];
        A00 = cArr;
        Arrays.fill(cArr, ' ');
    }

    public static void A00(MessageLite messageLite, StringBuilder buffer, int indent) {
        boolean zEquals;
        int iA01;
        Object obj;
        Method method;
        int iA03;
        HashSet hashSetA0x = AnonymousClass001.A0x();
        HashMap mapA0w = AnonymousClass001.A0w();
        TreeMap treeMap = new TreeMap();
        for (Method method2 : messageLite.getClass().getDeclaredMethods()) {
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
                iA03 = strSubstring.length() - 4;
            } else if (strSubstring.endsWith("Map") && !strSubstring.equals("Map") && (method = (Method) entryA13.getValue()) != null && method.getReturnType().equals(Map.class) && !method.isAnnotationPresent(Deprecated.class) && AbstractC50866Og1.A1Y(method)) {
                iA03 = AbstractC44810L6p.A03(strSubstring, 3);
            } else if (hashSetA0x.contains(AbstractC10760Rg.A0Z("set", strSubstring)) && (!strSubstring.endsWith("Bytes") || !treeMap.containsKey(AbstractC10760Rg.A0Z("get", strSubstring.substring(0, strSubstring.length() - 5))))) {
                Method method3 = (Method) entryA13.getValue();
                Method method4 = (Method) mapA0w.get(AbstractC10760Rg.A0Z("has", strSubstring));
                if (method3 != null) {
                    Object objA06 = AbstractC51181Om7.A06(messageLite, method3, new Object[0]);
                    if (method4 == null) {
                        if (objA06 instanceof Boolean) {
                            zEquals = !AnonymousClass001.A1U(objA06);
                        } else {
                            if (objA06 instanceof Integer) {
                                iA01 = AnonymousClass001.A01(objA06);
                            } else if (objA06 instanceof Float) {
                                iA01 = Float.floatToRawIntBits(C18N.A00(objA06));
                            } else if (objA06 instanceof Double) {
                                iA01 = (Double.doubleToRawLongBits(AbstractC50863Ofy.A01(objA06)) > 0L ? 1 : (Double.doubleToRawLongBits(AbstractC50863Ofy.A01(objA06)) == 0L ? 0 : -1));
                            } else {
                                if (objA06 instanceof String) {
                                    obj = "";
                                } else if (objA06 instanceof AbstractC51192OmL) {
                                    obj = AbstractC51192OmL.A00;
                                } else {
                                    if (objA06 instanceof MessageLite) {
                                        if (objA06 == ((AbstractC51181Om7) ((InterfaceC55762Ro6) objA06)).dynamicMethod(PdU.GET_DEFAULT_INSTANCE, null, null)) {
                                        }
                                    } else if (objA06 instanceof Enum) {
                                        iA01 = ((Enum) objA06).ordinal();
                                    }
                                    A01(objA06, strSubstring, buffer, indent);
                                }
                                zEquals = objA06.equals(obj);
                            }
                            if (iA01 != 0) {
                                A01(objA06, strSubstring, buffer, indent);
                            }
                        }
                        if (!zEquals) {
                            A01(objA06, strSubstring, buffer, indent);
                        }
                    } else if (AnonymousClass001.A1U(AbstractC51181Om7.A06(messageLite, method4, new Object[0]))) {
                        A01(objA06, strSubstring, buffer, indent);
                    }
                }
            }
            A01(AbstractC51181Om7.A06(messageLite, method, new Object[0]), strSubstring.substring(0, iA03), buffer, indent);
        }
        C51199OmU c51199OmU = ((AbstractC51181Om7) messageLite).unknownFields;
        if (c51199OmU != null) {
            for (int i = 0; i < c51199OmU.A00; i++) {
                A01(c51199OmU.A04[i], String.valueOf(c51199OmU.A03[i] >>> 3), buffer, indent);
            }
        }
    }

    public static void A01(Object buffer, String indent, StringBuilder name, int object) {
        String strA00;
        if (buffer instanceof List) {
            Iterator itA10 = AbstractC22353AkE.A10(buffer);
            while (itA10.hasNext()) {
                A01(itA10.next(), indent, name, object);
            }
            return;
        }
        if (buffer instanceof Map) {
            Iterator itA12 = AnonymousClass001.A12((Map) buffer);
            while (itA12.hasNext()) {
                A01(itA12.next(), indent, name, object);
            }
            return;
        }
        name.append('\n');
        int iA0C = object;
        while (iA0C > 0) {
            char[] cArr = A00;
            int i = 80;
            if (iA0C <= 80) {
                i = iA0C;
            }
            iA0C = AbstractC50866Og1.A0C(name, cArr, i, iA0C);
        }
        if (!indent.isEmpty()) {
            StringBuilder sbA0V = AbstractC50867Og2.A0V(indent);
            for (int i2 = 1; i2 < indent.length(); i2++) {
                sbA0V.append(Character.toLowerCase(AbstractC50866Og1.A00(indent, sbA0V, i2)));
            }
            indent = sbA0V.toString();
        }
        name.append(indent);
        if (buffer instanceof String) {
            name.append(": \"");
            AbstractC51192OmL abstractC51192OmL = AbstractC51192OmL.A00;
            strA00 = QAP.A00(new C51193OmM(((String) buffer).getBytes(AbstractC53355QDl.A04)));
        } else {
            if (!(buffer instanceof AbstractC51192OmL)) {
                if (buffer instanceof AbstractC51181Om7) {
                    name.append(" {");
                    A00((AbstractC51180Om6) buffer, name, object + 2);
                } else if (!(buffer instanceof Map.Entry)) {
                    name.append(": ");
                    name.append(buffer);
                    return;
                } else {
                    name.append(" {");
                    Map.Entry entry = (Map.Entry) buffer;
                    int i3 = object + 2;
                    A01(entry.getKey(), "key", name, i3);
                    A01(entry.getValue(), "value", name, i3);
                }
                name.append("\n");
                while (object > 0) {
                    char[] cArr2 = A00;
                    int i4 = 80;
                    if (object <= 80) {
                        i4 = object;
                    }
                    object = AbstractC50866Og1.A0C(name, cArr2, i4, object);
                }
                name.append("}");
                return;
            }
            name.append(": \"");
            strA00 = QAP.A00((AbstractC51192OmL) buffer);
        }
        name.append(strA00);
        name.append('\"');
    }
}
