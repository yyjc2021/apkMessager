package p000X;

import android.content.pm.PackageManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* renamed from: X.8Be */
/* loaded from: classes5.dex */
public final class C174138Be implements C4AN {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final Set A07;

    public C174138Be(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A01 = C273318u.A00(66454);
        AbstractC29061Hl.A02(fbUserSession, 67691);
        this.A04 = AbstractC29061Hl.A02(fbUserSession, 65713);
        AbstractC29061Hl.A02(fbUserSession, 68177);
        this.A06 = AbstractC29061Hl.A02(fbUserSession, 65744);
        this.A05 = C273318u.A00(69116);
        this.A03 = C273518x.A00(131194);
        this.A02 = C273318u.A00(68171);
        this.A07 = new LinkedHashSet();
    }

    public static final boolean A00(C174138Be c174138Be) {
        C0M4 c0m4 = c174138Be.A04.A00;
        if (!((C40531pn) ((C49W) c0m4.get())).A0L) {
            ThreadSummary threadSummary = ((C40531pn) ((C49W) c0m4.get())).A06;
            if (threadSummary != null) {
                Iterator<ThreadParticipant> it = C2P5.A04(threadSummary).iterator();
                while (it.hasNext()) {
                    User userA00 = ((C48332Ba) c174138Be.A06.A00.get()).A00(C2NN.A00(it.next()));
                    if (userA00 == null || !userA00.A0E()) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final boolean A01() {
        return ((PackageManager) this.A03.A00.get()).hasSystemFeature("android.software.picture_in_picture");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A02() {
        if (!A00(this)) {
            C0M4 c0m4 = this.A04.A00;
            if (!((C40531pn) ((C49W) c0m4.get())).A0Q) {
                if (((C8BV) this.A02.A00.get()).A01(this.A00, C0RG.A04)) {
                    ThreadSummary threadSummary = ((C40531pn) ((C49W) c0m4.get())).A06;
                    if (threadSummary == null || !AbstractC118605iD.A01(threadSummary)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // p000X.C4AN
    public Map Cih() {
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        linkedHashMapA10.put("Is PiP enabled", String.valueOf(A01()));
        return linkedHashMapA10;
    }
}
