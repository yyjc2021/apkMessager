package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.1Vi */
/* loaded from: classes2.dex */
public final class C31551Vi extends AbstractC63092tJ {
    public int A00;
    public Integer A01;
    public boolean A02;
    public final C273418w A03;
    public final InterfaceC09490Kz A06;
    public final C06W A07;
    public final Context A08;
    public final AtomicInteger A0A;
    public final AtomicInteger A0B;
    public final C273418w A05 = C273518x.A00(67424);
    public final Map A09 = new LinkedHashMap();
    public final C273418w A04 = C273518x.A00(65725);

    public C31551Vi() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A08 = contextA00;
        this.A03 = C27791Ba.A00(contextA00, 131196);
        this.A07 = C06V.A00();
        this.A01 = C0RG.A00;
        this.A0B = new AtomicInteger(0);
        this.A0A = new AtomicInteger(0);
        this.A06 = new C62352s5(this, 3);
    }

    @Override // p000X.AbstractC63092tJ
    public boolean A0c(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36320734536024833L);
    }
}
