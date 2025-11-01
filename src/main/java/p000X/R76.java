package p000X;

import android.os.Build;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.common.dextricks.Constants;

/* loaded from: classes10.dex */
public final class R76 implements InterfaceC22014AeC {
    public int A00;
    public C53508QKt A01;
    public C53771Qak A02;
    public String A03;

    /* JADX WARN: Removed duplicated region for block: B:57:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String A00(InterfaceC22331Ajs interfaceC22331Ajs, C53771Qak c53771Qak) {
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        int i;
        int i2;
        boolean zBXU = interfaceC22331Ajs.BXU(126);
        int i3 = Build.VERSION.SDK_INT;
        boolean z4 = true;
        if (i3 < 34 ? false : (c53771Qak.A01 == 6 && c53771Qak.A02 == 7) ? Q6F.A00("video/av01", 2, 512, true, false) : Q6F.A00("video/av01", 1, 512, true, zBXU)) {
            z = interfaceC22331Ajs.BXU(AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS);
        }
        boolean zBXU2 = interfaceC22331Ajs.BXU(123);
        boolean z5 = false;
        if (i3 < 29) {
            z4 = false;
        } else {
            boolean zEquals = "mediatek".equals(new C0GE().A01);
            if (zEquals && interfaceC22331Ajs.BXU(129)) {
                z5 = true;
            }
            if (c53771Qak.A01 == 6 && c53771Qak.A02 == 7) {
                z2 = !zEquals;
                z3 = false;
                str = "video/hevc";
                i = 2;
                i2 = Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED;
            } else {
                z2 = !z5;
                z3 = !interfaceC22331Ajs.BXU(130);
                str = "video/hevc";
                i = 1;
                i2 = 1024;
            }
            if (Q6F.A00(str, i, i2, z2, z3)) {
                if (!zBXU2) {
                    C90R c90r = (C90R) interfaceC22331Ajs;
                    if (((c90r.AoS(24) == 0 && interfaceC22331Ajs.BXU(124)) ? (C18N.A00(AbstractC47563MkT.A01.getValue()) > interfaceC22331Ajs.AoS(28) ? 1 : (C18N.A00(AbstractC47563MkT.A01.getValue()) == interfaceC22331Ajs.AoS(28) ? 0 : -1)) : (c90r.AoS(24) > 100L ? 1 : (c90r.AoS(24) == 100L ? 0 : -1))) <= 0) {
                    }
                }
            }
        }
        return z ? "video/av01" : z4 ? "video/hevc" : "video/avc";
    }

    public static void A01(InterfaceC22331Ajs interfaceC22331Ajs, R76 r76, int i) {
        r76.A02 = new C53771Qak(new C53508QKt());
        r76.A00 = 1;
        String strAgc = interfaceC22331Ajs.Agc();
        if (strAgc != null && !strAgc.isEmpty()) {
            r76.A01.A08 = strAgc;
        }
        if (i != -1) {
            r76.A01.A03 = i;
        }
    }

    @Override // p000X.InterfaceC22014AeC
    public C8EM BLP() {
        return C8EM.VIDEO;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                R76 r76 = (R76) obj;
                if (!this.A02.equals(r76.A02) || this.A00 != r76.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC44814L6t.A03(this.A02, 0, false, Integer.valueOf(this.A00));
    }
}
