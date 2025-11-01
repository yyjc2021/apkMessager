package p000X;

import android.content.Context;
import java.util.BitSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes7.dex */
public abstract class GPN {
    public static InterfaceC164817mo A00;
    public static InterfaceC164817mo A01;

    public static final LGT A00(String str, String str2, Map map) {
        C38941mF c38941mF = C38941mF.A00;
        C2L6 c2l6A0w = AbstractC93734aB.A0w(c38941mF);
        c2l6A0w.A0r("entrypoint", C24750yX.A04(str));
        c2l6A0w.A0r("node_identifier", str2);
        C2L6 c2l6A0w2 = AbstractC93734aB.A0w(c38941mF);
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            AbstractC93764aE.A11(c2l6A0w2, itA12);
        }
        c2l6A0w.A0i(c2l6A0w2, "deeplink_params");
        c2l6A0w.A0n("requested_screen_component_type", 2);
        C2L6 c2l6A0w3 = AbstractC93734aB.A0w(c38941mF);
        c2l6A0w3.A0i(c2l6A0w, "server_params");
        return new LGT(c2l6A0w3, 3);
    }

    public static final void A01(Context context, InterfaceC44480KxM interfaceC44480KxM, String str, String str2) {
        String strA00 = C18M.A00(85);
        C24750yX.A0G(context, 0);
        FEd fEd = new FEd();
        ECF.A1J(context, fEd);
        BitSet bitSetA16 = ECG.A16(2);
        fEd.A02 = "com.bloks.www.fxcal.settings.async";
        bitSetA16.set(0);
        fEd.A03 = strA00;
        bitSetA16.set(1);
        C38941mF c38941mF = C38941mF.A00;
        C2L6 c2l6A0w = AbstractC93734aB.A0w(c38941mF);
        c2l6A0w.A0r(AbstractC44809L6o.A00(113), str2);
        Locale locale = Locale.ROOT;
        c2l6A0w.A0r("entrypoint", AbstractC93734aB.A1B(locale, str));
        c2l6A0w.A0n("requested_screen_component_type", 2);
        C2L6 c2l6A0w2 = AbstractC93734aB.A0w(c38941mF);
        c2l6A0w2.A0r("entrypoint", AbstractC93734aB.A1B(locale, str));
        c2l6A0w2.A0r("newly_linked", "");
        c2l6A0w.A0i(c2l6A0w2, "deeplink_params");
        C2L6 c2l6A0w3 = AbstractC93734aB.A0w(c38941mF);
        c2l6A0w3.A0i(c2l6A0w, "server_params");
        fEd.A04 = new LGT(c2l6A0w3, 4);
        AbstractC120205lZ.A00(bitSetA16, new String[]{"appId", "versionId"}, 2);
        InterfaceC164817mo interfaceC164817moA04 = C84233vo.A05.A04(context, fEd);
        A01 = interfaceC164817moA04;
        if (interfaceC164817moA04 != null) {
            interfaceC164817moA04.D1s(new O0S(context, interfaceC44480KxM, 0));
        }
    }

    public static final void A02(Context context, InterfaceC44480KxM interfaceC44480KxM, String str, String str2, Map map) {
        String strA00 = C18M.A00(85);
        FEd fEd = new FEd();
        ECF.A1J(context, fEd);
        BitSet bitSetA16 = ECG.A16(2);
        fEd.A02 = "com.bloks.www.fx.settings.individual_setting.async";
        bitSetA16.set(0);
        fEd.A03 = strA00;
        bitSetA16.set(1);
        fEd.A04 = A00(str, str2, map);
        AbstractC120205lZ.A00(bitSetA16, new String[]{"appId", "versionId"}, 2);
        InterfaceC164817mo interfaceC164817moA04 = C84233vo.A05.A04(context, fEd);
        A00 = interfaceC164817moA04;
        if (interfaceC164817moA04 != null) {
            interfaceC164817moA04.D1s(new O0S(context, interfaceC44480KxM, 1));
        }
    }
}
