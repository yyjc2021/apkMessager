package p000X;

import android.content.Context;
import android.os.Build;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.A1l */
/* loaded from: classes5.dex */
public final class C21075A1l {
    public FbUserSession A00;
    public C273418w A01;
    public Map A02;
    public AtomicBoolean A03;

    public static final Map A00(Context context, C21075A1l c21075A1l) {
        C272118f.A01(65933);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("capability_cache_key_");
        sbA0k.append(AnonymousClass000.A00(50));
        sbA0k.append('_');
        sbA0k.append(Build.VERSION.SDK_INT);
        String strA0e = AnonymousClass001.A0e(((C21266AEv) C273418w.A0D(c21075A1l.A01)).AXo(context), sbA0k);
        FbSharedPreferences fbSharedPreferencesA0W = C18P.A0W();
        C28051Cd c28051Cd = A5U.A02;
        String strBGH = fbSharedPreferencesA0W.BGH(c28051Cd);
        if (strBGH == null) {
            strBGH = "";
        }
        int i = 0;
        if (strBGH.equals(strA0e)) {
            ImmutableMap.Builder builderA0O = C18O.A0O();
            String strBGH2 = fbSharedPreferencesA0W.BGH(A5U.A03);
            try {
                for (String str : AbstractC93764aE.A1M(strBGH2 != null ? strBGH2 : "", InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0)) {
                    int length = str.length() - 1;
                    int i2 = 0;
                    boolean z = false;
                    while (i2 <= length) {
                        int i3 = length;
                        if (!z) {
                            i3 = i2;
                        }
                        boolean z2 = C24750yX.A00(str.charAt(i3), 32) <= 0;
                        if (z) {
                            if (!z2) {
                                break;
                            }
                            length--;
                        } else if (z2) {
                            i2++;
                        } else {
                            z = true;
                        }
                    }
                    String strA0o = AbstractC93754aD.A0o(length, i2, str);
                    if (!AbstractC29281Ij.A0A(strA0o)) {
                        builderA0O.put(strA0o, true);
                    }
                }
                return AbstractC93744aC.A0R(builderA0O);
            } catch (Exception e) {
                C18960nH.A0H("InspirationMsqrdCapabilityHelper", "Error reading cached capability value", e);
            }
        }
        Map mapA00 = AbstractC175198Fr.A00();
        StringBuilder sbA0k2 = AnonymousClass001.A0k();
        Iterator itA12 = AnonymousClass001.A12(mapA00);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            String strA0j = AnonymousClass001.A0j(entryA13);
            if (AnonymousClass001.A1U(entryA13.getValue())) {
                sbA0k2.append(strA0j);
                i++;
                if (i < mapA00.size()) {
                    sbA0k2.append(',');
                }
            }
        }
        C48c c48cEdit = fbSharedPreferencesA0W.edit();
        c48cEdit.CkF(A5U.A03, sbA0k2.toString());
        c48cEdit.CkF(c28051Cd, strA0e);
        c48cEdit.commit();
        return mapA00;
    }

    public static final Map A01(Context context, C21075A1l c21075A1l, boolean z) {
        Map map = c21075A1l.A02;
        if (map != null) {
            return map;
        }
        RunnableC21550ARa runnableC21550ARa = new RunnableC21550ARa(context, c21075A1l);
        if (z && !AbstractC165637oT.A1V()) {
            runnableC21550ARa.run();
        } else if (!c21075A1l.A03.getAndSet(true)) {
            ((InterfaceC88614Az) C272118f.A01(147528)).DDo(C0RG.A0C, C0RG.A01, runnableC21550ARa, "Msqrd capability map");
        }
        Map map2 = c21075A1l.A02;
        return map2 == null ? AnonymousClass001.A0w() : map2;
    }

    public final ImmutableList A02(Context context) {
        C24750yX.A0G(context, 0);
        ImmutableList immutableListA01 = C92F.A01(A01(context, this, false));
        C24750yX.A0C(immutableListA01);
        return immutableListA01;
    }
}
