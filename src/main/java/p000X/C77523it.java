package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.3it, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C77523it {
    public final C0M4 A02 = new C271818c(65663);
    public final C0M4 A01 = new C271818c(131160);
    public final C0M4 A00 = new C271818c(98461);
    public final C77533iu A03 = new C77533iu(this);

    public static boolean A00(C77523it c77523it) {
        C28991He c28991He = (C28991He) AbstractC272018e.A05(69206);
        C0M4 c0m4 = c77523it.A02;
        if (((FbSharedPreferences) c0m4.get()).AxM((C28051Cd) c28991He.A0l.getValue(), 0L) > C18P.A0D(c77523it.A01)) {
            return false;
        }
        if (((FbSharedPreferences) c0m4.get()).Atr((C28051Cd) c28991He.A0m.getValue(), 0) < 3) {
            return true;
        }
        C77533iu c77533iu = c77523it.A03;
        synchronized (c77533iu) {
            C77523it c77523it2 = c77533iu.A01;
            C28991He c28991He2 = (C28991He) AbstractC272018e.A05(69206);
            C48c c48cA0V = C18P.A0V(c77523it2.A02);
            c48cA0V.Ck8((C28051Cd) c28991He2.A0m.getValue(), 0);
            c48cA0V.CkB((C28051Cd) c28991He2.A0l.getValue(), C18P.A0D(c77523it2.A01) + 21600000);
            c48cA0V.commit();
        }
        return false;
    }
}
