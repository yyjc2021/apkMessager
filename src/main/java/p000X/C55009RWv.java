package p000X;

import android.content.pm.PackageItemInfo;
import java.text.Collator;
import java.util.Comparator;
import java.util.Map;

/* renamed from: X.RWv */
/* loaded from: classes10.dex */
public final class C55009RWv implements Comparator {
    public final Map A00;

    public C55009RWv() {
        C06A c06a = new C06A(3);
        this.A00 = c06a;
        c06a.put("com.facebook.orca", -16);
        c06a.put(AnonymousClass000.A00(294), -8);
        c06a.put(AnonymousClass000.A00(28), -4);
        c06a.put("com.whatsapp", -2);
        c06a.put(AnonymousClass000.A00(20), AbstractC22354AkF.A0r());
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        C52553PpM c52553PpM = (C52553PpM) obj;
        C52553PpM c52553PpM2 = (C52553PpM) obj2;
        String str = ((PackageItemInfo) c52553PpM.A00).packageName;
        String str2 = ((PackageItemInfo) c52553PpM2.A00).packageName;
        Map map = this.A00;
        boolean zContainsKey = map.containsKey(str);
        boolean zContainsKey2 = map.containsKey(str2);
        if (!zContainsKey) {
            return zContainsKey2 ? -AbstractC50866Og1.A0A(str2, map) : Collator.getInstance().compare(c52553PpM.A02, c52553PpM2.A02);
        }
        int iA0A = AbstractC50866Og1.A0A(str, map);
        return zContainsKey2 ? iA0A - AbstractC50866Og1.A0A(str2, map) : iA0A;
    }
}
