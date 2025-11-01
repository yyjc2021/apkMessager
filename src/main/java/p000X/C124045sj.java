package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.5sj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C124045sj implements InterfaceC90424Jx {
    public C4EB A00;
    public InterfaceC36281HMh A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final InterfaceC09450Kv A05;
    public final Context A06;
    public final FbUserSession A07;

    public C124045sj(FbUserSession fbUserSession, Context context) {
        C18P.A1I(context, fbUserSession);
        this.A06 = context;
        this.A07 = fbUserSession;
        this.A04 = C27791Ba.A00(context, 65619);
        this.A02 = AbstractC93734aB.A0W();
        this.A03 = C273518x.A00(67668);
        this.A05 = new C30201ECu(this, 4);
    }

    public final void A00() {
        C4EB c4eb;
        this.A01 = null;
        ((C476427v) this.A03.A00.get()).A02(this);
        C4EB c4eb2 = this.A00;
        if (c4eb2 == null || !c4eb2.BaV() || (c4eb = this.A00) == null) {
            return;
        }
        c4eb.DGl();
    }

    public final void A01(InterfaceC36281HMh interfaceC36281HMh) {
        this.A01 = interfaceC36281HMh;
        ((C476427v) this.A03.A00.get()).A01(this);
        C4EB c4eb = this.A00;
        if (c4eb == null || !c4eb.BaV()) {
            C1Dq c1Dq = new C1Dq((C4DX) ((C49Y) this.A04.A00.get()));
            InterfaceC09450Kv interfaceC09450Kv = this.A05;
            c1Dq.A05(interfaceC09450Kv, "com.facebook.orca.ACTION_MONTAGE_THREAD_LIST_UPDATED_FOR_UI");
            c1Dq.A05(interfaceC09450Kv, "com.facebook.orca.ACTION_MY_MONTAGE_FBID_ACQUIRED");
            c1Dq.A05(interfaceC09450Kv, "com.facebook.orca.ACTION_MULTIPLE_THREADS_UPDATED_FOR_UI");
            c1Dq.A05(interfaceC09450Kv, "com.facebook.orca.ACTION_MULTIPLE_THREADS_REMOVED_FOR_UI");
            c1Dq.A05(interfaceC09450Kv, "com.facebook.orca.ACTION_MULTIPLE_THREADS_READ_FOR_UI");
            C28301Dr c28301DrA02 = c1Dq.A02();
            this.A00 = c28301DrA02;
            c28301DrA02.Cm1();
        }
    }

    @Override // p000X.InterfaceC90424Jx
    public void AVq(C476527w c476527w) {
        C24750yX.A0G(c476527w, 0);
        c476527w.A00(44);
        c476527w.A00(45);
    }

    @Override // p000X.InterfaceC90424Jx
    public void AVr(C4GI c4gi) throws Throwable {
        int i;
        int i2;
        C24750yX.A0G(c4gi, 0);
        if (c4gi instanceof C158537c7) {
            C02M.A05("MontageChangedEventNotifier.handleOnRefreshMontageBusEvent", -107297301);
            try {
                C273418w.A07(this.A02).A06(new RunnableC35966H9m(this));
                i2 = 2097873504;
                C02M.A00(i2);
            } catch (Throwable th) {
                th = th;
                i = -20791274;
                C02M.A00(i);
                throw th;
            }
        }
        if (c4gi instanceof C56Q) {
            C02M.A05("MontageChangedEventNotifier.handleOnMontageThreadListUpdate", -1643977737);
            try {
                ((C1CI) this.A02.A00.get()).A06(new Runnable() { // from class: X.5tv
                    public static final String __redex_internal_original_name = "MontageChangedEventNotifier$handleOnMontageThreadListUpdate$1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC36281HMh interfaceC36281HMh = this.A00.A01;
                        if (interfaceC36281HMh != null) {
                            interfaceC36281HMh.COw();
                        }
                    }
                });
                i2 = -787060264;
                C02M.A00(i2);
            } catch (Throwable th2) {
                th = th2;
                i = 690615819;
                C02M.A00(i);
                throw th;
            }
        }
    }
}
