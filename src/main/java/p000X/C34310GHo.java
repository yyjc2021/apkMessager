package p000X;

/* renamed from: X.GHo */
/* loaded from: classes7.dex */
public final class C34310GHo {
    public final C273418w A00 = ECG.A0G();

    public static final void A00(GBb gBb, C34310GHo c34310GHo, Integer num, Integer num2, Integer num3, Integer num4, String str, Throwable th) {
        C35291fi c35291fiA08 = ECH.A08(c34310GHo.A00);
        if (EPP.A00 == null) {
            synchronized (EPP.class) {
                if (EPP.A00 == null) {
                    EPP.A00 = new EPP(c35291fiA08);
                }
            }
        }
        AbstractC62122ri abstractC62122riA0G = ECF.A0G(EPP.A00, "android_messenger_search_cache_update");
        if (abstractC62122riA0G.A0C()) {
            abstractC62122riA0G.A09("item_type", str);
            abstractC62122riA0G.A05(th, "unrecoverable_exception");
            abstractC62122riA0G.A05(num, "total_fetch_exceptions");
            abstractC62122riA0G.A05(num2, "total_cache_store_exceptions");
            abstractC62122riA0G.A05(num3, "total_unknown_exceptions");
            abstractC62122riA0G.A05(num4, "total_no_infos");
            if (gBb != null) {
                abstractC62122riA0G.A07("num_ids_to_cache", gBb.A04);
                abstractC62122riA0G.A07("num_ids_in_condor", gBb.A00);
                abstractC62122riA0G.A07("num_matching_ids_in_condor", gBb.A06);
                abstractC62122riA0G.A07("num_ids_in_threads_cache", gBb.A02);
                abstractC62122riA0G.A07("num_matching_ids_in_threads_cache", gBb.A08);
                abstractC62122riA0G.A07("num_ids_in_search_cache", gBb.A01);
                abstractC62122riA0G.A07("num_matching_ids_in_search_cache", gBb.A07);
                abstractC62122riA0G.A07("num_ids_to_fetch", gBb.A05);
                abstractC62122riA0G.A07("num_results_received", gBb.A0A);
                abstractC62122riA0G.A07("num_results_parsed", gBb.A09);
                abstractC62122riA0G.A07("num_fetched_ids_missing", gBb.A03);
                abstractC62122riA0G.A05(gBb.A0C, "fetch_exception");
                abstractC62122riA0G.A05(gBb.A0B, "cache_store_exception");
                abstractC62122riA0G.A05(gBb.A0D, "unknown_exception");
            }
            abstractC62122riA0G.A03();
        }
    }
}
