package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.8Gh */
/* loaded from: classes5.dex */
public final class C175338Gh {
    public EnumC174368Cd A00;
    public final C273418w A01;
    public final C273418w A02;
    public final Set A03;
    public final Runnable A04;

    public C175338Gh(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A03 = new CopyOnWriteArraySet();
        this.A02 = C273518x.A00(16398);
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 68177);
        this.A04 = new Runnable() { // from class: X.8Gi
            public static final String __redex_internal_original_name = "CameraSharedStateImpl$cameraFacingCallback$1";

            @Override // java.lang.Runnable
            public final void run() {
                C175338Gh c175338Gh = this.A00;
                Iterator it = c175338Gh.A03.iterator();
                while (it.hasNext()) {
                    ((InterfaceC21965AdO) it.next()).Bsm();
                }
                AbstractC165617oR.A0M(c175338Gh.A01).A04(EnumC175668Hv.A05);
            }
        };
    }

    public final void A00(EnumC174368Cd enumC174368Cd) {
        if (enumC174368Cd != this.A00) {
            this.A00 = enumC174368Cd;
            C273418w.A0E(this.A02).execute(this.A04);
        }
    }
}
