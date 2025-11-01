package p000X;

import android.content.Context;
import android.content.pm.PackageManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.fixie.apps.messenger.MessengerFixieOps;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.analytics.dsp.correlation.p126fb.impl.FbDspCorrelationManagerImpl;
import redex.C$StoreFenceHelper;

/* renamed from: X.2s0 */
/* loaded from: classes2.dex */
public final class C62302s0 implements InterfaceC12750aj {

    /* renamed from: $t */
    public final int f150$t;
    public final Object A00;

    public C62302s0(Object obj, int i) {
        this.f150$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:145:0x0091  */
    @Override // p000X.InterfaceC12750aj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object get() {
        int i;
        C274419j c274419j;
        boolean z;
        C1MV c1mvA00;
        switch (this.f150$t) {
            case 1:
                return ((C2TX) C273418w.A0D(((C56132f0) this.A00).A0A)).A02();
            case 2:
                return ((C55592e6) AbstractC29061Hl.A06(C1BN.A08(C273318u.A05((Context) this.A00, 65552)), 65831)).A0A();
            case 3:
                C1MQ c1mq = (C1MQ) this.A00;
                synchronized (c1mq) {
                    String strA0i = C18P.A0i();
                    C30O c30o = new C30O(null, null, "<falco_acs_placeholder_claim>", false);
                    c30o.A00 = strA0i;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c1mvA00 = C1MQ.A00(c30o, c1mq.A01, c1mq);
                }
                return c1mvA00;
            case 4:
                C461020s c461020s = (C461020s) this.A00;
                InterfaceC12540aG interfaceC12540aG = (InterfaceC12540aG) C272118f.A01(16518);
                C81003pV c81003pV = new C81003pV();
                if (((C55612eA) c461020s.A03.get()).A00.A00.get() == C02P.A0Q) {
                    z = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326202029399025L);
                }
                return new C81023pX(c81003pV, new C81013pW(interfaceC12540aG, z), (C1MV) C272118f.A01(66303));
            case 5:
                MessengerFixieOps messengerFixieOps = (MessengerFixieOps) this.A00;
                C02l c02l = new C02l(new C271918d(66216));
                C0LY c0ly = (C0LY) messengerFixieOps.A00.get();
                synchronized (C274419j.class) {
                    c274419j = C274419j.A00;
                    if (c274419j == null) {
                        c274419j = new C274419j();
                        c274419j.A00 = c0ly;
                        C274419j.A00 = c274419j;
                    }
                }
                c274419j.A01 = c02l;
                Context context = ((C0K2) c274419j.A00).A01;
                C0M4 c0m4 = c02l.A00;
                synchronized (C274519k.class) {
                    if (C274519k.A03 == null) {
                        C274519k.A03 = new C274519k(context, c0m4);
                    }
                }
                return c274419j;
            case 6:
                Context context2 = ((C274519k) this.A00).A00;
                AnonymousClass066.A07(AnonymousClass001.A1N((Thread.currentThread().getId() > 0L ? 1 : (Thread.currentThread().getId() == 0L ? 0 : -1))), "Do NOT call on the main thread");
                String[] strArr = {"org.chromium.arc", "org.chromium.arc.device_management"};
                PackageManager packageManager = context2.getPackageManager();
                boolean z2 = false;
                if (packageManager != null) {
                    int i2 = 0;
                    while (true) {
                        if (packageManager.hasSystemFeature(strArr[i2])) {
                            z2 = true;
                        } else {
                            i2++;
                            if (i2 < 2) {
                            }
                        }
                    }
                }
                return Boolean.valueOf(z2);
            case 7:
                InterfaceC76673fl interfaceC76673fl = ((C1Ae) this.A00).A00.A00;
                return AbstractC29061Hl.A05(interfaceC76673fl, C1BN.A08(AbstractC272018e.A08(null, interfaceC76673fl, 65552)), 16671);
            case 8:
                Context context3 = (Context) AbstractC272018e.A08(null, ((C1Ae) this.A00).A00.A00, 66026);
                C24750yX.A0G(context3, 1);
                return C28231Dh.A01(context3, 101016);
            case 9:
                Context context4 = (Context) AbstractC272018e.A08(null, ((C1Ae) this.A00).A00.A00, 66026);
                C24750yX.A0G(context4, 1);
                return C28231Dh.A01(context4, 101007);
            case 10:
                InterfaceC76673fl interfaceC76673fl2 = ((C1Ae) this.A00).A00.A00;
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(null, interfaceC76673fl2, 65552);
                FbUserSession fbUserSession = C19p.A07;
                return AbstractC29061Hl.A05(interfaceC76673fl2, C1BN.A06(interfaceC90234Iy), 65744);
            case 11:
                i = 98331;
                break;
            case 12:
                i = 65749;
                break;
            case 13:
                i = 65560;
                break;
            case 14:
                i = 66286;
                break;
            case 15:
                i = 66281;
                break;
            case 16:
                i = 66231;
                break;
            case 17:
                i = 66285;
                break;
            case 18:
                i = 66284;
                break;
            case 19:
                i = 66283;
                break;
            case 20:
                i = 66275;
                break;
            case 21:
                i = 69463;
                break;
            case 22:
                i = 69462;
                break;
            case 23:
                i = 66282;
                break;
            case 24:
                return C272118f.A01(101196);
            case 25:
                return C1C7.A04(C1BN.A01(), 131905);
            case 26:
                i = 66276;
                break;
            case 27:
                return this.A00;
            case 28:
                InterfaceC12750aj interfaceC12750aj = (InterfaceC12750aj) this.A00;
                C1ZE c1ze = new C1ZE();
                c1ze.A00 = new C1ZF();
                if (interfaceC12750aj == null) {
                    return c1ze;
                }
                c1ze.A00 = (C1ZF) interfaceC12750aj.get();
                c1ze.A01 = true;
                return c1ze;
            case 29:
                InterfaceC90234Iy interfaceC90234Iy2 = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
                FbUserSession fbUserSession2 = C19p.A07;
                return C1C7.A04(C1BN.A06(interfaceC90234Iy2), 16851);
            case 30:
            default:
                InterfaceC90234Iy interfaceC90234Iy3 = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
                FbUserSession fbUserSession3 = C19p.A07;
                return ((FbUserSessionImpl) C1BN.A06(interfaceC90234Iy3)).A00;
            case 31:
                i = 65855;
                break;
            case 32:
                return AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 16622);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                i = 69233;
                break;
            case 34:
                return C272118f.A01(16623);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                ((Context) this.A00).getApplicationContext();
                throw AnonymousClass001.A0O();
            case 36:
                return C1IN.A00((C1IN) this.A00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C19p c19p = (C19p) this.A00;
                boolean z3 = C1FS.A00;
                return c19p.A02();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return ((C1GO) C273418w.A0D(((FbDspCorrelationManagerImpl) this.A00).A00)).A01;
        }
        return AbstractC272018e.A05(i);
    }
}
