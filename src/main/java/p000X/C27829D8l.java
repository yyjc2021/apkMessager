package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.Set;

/* renamed from: X.D8l, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27829D8l {
    public static final C27829D8l A00 = new C27829D8l();
    public static final C28061Ce A01 = AbstractC28041Cc.A09.A06("HIDE_AI_PREFERENCE");

    public static final Set A00(String str) {
        String strA0q = AbstractC93754aD.A0q(C18P.A0W(), C28061Ce.A01.A03(A01, str));
        return strA0q.length() > 0 ? AbstractC12100Xa.A0x(C18O.A0w(strA0q, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0)) : C18170lm.A00;
    }

    public final void A01(String str, String str2) {
        C24750yX.A0G(str, 0);
        C28061Ce c28061CeA03 = C28061Ce.A01.A03(A01, str2);
        FbSharedPreferences fbSharedPreferencesA0W = C18P.A0W();
        Set setA0w = AbstractC12100Xa.A0w(A00(str2));
        setA0w.add(str);
        String strA0j = C18O.A0j(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, setA0w, null);
        C48c c48cEdit = fbSharedPreferencesA0W.edit();
        c48cEdit.CkF(c28061CeA03, strA0j);
        c48cEdit.commitImmediately();
    }
}
