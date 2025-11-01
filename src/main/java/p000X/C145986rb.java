package p000X;

import com.facebook.graphservice.interfaces.Summary;
import com.google.common.collect.ImmutableMap;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.6rb */
/* loaded from: classes4.dex */
public final class C145986rb {
    public final C0M4 A02 = new C271818c(148489);
    public final ConcurrentHashMap A03 = new ConcurrentHashMap();
    public final C0M4 A01 = new C271818c(16518);
    public InterfaceC90164Io A00 = C1CO.A08();

    public static void A00(C145986rb c145986rb, Summary summary) {
        String str = summary.prefetchPredictionID;
        if (AbstractC29281Ij.A09(str)) {
            return;
        }
        String[] strArrSplit = str.split(":");
        C53464QIn c53464QIn = (C53464QIn) c145986rb.A02.get();
        String str2 = strArrSplit[0];
        String str3 = strArrSplit[1];
        C24750yX.A0G(str2, 0);
        C24750yX.A0G(str3, 1);
        long time = new Date().getTime();
        Long lA0Z = C18O.A0Z();
        HashMap mapA0w = AnonymousClass001.A0w();
        AbstractC93734aB.A1U("LABEL", mapA0w, true);
        ImmutableMap immutableMapCopyOf = ImmutableMap.copyOf((Map) mapA0w);
        C52591Ppy c52591Ppy = new C52591Ppy();
        c52591Ppy.A02 = immutableMapCopyOf;
        c52591Ppy.A01 = time;
        c52591Ppy.A00 = 1.0d;
        c52591Ppy.A03 = lA0Z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C52441PnR c52441PnR = c53464QIn.A02;
        c52441PnR.A01.execute(new RunnableC54950RUd(c52591Ppy, c52441PnR, str2, str3));
        if (C18N.A1X(c145986rb.A00, 36325613618879133L)) {
            C62112rg c62112rgA0A = C18O.A0A(AbstractC93734aB.A0J(c145986rb.A01), "smart_graphql_prefetch_label");
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A7f("usecase", strArrSplit[0]);
                c62112rgA0A.A7f("prediction_id", str);
                c62112rgA0A.A0D("label");
                c62112rgA0A.Beo();
            }
        }
    }
}
