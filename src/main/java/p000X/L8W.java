package p000X;

import android.content.Context;
import android.os.PersistableBundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.build.BuildConstants;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.inject.FbInjector;
import com.facebook.orca.R;
import com.facebook.push.adm.ADMService;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;

/* loaded from: classes9.dex */
public final class L8W implements InterfaceC50539OXn {
    public InterfaceC50450OTf A00;
    public final C61612qq A02;
    public final C4G1 A04;
    public final InterfaceC50466OUd A05;
    public final C32171Yi A06;
    public final Context A01 = C18P.A0H();
    public final C5J9 A09 = (C5J9) C272118f.A01(49267);
    public final FbNetworkManager A08 = (FbNetworkManager) C272118f.A01(65824);
    public final C5JA A07 = (C5JA) C272118f.A01(49268);
    public final C0M4 A03 = C271818c.A00(66302);

    public L8W() {
        C32141Yf c32141Yf = (C32141Yf) C272118f.A01(16639);
        C32151Yg c32151Yg = (C32151Yg) C272118f.A01(16640);
        this.A02 = (C61612qq) AbstractC272018e.A05(16930);
        AbstractC93744aC.A17(C18P.A0H());
        EnumC32161Yh enumC32161Yh = EnumC32161Yh.ADM;
        this.A06 = c32141Yf.A00(enumC32161Yh);
        this.A04 = c32151Yg.A00(enumC32161Yh);
        this.A05 = new L8U(this, 0);
    }

    public static Integer A00(L8W l8w) {
        C32171Yi c32171Yi = l8w.A06;
        if (AbstractC29281Ij.A0A(c32171Yi.A04())) {
            return C0RG.A0Y;
        }
        if (c32171Yi.A0B()) {
            return C0RG.A0N;
        }
        return l8w.A02.A05(FbInjector.A00(), l8w.A04, EnumC32161Yh.ADM, c32171Yi).A03(604800L, 172800L) > 0 ? C0RG.A0C : C0RG.A00;
    }

    public static void A01(C1P4 c1p4, String str) {
        C80853p2 c80853p2 = new C80853p2();
        PersistableBundle persistableBundle = c80853p2.A00;
        persistableBundle.putString("serviceType", "ADM");
        persistableBundle.putString("action", str);
        persistableBundle.putInt("__VERSION_CODE", BuildConstants.A01());
        C1P4.A01(c1p4, c80853p2, R.id.jobscheduler_push_adm_registrar_service, 1, -1L, LocationComponentOptions.STALE_STATE_DELAY_MS, true);
    }

    public void A02(FbUserSession fbUserSession, boolean z) {
        Integer numA00 = A00(this);
        String strA00 = C5JI.A00(numA00);
        C5J9 c5j9 = this.A09;
        String string = EnumC110885Ia.A02.toString();
        C32171Yi c32171Yi = this.A06;
        c5j9.A01(string, strA00, c32171Yi.A04());
        int iIntValue = numA00.intValue();
        if (iIntValue == 0) {
            C5JA c5ja = this.A07;
            EnumC32161Yh enumC32161Yh = EnumC32161Yh.ADM;
            InterfaceC50466OUd interfaceC50466OUd = this.A05;
            if (z) {
                c5ja.A09(fbUserSession, interfaceC50466OUd, enumC32161Yh);
                return;
            } else {
                c5ja.A08(fbUserSession, interfaceC50466OUd, enumC32161Yh);
                return;
            }
        }
        if (iIntValue == 1) {
            AbstractC93764aE.A0i();
            C61612qq c61612qq = this.A02;
            Context contextA00 = FbInjector.A00();
            EnumC32161Yh enumC32161Yh2 = EnumC32161Yh.ADM;
            c61612qq.A05(contextA00, this.A04, enumC32161Yh2, c32171Yi).A02.A04();
            C0M4 c0m4 = this.A03;
            if (c0m4.get() != null) {
                A01((C1P4) c0m4.get(), "unregister_start");
            } else {
                AbstractServiceC21140rA.A01(this.A01, AnonymousClass001.A08("unregister_start"), ADMService.class);
            }
            this.A07.A0A(enumC32161Yh2, null, false);
            c32171Yi.A07();
        } else if (iIntValue == 2 && !this.A08.A0R()) {
            return;
        }
        Cm4(fbUserSession);
    }

    @Override // p000X.InterfaceC50539OXn
    public InterfaceC50466OUd AdO() {
        return this.A05;
    }

    @Override // p000X.InterfaceC50539OXn
    public EnumC32161Yh BDM() {
        return EnumC32161Yh.ADM;
    }

    @Override // p000X.InterfaceC50539OXn
    public void Cm4(FbUserSession fbUserSession) {
        C32171Yi c32171Yi = this.A06;
        c32171Yi.A07();
        this.A02.A05(FbInjector.A00(), this.A04, EnumC32161Yh.ADM, c32171Yi).A08("ATTEMPT", null);
        C0M4 c0m4 = this.A03;
        if (c0m4.get() != null) {
            A01((C1P4) c0m4.get(), "register_start");
        } else {
            AbstractServiceC21140rA.A01(this.A01, AnonymousClass001.A08("register_start"), ADMService.class);
        }
    }
}
