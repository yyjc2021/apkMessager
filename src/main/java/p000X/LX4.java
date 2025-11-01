package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.amazon.device.messaging.ADM;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;

/* loaded from: classes9.dex */
public final class LX4 extends C4N4 {
    public static final String __redex_internal_original_name = "AdmWorkJobLogic";
    public final ADM A00;
    public final Context A01;
    public final C0M4 A02;
    public final C0M4 A03;
    public final C0M4 A04;
    public final C0M4 A05;

    public LX4() {
        super(FbInjector.A00());
        this.A04 = C271818c.A00(32949);
        this.A05 = C271818c.A00(16413);
        this.A03 = C271918d.A00(132529);
        this.A02 = C271818c.A00(131215);
        Context contextA00 = FbInjector.A00();
        this.A01 = contextA00;
        try {
            this.A00 = new ADM(contextA00);
        } catch (NoClassDefFoundError e) {
            C18960nH.A06(LX4.class, "Device doesn't support ADM", e);
        } catch (RuntimeException e2) {
            C18960nH.A05(LX4.class, "ADM got RuntimeException", e2);
        }
    }

    @Override // p000X.C4N4
    public boolean A03(int i) {
        C0M4 c0m4 = this.A02;
        L8W l8w = (L8W) c0m4.get();
        synchronized (l8w) {
            l8w.A00 = null;
        }
        if (!((C89514Fn) this.A04.get()).BbZ()) {
            return false;
        }
        L8W l8w2 = (L8W) c0m4.get();
        AbstractC93764aE.A0i();
        return C0RG.A00 != L8W.A00(l8w2);
    }

    @Override // p000X.C4N4
    public boolean A04(Bundle bundle, InterfaceC50450OTf interfaceC50450OTf, int i) {
        String string = bundle == null ? "" : bundle.getString("serviceType", "");
        EnumC32161Yh enumC32161YhValueOf = null;
        if (string != null) {
            try {
                if (!string.isEmpty()) {
                    enumC32161YhValueOf = EnumC32161Yh.valueOf(string);
                }
            } catch (IllegalArgumentException e) {
                C18960nH.A08(LX4.class, "Got IllegalArgumentException serviceType: %s", e, enumC32161YhValueOf);
                return false;
            }
        }
        String string2 = bundle != null ? bundle.getString("action", "") : "";
        if (enumC32161YhValueOf != EnumC32161Yh.ADM || !((C89514Fn) this.A04.get()).BbZ()) {
            C18960nH.A0B(LX4.class, "Not ADM or ADM is not supported or invalid action: %s, serviceTypeString: %s", string2, string);
            return false;
        }
        L8W l8w = (L8W) this.A02.get();
        synchronized (l8w) {
            l8w.A00 = interfaceC50450OTf;
        }
        C18N.A14(this.A05).execute(new RunnableC50132ODs(AnonymousClass001.A08(string2), C1BN.A01(), this));
        return true;
    }

    public void A05(FbUserSession fbUserSession, Intent intent) {
        Class<LX4> cls;
        String str;
        AbstractC33001b8.A00(this.A01);
        String action = intent.getAction();
        if ("register_start".equals(action)) {
            cls = LX4.class;
            C18960nH.A03(cls, "Registering ADM token");
            ADM adm = this.A00;
            if (adm == null) {
                return;
            }
            try {
                adm.startRegister();
                return;
            } catch (IllegalStateException e) {
                e = e;
                str = "ADM register Exception";
            }
        } else {
            if (!"unregister_start".equals(action)) {
                if ("registration_response".equals(action)) {
                    ((N2S) this.A03.get()).A01(fbUserSession, intent);
                    return;
                } else {
                    if ("registration_error".equals(action)) {
                        ((N2S) this.A03.get()).A00(intent);
                        return;
                    }
                    return;
                }
            }
            cls = LX4.class;
            C18960nH.A03(cls, "Unregistering ADM token");
            ADM adm2 = this.A00;
            if (adm2 == null) {
                return;
            }
            try {
                if (adm2.getRegistrationId() != null) {
                    adm2.startUnregister();
                    return;
                }
                return;
            } catch (IllegalStateException e2) {
                e = e2;
                str = "ADM unregister Exception";
            }
        }
        C18960nH.A05(cls, str, e);
    }
}
