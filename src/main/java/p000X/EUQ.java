package p000X;

import android.database.sqlite.SQLiteDatabase;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes7.dex */
public final class EUQ extends OGL {
    public static final String __redex_internal_original_name = "CollectiveAuthOperationListenerImpl$72";
    public final /* synthetic */ N1A A00;
    public final /* synthetic */ C48087MtP A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EUQ(N1A n1a, C48087MtP c48087MtP, QuickPerformanceLogger quickPerformanceLogger, Class cls, AtomicInteger atomicInteger) {
        super(quickPerformanceLogger, cls, "BeforeLogout", "RecentSearchDb", "clearRecentSearchCacheItems", "type", atomicInteger, 9699331, true);
        this.A00 = n1a;
        this.A01 = c48087MtP;
    }

    @Override // p000X.OGL
    public void A01() {
        int i;
        C30376EKi c30376EKi = (C30376EKi) this.A00.A0v.get();
        C18O.A12(c30376EKi.A00);
        SQLiteDatabase sQLiteDatabase = c30376EKi.A04.get();
        try {
            try {
                AbstractC058503g.A01(sQLiteDatabase, -1270931941);
                sQLiteDatabase.delete("recent_search_items", null, null);
                sQLiteDatabase.setTransactionSuccessful();
                i = 355055894;
            } catch (Exception e) {
                C18960nH.A0J("RecentSearchDb", "Exception when clearing search cache items before logout", e);
                i = 1257512720;
            }
            AbstractC058503g.A03(sQLiteDatabase, i);
            c30376EKi.A03.A00();
        } catch (Throwable th) {
            AbstractC058503g.A03(sQLiteDatabase, 556868705);
            c30376EKi.A03.A00();
            throw th;
        }
    }
}
