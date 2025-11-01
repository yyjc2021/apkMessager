package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes7.dex */
public final class HBA implements Runnable {
    public static final String __redex_internal_original_name = "WearableIntentLauncherDebouncer$groupChangeEventRunnable$1";
    public final /* synthetic */ G5N A00;

    public HBA(G5N g5n) {
        this.A00 = g5n;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FbUserSession fbUserSessionA03 = C1BN.A03();
        G16 g16 = (G16) C273418w.A0D(this.A00.A04);
        C24750yX.A0G(fbUserSessionA03, 0);
        g16.A01.stream().forEach(new C50218OHd(new HK8(fbUserSessionA03, g16, "com.facebook.stella.ipc.messenger.ACTION_GROUP_THREADS_CHANGE_EVENT", 19), 2));
    }
}
