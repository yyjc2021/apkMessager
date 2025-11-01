package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentLinkedQueue;

/* renamed from: X.RdA, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55238RdA extends TimerTask {
    public static final String __redex_internal_original_name = "ClientOrchestrator$onNextVideoPrepared$$inlined$timerTask$1";
    public final /* synthetic */ C53900QiG A00;

    public C55238RdA(C53900QiG c53900QiG) {
        this.A00 = c53900QiG;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        C53475QIz c53475QIz;
        C53900QiG c53900QiG = this.A00;
        ConcurrentLinkedQueue concurrentLinkedQueue = c53900QiG.A07;
        if (concurrentLinkedQueue.isEmpty() || (c53475QIz = (C53475QIz) concurrentLinkedQueue.poll()) == null) {
            return;
        }
        C52789PtP c52789PtP = c53900QiG.A04;
        String str = c53475QIz.A02;
        String str2 = c53475QIz.A00;
        if (str2.length() <= 0) {
            str2 = c53475QIz.A01;
            if (str2.length() == 0) {
                str2 = "";
            }
        }
        try {
            Uri uriA04 = C0C4.A04(str2);
            if (uriA04 != null) {
                C139356fl c139356fl = (C139356fl) C273418w.A0D(c52789PtP.A04);
                FbUserSession fbUserSession = c52789PtP.A02;
                EnumC139346fk enumC139346fk = EnumC139346fk.A0J;
                C54037Qmk c54037Qmk = c52789PtP.A06;
                c139356fl.A00(uriA04, fbUserSession, c54037Qmk != null ? new R4D(c54037Qmk) : null, enumC139346fk, str, null);
            }
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
    }
}
