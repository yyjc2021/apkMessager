package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;

/* loaded from: classes9.dex */
public final class LX3 extends C4N4 {
    public static final String __redex_internal_original_name = "FacebookPushServerRegistrarJobLogic";
    public final C0M4 A00;
    public final C0M4 A01;
    public final C5JA A02;

    public LX3() {
        super(FbInjector.A00());
        this.A02 = (C5JA) C272118f.A01(49268);
        this.A00 = C271818c.A00(32877);
        this.A01 = C271818c.A00(131157);
    }

    @Override // p000X.C4N4
    public boolean A03(int i) {
        return false;
    }

    @Override // p000X.C4N4
    public boolean A04(Bundle bundle, InterfaceC50450OTf interfaceC50450OTf, int i) {
        String string;
        if (bundle == null || (string = bundle.getString("serviceType")) == null) {
            return false;
        }
        A05(C1BN.A01(), string);
        return true;
    }

    public void A05(FbUserSession fbUserSession, String str) {
        InterfaceC50539OXn interfaceC50539OXnA00;
        InterfaceC50466OUd interfaceC50466OUdAdO;
        try {
            EnumC32161Yh enumC32161YhValueOf = EnumC32161Yh.valueOf(str);
            if (enumC32161YhValueOf == null || !((C83233tX) this.A00.get()).A05(enumC32161YhValueOf) || (interfaceC50539OXnA00 = ((L8V) this.A01.get()).A00(enumC32161YhValueOf)) == null || (interfaceC50466OUdAdO = interfaceC50539OXnA00.AdO()) == null) {
                return;
            }
            this.A02.A09(fbUserSession, interfaceC50466OUdAdO, enumC32161YhValueOf);
        } catch (IllegalArgumentException unused) {
        }
    }
}
