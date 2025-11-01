package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.collect.ImmutableMap;
import com.google.gson.Gson;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes7.dex */
public final class ELX {
    public ImmutableMap A00;
    public Long A01;
    public final C0M4 A04 = AbstractC93744aC.A0G();
    public final C0M4 A05 = AbstractC93744aC.A0F();
    public final C0M4 A02 = AbstractC93744aC.A0H();
    public final C0M4 A06 = C271818c.A00(98421);
    public final C0M4 A03 = AbstractC22352AkD.A0J(AbstractC272018e.A00(), 66397);

    public static void A00(ELX elx, Map map) {
        String strA08;
        try {
            if (C18N.A1X(C1CO.A08(), 2342155368563545116L)) {
                ImmutableMap.Builder builderA15 = ECF.A15();
                Iterator itA12 = AnonymousClass001.A12(map);
                while (itA12.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                    ECG.A1Q(builderA15, entryA13.getValue(), entryA13.getKey());
                }
                strA08 = ((C47P) elx.A06.get()).A0T(builderA15.build());
            } else {
                strA08 = new Gson().A08(map);
            }
            C48c c48cA0V = C18P.A0V(elx.A05);
            elx.A03.get();
            c48cA0V.CkF(AbstractC103204s7.A0B, strA08);
            c48cA0V.commit();
        } catch (AbstractC79203mA e) {
            C18N.A0I(elx.A04).softReport("EffectBadgePersistence", "Error with writing previously badged effects time", e);
        }
    }

    public ImmutableMap A01() {
        Map map;
        ImmutableMap immutableMap = this.A00;
        if (immutableMap != null) {
            return immutableMap;
        }
        AbstractC93744aC.A17(C18P.A0H());
        FbSharedPreferences fbSharedPreferencesA0Q = C18N.A0Q(this.A05);
        this.A03.get();
        String strBGI = fbSharedPreferencesA0Q.BGI(AbstractC103204s7.A0B, null);
        ImmutableMap.Builder builderA15 = ECF.A15();
        try {
            if (!AbstractC29281Ij.A09(strBGI)) {
                if (C18N.A1X(C1CO.A08(), 2342155368563545116L)) {
                    C0M4 c0m4 = this.A06;
                    map = (Map) ((C47P) c0m4.get()).A0O(((C47P) c0m4.get())._typeFactory.A0D(ImmutableMap.class, String.class, Long.class), strBGI);
                } else {
                    map = (Map) new Gson().A07(strBGI, new C32431FJy(this).type);
                }
                if (map != null) {
                    Iterator itA12 = AnonymousClass001.A12(map);
                    while (itA12.hasNext()) {
                        Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                        if (AnonymousClass001.A07(entryA13.getValue()) > C18P.A0D(this.A02) - 5184000000L || AnonymousClass001.A07(entryA13.getValue()) <= 0) {
                            builderA15.put(entryA13);
                        }
                    }
                }
            }
        } catch (IOException | RuntimeException e) {
            C18N.A0I(this.A04).softReport("EffectBadgePersistence", "Error with parsing previously badged effects time", e);
        }
        ImmutableMap immutableMapBuild = builderA15.build();
        this.A00 = immutableMapBuild;
        return immutableMapBuild;
    }
}
