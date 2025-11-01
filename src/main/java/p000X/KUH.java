package p000X;

import java.util.Iterator;
import java.util.Set;

/* loaded from: classes8.dex */
public final class KUH implements Runnable {
    public static final String __redex_internal_original_name = "UnifiedVideoAudioSettings$notifyListenersOnSettingChanged$1";
    public final /* synthetic */ K7Q A00;
    public final /* synthetic */ EnumC105054wK A01;

    public KUH(K7Q k7q, EnumC105054wK enumC105054wK) {
        this.A00 = k7q;
        this.A01 = enumC105054wK;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Set set = this.A00.A04;
        C24750yX.A0C(set);
        EnumC105054wK enumC105054wK = this.A01;
        synchronized (set) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((JWK) it.next()).A00(enumC105054wK);
            }
        }
    }
}
