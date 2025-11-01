package p000X;

import android.app.Application;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import redex.C$StoreFenceHelper;

/* renamed from: X.18G, reason: invalid class name */
/* loaded from: classes.dex */
public final class C18G implements InterfaceC20950qp {

    /* renamed from: $t */
    public final int f82$t;
    public final boolean A00;

    public C18G(boolean z, int i) {
        this.f82$t = i;
        this.A00 = z;
    }

    @Override // p000X.InterfaceC20950qp
    public EnumC20980qs B1U() {
        switch (this.f82$t) {
            case 0:
                return EnumC20980qs.A0I;
            case 1:
                return EnumC20980qs.A0L;
            default:
                return EnumC20980qs.A0M;
        }
    }

    @Override // p000X.InterfaceC20950qp
    public Integer BOa() {
        return this.f82$t != 0 ? C0RG.A0C : C0RG.A0N;
    }

    @Override // p000X.InterfaceC20950qp
    public void BTN(final C21070r1 c21070r1) throws Throwable {
        int i;
        int i2;
        Application application;
        C09990Nr c09990Nr;
        Object[] objArr;
        String str;
        switch (this.f82$t) {
            case 0:
                if (InterfaceC12750aj.A02(c21070r1)) {
                    AbstractC11170Te.A02("SecureBroadcastReceiver.start", -1525674695);
                    try {
                        HandlerThread handlerThread = new HandlerThread("LacrimaBroadcastReceiver");
                        AbstractC11190Tg.A00(handlerThread);
                        handlerThread.start();
                        Looper looper = handlerThread.getLooper();
                        if (looper != null) {
                            Handler handler = new Handler(looper);
                            handler.post(new Runnable() { // from class: X.0O1
                                public static final String __redex_internal_original_name = "ExtraStartupConfig$2$1";

                                @Override // java.lang.Runnable
                                public void run() {
                                    AbstractC13400bm.A00(-4, -1569079635);
                                }
                            });
                            if (!this.A00) {
                                AbstractC22500tS.A00 = c21070r1.A04();
                            }
                            synchronized (C0O2.class) {
                                application = c21070r1.A08;
                                C0O3 c0o3 = new C0O3();
                                c0o3.A00 = new C17N(c0o3, 1);
                                c0o3.A01 = application;
                                c0o3.A02 = handler;
                                c0o3.A03 = true;
                                C19510oB.A04(c0o3, true);
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                C0O2.A01 = c0o3;
                            }
                            C0O4 c0o4 = new C0O4(new C0O5());
                            c0o4.A00 = handler;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            try {
                                C0O4.A01 = c21070r1.A04();
                                IntentFilter intentFilter = (IntentFilter) ((C0L5) c0o4).A00.get(0);
                                Handler handler2 = c0o4.A00;
                                C24750yX.A0I(application, c0o4);
                                C24750yX.A0G(intentFilter, 2);
                                application.registerReceiver(c0o4, intentFilter, null, handler2);
                            } catch (Throwable th) {
                                AbstractC23000uN.A00().C3q("BatteryChangeReceiver", th, null);
                                C18960nH.A0J("lacrima", "BatteryChangedBroadcastReceiver failed", th);
                            }
                        }
                        i2 = 630328466;
                        AbstractC11170Te.A00(i2);
                        return;
                    } catch (Throwable th2) {
                        th = th2;
                        i = -660938243;
                        break;
                    }
                } else {
                    return;
                }
            case 1:
                if (c21070r1.A07()) {
                    AbstractC11170Te.A02("OnPauseRequestReceivedCollection.start", 2072825241);
                    try {
                        synchronized (C0O2.class) {
                            if (C0O2.A00 == null) {
                                C0O2.A00 = new InterfaceC20290pa() { // from class: X.0rZ
                                    public InterfaceC20290pa A00;
                                    public final C19740oc A01;

                                    private synchronized InterfaceC20290pa A00() {
                                        C22800u2 c22800u2A0C;
                                        if (this.A00 == null && (c22800u2A0C = AnonymousClass001.A0C(this.A01)) != null) {
                                            this.A00 = c22800u2A0C.A0B;
                                        }
                                        return this.A00;
                                    }

                                    {
                                        this.A01 = this.A02.A04();
                                    }

                                    @Override // p000X.InterfaceC20290pa
                                    public void CJO(C15770fs c15770fs) {
                                        InterfaceC20290pa interfaceC20290paA00 = A00();
                                        if (interfaceC20290paA00 != null) {
                                            interfaceC20290paA00.CJO(c15770fs);
                                        }
                                    }

                                    @Override // p000X.InterfaceC20290pa
                                    public void CJQ(C15770fs c15770fs) {
                                        InterfaceC20290pa interfaceC20290paA00 = A00();
                                        if (interfaceC20290paA00 != null) {
                                            interfaceC20290paA00.CJQ(c15770fs);
                                        }
                                    }
                                };
                            }
                        }
                        final InterfaceC20290pa interfaceC20290pa = C0O2.A00;
                        int i3 = c21070r1.A04;
                        boolean z = this.A00;
                        final C0v3 c0v3A05 = c21070r1.A05();
                        if (!AbstractC22400tI.A04) {
                            C09990Nr c09990Nr2 = AbstractC22400tI.A06;
                            boolean z2 = false;
                            C15600fb c15600fbA00 = C15600fb.A00(i3, z);
                            if (c15600fbA00 == null) {
                                C09990Nr.A02(c09990Nr2, "Cannot create an instance of ActivityThreadBinderHooker");
                            } else {
                                EnumC15550fT enumC15550fT = EnumC15550fT.A05;
                                InterfaceC15540fS interfaceC15540fS = new InterfaceC15540fS() { // from class: X.0tG
                                    @Override // p000X.InterfaceC15540fS
                                    public void BsX(AbstractC15740fp abstractC15740fp) throws ClassNotFoundException {
                                        InterfaceC20290pa interfaceC20290pa2 = interfaceC20290pa;
                                        C0v3 c0v3 = c0v3A05;
                                        if (!AbstractC22400tI.A04) {
                                            C09990Nr.A02(AbstractC22400tI.A06, "We received a hooked binder on pause call when we are not supposed to be hooked. Marking it on.");
                                            AbstractC22400tI.A04 = true;
                                        }
                                        EnumC15550fT enumC15550fT2 = EnumC15550fT.A05;
                                        EnumC15550fT enumC15550fT3 = abstractC15740fp.A0D;
                                        if (!enumC15550fT2.equals(enumC15550fT3)) {
                                            AbstractC22400tI.A06.A08("Got binder info from the wrong Activity lifecycle state %s (expected on pause). \n\t State: %s \n\t \n\t Info: %s", enumC15550fT3.friendlyName, enumC15550fT3, abstractC15740fp);
                                            return;
                                        }
                                        long jUptimeMillis = SystemClock.uptimeMillis();
                                        long jCurrentTimeMillis = System.currentTimeMillis();
                                        try {
                                            C15770fs c15770fs = (C15770fs) abstractC15740fp;
                                            boolean z3 = AbstractC22400tI.A05;
                                            c15770fs.A02();
                                            boolean z4 = c15770fs.A03;
                                            c15770fs.A02();
                                            AbstractC22400tI.A01 = jUptimeMillis;
                                            AbstractC22400tI.A00 = jCurrentTimeMillis;
                                            AbstractC22400tI.A03 = z3 ? -6L : -2L;
                                            AbstractC22400tI.A02 = z3 ? -6L : -2L;
                                            c15770fs.A02();
                                            c15770fs.A02();
                                            interfaceC20290pa2.CJQ(c15770fs);
                                            c0v3.A01().A0B(jUptimeMillis, jCurrentTimeMillis, z4);
                                        } catch (C15930gB | ClassCastException e) {
                                            AbstractC22400tI.A01(e, "Failed to parse binder info given to on pause. Info: %s", abstractC15740fp);
                                            AbstractC23000uN.A00().C3q("ActThreadDataOnPause", e, null);
                                        }
                                    }
                                };
                                C15680fj c15680fj = enumC15550fT.appThreadBinderCodes;
                                if (!(c15680fj.A04.length > 0)) {
                                    c09990Nr = C15600fb.A0E;
                                    objArr = new Object[]{enumC15550fT};
                                    str = "Currently do not know how to hook the specific lifecycle state %s";
                                } else if (!c15600fbA00.A02.A03(c15680fj, interfaceC15540fS, enumC15550fT)) {
                                    c09990Nr = C15600fb.A0E;
                                    objArr = new Object[]{enumC15550fT};
                                    str = "Could not add the ActivityThread binder hook for %s";
                                } else if (c15600fbA00.A01()) {
                                    z2 = true;
                                    AbstractC17840l7.A01(z2, 1);
                                } else {
                                    c09990Nr = C15600fb.A0E;
                                    objArr = new Object[]{enumC15550fT};
                                    str = "Cannot hook ActivityThread binder for %s";
                                }
                                c09990Nr.A08(str, objArr);
                                AbstractC17840l7.A01(z2, 1);
                            }
                            AbstractC22400tI.A04 = z2;
                            C0Ns c0Ns = C15600fb.A0D;
                            C20430po c20430poA01 = c0v3A05.A01();
                            String string = c0Ns.A00;
                            if (string == null) {
                                StringBuilder sbA0k = AnonymousClass001.A0k();
                                C0Ns.A01(c0Ns, sbA0k);
                                string = sbA0k.toString();
                                c0Ns.A00 = string;
                            }
                            C20430po.A04(c20430poA01, string, 364, 365, z2);
                        }
                        i2 = 102486189;
                        AbstractC11170Te.A00(i2);
                        return;
                    } catch (Throwable th3) {
                        th = th3;
                        i = 2111112723;
                        break;
                    }
                } else {
                    return;
                }
            default:
                if (c21070r1.A07()) {
                    AbstractC11170Te.A02("OnPauseRequestStartExecutingCollection.start", -1429787822);
                    try {
                        synchronized (C0O2.class) {
                            if (C0O2.A00 == null) {
                                C0O2.A00 = new InterfaceC20290pa() { // from class: X.0rZ
                                    public InterfaceC20290pa A00;
                                    public final C19740oc A01;

                                    private synchronized InterfaceC20290pa A00() {
                                        C22800u2 c22800u2A0C;
                                        if (this.A00 == null && (c22800u2A0C = AnonymousClass001.A0C(this.A01)) != null) {
                                            this.A00 = c22800u2A0C.A0B;
                                        }
                                        return this.A00;
                                    }

                                    {
                                        this.A01 = this.A02.A04();
                                    }

                                    @Override // p000X.InterfaceC20290pa
                                    public void CJO(C15770fs c15770fs) {
                                        InterfaceC20290pa interfaceC20290paA00 = A00();
                                        if (interfaceC20290paA00 != null) {
                                            interfaceC20290paA00.CJO(c15770fs);
                                        }
                                    }

                                    @Override // p000X.InterfaceC20290pa
                                    public void CJQ(C15770fs c15770fs) {
                                        InterfaceC20290pa interfaceC20290paA00 = A00();
                                        if (interfaceC20290paA00 != null) {
                                            interfaceC20290paA00.CJQ(c15770fs);
                                        }
                                    }
                                };
                            }
                        }
                        AbstractC22400tI.A00(C0O2.A00, c21070r1.A05(), c21070r1.A04, this.A00);
                        i2 = -309164686;
                        AbstractC11170Te.A00(i2);
                        return;
                    } catch (Throwable th4) {
                        th = th4;
                        i = 1875587978;
                        break;
                    }
                } else {
                    return;
                }
        }
        AbstractC11170Te.A00(i);
        throw th;
    }
}
