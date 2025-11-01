package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.inject.FbInjector;
import com.facebook.msys.mca.Mailbox;
import com.google.common.util.concurrent.SettableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;

/* renamed from: X.8Ro */
/* loaded from: classes5.dex */
public final class C177218Ro {
    public final C273418w A00;
    public final C0K4 A01;
    public final C0K4 A02;
    public final Context A03;

    public C177218Ro() {
        this.A03 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A00 = C273518x.A00(16422);
        this.A01 = AnonymousClass016.A01(C177228Rp.A00);
        this.A02 = AnonymousClass016.A01(C177238Rq.A00);
    }

    public static final Mailbox A00(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        C4GJ c4gj = (C4GJ) C1C7.A02(null, fbUserSession, 16585);
        SettableFuture settableFuture = new SettableFuture();
        c4gj.A09(new C187358rd(settableFuture, 19));
        try {
            return (Mailbox) settableFuture.get();
        } catch (InterruptedException | ExecutionException unused) {
            AbstractC165607oQ.A1T(C78343kV.A03, "OrcaRsysUtils", "Failed to initialize Mailbox");
            return null;
        }
    }

    public static final C03R A01(FbUserSession fbUserSession, String str) {
        C100464mb c100464mb = (C100464mb) C1C7.A02(null, fbUserSession, 67837);
        String strA00 = c100464mb.A00();
        if (strA00 != null && strA00.length() != 0) {
            FbUserSession fbUserSession2 = c100464mb.A00;
            str = C1CL.A01(fbUserSession2).mUserId;
            if (str == null) {
                str = ((FbUserSessionImpl) fbUserSession2).A02;
            }
        }
        return new C03R(str, strA00);
    }

    public final C8UK A02() {
        InterfaceC12540aG interfaceC12540aG = (InterfaceC12540aG) C272118f.A01(16518);
        Context context = this.A03;
        C24750yX.A0B(context);
        return new C8UK(context, interfaceC12540aG, (InterfaceC55860RrE) this.A01.getValue(), (ExecutorService) this.A00.A00.get());
    }
}
