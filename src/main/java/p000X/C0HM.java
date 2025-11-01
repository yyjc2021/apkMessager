package p000X;

import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0HM, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0HM {
    public static C0HM A00 = new C0HM();
    public static final Map A01 = new ConcurrentHashMap();

    public synchronized ArrayList A02(List list) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        ArrayList arrayListA01 = A01(list, arrayList);
        if (!arrayListA01.isEmpty()) {
            try {
                ArrayList arrayListA00 = A00(new BufferedInputStream(new FileInputStream("/proc/self/maps")), arrayListA01);
                arrayList.addAll(arrayListA00);
                Iterator it = arrayListA00.iterator();
                while (it.hasNext()) {
                    C82663sU c82663sU = (C82663sU) it.next();
                    A01.put(((InterfaceC16580if) c82663sU.A00).BSt(), (C0HN) c82663sU.A01);
                }
            } catch (FileNotFoundException e) {
                AbstractC16560id.A02("MappedFileManager", "Error opening maps file: %s", e.getMessage());
            }
        }
        return arrayList;
    }

    public static ArrayList A00(InputStream inputStream, List list) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        ArrayList arrayList;
        String str;
        Object[] objArr;
        if (list.isEmpty()) {
            arrayList = new ArrayList();
        } else {
            arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                InterfaceC16580if interfaceC16580if = (InterfaceC16580if) it.next();
                arrayList.add(new C82663sU(interfaceC16580if, new C0HN(interfaceC16580if)));
            }
            HashMap map = new HashMap();
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        String[] strArrSplit = line.split("\\s+");
                        if (strArrSplit.length >= 6) {
                            String str2 = strArrSplit[0];
                            String str3 = strArrSplit[1];
                            String str4 = strArrSplit[5];
                            ArrayList arrayList2 = new ArrayList();
                            for (int i = 0; i < list.size(); i++) {
                                if (((InterfaceC16580if) list.get(i)).Biv(str4)) {
                                    arrayList2.add(Integer.valueOf(i));
                                }
                            }
                            if (!arrayList2.isEmpty()) {
                                String[] strArrSplit2 = str2.split("-");
                                if (strArrSplit2.length != 2) {
                                    str = "Invalid address range: %s";
                                    objArr = new Object[]{line};
                                } else {
                                    try {
                                        long j = Long.parseLong(strArrSplit2[0], 16);
                                        long j2 = Long.parseLong(strArrSplit2[1], 16) - j;
                                        long j3 = Long.parseLong(strArrSplit[2], 16);
                                        if (j2 <= 0) {
                                            AbstractC16560id.A02("MappedFileManager", "Invalid length for range: %s", line);
                                        } else {
                                            if (str3.length() >= 4) {
                                                i = str3.charAt(0) == 'r' ? 1 : 0;
                                                if (str3.charAt(1) == 'w') {
                                                    i |= 2;
                                                }
                                                if (str3.charAt(2) == 'x') {
                                                    i |= 4;
                                                }
                                                if (str3.charAt(3) == 'p') {
                                                    i |= 8;
                                                } else if (str3.charAt(3) == 's') {
                                                    i |= 16;
                                                }
                                            }
                                            C0HO c0ho = new C0HO(str4, i, j, j2, j3, line);
                                            C82663sU c82663sU = (C82663sU) map.get(str4);
                                            if (c82663sU == null) {
                                                c82663sU = new C82663sU(new ArrayList(), new HashSet());
                                                map.put(str4, c82663sU);
                                            }
                                            ((List) c82663sU.A00).add(c0ho);
                                            ((Set) c82663sU.A01).addAll(arrayList2);
                                        }
                                    } catch (NumberFormatException unused) {
                                        str = "Error parsing address range: %s";
                                        objArr = new Object[]{line};
                                    }
                                }
                                AbstractC16560id.A02("MappedFileManager", str, objArr);
                            }
                        }
                    } finally {
                    }
                }
                bufferedReader.close();
            } catch (IOException e) {
                AbstractC16560id.A02("MappedFileManager", "Error reading maps file %s", e.getMessage());
            }
            for (Map.Entry entry : map.entrySet()) {
                C0HP c0hp = new C0HP((String) entry.getKey(), (List) ((C82663sU) entry.getValue()).A00);
                Iterator it2 = ((Set) ((C82663sU) entry.getValue()).A01).iterator();
                while (it2.hasNext()) {
                    ((C0HN) ((C82663sU) arrayList.get(((Number) it2.next()).intValue())).A01).A00.add(c0hp);
                }
            }
        }
        return arrayList;
    }

    public static ArrayList A01(List list, List list2) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            InterfaceC16580if interfaceC16580if = (InterfaceC16580if) it.next();
            Object obj = A01.get(interfaceC16580if.BSt());
            if (obj != null) {
                list2.add(new C82663sU(interfaceC16580if, obj));
            } else {
                arrayList.add(interfaceC16580if);
            }
        }
        return arrayList;
    }
}
