package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.proxygen.LigerSamplePolicy;
import dalvik.annotation.optimization.NeverInline;
import java.lang.ref.WeakReference;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.5OB, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5OB extends C7M2 implements InterfaceC165477o2 {
    public static final AnonymousClass289 A0H = new AnonymousClass289(InterfaceC161587hM.class, "ConnectionStatusDataSource");
    public C4EB A00;
    public Integer A01;
    public boolean A02;
    public boolean A03;
    public final Context A04;
    public final FbUserSession A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C170997ya A0A;
    public final C170987yZ A0B;
    public final C4F2 A0C;
    public final ThreadKey A0D;
    public final C0K4 A0E;
    public final C0K4 A0F;
    public final AnonymousClass289 A0G;

    /* JADX WARN: Type inference failed for: r0v3, types: [X.7yZ] */
    public C5OB(Context context, FbUserSession fbUserSession, ThreadKey threadKey) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(context, 2);
        C24750yX.A0G(threadKey, 3);
        this.A05 = fbUserSession;
        this.A04 = context;
        this.A0D = threadKey;
        this.A0B = new AnonymousClass458() { // from class: X.7yZ
            @Override // p000X.AnonymousClass458
            public void Bu6(EnumC472825z enumC472825z) {
                C24750yX.A0G(enumC472825z, 0);
                C5OB c5ob = this.A00;
                AnonymousClass289 anonymousClass289 = C5OB.A0H;
                if (c5ob.A02) {
                    return;
                }
                C5OB.A03(c5ob.A05, c5ob, AnonymousClass000.A00(94));
            }
        };
        this.A0A = new C170997ya(this);
        this.A08 = C27791Ba.A00(context, 65619);
        this.A09 = C273518x.A00(16426);
        this.A07 = C273518x.A00(67748);
        this.A06 = C273518x.A00(67797);
        Integer num = C0RG.A01;
        C0K4 c0k4A00 = AnonymousClass016.A00(num, new C186568qF(this, 33));
        this.A0E = c0k4A00;
        C472325u c472325u = (C472325u) c0k4A00.getValue();
        C4F2 c4f2 = (C4F2) (AbstractC472425v.A00() ? c472325u.A00 : c472325u.A01).get();
        C24750yX.A0C(c4f2);
        this.A0C = c4f2;
        this.A01 = C0RG.A00;
        this.A0F = AnonymousClass016.A00(num, C171027ye.A00);
        this.A0G = A0H;
    }

    @NeverInline
    public static final C23N A00(C5OB c5ob) {
        c5ob.A0E.getValue();
        return !C472325u.A00().booleanValue() ? c5ob.A0C.Ag4() : C23N.A07;
    }

    public static final C23M A01(C5OB c5ob) {
        C4F2 c4f2;
        EnumC472825z enumC472825z;
        c5ob.A0E.getValue();
        if (!C472325u.A00().booleanValue()) {
            return c5ob.A0C.Ag3();
        }
        if (!c5ob.A0D.A15() || A07(c5ob)) {
            c4f2 = c5ob.A0C;
            enumC472825z = EnumC472825z.A03;
        } else {
            c4f2 = c5ob.A0C;
            enumC472825z = EnumC472825z.A02;
        }
        return c4f2.AeM(enumC472825z);
    }

    public static String A02(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "NO_INTERNET";
            case 2:
                return "CONNECTED";
            case 3:
                return "WAITING_TO_CONNECT";
            case 4:
                return "CONNECTING";
            case 5:
                return "AIRPLANE_MODE";
            case 6:
                return "CAPTIVE_PORTAL";
            default:
                return "HIDDEN";
        }
    }

    @NeverInline
    public static final void A03(final FbUserSession fbUserSession, final C5OB c5ob, final String str) {
        Integer num;
        synchronized (c5ob) {
            num = c5ob.A01;
        }
        if (num == C0RG.A00) {
            AbstractC93754aD.A0z(c5ob.A09).schedule(new Runnable(fbUserSession, c5ob, str) { // from class: X.805
                public static final String __redex_internal_original_name = "ConnectionStatusDataSource$DelayRefreshRunnable";
                public final FbUserSession A00;
                public final String A01;
                public final WeakReference A02;

                {
                    this.A00 = fbUserSession;
                    this.A02 = AbstractC93734aB.A1C(c5ob);
                    this.A01 = str;
                }

                @Override // java.lang.Runnable
                public void run() {
                    C5OB c5ob2 = (C5OB) this.A02.get();
                    if (c5ob2 != null) {
                        AnonymousClass289 anonymousClass289 = C5OB.A0H;
                        if (c5ob2.A02) {
                            return;
                        }
                        C5OB.A04(this.A00, c5ob2, this.A01);
                    }
                }
            }, LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT, TimeUnit.MILLISECONDS);
        } else {
            A04(fbUserSession, c5ob, str);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0033, code lost:
    
        if (r1.AeM(r0) == p000X.C23M.A02) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0035, code lost:
    
        A06(r3, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0038, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0015, code lost:
    
        if (r3.A0C.isConnected() == false) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0017, code lost:
    
        r3.A05(r2, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x001a, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A04(FbUserSession fbUserSession, C5OB c5ob, String str) {
        C4F2 c4f2;
        EnumC472825z enumC472825z;
        c5ob.A0E.getValue();
        if (C472325u.A00().booleanValue()) {
            if (!c5ob.A0D.A15() || A07(c5ob)) {
                c4f2 = c5ob.A0C;
                enumC472825z = EnumC472825z.A03;
            } else {
                c4f2 = c5ob.A0C;
                enumC472825z = EnumC472825z.A02;
            }
        }
    }

    private final void A05(FbUserSession fbUserSession, String str) {
        C0K4 c0k4;
        C472325u c472325u = (C472325u) this.A0E.getValue();
        if (C18N.A1X(C1CO.A08(), 36313287067704303L)) {
            boolean zA1X = C18N.A1X(C1CO.A08(), 36313287068818422L);
            c0k4 = c472325u.A03;
            ((C49558NqZ) c0k4.getValue()).A02 = zA1X;
        } else {
            c0k4 = c472325u.A02;
        }
        InterfaceC162327iY interfaceC162327iY = (InterfaceC162327iY) c0k4.getValue();
        C24750yX.A0C(interfaceC162327iY);
        InterfaceC161587hM interfaceC161587hMAJ8 = interfaceC162327iY.AJ8(A01(this), this.A0C.BV9());
        Integer num = interfaceC161587hMAJ8 instanceof C143736ng ? ((C143736ng) interfaceC161587hMAJ8).A00 : interfaceC161587hMAJ8 instanceof C143746nh ? ((C143746nh) interfaceC161587hMAJ8).A00 : C0RG.A00;
        synchronized (this) {
            this.A01 = num;
        }
        ((C1W8) C273418w.A0D(this.A06)).A05(fbUserSession, AbstractC93734aB.A14(this.A0D), str, A02(this.A01), A01(this).name(), A00(this).name(), "NA", -1);
        if (num == C0RG.A0C) {
            ScheduledExecutorService scheduledExecutorServiceA0z = AbstractC93754aD.A0z(this.A09);
            C24750yX.A0G(str, 2);
            RunnableC21491AOt runnableC21491AOt = new RunnableC21491AOt();
            runnableC21491AOt.A01 = AbstractC93734aB.A1C(this);
            runnableC21491AOt.A00 = str;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            scheduledExecutorServiceA0z.schedule(runnableC21491AOt, 3000L, TimeUnit.MILLISECONDS);
        }
        A09(interfaceC161587hMAJ8);
    }

    public static final void A06(C5OB c5ob, String str) {
        String strA02 = A02(c5ob.A01);
        synchronized (c5ob) {
            c5ob.A01 = C0RG.A00;
        }
        C1W8 c1w8 = (C1W8) c5ob.A06.A00.get();
        FbUserSession fbUserSession = c5ob.A05;
        String strA0z = c5ob.A0D.A0z();
        C24750yX.A0C(strA0z);
        c1w8.A04(fbUserSession, strA0z, str, A01(c5ob).name(), A00(c5ob).name(), strA02, "NA", -1);
        c5ob.A09(null);
    }

    public static final boolean A07(C5OB c5ob) {
        c5ob.A0E.getValue();
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313287069932546L) && ((Boolean) c5ob.A0F.getValue()).booleanValue();
    }

    @Override // p000X.InterfaceC165477o2
    public AnonymousClass289 Auy() {
        return this.A0G;
    }

    @Override // p000X.InterfaceC163107ju
    public void CrH(int i) {
        if (i == 0 || i == 2 || i == 3) {
            A04(this.A05, this, AbstractC10760Rg.A0V("REQUEST_FETCH:", i));
        }
    }
}
