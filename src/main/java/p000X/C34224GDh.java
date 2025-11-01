package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import java.util.Map;

/* renamed from: X.GDh, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34224GDh {
    public ThreadKey A00;
    public InterfaceC162637j3 A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C273418w A04 = C273518x.A00(66953);
    public final Map A05 = AnonymousClass001.A0w();
    public final Context A06;

    public C34224GDh(FbUserSession fbUserSession, Context context) {
        this.A06 = context;
        this.A02 = fbUserSession;
        this.A03 = C273318u.A01(context, 99972);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0038 A[PHI: r1
      0x0038: PHI (r1v3 boolean) = (r1v0 boolean), (r1v5 boolean) binds: [B:8:0x0010, B:6:0x000d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A00(ThreadSummary threadSummary) {
        boolean z;
        ThreadKey threadKey;
        ThreadKey threadKey2;
        if (threadSummary == null || (threadKey2 = this.A00) == null) {
            z = true;
            threadKey = threadSummary == null ? null : threadSummary.A0i;
        } else {
            boolean zEquals = threadKey2.equals(threadSummary.A0i);
            z = false;
            if (!zEquals) {
            }
        }
        this.A00 = threadKey;
        if (z) {
            this.A05.clear();
        }
        ThreadKey threadKey3 = this.A00;
        if (threadKey3 != null) {
            if (threadKey3.A1L() || threadKey3.A1P()) {
                ((C32225F6e) C273418w.A0D(this.A03)).A00 = threadSummary;
            }
        }
    }

    public final void A01(InterfaceC162637j3 interfaceC162637j3) {
        this.A01 = interfaceC162637j3;
        ((C79H) C273418w.A0D(this.A03)).A00 = interfaceC162637j3 == null ? null : new GvD(this, 5);
    }

    public final void A02(boolean z) {
        C273418w.A0G(this.A03);
        if (z) {
            return;
        }
        this.A05.clear();
    }
}
