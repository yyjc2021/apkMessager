package p000X;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* loaded from: classes9.dex */
public abstract class LEZ {
    public static InterfaceC056402f A00;
    public static Date A01;

    /* JADX WARN: Removed duplicated region for block: B:12:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList A00(MJG mjg, boolean z) {
        ArrayList arrayListA0t;
        ArrayList arrayListA0t2;
        int length;
        MI6 mi6 = mjg.universe;
        String[] strArr = mi6 != null ? mi6.universeExperiments : null;
        if (strArr != null && strArr.length != 0) {
            Set stringSet = A00.getStringSet(LEY.A00(mjg.name), AnonymousClass001.A0x());
            Date date = mjg.startDate;
            Date date2 = mjg.endDate;
            Date date3 = A01;
            if (!date3.before(date)) {
                boolean z2 = date3.after(date2);
                if (!z2) {
                    if (stringSet != null && !stringSet.isEmpty()) {
                        ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                        Iterator it = stringSet.iterator();
                        while (it.hasNext()) {
                            try {
                                AnonymousClass001.A1J(arrayListA0t3, Integer.parseInt(AnonymousClass001.A0h(it)));
                            } catch (NumberFormatException e) {
                                C18960nH.A0H("OfflineExperimentGroupAllocator", "Error in parsing string to int", e);
                            }
                        }
                        return arrayListA0t3;
                    }
                    if (!z) {
                        MI6 mi62 = mjg.universe;
                        String[] strArr2 = mi62 != null ? mi62.universeExperiments : null;
                        if (strArr2 == null || (length = strArr2.length) == 0) {
                            arrayListA0t = null;
                        } else {
                            arrayListA0t = AnonymousClass001.A0t();
                            int i = 0;
                            while (i < length) {
                                try {
                                    arrayListA0t.add(MJG.valueOf(strArr2[i]));
                                    i++;
                                } catch (IllegalArgumentException | NullPointerException unused) {
                                    throw AbstractC10760Rg.A04("Cannot find specification for: ", strArr2[i]);
                                }
                            }
                        }
                        if (arrayListA0t == null) {
                            arrayListA0t2 = AnonymousClass001.A0t();
                        } else {
                            LinkedHashSet linkedHashSetA1B = AbstractC165607oQ.A1B();
                            int i2 = 0;
                            do {
                                AnonymousClass001.A1J(linkedHashSetA1B, i2);
                                i2++;
                            } while (i2 < 10000);
                            for (int i3 = 0; i3 < arrayListA0t.size(); i3++) {
                                MJG mjg2 = (MJG) arrayListA0t.get(i3);
                                if (!mjg2.name.equals(mjg.name)) {
                                    Date date4 = mjg2.startDate;
                                    Date date5 = mjg2.endDate;
                                    Date date6 = A01;
                                    if (!date6.before(date4)) {
                                        boolean z3 = date6.after(date5);
                                        if (!z3) {
                                            ArrayList arrayListA00 = A00(mjg2, true);
                                            for (int i4 = 0; i4 < arrayListA00.size(); i4++) {
                                                linkedHashSetA1B.remove(arrayListA00.get(i4));
                                            }
                                        }
                                    }
                                }
                            }
                            ArrayList arrayListA0v = AnonymousClass001.A0v(linkedHashSetA1B);
                            arrayListA0t2 = AnonymousClass001.A0t();
                            int i5 = mjg.groupSize * mjg.groupCount;
                            if (i5 > arrayListA0v.size()) {
                                throw AnonymousClass001.A0L("Not enough universe space");
                            }
                            Collections.shuffle(arrayListA0v);
                            for (int i6 = 0; i6 < i5; i6++) {
                                arrayListA0t2.add(arrayListA0v.get(i6));
                            }
                        }
                        HashSet hashSetA0x = AnonymousClass001.A0x();
                        Iterator it2 = arrayListA0t2.iterator();
                        while (it2.hasNext()) {
                            C18N.A1L(it2.next(), hashSetA0x);
                        }
                        C06F c06fAQD = A00.AQD();
                        c06fAQD.A0B(LEY.A00(mjg.name), hashSetA0x);
                        c06fAQD.A0D();
                        return arrayListA0t2;
                    }
                } else if (stringSet != null && !stringSet.isEmpty()) {
                    C06F c06fAQD2 = A00.AQD();
                    c06fAQD2.A07(LEY.A00(mjg.name));
                    c06fAQD2.A0D();
                }
            }
        }
        return AnonymousClass001.A0t();
    }
}
