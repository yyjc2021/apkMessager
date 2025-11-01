package com.facebook.storage.keystats.fbapps;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import p000X.C118065gu;
import p000X.C18N;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C51K;
import p000X.C7RS;
import p000X.InterfaceC162087iA;

/* loaded from: classes4.dex */
public final class KeyStatsConditionalWorker implements InterfaceC162087iA {
    public final C273418w A00 = C273518x.A00(148229);
    public final Context A01 = C18N.A0D();

    public final void A00() {
        final C118065gu c118065gu = ((C7RS) C273418w.A0D(this.A00)).A02;
        final long j = C118065gu.A05;
        c118065gu.A04.execute(new Runnable() { // from class: X.5gv
            public static final String __redex_internal_original_name = "CacheUtilizationSingletonListener$reportAllExpired$1";

            @Override // java.lang.Runnable
            public final void run() {
                long jCurrentTimeMillis = System.currentTimeMillis() - j;
                C118065gu c118065gu2 = c118065gu;
                SharedPreferences sharedPreferences = c118065gu2.A00;
                Map<String, ?> all = sharedPreferences.getAll();
                C24750yX.A0F(all);
                Iterator itA12 = AnonymousClass001.A12(all);
                while (itA12.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                    String strA0j = AnonymousClass001.A0j(entryA13);
                    Object value = entryA13.getValue();
                    C24750yX.A0F(strA0j);
                    if (AbstractC18140lj.A0d(strA0j, "__data__/", false)) {
                        String str = (String) value;
                        if (str == null) {
                            sharedPreferences.edit().remove(strA0j).apply();
                            c118065gu2.A03.remove(strA0j);
                        } else {
                            try {
                                TFM tfmA00 = AbstractC57681StF.A00(C18N.A18(str));
                                if (jCurrentTimeMillis > tfmA00.A0C) {
                                    c118065gu2.A02.A00(tfmA00);
                                    sharedPreferences.edit().remove(strA0j).apply();
                                    c118065gu2.A03.remove(strA0j);
                                }
                            } catch (JSONException unused) {
                                sharedPreferences.edit().remove(strA0j).apply();
                                c118065gu2.A03.remove(strA0j);
                            }
                        }
                    }
                }
            }
        });
        this.A01.deleteDatabase("stash_keystats");
    }

    @Override // p000X.InterfaceC162087iA
    public boolean CtB(C51K c51k) {
        A00();
        return true;
    }
}
