package p000X;

import android.content.SharedPreferences;
import com.facebook.inject.FbInjector;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

/* renamed from: X.7ZV */
/* loaded from: classes4.dex */
public final class C7ZV {
    public final SharedPreferences A00;

    public C7ZV() {
        SharedPreferences sharedPreferences = FbInjector.A00().getSharedPreferences("communities_prefs", 0);
        C24750yX.A0C(sharedPreferences);
        this.A00 = sharedPreferences;
    }

    public final void A00(String str, String str2) {
        String strA0Z = AbstractC10760Rg.A0Z("user_seen_communities_", str2);
        SharedPreferences sharedPreferences = this.A00;
        Set<String> stringSet = sharedPreferences.getStringSet(strA0Z, new LinkedHashSet());
        C24750yX.A0K(stringSet, "null cannot be cast to non-null type kotlin.collections.MutableSet<kotlin.String>");
        HashSet hashSetA0y = C18N.A0y(C07260Aa.A03(stringSet));
        hashSetA0y.add(str);
        sharedPreferences.edit().putStringSet(strA0Z, hashSetA0y).apply();
    }

    public final boolean A01(String str, String str2) {
        C24750yX.A0G(str, 0);
        Set<String> stringSet = this.A00.getStringSet(AbstractC10760Rg.A0Z("user_seen_communities_", str2), new LinkedHashSet());
        C24750yX.A0K(stringSet, "null cannot be cast to non-null type kotlin.collections.MutableSet<kotlin.String>");
        return C07260Aa.A03(stringSet).contains(str);
    }
}
