package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.notify.plugins.mutexapp.threadsettingsaction.MuteUnmuteAction;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.Tdn */
/* loaded from: classes11.dex */
public final class C58854Tdn implements HQS {
    public int A00;
    public Context A01;
    public AbstractC10740Re A02;
    public C0X0 A03;
    public FbUserSession A04;
    public C4H2 A05;
    public ThreadKey A06;
    public ThreadSummary A07;
    public C1YE A08;
    public HRZ A09;
    public InterfaceC30126E9m A0A;
    public HPU A0B;
    public InterfaceC30127E9n A0C;
    public User A0D;
    public Capabilities A0E;
    public C33901cz A0F;
    public MuteUnmuteAction A0G;
    public Object A0H;
    public String[] A0I;

    /* JADX WARN: Removed duplicated region for block: B:46:0x0025 A[Catch: Exception -> 0x0049, all -> 0x004f, TryCatch #0 {Exception -> 0x0049, blocks: (B:38:0x000f, B:40:0x0013, B:42:0x0019, B:47:0x0028, B:49:0x0036, B:50:0x0046, B:46:0x0025, B:43:0x001e), top: B:62:0x000f, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A00() {
        Object obj;
        Boolean boolBZU;
        if (this.A0H == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            String strA0j = AbstractC56224RyX.A0j(c1ye);
            try {
                try {
                    C4H2 c4h2 = this.A05;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA0j)) == null) ? AbstractC44813L6s.A1L(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        FbUserSession fbUserSession = this.A04;
                        Capabilities capabilities = this.A0E;
                        ThreadKey threadKey = this.A06;
                        ThreadSummary threadSummary = this.A07;
                        if (AbstractC33227Fm3.A00(fbUserSession, threadKey, threadSummary, capabilities)) {
                            this.A0G = AbstractC33228Fm4.A00(this.A01, this.A03, fbUserSession, threadKey, threadSummary, this.A09, this.A0F);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0H = obj;
                    }
                } catch (Exception e) {
                    this.A0H = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0H != C1Y5.A03;
    }

    @Override // p000X.HQS
    public C209469xc AX8(String str) {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A08;
        String strA0i = AbstractC56224RyX.A0i(c1ye);
        try {
            if (!AbstractC56224RyX.A1V(str) || !A00()) {
                return null;
            }
            AbstractC56224RyX.A19(c1ye, strA0i, atomicIntegerA15);
            try {
                try {
                    return this.A0G.A00();
                } catch (Exception e) {
                    throw e;
                }
            } finally {
                C18P.A18(c1ye);
            }
        } finally {
            c1ye.A00();
        }
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
    @Override // p000X.HQS
    public String[] B1f() {
        String[] strArr = this.A0I;
        if (strArr == null) {
            int i = this.A00;
            int i2 = i;
            if (i == -1) {
                ?? A1N = AnonymousClass001.A1N(A00() ? 1 : 0);
                this.A00 = A1N;
                i2 = A1N;
            }
            strArr = new String[i2];
            if (A00()) {
                strArr[0] = "mute_unmute";
            }
            this.A0I = strArr;
        }
        return strArr;
    }

    @Override // p000X.HQS
    public C31732ErX BPC(String str) {
        C18N.A19();
        return AbstractC56224RyX.A0d(this.A08);
    }

    @Override // p000X.HQS
    public HOZ Bub(String str) {
        C18N.A19();
        return AbstractC56226RyZ.A0d(this.A08);
    }
}
