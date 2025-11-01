package p000X;

import android.content.Context;
import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.J7o */
/* loaded from: classes8.dex */
public final class C40269J7o {
    public Context A00;
    public Handler A01;
    public C1MV A02;
    public C1D3 A03;
    public C02P A04;
    public C34370GKg A05;
    public C1E2 A06;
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
    public C58162j1 A0H;
    public C54492bp A0I;
    public C59155TjJ A0J;
    public C51002Nl A0K;
    public JYH A0L;
    public C54482bo A0M;
    public GzH A0N;
    public C1ZI A0O;
    public C1ZH A0P;
    public HIN A0Q;
    public C0K1 A0R;
    public InterfaceC12750aj A0S;
    public InterfaceC12750aj A0T;
    public GzG A0U;
    public C59158TjM A0V;
    public SLO A0W;
    public C07870Cq A0X;

    /* JADX WARN: Removed duplicated region for block: B:34:0x00d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A00(Context context, FbUserSession fbUserSession, SLN sln, C13I c13i, C13P c13p, Integer num) throws Exception {
        boolean z;
        this.A0V = new C59158TjM();
        this.A0X = ((C07890Cs) AbstractC07800Ch.A00).A02();
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        ExecutorService executorService = (ExecutorService) this.A0E.get();
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
        boolean zAc4 = mobileConfigUnsafeContext.Ac4(36323938584318893L);
        boolean zAc42 = mobileConfigUnsafeContext.Ac4(36323938584908724L);
        boolean zAc43 = mobileConfigUnsafeContext.Ac4(36323938584581041L);
        boolean zAc44 = mobileConfigUnsafeContext.Ac4(36323938584646578L);
        C0M4 c0m4 = this.A08;
        boolean zAc45 = mobileConfigUnsafeContext.Ac4(36323938584253356L);
        SLO slo = new SLO();
        slo.A04 = false;
        slo.A00 = context;
        slo.A07 = zAc4;
        slo.A03 = executorService;
        slo.A05 = zAc42;
        slo.A06 = zAc43;
        slo.A08 = zAc44;
        slo.A01 = c0m4;
        slo.A09 = zAc45;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0W = slo;
        C55039RYc c55039RYc = new C55039RYc(sln, this, 2);
        KGX kgx = new KGX(fbUserSession, this, 0);
        KGY kgy = new KGY(this, 1);
        C34370GKg c34370GKg = this.A05;
        C24750yX.A0G(c34370GKg, 1);
        GzG gzG = new GzG();
        gzG.A00 = c34370GKg;
        gzG.A01 = c55039RYc;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0U = gzG;
        C10V c10v = new C10V() { // from class: X.3Td
            @Override // p000X.C10V
            public void Cqe(C10U c10u) {
                C63082tI c63082tIA02 = C1MV.A02(this.A00.A02, C0RG.A00, c10u.A04, c10u.A05, false);
                if (c63082tIA02.A0F()) {
                    Iterator itA12 = AnonymousClass001.A12(c10u.A07);
                    while (itA12.hasNext()) {
                        Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                        c63082tIA02.A0D(AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
                    }
                    c63082tIA02.A09();
                }
            }
        };
        boolean zAc46 = mobileConfigUnsafeContext.Ac4(36323938584318893L) ? mobileConfigUnsafeContext.Ac4(36323938584122282L) : false;
        if (mobileConfigUnsafeContext.Ac4(36310722968093969L)) {
            z = this.A06.A01() ? false : true;
        }
        String strA02 = C1D3.A00() ? this.A03.A02() : null;
        Set setA07 = C1C7.A07(fbUserSession, 91);
        HashMap mapA0w = AnonymousClass001.A0w();
        Iterator it = setA07.iterator();
        while (it.hasNext()) {
            mapA0w.putAll(((C54502bq) it.next()).A00());
        }
        C54482bo c54482bo = this.A0M;
        C0K1 c0k1 = this.A0R;
        C59158TjM c59158TjM = this.A0V;
        C51002Nl c51002Nl = this.A0K;
        KGY kgy2 = new KGY(c55039RYc);
        KGY kgy3 = new KGY(this.A0T);
        Handler handler = this.A01;
        GzG gzG2 = this.A0U;
        C59155TjJ c59155TjJ = this.A0J;
        C14Z c14z = (C14Z) this.A0A.get();
        C0NH c0nhA0I = C18N.A0I(this.A07);
        KGY kgy4 = new KGY(this.A0S);
        GzH gzH = this.A0N;
        SLO slo2 = this.A0W;
        HIN hin = this.A0Q;
        boolean zAc47 = mobileConfigUnsafeContext.Ac4(36323938584974261L);
        boolean zAc48 = mobileConfigUnsafeContext.Ac4(36323938584515504L);
        C07840Cn c07840Cn = new C07840Cn();
        c07840Cn.A00 = zAc48;
        C11N c11nA01 = C11L.A01(c07840Cn);
        boolean zAc49 = mobileConfigUnsafeContext.Ac4(36310765917832541L);
        C1ZI c1zi = this.A0O;
        String strBGD = mobileConfigUnsafeContext.BGD(36873672920858799L);
        boolean zAc410 = mobileConfigUnsafeContext.Ac4(36310722967635215L);
        boolean zA1W = C18O.A1W(this.A04, C02P.A0D);
        C28471Ev c28471Ev = AbstractC40556JIx.A00;
        int iA00 = C1Vd.A00(c28471Ev, interfaceC90164IoA08, 60);
        boolean zAc411 = mobileConfigUnsafeContext.Ac4(36311607731359167L);
        boolean zAc412 = mobileConfigUnsafeContext.Ac4(36311607731424704L);
        C28471Ev c28471Ev2 = AbstractC40576JJs.A01;
        int iA002 = C1Vd.A00(c28471Ev2, interfaceC90164IoA08, -1);
        C28471Ev c28471Ev3 = AbstractC40576JJs.A02;
        int iA003 = C1Vd.A00(c28471Ev3, interfaceC90164IoA08, -1);
        C28471Ev c28471Ev4 = AbstractC40576JJs.A00;
        int iA004 = C1Vd.A00(c28471Ev4, interfaceC90164IoA08, 0);
        C28471Ev c28471Ev5 = AbstractC40576JJs.A03;
        int iA005 = C1Vd.A00(c28471Ev5, interfaceC90164IoA08, -1);
        C07870Cq c07870Cq = this.A0X;
        boolean zAc413 = mobileConfigUnsafeContext.Ac4(36323938584449967L);
        boolean zAc414 = mobileConfigUnsafeContext.Ac4(36323938584777651L);
        boolean zA01 = ((C32011Xq) this.A0G.get()).A01(fbUserSession);
        InterfaceC12540aG interfaceC12540aGA0J = AbstractC93734aB.A0J(this.A0D);
        if (mapA0w.isEmpty()) {
            mapA0w = null;
        }
        c13p.A00(C072009u.A00, C13Y.A00(context, handler, interfaceC12540aGA0J, c0nhA0I, c10v, gzG2, c11nA01, c1zi, c07870Cq, new KGY(this, 0), kgy4, kgy, kgy2, kgy3, kgx, c51002Nl, c0k1, gzH, c13i, sln, c54482bo, slo2, c59155TjJ, c14z, c59158TjM, (C15J) this.A0F.get(), null, num, null, "256002347743983", strA02, strBGD, mapA0w, hin, iA00, iA003, iA002, iA004, 29, 284, 54, 13, iA005, 5, 8, zA1W, zAc410, z, false, zAc413, zAc412, zAc411, zAc46, mobileConfigUnsafeContext.Ac4(36316817525845691L), true, zA01, zAc47, true, zAc414, zAc49, true, true), ((C26V) this.A0C.get()).A00());
        mobileConfigUnsafeContext.Ac4(36323938584449967L);
        mobileConfigUnsafeContext.Ac4(36323938584646578L);
        mobileConfigUnsafeContext.Ac4(36323938584253356L);
        mobileConfigUnsafeContext.Ac4(36323938584318893L);
        mobileConfigUnsafeContext.Ac4(36323938584122282L);
        mobileConfigUnsafeContext.Ac4(36323938584974261L);
        mobileConfigUnsafeContext.BGD(36873672920858799L);
        mobileConfigUnsafeContext.Ac4(36310722967635215L);
        mobileConfigUnsafeContext.Ac4(36315052294677918L);
        C1Vd.A00(c28471Ev, interfaceC90164IoA08, 60);
        mobileConfigUnsafeContext.Ac4(36311607731359167L);
        mobileConfigUnsafeContext.Ac4(36311607731424704L);
        C1Vd.A00(c28471Ev2, interfaceC90164IoA08, -1);
        C1Vd.A00(c28471Ev3, interfaceC90164IoA08, -1);
        C1Vd.A00(c28471Ev4, interfaceC90164IoA08, 0);
        C1Vd.A00(c28471Ev5, interfaceC90164IoA08, -1);
        mobileConfigUnsafeContext.Ac4(36316817525845691L);
        C12Z c12z = c13p.A0F;
        C0Js c0Js = (C0Js) this.A09.get();
        SkX skX = new SkX();
        skX.A00 = AbstractC36435HSq.A0f();
        skX.A03 = new AtomicInteger(1);
        skX.A02 = c12z;
        skX.A01 = c0Js;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        KGX kgx2 = new KGX(interfaceC90164IoA08, this, 1);
        JYH jyh = this.A0L;
        C59158TjM c59158TjM2 = this.A0V;
        C58162j1 c58162j1 = this.A0H;
        sln.A01 = jyh;
        sln.A03 = c59158TjM2;
        sln.A04 = kgx2;
        sln.A02 = skX;
        sln.A00 = c58162j1;
    }
}
