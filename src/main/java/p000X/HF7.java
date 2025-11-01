package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.concurrent.ExecutionException;

/* loaded from: classes7.dex */
public final class HF7 implements Runnable {
    public static final String __redex_internal_original_name = "ImpersonationUserFetcher$doFetchUsersFromRemote$runnable$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C0M4 A02;
    public final /* synthetic */ C32927FfI A03;
    public final /* synthetic */ ImmutableList A04;
    public final /* synthetic */ SettableFuture A05;

    public HF7(FbUserSession fbUserSession, C0M4 c0m4, C32927FfI c32927FfI, ImmutableList immutableList, SettableFuture settableFuture, int i) {
        this.A04 = immutableList;
        this.A02 = c0m4;
        this.A03 = c32927FfI;
        this.A00 = i;
        this.A01 = fbUserSession;
        this.A05 = settableFuture;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ImmutableList immutableListA00;
        ImmutableMap.Builder builderA15 = ECF.A15();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C4GG c4ggA0e = C18N.A0e(this.A04);
        while (c4ggA0e.hasNext()) {
            UserKey userKey = (UserKey) c4ggA0e.next();
            User userA00 = ((C48332Ba) this.A02.get()).A00(userKey);
            if (userA00 == null || userA00.A0S == 0) {
                String str = userKey.f3830id;
                C24750yX.A0C(str);
                arrayListA0t.add(str);
            } else {
                builderA15.put(userA00.A17, userA00);
            }
        }
        C32927FfI c32927FfI = this.A03;
        QuickPerformanceLogger quickPerformanceLoggerA0C = C273418w.A0C(c32927FfI.A03);
        int i = this.A00;
        quickPerformanceLoggerA0C.markerPoint(i, "cache_fetch_complete");
        try {
            FbUserSession fbUserSession = this.A01;
            if (arrayListA0t.isEmpty()) {
                immutableListA00 = C18N.A0c();
            } else {
                C273418w.A07(c32927FfI.A01).A00();
                immutableListA00 = ((C22491AmV) C273418w.A0D(c32927FfI.A04)).A00(fbUserSession, arrayListA0t);
                ((C48332Ba) AbstractC165617oR.A0m(c32927FfI.A00, fbUserSession, 65744)).A04(immutableListA00, true);
                C273418w.A0C(c32927FfI.A03).markerPoint(i, "server_fetch_complete");
            }
            C4GG c4ggA0e2 = C18N.A0e(immutableListA00);
            while (c4ggA0e2.hasNext()) {
                User userA0Z = C18N.A0Z(c4ggA0e2);
                builderA15.put(userA0Z.A17, userA0Z);
            }
        } catch (InterruptedException | ExecutionException e) {
            C18960nH.A0J("ImpersonationUserFetcher", "Exception raised while fetching Users from server.", e);
            C273418w.A0C(c32927FfI.A03).markerPoint(i, "server_fetch_error");
            if (builderA15.build().isEmpty()) {
                this.A05.setException(e);
            }
        }
        this.A05.set(builderA15.build());
    }
}
