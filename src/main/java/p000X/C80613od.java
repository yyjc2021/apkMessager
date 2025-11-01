package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.3od, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C80613od {
    public final /* synthetic */ C80593ob A00;

    public C80613od(C80593ob c80593ob) {
        this.A00 = c80593ob;
    }

    public long A00() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        C48c c48cA0V = C18P.A0V(this.A00.A05);
        c48cA0V.CkB(C80593ob.A07, jCurrentTimeMillis);
        c48cA0V.CkB(C80593ob.A08, jCurrentTimeMillis + 86400000);
        c48cA0V.commit();
        return 86400000L;
    }

    public long A01() {
        long jCurrentTimeMillis = System.currentTimeMillis() - ((FbSharedPreferences) this.A00.A05.get()).AxM(C80593ob.A07, 0L);
        if (86400000 >= jCurrentTimeMillis) {
            return 86400000 - jCurrentTimeMillis;
        }
        return 0L;
    }
}
