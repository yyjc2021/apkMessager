package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.ArrayList;

/* renamed from: X.5Kq */
/* loaded from: classes4.dex */
public final class C111485Kq {
    public static final C28061Ce A02;
    public static final C28061Ce A03;
    public final C273418w A01 = C273518x.A00(65663);
    public final C273418w A00 = C273518x.A00(131160);

    static {
        C28061Ce c28061Ce = AbstractC28041Cc.A0B;
        A03 = c28061Ce.A06("story_video_prefix/");
        A02 = c28061Ce.A06("story_image_prefix/");
    }

    public static final ArrayList A00(C111485Kq c111485Kq, C28061Ce c28061Ce) {
        long jA00 = C273418w.A00(c111485Kq.A00);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C0M4 c0m4 = c111485Kq.A01.A00;
        for (C28051Cd c28051Cd : C18N.A0R(c0m4).AvC(c28061Ce)) {
            long jAxM = C18N.A0R(c0m4).AxM(c28051Cd, -1L);
            if (jAxM != -1 && jAxM < jA00) {
                String strA02 = c28051Cd.A02(c28061Ce);
                C24750yX.A0C(strA02);
                arrayListA0t.add(strA02);
            }
        }
        return arrayListA0t;
    }

    public final void A01(String str, long j) {
        C24750yX.A0G(str, 0);
        C48c c48cEdit = ((FbSharedPreferences) this.A01.A00.get()).edit();
        c48cEdit.CkB(A02.A06(str), j);
        c48cEdit.commit();
    }

    public final void A02(String str, long j) {
        C24750yX.A0G(str, 0);
        C48c c48cEdit = ((FbSharedPreferences) this.A01.A00.get()).edit();
        c48cEdit.CkB(A03.A06(str), j);
        c48cEdit.commit();
    }
}
