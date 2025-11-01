package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.TimeUnit;

/* renamed from: X.62l */
/* loaded from: classes4.dex */
public final class C1283362l {
    public Long A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;

    public C1283362l(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A01 = fbUserSession;
        this.A05 = C273518x.A00(68117);
        this.A06 = C273318u.A00(100472);
        this.A02 = C273518x.A00(65725);
        this.A03 = C273518x.A00(131160);
        this.A07 = C273318u.A00(100466);
        this.A04 = C273518x.A00(65663);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A00(AbstractC38141kx abstractC38141kx) {
        Long lValueOf;
        C0M4 c0m4 = this.A06.A00;
        c0m4.get();
        AbstractC38141kx abstractC38141kxA0G = abstractC38141kx.A0G("params");
        if (abstractC38141kxA0G != null) {
            c0m4.get();
            if (C126325wx.A01(abstractC38141kxA0G, "l_a_t")) {
                long jA08 = AbstractC93754aD.A08(abstractC38141kxA0G, "l_a_t");
                lValueOf = Long.valueOf(jA08) != null ? Long.valueOf(TimeUnit.SECONDS.toMillis(jA08)) : null;
            }
        }
        this.A00 = lValueOf;
        if (lValueOf == null) {
            C18960nH.A0F("NotificationPresenceManager", "No l_a_t found in push payload");
        }
    }
}
