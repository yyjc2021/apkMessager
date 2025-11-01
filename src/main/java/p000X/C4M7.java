package p000X;

import android.app.KeyguardManager;
import android.app.UiModeManager;
import android.content.Context;
import android.graphics.Rect;
import android.os.PowerManager;
import android.view.WindowManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.lang.ref.WeakReference;
import redex.C$StoreFenceHelper;

/* renamed from: X.4M7 */
/* loaded from: classes3.dex */
public final class C4M7 extends C4MP {

    /* renamed from: $t */
    public final int f338$t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4M7(C45U c45u, int i) {
        super(c45u);
        this.f338$t = i;
    }

    public C56319S0n A00(Context context, FbUserSession fbUserSession) {
        AbstractC272018e.A0F(this);
        try {
            final C56319S0n c56319S0n = new C56319S0n();
            c56319S0n.A0v = C271818c.A00(16398);
            c56319S0n.A0s = C271818c.A00(16427);
            c56319S0n.A0j = C271818c.A00(49731);
            c56319S0n.A0k = C273518x.A00(131091);
            c56319S0n.A0m = C271818c.A00(98437);
            c56319S0n.A0n = C271818c.A00(16618);
            c56319S0n.A0o = C271818c.A00(16658);
            c56319S0n.A0W = (C51832Rj) C272118f.A01(16792);
            c56319S0n.A0X = C271818c.A00(67031);
            c56319S0n.A0u = C271918d.A00(32769);
            c56319S0n.A0a = C271818c.A00(16567);
            c56319S0n.A0f = C271818c.A00(66716);
            c56319S0n.A0r = C271918d.A00(147864);
            c56319S0n.A0q = C271918d.A00(148083);
            c56319S0n.A0g = C271818c.A00(65727);
            c56319S0n.A0b = C271918d.A00(163872);
            c56319S0n.A0x = C271918d.A00(100098);
            c56319S0n.A0y = C271818c.A00(67333);
            c56319S0n.A0c = C271818c.A00(163873);
            c56319S0n.A0p = C271818c.A00(68118);
            c56319S0n.A1Y = AnonymousClass001.A0t();
            c56319S0n.A0G = new Rect();
            c56319S0n.A1S = new Ny6(c56319S0n, 0);
            c56319S0n.A1B = new C58330TAe(c56319S0n);
            c56319S0n.A0R = new C58815Td9(c56319S0n);
            c56319S0n.A1R = new GwQ(c56319S0n, 3);
            c56319S0n.A0i = C271818c.A00(16587);
            c56319S0n.A0Y = C271818c.A00(65725);
            c56319S0n.A0w = C271818c.A00(100190);
            c56319S0n.A0J = new TXt(c56319S0n, 6);
            c56319S0n.A0D = context;
            c56319S0n.A1P = (C51S) C28231Dh.A01(context, 65901);
            c56319S0n.A0h = C271918d.A00(67786);
            c56319S0n.A0d = C271918d.A00(163871);
            c56319S0n.A0Z = new C27801Bb(context, 132607);
            c56319S0n.A0t = new C271918d(context, 131365);
            c56319S0n.A0l = new C271918d(context, 98819);
            c56319S0n.A0L = fbUserSession;
            C113665Uw c113665Uw = (C113665Uw) C272118f.A01(131350);
            C1CI c1ci = (C1CI) C272118f.A01(16424);
            TEY tey = (TEY) C272118f.A01(131364);
            C58538TMj c58538TMj = (C58538TMj) AbstractC272018e.A07(context, 163866);
            AbstractC272018e.A05(164254);
            TCW tcw = (TCW) AbstractC272018e.A07(context, 163868);
            C5PQ c5pq = (C5PQ) C272118f.A01(131977);
            C63I c63i = (C63I) C272118f.A01(163869);
            C4HI c4hi = (C4HI) AbstractC272018e.A05(65680);
            C0NH c0nh = (C0NH) C272118f.A01(65727);
            C49Y c49y = (C49Y) C28231Dh.A01(context, 65619);
            C49Y c49y2 = (C49Y) C28231Dh.A01(context, 65619);
            C49Y c49y3 = (C49Y) C28231Dh.A01(context, 65620);
            FbSharedPreferences fbSharedPreferencesA0W = C18P.A0W();
            KeyguardManager keyguardManager = (KeyguardManager) C28231Dh.A01(context, 131201);
            C30262EFp c30262EFp = new C30262EFp(1);
            C57501Sor c57501Sor = (C57501Sor) AbstractC272018e.A05(163840);
            C78773lK c78773lK = (C78773lK) C272118f.A01(81983);
            MessagingPerformanceLogger messagingPerformanceLogger = (MessagingPerformanceLogger) C272118f.A01(66918);
            C1NX c1nx = (C1NX) C272118f.A01(66919);
            PowerManager powerManager = (PowerManager) C28231Dh.A01(context, 131204);
            C58399TDb c58399TDb = (C58399TDb) C272118f.A01(163867);
            C97074gd c97074gd = (C97074gd) C272118f.A01(49159);
            C06I c06i = (C06I) C272118f.A01(3);
            C113465Tw c113465Tw = (C113465Tw) C272118f.A01(67306);
            WindowManager windowManager = (WindowManager) C28231Dh.A01(context, 131208);
            C122035or c122035or = (C122035or) C272118f.A01(98402);
            EGU egu = new EGU(context, 7);
            C1A9 c1a9 = (C1A9) C272118f.A01(66220);
            C113635Ur c113635Ur = (C113635Ur) AbstractC272018e.A07(context, 98777);
            c56319S0n.A0e = new C271918d(context, 66203);
            c56319S0n.A12 = c113665Uw;
            c56319S0n.A18 = tey;
            c56319S0n.A15 = c58538TMj;
            Ff9 ff9 = new Ff9();
            ff9.A05 = AbstractC272018e.A04(C272518j.A01(), 69376);
            ff9.A04 = (FiZ) AbstractC272018e.A05(100211);
            ff9.A01 = C271918d.A00(147876);
            ff9.A00 = fbUserSession;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c56319S0n.A1E = ff9;
            c56319S0n.A1F = tcw;
            c56319S0n.A1N = c5pq;
            c56319S0n.A13 = c63i;
            c56319S0n.A14 = c4hi;
            c56319S0n.A0E = context;
            c56319S0n.A0T = c0nh;
            c56319S0n.A1T = fbSharedPreferencesA0W;
            c56319S0n.A1c = c1a9.A06(2, false);
            c56319S0n.A1d = c1a9.A06(1, false);
            c56319S0n.A1b = c30262EFp;
            c56319S0n.A16 = c57501Sor;
            c56319S0n.A0C = keyguardManager;
            c56319S0n.A0O = c49y;
            c56319S0n.A1Q = c78773lK;
            c56319S0n.A0z = messagingPerformanceLogger;
            c56319S0n.A10 = c1nx;
            c56319S0n.A0I = powerManager;
            c56319S0n.A1X = c58399TDb;
            c56319S0n.A0V = c97074gd;
            c56319S0n.A1U = c06i;
            c56319S0n.A0K = windowManager;
            c56319S0n.A1O = c122035or;
            c56319S0n.A1a = egu;
            c56319S0n.A11 = c113635Ur;
            S2u s2u = new S2u();
            s2u.A00 = new WeakReference(c56319S0n);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c56319S0n.A0H = s2u;
            c56319S0n.A1C = new S3O(c56319S0n, c113465Tw);
            c56319S0n.A19 = new C56320S0o(fbUserSession, c1ci);
            c56319S0n.A1A = new C56320S0o(fbUserSession, c1ci);
            InterfaceC162027i4 interfaceC162027i4 = new InterfaceC162027i4() { // from class: X.4W3
                @Override // p000X.InterfaceC162027i4
                public final void CRj(boolean z) {
                    C56319S0n c56319S0n2 = c56319S0n;
                    if (z) {
                        C56319S0n.A0U(c56319S0n2);
                    }
                }
            };
            c56319S0n.A0U = interfaceC162027i4;
            c97074gd.A01(interfaceC162027i4);
            EGR egr = new EGR(c56319S0n, 2);
            C1Dq c1Dq = new C1Dq((C4DX) c49y2);
            c1Dq.A05(new C59164TjS(c56319S0n, 2), C18M.A00(9));
            c1Dq.A05(egr, C18M.A00(166));
            c1Dq.A05(egr, "com.facebook.orca.ACTION_MTV_OPTIMISTIC_GROUP_SYNC_SUCCEEDED");
            c56319S0n.A0M = c1Dq.A02();
            C1Dq c1Dq2 = new C1Dq((C4DX) c49y3);
            String str = UiModeManager.ACTION_ENTER_CAR_MODE;
            C0CO.A02(str);
            c1Dq2.A05(new C59164TjS(c56319S0n, 3), str);
            String str2 = UiModeManager.ACTION_EXIT_CAR_MODE;
            C0CO.A02(str2);
            c1Dq2.A05(new C59164TjS(c56319S0n, 4), str2);
            c56319S0n.A0N = c1Dq2.A02();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c56319S0n;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C119465kB A01(FbUserSession fbUserSession) {
        AbstractC272018e.A0F(this);
        try {
            return new C119465kB(fbUserSession);
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public C77763jN A02(Context context, AbstractC10740Re abstractC10740Re, C0X0 c0x0, FbUserSession fbUserSession, CallerContext callerContext, String str) {
        AbstractC272018e.A0F(this);
        try {
            return new C77763jN(context, abstractC10740Re, c0x0, fbUserSession, callerContext, str);
        } finally {
            AbstractC272018e.A0D();
        }
    }
}
