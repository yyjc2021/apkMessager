package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.MontageCard;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.SingletonImmutableSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.6r4 */
/* loaded from: classes4.dex */
public final class C145666r4 {
    public final Context A00;
    public final C0M4 A01;

    public C145666r4() {
        Context contextA00 = AbstractC272018e.A00();
        this.A00 = contextA00;
        this.A01 = new C271918d(contextA00, 100697);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static MontageCard A00(FbUserSession fbUserSession, String str) {
        ImmutableList immutableListA04 = ((C51442Pk) C1C7.A04(fbUserSession, 65743)).A04(new SingletonImmutableSet(C18O.A0c(str)));
        if (immutableListA04.isEmpty()) {
            return null;
        }
        immutableListA04.get(0);
        return (MontageCard) immutableListA04.get(0);
    }

    public static void A01(FbUserSession fbUserSession, EnumC143056mU enumC143056mU, String str) throws NumberFormatException {
        EnumC476227t enumC476227t;
        if (enumC143056mU == EnumC143056mU.A0T) {
            enumC143056mU = EnumC143056mU.A0U;
        }
        C868842l c868842l = (C868842l) C1C7.A04(fbUserSession, 68045);
        C30280EGi c30280EGi = (C30280EGi) C1C7.A04(fbUserSession, 100818);
        String string = enumC143056mU.toString();
        if (str != null) {
            enumC476227t = (EnumC476227t) c868842l.A05.get(Long.valueOf(Long.parseLong(str)));
        } else {
            enumC476227t = null;
        }
        synchronized (c30280EGi) {
            C30280EGi.A00(enumC476227t, c30280EGi, str, string, "initial_load", "tap", 5511614);
        }
    }

    public C34365GKb A02(FbUserSession fbUserSession, EnumC143056mU enumC143056mU) {
        C0M4 c0m4 = this.A01;
        C34365GKb c34365GKb = new C34365GKb();
        c34365GKb.A01 = 0;
        c34365GKb.A00 = 0;
        c34365GKb.A0G = "";
        c34365GKb.A07 = this;
        c34365GKb.A02 = fbUserSession;
        c34365GKb.A08 = enumC143056mU;
        c34365GKb.A03 = c0m4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c34365GKb;
    }

    public void A03(FbUserSession fbUserSession, EnumC143056mU enumC143056mU, String str, String str2) throws NumberFormatException {
        A01(fbUserSession, enumC143056mU, str);
        ((C30280EGi) C1C7.A04(fbUserSession, 100818)).A08(str, str2);
    }
}
