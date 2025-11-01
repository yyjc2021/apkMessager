package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;
import java.io.File;

/* renamed from: X.1I3 */
/* loaded from: classes2.dex */
public final class C1I3 {
    public C28051Cd A00;
    public C28051Cd A01;
    public final C273418w A02 = C273518x.A00(65663);
    public final String A03;

    public C1I3(String str) {
        this.A03 = str;
    }

    public final C28051Cd A00(String str) {
        C4JC c4jcA06 = AbstractC28041Cc.A04.A06(this.A03).A06(str);
        C24750yX.A0C(c4jcA06);
        return (C28051Cd) c4jcA06;
    }

    public void A01(File file) {
        String absolutePath = file.getAbsolutePath();
        C48c c48cEdit = ((FbSharedPreferences) this.A02.A00.get()).edit();
        C28051Cd c28051CdA00 = this.A00;
        if (c28051CdA00 == null) {
            c28051CdA00 = A00("location");
            this.A00 = c28051CdA00;
            if (c28051CdA00 == null) {
                C24750yX.A08();
                throw C0RU.createAndThrow();
            }
        }
        c48cEdit.CkF(c28051CdA00, absolutePath);
        c48cEdit.commit();
    }
}
