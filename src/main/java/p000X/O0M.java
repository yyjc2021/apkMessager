package p000X;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes9.dex */
public final class O0M implements OX4 {
    public MYJ A00;
    public String A01;

    private final M1X A00(File file, String str, Map map, int i) {
        boolean z;
        long j;
        long j2;
        M1X m1x;
        MYJ myj = this.A00;
        if (i <= 2) {
            if (myj.A06 == null) {
                File parentFile = myj.A01.getDatabasePath("ignore").getParentFile();
                myj.A06 = parentFile == null ? "/databases" : parentFile.getName();
            }
            String path = file.getPath();
            C24750yX.A0C(path);
            String str2 = myj.A06;
            C24750yX.A0F(str2);
            if (!AbstractC18130li.A0V(path, str2, false)) {
                String strA0M = AbstractC10760Rg.A0M(file.getPath(), '/');
                List listA1C = myj.A07;
                if (listA1C == null) {
                    listA1C = AbstractC44812L6r.A1C(C18N.A0v(C18N.A0N(myj.A03), 18859781217517876L).trim());
                    myj.A07 = listA1C;
                }
                ArrayList arrayListA0v = AnonymousClass001.A0v(listA1C);
                AbstractC93764aE.A0i();
                if (i == 3 && C18N.A1X(C1CO.A09(myj.A02), 36311921263644765L)) {
                    arrayListA0v.add("/dex/");
                }
                if (!(arrayListA0v instanceof Collection) || !arrayListA0v.isEmpty()) {
                    Iterator it = arrayListA0v.iterator();
                    while (it.hasNext()) {
                        if (AbstractC18130li.A0V(strA0M, AnonymousClass001.A0h(it), false)) {
                        }
                    }
                }
                z = false;
            }
            z = true;
            break;
        }
        z = false;
        int i2 = i + 1;
        File[] fileArrA04 = C5PK.A04(file);
        long j3 = 0;
        if (fileArrA04 == null || fileArrA04.length <= 0) {
            j = 0;
            j2 = 0;
        } else {
            C09U c09u = new C09U(fileArrA04);
            j = 0;
            j2 = 0;
            while (c09u.hasNext()) {
                File file2 = (File) c09u.next();
                if (!C5PK.A03(file2)) {
                    if (file2.isDirectory()) {
                        long j4 = i2;
                        if (j4 <= 2) {
                            if (j4 > myj.A00) {
                                String strA0M2 = AbstractC10760Rg.A0M(file2.getPath(), '/');
                                List listA1C2 = myj.A07;
                                if (listA1C2 == null) {
                                    listA1C2 = AbstractC44812L6r.A1C(C18N.A0v(C18N.A0N(myj.A03), 18859781217517876L).trim());
                                    myj.A07 = listA1C2;
                                }
                                ArrayList arrayListA0v2 = AnonymousClass001.A0v(listA1C2);
                                if (i2 == 3) {
                                    String[] strArr = myj.A09;
                                    if (strArr == null) {
                                        myj.A09 = C18N.A0v(C18N.A0N(myj.A03), 18859781217452339L).trim().split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                                        String strA0Z = myj.A05;
                                        if (strA0Z == null) {
                                            strA0Z = AbstractC10760Rg.A0Z(myj.A01.getCacheDir().getName(), "/");
                                            myj.A05 = strA0Z;
                                        }
                                        int i3 = 0;
                                        while (true) {
                                            strArr = myj.A09;
                                            if (i3 >= strArr.length) {
                                                break;
                                            }
                                            strArr[i3] = AbstractC10760Rg.A0Z(strA0Z, strArr[i3]);
                                            i3++;
                                        }
                                    }
                                    arrayListA0v2.addAll(Arrays.asList(strArr));
                                    AbstractC93764aE.A0i();
                                    if (C18N.A1X(C1CO.A09(myj.A02), 36311921263644765L)) {
                                        arrayListA0v2.add("/dex/");
                                    }
                                }
                                if (!(arrayListA0v2 instanceof Collection) || !arrayListA0v2.isEmpty()) {
                                    Iterator it2 = arrayListA0v2.iterator();
                                    while (it2.hasNext()) {
                                        if (AbstractC18130li.A0V(strA0M2, AnonymousClass001.A0h(it2), false)) {
                                        }
                                    }
                                }
                                m1x = new M1X(C5PK.A01(file2));
                            }
                            m1x = A00(file2, AbstractC10760Rg.A0a(str, myj.A04.A00(file2), '/'), map, i2);
                            break;
                        }
                        m1x = new M1X(C5PK.A01(file2));
                    } else {
                        m1x = new M1X(C5PK.A01(file2));
                        if (z) {
                            A01(m1x, AbstractC10760Rg.A0Z(str, myj.A04.A00(file2)), map);
                        }
                    }
                    j3 += m1x.A00;
                    j += m1x.A02;
                    j2 += m1x.A01;
                }
            }
        }
        C5PR c5prA02 = C5PK.A02(file, file.isDirectory());
        M1X m1x2 = new M1X(j3 + c5prA02.A00, c5prA02.A02 + j, 1 + j2);
        A01(m1x2, str, map);
        return m1x2;
    }

    public static final void A01(M1X m1x, String str, Map map) {
        if (!map.containsKey(str)) {
            map.put(str, m1x);
            return;
        }
        C5PR c5pr = (C5PR) map.get(str);
        if (c5pr != null) {
            map.put(str, new M1X(m1x.A00(c5pr)));
        }
    }

    @Override // p000X.OX4
    public String Bcz() {
        return this.A01;
    }

    @Override // p000X.OX4
    public HashMap CjV() {
        HashMap mapA0w = AnonymousClass001.A0w();
        Iterator itA12 = AnonymousClass001.A12(this.A00.A00());
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            String strA0j = AnonymousClass001.A0j(entryA13);
            File file = (File) entryA13.getValue();
            if (file != null) {
                A00(file, strA0j, mapA0w, 0);
            }
        }
        return mapA0w;
    }
}
