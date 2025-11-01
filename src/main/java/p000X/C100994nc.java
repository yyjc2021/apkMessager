package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.user.model.UserKey;
import com.google.common.base.Optional;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* renamed from: X.4nc */
/* loaded from: classes4.dex */
public final class C100994nc {
    public final FbUserSession A00;
    public final InterfaceC17960lN A01;
    public final C4n5 A02;
    public final C50222Ja A03;
    public final C101014ne A04;
    public final C101004nd A05;

    public C100994nc(FbUserSession fbUserSession) {
        InterfaceC17960lN interfaceC17960lN = (InterfaceC17960lN) C272118f.A01(131160);
        C101004nd c101004nd = (C101004nd) AbstractC272018e.A05(49393);
        C101014ne c101014ne = (C101014ne) AbstractC272018e.A05(49394);
        C4n5 c4n5 = (C4n5) C272118f.A01(98422);
        C50222Ja c50222Ja = (C50222Ja) C272118f.A01(67887);
        C272118f.A01(131142);
        this.A00 = fbUserSession;
        this.A01 = interfaceC17960lN;
        Integer num = C1C7.A00;
        this.A05 = c101004nd;
        this.A04 = c101014ne;
        this.A02 = c4n5;
        this.A03 = c50222Ja;
    }

    public ImmutableList A00(ImmutableList immutableList, Collection collection) {
        C34088G4e c34088G4e;
        ImmutableList immutableListBuild;
        if (collection.isEmpty()) {
            return ImmutableList.m410of();
        }
        C02M.A05("DbFetchThreadUsersHandler.doThreadUsersQuery", -1699533584);
        try {
            FbUserSession fbUserSession = this.A00;
            ImmutableList.Builder builder = ImmutableList.builder();
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                UserKey userKey = (UserKey) it.next();
                try {
                    Long.parseLong(userKey.f3830id);
                    builder.add((Object) userKey);
                } catch (NumberFormatException e) {
                    C18960nH.A0L("DbFetchThreadUsersHandler", "Invalid user id while fetching thread users from MSYS: %s", e, userKey.f3830id);
                }
            }
            ImmutableList immutableListBuild2 = builder.build();
            C30299EHe c30299EHe = (C30299EHe) AbstractC93744aC.A0b(66697);
            MessagingPerformanceLogger messagingPerformanceLogger = (MessagingPerformanceLogger) C272118f.A01(66918);
            if (immutableList.isEmpty() || !messagingPerformanceLogger.A0t()) {
                C34337GIt c34337GIt = C34337GIt.A06;
                c34088G4e = new C34088G4e();
                c34088G4e.A03 = true;
                c34088G4e.A00 = LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT;
                c34088G4e.A02 = immutableList;
            } else {
                C34337GIt c34337GIt2 = C34337GIt.A06;
                c34088G4e = new C34088G4e();
                c34088G4e.A03 = true;
                c34088G4e.A02 = immutableList;
                c34088G4e.A05 = false;
            }
            C24750yX.A0G(fbUserSession, 0);
            c34088G4e.A01 = fbUserSession;
            C34337GIt c34337GIt3 = new C34337GIt(c34088G4e);
            C24750yX.A0G(immutableListBuild2, 0);
            try {
                immutableListBuild = (ImmutableList) c30299EHe.A01.ATu(c30299EHe.A00, c34337GIt3, immutableListBuild2).get();
            } catch (InterruptedException | ExecutionException e2) {
                throw AnonymousClass001.A0U(e2);
            } catch (CancellationException e3) {
                C18960nH.A0I("DbFetchThreadUsersHandler", "Timeout waiting for thread user to be loaded!", e3);
                C3RR c3rr = new C3RR(InterfaceC36402HRc.A02, immutableList);
                ImmutableList.Builder builderBuilderWithExpectedSize = ImmutableList.builderWithExpectedSize(immutableListBuild2.size());
                C4GG it2 = immutableListBuild2.iterator();
                while (it2.hasNext()) {
                    Optional optionalBQX = c3rr.BQX((UserKey) it2.next());
                    if (optionalBQX.isPresent()) {
                        builderBuilderWithExpectedSize.add(optionalBQX.get());
                    }
                }
                immutableListBuild = builderBuilderWithExpectedSize.build();
            }
            C02M.A00(341121447);
            return immutableListBuild;
        } catch (Throwable th) {
            C02M.A00(1276506418);
            throw th;
        }
    }
}
