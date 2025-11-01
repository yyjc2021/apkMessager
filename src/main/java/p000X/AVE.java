package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.HashSet;

/* loaded from: classes5.dex */
public final class AVE implements Runnable {
    public static final String __redex_internal_original_name = "ThreadPresenceManager$updateThreadPresenceForPeer$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C201659hZ A01;
    public final /* synthetic */ C125295v3 A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;

    public AVE(FbUserSession fbUserSession, C201659hZ c201659hZ, C125295v3 c125295v3, String str, String str2) {
        this.A02 = c125295v3;
        this.A00 = fbUserSession;
        this.A03 = str;
        this.A04 = str2;
        this.A01 = c201659hZ;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C125295v3 c125295v3 = this.A02;
        FbUserSession fbUserSession = this.A00;
        String str = this.A03;
        String str2 = this.A04;
        C201659hZ c201659hZ = this.A01;
        synchronized (c125295v3) {
            C273418w.A07(c125295v3.A03).A01();
            if (str != null) {
                C4G6 c4g6 = c125295v3.A0B;
                if (c4g6.containsKey(str) && c125295v3.A0D.containsKey(str)) {
                    boolean zA05 = c125295v3.A05(str);
                    if (zA05) {
                        HashSet hashSet = (HashSet) c125295v3.A0C.get(str);
                        if (hashSet != null) {
                            hashSet.add(str2);
                        }
                    } else {
                        HashSet hashSet2 = (HashSet) c125295v3.A0C.get(str);
                        if (hashSet2 != null) {
                            hashSet2.remove(str2);
                        }
                    }
                    for (C205869pf c205869pf : c4g6.AWR(str)) {
                        C24750yX.A0G(c201659hZ, 4);
                        A19.A00(fbUserSession, c205869pf.A00, c201659hZ, str, str2, zA05);
                    }
                }
            }
        }
    }
}
