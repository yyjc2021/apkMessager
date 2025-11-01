package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;

/* renamed from: X.4aY */
/* loaded from: classes4.dex */
public abstract class AbstractC93944aY {
    public static final int A00 = EnumC45451zD.A04.A00();

    public int A02() {
        if (this instanceof C93954aZ) {
            return 0;
        }
        return this instanceof C114015Wm ? EnumC45451zD.A07.A00() : A00;
    }

    public C1GB A03(C41681s6 c41681s6, int i, int i2) {
        if (!(this instanceof C114015Wm)) {
            C93954aZ c93954aZ = (C93954aZ) this;
            C24750yX.A0G(c41681s6, 0);
            C22987Auy c22987Auy = new C22987Auy(c41681s6, new C22986Aux());
            CharSequence charSequence = c93954aZ.A04;
            C22986Aux c22986Aux = c22987Auy.A01;
            c22986Aux.A03 = charSequence;
            BitSet bitSet = c22987Auy.A02;
            bitSet.set(1);
            c22986Aux.A02 = c93954aZ.A05;
            c22987Auy.A2M(c93954aZ.A07);
            c22986Aux.A00 = c93954aZ.A01;
            c22986Aux.A01 = c93954aZ.A02;
            bitSet.set(0);
            c22987Auy.A2L(c93954aZ.A03);
            c22987Auy.A2A(c93954aZ.A06);
            AbstractC49322Fi.A00(c22987Auy, c93954aZ.A00);
            return c22987Auy.A2N();
        }
        C114015Wm c114015Wm = (C114015Wm) this;
        C24750yX.A0G(c41681s6, 0);
        Context context = c41681s6.A0C;
        C24750yX.A0C(context);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        C42271tO c42271tO = c114015Wm.A00;
        if (c42271tO == null) {
            String str = c114015Wm.A02;
            if (str != null && str.equals("audio_call_button_green_icon_and_subheader")) {
                i = c114015Wm.A01.AXN();
            }
            return C114015Wm.A00(c41681s6, c114015Wm, i, i2);
        }
        C22736Aqj c22736AqjA06 = C22735Aqi.A06(c41681s6);
        c22736AqjA06.A2R(fbUserSessionA06);
        c22736AqjA06.A2S(C114015Wm.A00(c41681s6, c114015Wm, i, i2));
        c22736AqjA06.A2T(c42271tO);
        c22736AqjA06.A2U(c114015Wm.A01);
        c22736AqjA06.A2Q(i2);
        c22736AqjA06.A0Z(0.0f);
        c22736AqjA06.A2P(C24750yX.areEqual(c42271tO.A01, C18M.A00(123)) ? 10.0f : 4.0f);
        return c22736AqjA06.A2N();
    }

    public String A04() {
        String str;
        String str2;
        if (this instanceof C93954aZ) {
            str = "MigTitleBarActionTextButton(testKey=";
            str2 = ((C93954aZ) this).A06;
        } else {
            str = "MigTitleBarActionButton(testKey=";
            str2 = ((C114015Wm) this).A02;
        }
        return AbstractC10760Rg.A0a(str, str2, ')');
    }
}
