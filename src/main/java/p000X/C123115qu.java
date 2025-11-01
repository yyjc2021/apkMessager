package p000X;

import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.5qu */
/* loaded from: classes4.dex */
public final class C123115qu {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;

    public C123115qu(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A01 = C273518x.A00(284);
        this.A04 = C273518x.A00(68565);
        this.A02 = C273318u.A00(82657);
        this.A03 = C273518x.A00(66086);
    }

    public static final C31777EtC A00(C123055qo c123055qo, int i) {
        int integer = c123055qo.mResultSet.getInteger(i, 14);
        double d = c123055qo.mResultSet.getDouble(i, 15);
        int integer2 = c123055qo.mResultSet.getInteger(i, 1);
        String string = c123055qo.mResultSet.getString(i, 8);
        if (string == null) {
            string = "";
        }
        long j = c123055qo.mResultSet.getLong(i, 16);
        String string2 = c123055qo.mResultSet.getString(i, 17);
        C31777EtC c31777EtC = new C31777EtC();
        c31777EtC.A01 = integer;
        c31777EtC.A00 = d;
        c31777EtC.A02 = integer2;
        c31777EtC.A03 = j;
        c31777EtC.A05 = string;
        c31777EtC.A04 = string2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c31777EtC;
    }
}
