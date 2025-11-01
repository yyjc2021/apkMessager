package p000X;

import com.facebook.auth.component.listener.interfaces.AuthenticationResult;
import com.facebook.auth.credentials.FacebookCredentials;
import com.facebook.auth.protocol.AuthenticationResultImpl;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.presence.DefaultPresenceManager;
import java.util.ArrayList;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class N1A {
    public FbUserSession A00;
    public InterfaceC90234Iy A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public C0M4 A08;
    public C0M4 A09;
    public C0M4 A0A;
    public C0M4 A0B;
    public C0M4 A0C;
    public C0M4 A0D;
    public C0M4 A0E;
    public C0M4 A0F;
    public C0M4 A0G;
    public C0M4 A0H;
    public C0M4 A0I;
    public C0M4 A0J;
    public C0M4 A0K;
    public C0M4 A0L;
    public C0M4 A0M;
    public C0M4 A0N;
    public C0M4 A0O;
    public C0M4 A0P;
    public C0M4 A0Q;
    public C0M4 A0R;
    public C0M4 A0S;
    public C0M4 A0T;
    public C0M4 A0U;
    public C0M4 A0V;
    public C0M4 A0W;
    public C0M4 A0X;
    public C0M4 A0Y;
    public C0M4 A0Z;
    public C0M4 A0a;
    public C0M4 A0b;
    public C0M4 A0c;
    public C0M4 A0d;
    public C0M4 A0e;
    public C0M4 A0f;
    public C0M4 A0g;
    public C0M4 A0h;
    public C0M4 A0i;
    public C0M4 A0j;
    public C0M4 A0k;
    public C0M4 A0l;
    public C0M4 A0m;
    public C0M4 A0n;
    public C0M4 A0o;
    public C0M4 A0p;
    public C0M4 A0q;
    public C0M4 A0r;
    public C0M4 A0s;
    public C0M4 A0t;
    public C0M4 A0u;
    public C0M4 A0v;
    public C0M4 A0w;
    public C0M4 A0x;
    public C0M4 A0y;
    public C0M4 A0z;
    public C0M4 A10;
    public C0M4 A11;
    public C0M4 A12;
    public C0M4 A13;
    public C0M4 A14;
    public C0M4 A15;
    public C0M4 A16;
    public InterfaceC76673fl A17;

    public static final N1A A00(C45U c45u) {
        N1A n1a = new N1A();
        n1a.A0u = AbstractC36436HSr.A0X();
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A09(null, 65552);
        n1a.A01 = interfaceC90234Iy;
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        n1a.A00 = fbUserSessionA06;
        n1a.A03 = C271818c.A00(131476);
        n1a.A05 = C271818c.A00(131472);
        n1a.A0M = C271818c.A00(131500);
        n1a.A0q = C271818c.A00(131494);
        n1a.A0R = ECF.A0W(null, 147606);
        n1a.A02 = C271818c.A00(147611);
        n1a.A0F = ECF.A0W(null, 131608);
        n1a.A08 = C271818c.A00(131490);
        n1a.A0W = C271818c.A00(132667);
        n1a.A0X = C271818c.A00(99492);
        n1a.A0A = ECF.A0W(null, 100511);
        n1a.A0B = C271818c.A00(69035);
        Integer num = C1C7.A00;
        n1a.A0z = new C29931Lm((InterfaceC76673fl) null, fbUserSessionA06, 131082);
        n1a.A0s = ECF.A0W(null, 131616);
        n1a.A13 = ECF.A0W(null, 131614);
        n1a.A0w = ECF.A0W(null, 101198);
        n1a.A0e = new C29931Lm((InterfaceC76673fl) null, fbUserSessionA06, 131465);
        n1a.A0j = C271818c.A00(98441);
        n1a.A0C = C271818c.A00(101194);
        n1a.A0D = ECF.A0W(null, 147898);
        n1a.A0g = C271818c.A00(101061);
        n1a.A0h = C271818c.A00(131482);
        n1a.A0o = new C29931Lm((InterfaceC76673fl) null, fbUserSessionA06, 131439);
        n1a.A0b = ECF.A0W(null, 69413);
        n1a.A0H = C271818c.A00(69579);
        n1a.A0f = new C29931Lm((InterfaceC76673fl) null, fbUserSessionA06, 69228);
        n1a.A0O = C271818c.A00(131582);
        n1a.A0i = ECF.A0W(null, 131581);
        n1a.A0l = C271818c.A00(131475);
        n1a.A0a = C271818c.A00(131932);
        n1a.A0p = ECF.A0W(null, 131609);
        n1a.A0I = C271818c.A00(65606);
        n1a.A0r = C271818c.A00(83206);
        n1a.A0L = C271818c.A00(131134);
        n1a.A0J = C271818c.A00(65990);
        n1a.A0Q = ECF.A0W(null, 131498);
        n1a.A0N = C271818c.A00(65672);
        n1a.A0K = C271818c.A00(131470);
        n1a.A04 = ECF.A0W(null, 131369);
        n1a.A07 = C271818c.A00(16482);
        n1a.A0Y = C271818c.A00(16756);
        n1a.A0V = C271818c.A00(32862);
        n1a.A14 = C271818c.A00(16711);
        n1a.A10 = C271818c.A00(101193);
        n1a.A0Z = C271818c.A00(131081);
        n1a.A0G = C271818c.A00(49609);
        n1a.A09 = C271818c.A00(131462);
        n1a.A0n = ECF.A0W(null, 131461);
        n1a.A0y = ECF.A0W(null, 32925);
        n1a.A0d = C271818c.A00(131460);
        n1a.A06 = C271818c.A00(32898);
        n1a.A0v = ECF.A0W(null, 99425);
        n1a.A0x = ECF.A0W(null, 99426);
        n1a.A0c = C271818c.A00(49711);
        n1a.A11 = C271818c.A00(131474);
        n1a.A12 = C271818c.A00(16841);
        n1a.A0m = ECF.A0W(null, 100660);
        n1a.A0U = ECF.A0W(null, 131504);
        n1a.A0t = C271818c.A00(49643);
        n1a.A0E = C271818c.A00(16737);
        n1a.A0k = C271818c.A00(16644);
        n1a.A0P = C271818c.A00(16981);
        n1a.A0T = C271818c.A00(273);
        n1a.A16 = C271818c.A00(49438);
        n1a.A0S = C271818c.A00(16702);
        n1a.A15 = C271818c.A00(69235);
        n1a.A17 = c45u.BBz();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return n1a;
    }

    public ArrayList A01(final AuthenticationResult authenticationResult, final C48087MtP c48087MtP) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new LQE(authenticationResult, this, c48087MtP, AbstractC44811L6q.A0Q(this.A03)));
        arrayListA0t.add(new LQF(authenticationResult, this, c48087MtP, AbstractC44811L6q.A0Q(this.A05)));
        arrayListA0t.add(new LQG(authenticationResult, this, c48087MtP, AbstractC44811L6q.A0Q(this.A08)));
        arrayListA0t.add(new LQH(authenticationResult, this, c48087MtP, AbstractC44811L6q.A0Q(this.A0z)));
        arrayListA0t.add(new EUT(authenticationResult, this, c48087MtP, AbstractC44811L6q.A0Q(this.A0w)));
        arrayListA0t.add(new LQI(authenticationResult, this, c48087MtP, AbstractC44811L6q.A0Q(this.A0C)));
        arrayListA0t.add(new LQJ(authenticationResult, this, c48087MtP, AbstractC44811L6q.A0Q(this.A0g)));
        arrayListA0t.add(new LQK(authenticationResult, this, c48087MtP, AbstractC44811L6q.A0Q(this.A0h)));
        arrayListA0t.add(new LQL(authenticationResult, this, c48087MtP, AbstractC44811L6q.A0Q(this.A0H)));
        arrayListA0t.add(new LQM(authenticationResult, this, c48087MtP, AbstractC44811L6q.A0Q(this.A0f)));
        arrayListA0t.add(new LQN(authenticationResult, this, c48087MtP, AbstractC44811L6q.A0Q(this.A0l)));
        arrayListA0t.add(new LQO(authenticationResult, this, c48087MtP, AbstractC44811L6q.A0Q(this.A0p)));
        final Class clsA0Q = AbstractC44811L6q.A0Q(this.A0I);
        arrayListA0t.add(new OGL(clsA0Q) { // from class: X.30W
            public static final String __redex_internal_original_name = "CollectiveAuthOperationListenerImpl$22";

            /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
            @Override // p000X.OGL
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void A01() {
                boolean z;
                FacebookCredentials facebookCredentials;
                DefaultPresenceManager defaultPresenceManager = (DefaultPresenceManager) this.A0I.get();
                AuthenticationResult authenticationResult2 = authenticationResult;
                if (authenticationResult2 == null || (facebookCredentials = ((AuthenticationResultImpl) authenticationResult2).A00) == null) {
                    z = false;
                } else {
                    String str = facebookCredentials.A00;
                    z = true;
                    if (str == null) {
                    }
                }
                defaultPresenceManager.A02 = Boolean.valueOf(z);
                defaultPresenceManager.A03 = null;
                DefaultPresenceManager.A05(defaultPresenceManager).A04(defaultPresenceManager.A0g);
            }
        });
        arrayListA0t.add(new LQP(authenticationResult, this, c48087MtP, AbstractC44811L6q.A0Q(this.A0r)));
        arrayListA0t.add(new LQQ(authenticationResult, this, c48087MtP, AbstractC44811L6q.A0Q(this.A0K)));
        final Class clsA0Q2 = AbstractC44811L6q.A0Q(this.A07);
        arrayListA0t.add(new OGL(clsA0Q2) { // from class: X.30X
            public static final String __redex_internal_original_name = "CollectiveAuthOperationListenerImpl$25";

            {
                String strA00 = AbstractC44809L6o.A00(43);
            }

            @Override // p000X.OGL
            public void A01() {
                C4L1 c4l1 = (C4L1) this.A07.get();
                C1PK c1pkA00 = c4l1.A00();
                synchronized (c4l1) {
                    c4l1.A01 = true;
                    c4l1.A00 = c1pkA00;
                    c4l1.A02.A04(c1pkA00);
                }
            }
        });
        arrayListA0t.add(new LQR(authenticationResult, this, c48087MtP, AbstractC44811L6q.A0Q(this.A0V)));
        arrayListA0t.add(new LQS(authenticationResult, this, c48087MtP, AbstractC44811L6q.A0Q(this.A14)));
        arrayListA0t.add(new LQT(authenticationResult, this, c48087MtP, AbstractC44811L6q.A0Q(this.A0Z)));
        arrayListA0t.add(new LQU(authenticationResult, this, c48087MtP, AbstractC44811L6q.A0Q(this.A0G)));
        arrayListA0t.add(new LQV(authenticationResult, this, c48087MtP, AbstractC44811L6q.A0Q(this.A09)));
        arrayListA0t.add(new LQW(authenticationResult, this, c48087MtP, AbstractC44811L6q.A0Q(this.A0y)));
        arrayListA0t.add(new EUU(authenticationResult, this, c48087MtP, AbstractC44811L6q.A0Q(this.A06)));
        arrayListA0t.add(new LQX(authenticationResult, this, c48087MtP, AbstractC44811L6q.A0Q(this.A0c)));
        arrayListA0t.add(new LQY(authenticationResult, this, c48087MtP, AbstractC44811L6q.A0Q(this.A11)));
        arrayListA0t.add(new LQZ(authenticationResult, this, c48087MtP, AbstractC44811L6q.A0Q(this.A0U)));
        arrayListA0t.add(new C45134LQa(authenticationResult, this, c48087MtP, AbstractC44811L6q.A0Q(this.A0t)));
        arrayListA0t.add(new EUV(authenticationResult, this, c48087MtP, AbstractC44811L6q.A0Q(this.A0E)));
        arrayListA0t.add(new C45135LQb(authenticationResult, this, c48087MtP, AbstractC44811L6q.A0Q(this.A0k)));
        arrayListA0t.add(new C45136LQc(authenticationResult, this, c48087MtP, AbstractC44811L6q.A0Q(this.A0P)));
        arrayListA0t.add(new C45137LQd(authenticationResult, this, c48087MtP, AbstractC44811L6q.A0Q(this.A0T)));
        return arrayListA0t;
    }
}
