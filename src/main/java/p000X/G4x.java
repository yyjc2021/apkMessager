package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.navigation.plugins.inboxfolder.navigation.InboxFolderNavigationImplementation;
import com.facebook.perf.startupstatemachine.StartupStateMachine;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class G4x {
    public Context A00;
    public FbUserSession A01;
    public C4H2 A02;
    public C92394Ts A03;
    public InboxFolderNavigationImplementation A04;
    public C1YE A05;
    public Object A06;

    /* JADX WARN: Removed duplicated region for block: B:22:0x0073 A[Catch: Exception -> 0x0078, all -> 0x007e, TryCatch #0 {Exception -> 0x0078, blocks: (B:5:0x0016, B:7:0x001a, B:9:0x0020, B:17:0x003a, B:19:0x004a, B:21:0x0059, B:23:0x0075, B:22:0x0073, B:10:0x0025, B:12:0x002b, B:14:0x002f, B:15:0x0034), top: B:35:0x0016, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A00(G4x g4x) {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (g4x.A06 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = g4x.A05;
            c1ye.A02(AbstractC76793hO.A00(556));
            try {
                try {
                    C4H2 c4h2 = g4x.A02;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.navigation.plugins.inboxfolder.NavigationInboxfolderKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33599FsH.A00 != i || (bool = AbstractC33599FsH.A01) == null) ? AbstractC33599FsH.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Context context = g4x.A00;
                        if (((StartupStateMachine) C272118f.A01(16604)).A03() || !((C41121qz) C272118f.A01(83029)).A05()) {
                            obj = C1Y5.A03;
                        } else {
                            FbUserSession fbUserSession = g4x.A01;
                            C92394Ts c92394Ts = g4x.A03;
                            AbstractC93764aE.A0j(1, context, fbUserSession, c92394Ts);
                            InboxFolderNavigationImplementation inboxFolderNavigationImplementation = new InboxFolderNavigationImplementation();
                            inboxFolderNavigationImplementation.A00 = context;
                            inboxFolderNavigationImplementation.A01 = fbUserSession;
                            inboxFolderNavigationImplementation.A02 = c92394Ts;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            g4x.A04 = inboxFolderNavigationImplementation;
                            obj = C1Y5.A02;
                        }
                        g4x.A06 = obj;
                    }
                } catch (Exception e) {
                    g4x.A06 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return g4x.A06 != C1Y5.A03;
    }
}
