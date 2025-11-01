package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* renamed from: X.2OI */
/* loaded from: classes2.dex */
public final class C2OI {
    public Map A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final AbstractC63362tn A05;
    public final Set A06;
    public final C0K4 A07;

    public C2OI(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A01 = fbUserSession;
        this.A06 = new LinkedHashSet();
        this.A02 = AbstractC29061Hl.A02(fbUserSession, 65695);
        this.A03 = C273518x.A00(99132);
        this.A04 = C273518x.A00(68574);
        this.A07 = AnonymousClass016.A01(new C61812rB(this, 23));
        this.A00 = new LinkedHashMap();
        this.A05 = new C63472u6(this);
    }
}
