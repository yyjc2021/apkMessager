package p000X;

import android.content.Context;
import android.os.Build;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.8Hf */
/* loaded from: classes5.dex */
public final class C175518Hf {
    public Map A00;
    public final C273418w A02 = C273318u.A00(100769);
    public final C273418w A01 = C273518x.A00(65727);

    /* JADX WARN: Removed duplicated region for block: B:124:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x011f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ImmutableList A00(Context context) {
        Map mapA00;
        Map mapA01 = this.A00;
        if (mapA01 == null) {
            C272118f.A01(65933);
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("capability_cache_key_");
            sbA0k.append(AnonymousClass000.A00(50));
            sbA0k.append('_');
            sbA0k.append(Build.VERSION.SDK_INT);
            C0M4 c0m4 = this.A02.A00;
            String strA0e = AnonymousClass001.A0e(((InterfaceC22254Aia) c0m4.get()).AXo(null), sbA0k);
            FbSharedPreferences fbSharedPreferencesA0W = C18P.A0W();
            C28051Cd c28051Cd = C57782iL.A03;
            String strBGH = fbSharedPreferencesA0W.BGH(c28051Cd);
            if (strBGH == null) {
                strBGH = "";
            }
            int i = 0;
            if (strBGH.equals(strA0e)) {
                ImmutableMap.Builder builderA0O = C18O.A0O();
                String strBGH2 = fbSharedPreferencesA0W.BGH(C57782iL.A04);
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
                        if (strA0o != null && strA0o.length() != 0) {
                            builderA0O.put(strA0o, true);
                        }
                    }
                    mapA00 = AbstractC93744aC.A0R(builderA0O);
                } catch (Exception e) {
                    C273418w.A06(this.A01).softReport("MontageMsqrdCapabilityHelper", "Error reading cached capability value", e);
                }
                mapA01 = AbstractC175188Fq.A01(context, (InterfaceC22254Aia) c0m4.get(), mapA00);
                if (mapA01 != null) {
                    throw AnonymousClass001.A0O();
                }
                this.A00 = mapA01;
            } else {
                mapA00 = AbstractC175198Fr.A00();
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
                c48cEdit.CkF(C57782iL.A04, sbA0k2.toString());
                c48cEdit.CkF(c28051Cd, strA0e);
                c48cEdit.commit();
                mapA01 = AbstractC175188Fq.A01(context, (InterfaceC22254Aia) c0m4.get(), mapA00);
                if (mapA01 != null) {
                }
            }
        }
        ImmutableList immutableListA01 = C92F.A01(mapA01);
        C24750yX.A0C(immutableListA01);
        return immutableListA01;
    }
}
