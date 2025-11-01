package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;
import org.json.JSONObject;

/* renamed from: X.1jQ */
/* loaded from: classes2.dex */
public final class C37381jQ extends C47D {
    public final Context A00;
    public final C273418w A01 = C273518x.A00(67163);
    public final WeakHashMap A02;
    public final C0K4 A03;
    public final C0K4 A04;
    public final C0K4 A05;

    public C37381jQ() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A00 = contextA00;
        Integer num = C0RG.A00;
        this.A05 = AnonymousClass016.A00(num, new C61762r5(this, 9));
        this.A03 = AnonymousClass016.A00(num, new C61762r5(this, 7));
        this.A04 = AnonymousClass016.A00(num, new C61762r5(this, 8));
        this.A02 = new WeakHashMap();
    }

    @Override // p000X.C47D
    public Map A05() {
        Object obj;
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        Iterator itA10 = AnonymousClass001.A10(((InterfaceC76623fe) this.A05.getValue()).AYZ());
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            Object key = entryA13.getKey();
            C37591jn c37591jnA00 = C37591jn.A00(new JSONObject((Map) entryA13.getValue()));
            if (c37591jnA00 != null) {
                linkedHashMapA10.put(key, c37591jnA00);
            }
        }
        int[] iArr = {1802284869, 684666470, 1541711849, 1974166939, 826998968, 1106136952, 621096115, 1804463098, 1467766084, 988118045, 683840282, 2128050762, 1702417767};
        int i = 0;
        do {
            int i2 = iArr[i];
            String strA01 = AbstractC36791iN.A01(i2);
            C1S3 c1s3A00 = AbstractC36791iN.A00(i2);
            if (c1s3A00 != null && strA01 != null && c1s3A00.A02) {
                String strA02 = AbstractC36791iN.A02(i2);
                C0K4 c0k4 = this.A04;
                C37391jR c37391jR = (C37391jR) c0k4.getValue();
                C24750yX.A0F(strA02);
                boolean z = c1s3A00.A00;
                C24750yX.A0G(strA02, 0);
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                File[] fileArrListFiles = ((File) c37391jR.A01.getValue()).listFiles();
                if (fileArrListFiles == null) {
                    fileArrListFiles = new File[0];
                }
                for (File file : fileArrListFiles) {
                    if (file.isFile()) {
                        String name = file.getName();
                        if (z) {
                            C24750yX.A0C(name);
                            if (C24750yX.A0W("ssus", 1, name)) {
                                String name2 = file.getName();
                                C24750yX.A0C(name2);
                                List listA0N = AbstractC18130li.A0N(name2, new String[]{"."}, 3);
                                if (listA0N.size() == 3 && C24750yX.areEqual(listA0N.get(0), "ssus")) {
                                    String strA0w = C18N.A0w(listA0N, 2);
                                    C24750yX.A0G(strA0w, 0);
                                    if (strA0w.startsWith(strA02)) {
                                        String[] strArr = C37391jR.A03;
                                        int i3 = 0;
                                        while (!C24750yX.areEqual(AbstractC10760Rg.A0Z(strA02, strArr[i3]), listA0N.get(2))) {
                                            i3++;
                                            if (i3 < 8) {
                                            }
                                        }
                                        obj = listA0N.get(1);
                                        arrayListA0t.add(C18N.A17(obj, file));
                                    }
                                }
                            }
                        } else {
                            C24750yX.A0C(name);
                            if (name.startsWith(strA02)) {
                                String[] strArr2 = C37391jR.A03;
                                int i4 = 0;
                                while (!C24750yX.areEqual(AbstractC10760Rg.A0Z(strA02, strArr2[i4]), file.getName())) {
                                    i4++;
                                    if (i4 < 8) {
                                    }
                                }
                                obj = "__unknown__";
                                arrayListA0t.add(C18N.A17(obj, file));
                            }
                        }
                    }
                }
                ArrayList arrayListA1R = AnonymousClass177.A1R(arrayListA0t);
                Iterator it = arrayListA0t.iterator();
                while (it.hasNext()) {
                    arrayListA1R.add(((C03R) it.next()).first);
                }
                Iterator it2 = AbstractC12100Xa.A0x(arrayListA1R).iterator();
                while (it2.hasNext()) {
                    String strA0h = AnonymousClass001.A0h(it2);
                    c0k4.getValue();
                    C24750yX.A0G(strA0h, 1);
                    String strA0n = AbstractC10760Rg.A0n("ssus.", strA0h, strA02, '.');
                    if (!linkedHashMapA10.containsKey(strA0n) && !C24750yX.areEqual(C1S3.A0A, c1s3A00)) {
                        linkedHashMapA10.put(strA0n, new C37591jn(new C32471a2(strA0h, strA0h), c1s3A00, strA01, System.currentTimeMillis()));
                    }
                }
            }
            i++;
        } while (i < 13);
        return linkedHashMapA10;
    }

    @Override // p000X.C47D
    public void A06(String str) {
        C24750yX.A0G(str, 0);
        HashSet hashSetA0x = AnonymousClass001.A0x();
        WeakHashMap weakHashMap = this.A02;
        synchronized (weakHashMap) {
            LinkedHashMap linkedHashMapA10 = C18N.A10();
            Iterator itA10 = AnonymousClass001.A10(weakHashMap);
            while (itA10.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                if (C24750yX.areEqual(AnonymousClass001.A0i(entryA13), str)) {
                    linkedHashMapA10.put(entryA13.getKey(), entryA13.getValue());
                }
            }
            hashSetA0x.addAll(linkedHashMapA10.keySet());
        }
        ((InterfaceC76623fe) this.A05.getValue()).Co2(str);
        if (!hashSetA0x.isEmpty()) {
            Iterator it = hashSetA0x.iterator();
            while (it.hasNext()) {
                ((C4F0) it.next()).ANY();
            }
            return;
        }
        C37391jR c37391jR = (C37391jR) this.A04.getValue();
        String[] strArr = C37391jR.A03;
        C24750yX.A0G(strArr, 0);
        Iterator it2 = C09O.A03(C09O.A05(C37461jY.A00, C09O.A0A(new C62012rV(str, c37391jR, 1), new C268316s(strArr)))).iterator();
        while (it2.hasNext()) {
            ((C32411Zu) C273418w.A0D(this.A01)).A05((File) it2.next());
        }
    }

    @NeverInline
    public final C32471a2 A07(C32471a2 c32471a2, int i) {
        C1S3 c1s3A00 = AbstractC36791iN.A00(i);
        C24750yX.A0C(c1s3A00);
        if (c32471a2 == null) {
            c32471a2 = ((C32411Zu) this.A01.A00.get()).A02();
        }
        return C47D.A02(c32471a2, c1s3A00);
    }

    public final C32471a2 A08(C32471a2 c32471a2, String str, int i) {
        C32471a2 c32471a2A07 = A07(c32471a2, i);
        C1S3 c1s3A00 = AbstractC36791iN.A00(i);
        C24750yX.A0C(c1s3A00);
        if (!c1s3A00.A00) {
            Object objAWN = ((InterfaceC76623fe) this.A05.getValue()).AWN(str, "user_id");
            String str2 = (objAWN == null || !(objAWN instanceof String)) ? "" : (String) objAWN;
            if (!AbstractC18130li.A0Q(str2) && !C24750yX.areEqual(c32471a2A07.A00, str2)) {
                A06(str);
            }
        }
        ((Executor) this.A03.getValue()).execute(new Runnable() { // from class: X.1jg
            public static final String __redex_internal_original_name = "FBDatabaseUserScopeController$onDatabaseCreate$1";
            public final /* synthetic */ int A00;
            public final /* synthetic */ C32471a2 A01;
            public final /* synthetic */ C1S3 A02;
            public final /* synthetic */ C37381jQ A03;
            public final /* synthetic */ String A04;

            public RunnableC37531jg(C32471a2 c32471a2A072, C1S3 c1s3A002, C37381jQ this, String str3, int i2) {
                i = i2;
                c1s3 = c1s3A002;
                c32471a2 = c32471a2A072;
                c37381jQ = this;
                str = str3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i2 = i;
                String strA01 = AbstractC36791iN.A01(i2);
                if (strA01 == null) {
                    strA01 = AbstractC36791iN.A02(i2);
                }
                ((InterfaceC76623fe) c37381jQ.A05.getValue()).Cw4(str, new C37591jn(c32471a2, c1s3, strA01, System.currentTimeMillis()).DF8());
            }
        });
        return c32471a2A072;
    }
}
