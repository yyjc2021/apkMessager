package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.endtoend.EndToEnd;
import com.fbpay.ptt.impl.javacpp.ServerCertsVerifierImpl;
import java.io.IOException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import redex.C$StoreFenceHelper;

/* renamed from: X.4eC */
/* loaded from: classes4.dex */
public final class C95814eC implements InterfaceC12750aj, C0LR {
    public static final C28051Cd A06 = C18N.A0S(AbstractC28041Cc.A03, "fbpay_ptt/");
    public Context A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public InterfaceC12750aj A05;

    /* JADX WARN: Removed duplicated region for block: B:25:0x00c7  */
    @Override // p000X.InterfaceC12750aj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object get() {
        NEt nEt;
        boolean z;
        O1L o1l = new O1L(AbstractC93734aB.A0J(this.A01));
        O1J o1j = new O1J();
        o1j.A00 = o1l;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C159837eS c159837eS = new C159837eS();
        c159837eS.A00 = o1j;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Context context = this.A00;
        FbUserSession fbUserSessionA08 = C1BN.A08(AbstractC272018e.A07(context, 65552));
        String str = ((ViewerContext) this.A04.get()).mUserId;
        this.A03.get();
        C28051Cd c28051Cd = A06;
        C24750yX.A0G(c28051Cd, 1);
        SharedPreferencesC158177bN sharedPreferencesC158177bN = new SharedPreferencesC158177bN();
        sharedPreferencesC158177bN.A01 = c28051Cd;
        sharedPreferencesC158177bN.A00 = C18N.A0L();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        InterfaceC12750aj interfaceC12750aj = this.A05;
        NCU ncu = (NCU) interfaceC12750aj.get();
        C46757MOl c46757MOl = new C46757MOl();
        c46757MOl.A00 = interfaceC12750aj;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        try {
            nEt = new NEt(context);
        } catch (IOException | KeyStoreException | NoSuchAlgorithmException | CertificateException e) {
            C18960nH.A0H(AbstractC44809L6o.A00(219), "Failed to create store", e);
            nEt = null;
        }
        NM4 nm4 = new NM4();
        nm4.A04 = new CopyOnWriteArrayList();
        nm4.A03 = str;
        nm4.A01 = nEt;
        nm4.A00 = sharedPreferencesC158177bN;
        nm4.A02 = new M7G(c46757MOl, nm4, ncu);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C158677cM c158677cM = new C158677cM();
        c158677cM.A01 = new C271918d(c158677cM, 66264);
        c158677cM.A00 = context;
        c158677cM.A02 = interfaceC12750aj;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        NCU ncu2 = (NCU) interfaceC12750aj.get();
        if (!EndToEnd.isRunningEndToEndTest()) {
            this.A02.get();
            z = C18N.A1X(C1CO.A0A(fbUserSessionA08), 36314450999845330L);
        }
        N0O n0o = new N0O();
        n0o.A03 = ncu2;
        L84 l84 = new L84(3);
        C48170MvC c48170MvC = new C48170MvC();
        Map mapSynchronizedMap = Collections.synchronizedMap(AnonymousClass001.A0w());
        c48170MvC.A03 = mapSynchronizedMap;
        c48170MvC.A00 = c158677cM;
        c48170MvC.A02 = ncu2;
        c48170MvC.A04 = l84;
        c48170MvC.A05 = z;
        N3G n3g = C48170MvC.A06;
        ServerCertsVerifierImpl serverCertsVerifierImpl = (ServerCertsVerifierImpl) l84.get();
        M7J m7j = new M7J(ncu2);
        m7j.A00 = c158677cM;
        m7j.A03 = serverCertsVerifierImpl;
        m7j.A02 = n3g;
        m7j.A04 = z;
        m7j.A01 = c159837eS;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        mapSynchronizedMap.put(n3g, m7j);
        c48170MvC.A01 = c159837eS;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        n0o.A02 = c48170MvC;
        n0o.A01 = nm4;
        n0o.A00 = c159837eS;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return n0o;
    }

    @Override // p000X.C0LR
    public Context getContext() {
        return this.A00;
    }
}
