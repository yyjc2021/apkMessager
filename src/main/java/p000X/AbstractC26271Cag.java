package p000X;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.navigation.home.drawer.model.AiHomeDrawerFolderKey;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.Cag */
/* loaded from: classes6.dex */
public abstract class AbstractC26271Cag {
    /* JADX WARN: Removed duplicated region for block: B:107:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(Context context, C0X0 c0x0, C2ON c2on, FbUserSession fbUserSession, InterfaceC875145m interfaceC875145m, C4CP c4cp) {
        boolean z;
        boolean z2;
        Bundle bundleA0G;
        Fragment c09;
        C2ON c2on2;
        C24750yX.A0G(fbUserSession, 0);
        C18O.A1L(context, 1, interfaceC875145m);
        C22367AkT c22367AkTA0G = C18O.A0G();
        C34781ei c34781eiA0U = AbstractC22359AkK.A0U();
        C273418w c273418wA00 = C273518x.A00(66034);
        C22476AmG c22476AmG = new C22476AmG(21, c4cp, c2on);
        boolean z3 = false;
        if (AbstractC31971Xk.A00(context)) {
            z = C34781ei.A02(c34781eiA0U).A01(fbUserSession);
        }
        if (C34781ei.A02(c34781eiA0U).A01(fbUserSession) || AbstractC22359AkK.A1V(fbUserSession, c34781eiA0U)) {
            z2 = true;
        } else {
            z2 = false;
            if (C24750yX.areEqual(c34781eiA0U.A0m(fbUserSession), "list_bloks")) {
            }
        }
        if (!c34781eiA0U.A14(fbUserSession)) {
            if (c34781eiA0U.A10(c2on, fbUserSession) && c4cp != null) {
                if (c2on == null) {
                    c2on2 = C2ON.A0B;
                } else {
                    int iOrdinal = c2on.ordinal();
                    if (iOrdinal == 74) {
                        c2on2 = C2ON.A0e;
                    } else if (iOrdinal == 62) {
                        c2on2 = C2ON.A0Z;
                    }
                }
                EnumC34711eb enumC34711eb = EnumC34711eb.A03;
                Bundle bundleA0G2 = C18N.A0G();
                AbstractC22364AkP.A0n(bundleA0G2, c2on2);
                c4cp.Cg5(bundleA0G2, enumC34711eb);
                return;
            }
            if (c22367AkTA0G == null || !c22367AkTA0G.A0S(context, fbUserSession)) {
                if (!z && (!z2 || !C18N.A1X(C1CO.A03(), 72340211486036512L) || c2on != C2ON.A0d)) {
                    C34781ei.A02(c34781eiA0U);
                    if (C34801ek.A00(fbUserSession) && C18N.A1X(C1CO.A03(), 72340211478499827L)) {
                        if (c22367AkTA0G != null) {
                            c22367AkTA0G.A08(context, c0x0, c2on, interfaceC875145m, true, false);
                            return;
                        }
                        return;
                    } else {
                        if (!z2) {
                            C08.A04.A01(c2on, null, c22476AmG, false);
                            return;
                        }
                        if (C18N.A1X(AbstractC165617oR.A0Q(c273418wA00), 72340211478106606L) && c34781eiA0U.A1G(fbUserSession)) {
                            z3 = true;
                        }
                        bundleA0G = C18N.A0G();
                        bundleA0G.putString("arg_entry_point", c2on != null ? c2on.name() : null);
                        bundleA0G.putSerializable("AiBotPickerBloksFragment.force_dark_mode", Boolean.valueOf(z3));
                        c09 = new C09();
                    }
                } else if (c22367AkTA0G == null) {
                    return;
                }
            }
            c22367AkTA0G.A08(context, c0x0, c2on, interfaceC875145m, false, false);
            return;
        }
        bundleA0G = C18N.A0G();
        bundleA0G.putString("arg_entry_point", c2on != null ? c2on.name() : null);
        c09 = new C23375B5w();
        c09.setArguments(bundleA0G);
        AiHomeDrawerFolderKey aiHomeDrawerFolderKey = new AiHomeDrawerFolderKey(EnumC28011By.A08);
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        c22476AmG.invoke(new BRJ(null, CKX.A0I, null, aiHomeDrawerFolderKey, C35811gf.A02(), null, "", null), c09);
    }
}
