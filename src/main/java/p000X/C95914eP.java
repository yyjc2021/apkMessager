package p000X;

import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

@Deprecated(since = "We should use Ultralight static instead of using FBPay SDK .ref -  https://www.internalfb.com/intern/staticdocs/ultralight/docs/statics example D56740830")
/* renamed from: X.4eP */
/* loaded from: classes4.dex */
public final class C95914eP {
    public static volatile C95914eP A02;
    public C95904eO A00;
    public boolean A01;

    public static MQO A00() {
        C95914eP c95914ePA0B = A0B();
        C06D.A03(c95914ePA0B.A00.A01, "AppInfo Factory is not provided!");
        return (MQO) c95914ePA0B.A00.A01.get();
    }

    public static JA4 A01() {
        C95914eP c95914ePA0B = A0B();
        C06D.A03(c95914ePA0B.A00.A0D, "ResourcesManager Factory is not provided!");
        return (JA4) c95914ePA0B.A00.A0D.get();
    }

    @Deprecated
    public static Nq0 A02() {
        C95914eP c95914ePA0B = A0B();
        C06D.A03(c95914ePA0B.A00.A06, "DeviceInfo Factory is not provided!");
        return (Nq0) c95914ePA0B.A00.A06.get();
    }

    @Deprecated(since = "We should use Ultralight static instead of using FBPay SDK .ref -  https://www.internalfb.com/intern/staticdocs/ultralight/docs/statics example D62598351")
    public static NOo A03() {
        C95914eP c95914ePA0B = A0B();
        C06D.A03(c95914ePA0B.A00.A09, "FBPayGating Factory is not provided!");
        return (NOo) c95914ePA0B.A00.A09.get();
    }

    public static C40984JaE A04() {
        C95914eP c95914ePA0B = A0B();
        C06D.A03(c95914ePA0B.A00.A0E, "Theme Factory is not provided!");
        return (C40984JaE) c95914ePA0B.A00.A0E.get();
    }

    public static C40153J2s A05() {
        C95914eP c95914ePA0B = A0B();
        C06D.A03(c95914ePA0B.A00.A0G, "UserSessionManager Factory is not provided!");
        return (C40153J2s) c95914ePA0B.A00.A0G.get();
    }

    public static MWU A06() {
        C95914eP c95914ePA0B = A0B();
        C06D.A03(c95914ePA0B.A00.A03, "BloksCheckoutLauncher Factory is not provided!");
        return (MWU) c95914ePA0B.A00.A03.get();
    }

    public static C46936MXa A07() {
        C95914eP c95914ePA0B = A0B();
        C06D.A03(c95914ePA0B.A00.A0A, "FBPayHubManager Factory is not provided!");
        return (C46936MXa) c95914ePA0B.A00.A0A.get();
    }

    public static C155867Sk A08() {
        C95914eP c95914ePA0B = A0B();
        C06D.A03(c95914ePA0B.A00.A07, "ECPManager Factory is not provided!");
        return (C155867Sk) c95914ePA0B.A00.A07.get();
    }

    @Deprecated(since = "We should use Ultralight static instead of using FBPay SDK .ref -  https://www.internalfb.com/intern/staticdocs/ultralight/docs/statics example D56740830")
    public static N3L A09() {
        C95914eP c95914ePA0B = A0B();
        C06D.A03(c95914ePA0B.A00.A02, "FBPayAuthManager Factory is not provided!");
        return (N3L) c95914ePA0B.A00.A02.get();
    }

    @Deprecated(since = "We should use Ultralight static instead of using FBPay SDK .ref -  https://www.internalfb.com/intern/staticdocs/ultralight/docs/statics example D56740830")
    public static N0O A0A() {
        C95914eP c95914ePA0B = A0B();
        C06D.A03(c95914ePA0B.A00.A0C, "PttManager Factory is not provided!");
        return (N0O) c95914ePA0B.A00.A0C.get();
    }

    public static C95914eP A0B() {
        C95914eP c95914ePA0C = A0C();
        A0F(c95914ePA0C);
        return c95914ePA0C;
    }

    public static C95914eP A0C() {
        if (A02 == null) {
            synchronized (C95914eP.class) {
                if (A02 == null) {
                    A02 = new C95914eP();
                }
            }
        }
        return A02;
    }

    @Deprecated(since = "Use executors from here, since these executor are app specific executors.")
    public static NCU A0D() {
        C95914eP c95914ePA0B = A0B();
        C06D.A03(c95914ePA0B.A00.A08, "Executors Factory is not provided!");
        return (NCU) c95914ePA0B.A00.A08.get();
    }

    public static void A0E() {
        A0F(A0C());
        C06D.A03(null, "FbPayUIHelper Factory is not provided!");
        throw C0RU.createAndThrow();
    }

    public static void A0F(C95914eP c95914eP) {
        C06D.A05(A0C().A01, "FBPay SDK has not been initialized");
        C06D.A03(c95914eP.A00, "FBPay SDK has not been initialized");
    }

    public static synchronized void A0G(Executor executor) {
        if (A0C().A01) {
            C95904eO c95904eO = A0C().A00;
            O6Q o6q = new O6Q();
            o6q.A00 = c95904eO;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            A0C().A00 = null;
            A0C().A01 = false;
            executor.execute(o6q);
        }
    }
}
