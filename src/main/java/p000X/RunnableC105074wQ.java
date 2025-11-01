package p000X;

import java.util.Iterator;
import java.util.Set;

/* renamed from: X.4wQ */
/* loaded from: classes4.dex */
public final class RunnableC105074wQ implements Runnable {
    public static final String __redex_internal_original_name = "InlineVideoSoundSettings$notifyListenersOnSettingChanged$1";
    public final /* synthetic */ C104994wE A00;
    public final /* synthetic */ EnumC105054wK A01;

    public RunnableC105074wQ(C104994wE c104994wE, EnumC105054wK enumC105054wK) {
        this.A00 = c104994wE;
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
