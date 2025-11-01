package p000X;

import android.content.Context;
import android.content.pm.PackageManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.service.model.NewMessageResult;
import java.util.Set;

/* loaded from: classes7.dex */
public final class Gw0 implements InterfaceC36352HPd {
    public static final Set A02 = C27C.A05(EnumC52332Tp.A0A, EnumC52332Tp.A05, EnumC52332Tp.A02, EnumC52332Tp.A04);
    public Context A00;
    public C1Ae A01;

    @Override // p000X.InterfaceC36352HPd
    public EnumC32462FLe AEk(FbUserSession fbUserSession, NewMessageResult newMessageResult) throws PackageManager.NameNotFoundException {
        C18O.A1K(fbUserSession, 0, newMessageResult);
        ThreadSummary threadSummaryA0p = ECF.A0p(newMessageResult.A01.A0V, AbstractC93754aD.A0m(this.A01, fbUserSession, 16671));
        if (threadSummaryA0p != null) {
            EnumC52332Tp enumC52332Tp = EnumC52332Tp.A0B;
            EnumC52332Tp enumC52332Tp2 = threadSummaryA0p.A0U;
            if (enumC52332Tp == enumC52332Tp2 || AbstractC12100Xa.A15(A02, enumC52332Tp2)) {
                try {
                    PackageManager packageManager = this.A00.getPackageManager();
                    if (packageManager == null) {
                        throw AnonymousClass001.A0O();
                    }
                    packageManager.getPackageInfo("com.facebook.games", 0);
                    return EnumC32462FLe.A05;
                } catch (PackageManager.NameNotFoundException unused) {
                    return EnumC32462FLe.A02;
                }
            }
        }
        return EnumC32462FLe.A02;
    }

    @Override // p000X.InterfaceC36352HPd
    public String name() {
        return "GamesAppThreadRule";
    }
}
