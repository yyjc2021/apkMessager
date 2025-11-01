package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.8mt */
/* loaded from: classes5.dex */
public final class C184958mt {
    public final InterfaceC17960lN A00;
    public final C273418w A01;
    public final Map A02;
    public final FbUserSession A03;

    public C184958mt(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A03 = fbUserSession;
        C17980lP c17980lP = C17980lP.A00;
        C24750yX.A0C(c17980lP);
        this.A00 = c17980lP;
        this.A01 = C273518x.A00(68228);
        this.A02 = new LinkedHashMap();
    }

    public final boolean A00(String str) {
        C184968mu c184968mu;
        return ((MobileConfigUnsafeContext) ((C4A5) ((C469524r) this.A01.A00.get()).A02.A00.get())).Ac4(2378183121906176277L) && str != null && (c184968mu = (C184968mu) this.A02.get(str)) != null && c184968mu.A00 > this.A00.now();
    }
}
