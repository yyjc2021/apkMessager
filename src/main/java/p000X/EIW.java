package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.HashSet;

/* loaded from: classes7.dex */
public final class EIW {
    public int A00;
    public String A02;
    public boolean A03;
    public final C273418w A05 = C273518x.A00(100655);
    public final C273418w A04 = AbstractC93734aB.A0d();
    public int A01 = 1;
    public final HashSet A06 = AnonymousClass001.A0x();

    /* JADX WARN: Removed duplicated region for block: B:22:0x002f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String A00() {
        C48c c48cEdit;
        String str;
        if (this.A02 != null) {
            C0M4 c0m4 = this.A05.A00;
            FbSharedPreferences fbSharedPreferencesA00 = C868642i.A00((C868642i) c0m4.get());
            C28051Cd c28051Cd = C57782iL.A0e;
            long jA06 = C18O.A06(fbSharedPreferencesA00, c28051Cd);
            long jA00 = C273418w.A00(this.A04);
            if (jA00 - jA06 > 3600000) {
                this.A02 = C18O.A0e();
                this.A03 = false;
                c48cEdit = C868642i.A00((C868642i) c0m4.get()).edit();
                c48cEdit.CkB(c28051Cd, jA00);
            }
            str = this.A02;
            if (str == null) {
                return str;
            }
            throw AnonymousClass001.A0O();
        }
        this.A02 = C18O.A0e();
        this.A03 = false;
        C868642i c868642i = (C868642i) C273418w.A0D(this.A05);
        long jA002 = C273418w.A00(this.A04);
        c48cEdit = C868642i.A00(c868642i).edit();
        c48cEdit.CkB(C57782iL.A0e, jA002);
        c48cEdit.commit();
        str = this.A02;
        if (str == null) {
        }
    }
}
