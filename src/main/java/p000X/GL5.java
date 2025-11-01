package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GL5 {
    public InterfaceC36283HMj A00;
    public FbUserSession A01;
    public C32628FSa A02;
    public String A03;
    public final EDV A04;
    public final Context A05;
    public final C61632qs A06;
    public final C33746Fuv A07;

    public GL5(Context context, C61632qs c61632qs) {
        C24750yX.A0G(c61632qs, 2);
        this.A05 = context;
        this.A06 = c61632qs;
        this.A07 = new C33746Fuv(this);
        this.A04 = new EDV();
    }

    public static final C32628FSa A00(GL5 gl5) {
        String str;
        C32628FSa c32628FSa = gl5.A02;
        if (c32628FSa != null) {
            return c32628FSa;
        }
        String str2 = gl5.A03;
        if (str2 == null) {
            str = "registry";
        } else {
            String str3 = str2.equals(EDT.A00(C0RG.A0N)) ? "Highlights" : "SeeAll";
            Context context = gl5.A05;
            C33746Fuv c33746Fuv = gl5.A07;
            C61632qs c61632qs = gl5.A06;
            FbUserSession fbUserSession = gl5.A01;
            if (fbUserSession != null) {
                C33647FtB c33647FtB = (C33647FtB) C1Y5.A00("com_facebook_messaging_contactstab_plugins_interfaces_loader_ContactsTabLoaderInterfaceSpec", str3, new Object[]{context, c33746Fuv, c61632qs, fbUserSession});
                C32628FSa c32628FSa2 = new C32628FSa();
                c32628FSa2.A00 = c33647FtB;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                gl5.A02 = c32628FSa2;
                return c32628FSa2;
            }
            str = "fbUserSession";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public final void A01() {
        A00(this).A00.A00.start();
    }

    public final void A02(FbUserSession fbUserSession, InterfaceC36283HMj interfaceC36283HMj, String str) {
        AbstractC93754aD.A1K(interfaceC36283HMj, fbUserSession);
        this.A00 = interfaceC36283HMj;
        this.A03 = str;
        this.A01 = fbUserSession;
        A00(this).A00.A00.init();
    }
}
