package p000X;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* loaded from: classes9.dex */
public final class OCP implements Runnable {
    public static final String __redex_internal_original_name = "LogsManager$dumpLogs$1";
    public final /* synthetic */ NP0 A00;
    public final /* synthetic */ String A01;

    public OCP(NP0 np0, String str) {
        this.A00 = np0;
        this.A01 = str;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        List listA0t;
        NP0 np0 = this.A00;
        String str = this.A01;
        NP0 np02 = NP0.A09;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        File file = np0.A04;
        if (file == null) {
            C24750yX.A0O("folder");
            throw C0RU.createAndThrow();
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            C09U c09u = new C09U(fileArrListFiles);
            while (c09u.hasNext()) {
                String name = ((File) c09u.next()).getName();
                C24750yX.A0C(name);
                List listA04 = AbstractC22352AkD.A0y("_").A04(name, 0);
                if (listA04.isEmpty()) {
                    listA0t = C17700kr.A00;
                } else {
                    ListIterator listIteratorA0z = AbstractC93744aC.A0z(listA04);
                    while (listIteratorA0z.hasPrevious()) {
                        if (C18P.A09(listIteratorA0z) != 0) {
                            listA0t = C18P.A0t(listA04, listIteratorA0z);
                            break;
                        }
                    }
                    listA0t = C17700kr.A00;
                }
                String[] strArrA1b = C18N.A1b(listA0t, 0);
                if (strArrA1b.length == 2 && C24750yX.areEqual(strArrA1b[0], str)) {
                    arrayListA0t.add(strArrA1b[1]);
                }
            }
        }
        Iterator it = arrayListA0t.iterator();
        while (it.hasNext()) {
            NP0.A02(np0, str, AnonymousClass001.A0h(it), str);
        }
    }
}
