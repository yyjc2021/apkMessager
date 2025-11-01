package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.HDv */
/* loaded from: classes7.dex */
public final class RunnableC36079HDv implements Runnable {
    public static final String __redex_internal_original_name = "MontageViewerGqlRepositoryImpl$loadMontageBucketInfosByBucketIds$1";
    public final /* synthetic */ GJB A00;
    public final /* synthetic */ List A01;
    public final /* synthetic */ Function1 A02;

    public RunnableC36079HDv(GJB gjb, List list, Function1 function1) {
        this.A01 = list;
        this.A02 = function1;
        this.A00 = gjb;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = GJB.A09;
        List list = this.A01;
        GJB gjb = this.A00;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Object obj = gjb.A05.get(Long.valueOf(ECI.A07(it)));
            if (obj != null) {
                arrayListA0t.add(obj);
            }
        }
        if (list.size() == arrayListA0t.size()) {
            this.A02.invoke(arrayListA0t);
            return;
        }
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Object obj2 = gjb.A07.get(Long.valueOf(ECI.A07(it2)));
            if (obj2 != null) {
                arrayListA0t2.add(obj2);
            }
        }
        if (arrayListA0t2.isEmpty()) {
            C18960nH.A0O(str, "No mapping exist between bucket id and owner id %s", list);
        }
        GJB.A00(gjb, arrayListA0t2, this.A02);
    }
}
