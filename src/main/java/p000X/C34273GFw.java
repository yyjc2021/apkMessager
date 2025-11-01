package p000X;

import android.content.Context;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharing.broadcastflow.model.SendState;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.GFw */
/* loaded from: classes7.dex */
public final class C34273GFw {
    public static final InterfaceC165347no A00(Context context, ThreadKey threadKey, GsO gsO, GsP gsP, SendState sendState, InterfaceC36405HRf interfaceC36405HRf, HR3 hr3, MigColorScheme migColorScheme, String str) {
        CharSequence text;
        int iA04 = AbstractC93754aD.A04(hr3, interfaceC36405HRf, 1);
        C18O.A1N(migColorScheme, 4, str);
        C27539Cwv c27539Cwv = (C27539Cwv) AbstractC272018e.A05(82016);
        int iOrdinal = sendState.ordinal();
        if (iOrdinal == 7) {
            text = context.getText(2132032901);
        } else {
            if (iOrdinal == iA04 || iOrdinal == 13 || iOrdinal == 12) {
                return AbstractC26529CfD.A00(new GwK(threadKey, gsO, gsP, interfaceC36405HRf, hr3, str), migColorScheme, "", 0, C18O.A1W(sendState, SendState.CHECKED));
            }
            if (iOrdinal != 1) {
                throw C18O.A0W("Invalid SendState ", sendState.name());
            }
            text = "";
        }
        c27539Cwv.A02 = text;
        c27539Cwv.A03 = false;
        c27539Cwv.A01 = migColorScheme;
        return c27539Cwv.A00();
    }
}
