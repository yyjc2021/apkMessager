package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.PersistableBundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.build.BuildConstants;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.inject.FbInjector;
import com.facebook.orca.R;
import com.facebook.push.fcm.FcmRegistrarFbJobIntentService;
import com.instagram.common.notifications.push.intf.PushChannelType;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import java.util.Set;

/* renamed from: X.5JD */
/* loaded from: classes4.dex */
public final class C5JD implements InterfaceC50539OXn {
    public static final Set A0G = AbstractC061004r.A0G(new Integer[]{1, 22});
    public C4EB A00;
    public final FbNetworkManager A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06 = C273318u.A00(65552);
    public final InterfaceC50466OUd A07 = new C44833L7q(this, 2);
    public final C5JE A08;
    public final C5JF A09;
    public final Context A0A;
    public final C0M4 A0B;
    public final EnumC32161Yh A0C;
    public final C32171Yi A0D;
    public final C5JA A0E;
    public final C32141Yf A0F;

    public C5JD() {
        Context contextA00 = FbInjector.A00();
        C24750yX.A0C(contextA00);
        this.A0A = contextA00;
        this.A08 = (C5JE) AbstractC272018e.A05(163878);
        this.A01 = (FbNetworkManager) C272118f.A01(65824);
        this.A0E = (C5JA) C272118f.A01(49268);
        C32141Yf c32141Yf = (C32141Yf) C272118f.A01(16639);
        this.A0F = c32141Yf;
        this.A05 = C273518x.A00(16413);
        this.A02 = C273518x.A00(49267);
        this.A0B = C273518x.A00(66302);
        this.A04 = C273518x.A00(32945);
        this.A03 = C273518x.A00(66087);
        EnumC32161Yh enumC32161Yh = EnumC32161Yh.FCM;
        this.A0C = enumC32161Yh;
        Context contextA002 = FbInjector.A00();
        C24750yX.A0C(contextA002);
        C49Y c49y = (C49Y) C28231Dh.A01(contextA002, 65619);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        final FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        this.A09 = c32141Yf.A01(enumC32161Yh);
        this.A0D = c32141Yf.A00(enumC32161Yh);
        C1Dq c1Dq = new C1Dq((C4DX) c49y);
        c1Dq.A05(new InterfaceC09450Kv() { // from class: X.5JH
            @Override // p000X.InterfaceC09450Kv
            public final void CO9(Context context, Intent intent, C0NL c0nl) {
                int iA00 = C0D8.A00(-2114844118);
                C5JD c5jd = this;
                if (c5jd.A01.A0R()) {
                    c5jd.A05(fbUserSessionA06, false);
                    C4EB c4eb = c5jd.A00;
                    if (c4eb == null) {
                        C24750yX.A0O("connectivityReceiver");
                        throw C0RU.createAndThrow();
                    }
                    c4eb.DGl();
                }
                C0D8.A01(10266954, iA00);
            }
        }, "com.facebook.orca.ACTION_NETWORK_CONNECTIVITY_CHANGED");
        this.A00 = c1Dq.A02();
    }

    public static final Integer A00(C5JD c5jd) {
        C32171Yi c32171Yi = c5jd.A0D;
        if (c32171Yi.A04().length() == 0) {
            return C0RG.A0Y;
        }
        if (c32171Yi.A0B()) {
            return C0RG.A0N;
        }
        C5JF c5jf = c5jd.A09;
        C5JE c5je = c5jd.A08;
        return c5jf.A03(c5je.A01, c5je.A00) > 0 ? C0RG.A0C : C0RG.A00;
    }

    public static final void A01(C1P4 c1p4, String str, int i) {
        C80853p2 c80853p2 = new C80853p2();
        PersistableBundle persistableBundle = c80853p2.A00;
        persistableBundle.putString("serviceType", "FCM");
        persistableBundle.putString("reason", str);
        persistableBundle.putInt("__VERSION_CODE", BuildConstants.A01());
        C1P4.A01(c1p4, c80853p2, i, 1, -1L, LocationComponentOptions.STALE_STATE_DELAY_MS, true);
    }

    public static final boolean A02(FbUserSession fbUserSession, C5JD c5jd, String str) {
        if (((C4FF) C273418w.A0D(c5jd.A03)).Bn1(fbUserSession, str)) {
            return true;
        }
        if (C0RG.A00 != A00(c5jd)) {
            return false;
        }
        c5jd.A0E.A09(fbUserSession, c5jd.A07, c5jd.A0C);
        return false;
    }

    public final void A03(int i) {
        String strA0V = AbstractC10760Rg.A0V("force_", i);
        C0M4 c0m4 = this.A0B;
        if (c0m4.get() != null) {
            FbUserSession fbUserSession = C19p.A07;
            AbstractC93754aD.A1E(this.A06);
            Object obj = c0m4.get();
            C24750yX.A0C(obj);
            A01((C1P4) obj, strA0V, R.id.jobscheduler_push_fcm_registrar_refresh_fcm_token_service);
            return;
        }
        Context context = this.A0A;
        Intent intentA08 = AnonymousClass001.A08("register");
        intentA08.putExtra("reason", strA0V);
        intentA08.putExtra("jobid", R.id.jobscheduler_push_fcm_registrar_refresh_fcm_token_service);
        AbstractServiceC21140rA.A01(context, intentA08, FcmRegistrarFbJobIntentService.class);
    }

    public final void A04(FbUserSession fbUserSession, String str) {
        C24750yX.A0G(fbUserSession, 0);
        String strA0e = C18O.A0e();
        C24750yX.A0G(strA0e, 0);
        AbstractC155687Op.A01 = strA0e;
        InterfaceC12540aG interfaceC12540aGA0K = AbstractC93754aD.A0K();
        String str2 = AbstractC155687Op.A01;
        NHQ.A01(interfaceC12540aGA0K, EnumC56826SXo.FB, PushChannelType.A04, str2);
        this.A0D.A07();
        C0M4 c0m4 = this.A0B;
        if (c0m4.get() != null) {
            if (this.A01.A0R()) {
                C273418w.A0E(this.A05).execute(new RunnableC50135ODv(fbUserSession, this, str));
            }
            Object obj = c0m4.get();
            C24750yX.A0C(obj);
            A01((C1P4) obj, str, R.id.jobscheduler_push_fcm_registrar_get_fcm_token_service);
            return;
        }
        Context context = this.A0A;
        Intent intentA08 = AnonymousClass001.A08("register");
        intentA08.putExtra("reason", str);
        intentA08.putExtra("jobid", R.id.jobscheduler_push_fcm_registrar_get_fcm_token_service);
        AbstractServiceC21140rA.A01(context, intentA08, FcmRegistrarFbJobIntentService.class);
    }

    public final void A05(FbUserSession fbUserSession, boolean z) {
        String str;
        C24750yX.A0G(fbUserSession, 0);
        Integer numA00 = A00(this);
        ((C5J9) C273418w.A0D(this.A02)).A01(EnumC110885Ia.A04.toString(), C5JI.A00(numA00), this.A0D.A04());
        int iIntValue = numA00.intValue();
        if (iIntValue == 0) {
            C5JA c5ja = this.A0E;
            EnumC32161Yh enumC32161Yh = this.A0C;
            InterfaceC50466OUd interfaceC50466OUd = this.A07;
            if (z) {
                c5ja.A09(fbUserSession, interfaceC50466OUd, enumC32161Yh);
                return;
            } else {
                c5ja.A08(fbUserSession, interfaceC50466OUd, enumC32161Yh);
                return;
            }
        }
        if (iIntValue != 2) {
            if (iIntValue != 3) {
                if (iIntValue == 4) {
                    Cm4(fbUserSession);
                    return;
                }
                return;
            }
            str = "upgrade";
        } else {
            if (this.A0B.get() == null && !this.A01.A0R()) {
                C4EB c4eb = this.A00;
                if (c4eb == null) {
                    C24750yX.A0O("connectivityReceiver");
                    throw C0RU.createAndThrow();
                }
                c4eb.Cm1();
                return;
            }
            str = "expire";
        }
        A04(fbUserSession, str);
    }

    @Override // p000X.InterfaceC50539OXn
    public InterfaceC50466OUd AdO() {
        return this.A07;
    }

    @Override // p000X.InterfaceC50539OXn
    public EnumC32161Yh BDM() {
        return this.A0C;
    }

    @Override // p000X.InterfaceC50539OXn
    public void Cm4(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        A04(fbUserSession, "register");
    }
}
