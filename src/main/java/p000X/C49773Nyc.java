package p000X;

import com.facebook.auth.usersession.FbUserSession;
import org.json.JSONException;

/* renamed from: X.Nyc, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49773Nyc implements OYB {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ LT8 A01;

    public C49773Nyc(FbUserSession fbUserSession, LT8 lt8) {
        this.A01 = lt8;
        this.A00 = fbUserSession;
    }

    @Override // p000X.OYB
    public void C7P() {
        LT8 lt8 = this.A01;
        FbUserSession fbUserSession = lt8.A02;
        C0M4 c0m4 = lt8.A0r.A00;
        if (c0m4.get() == null || fbUserSession == null || !C18N.A1X(C1CO.A08(), 36325385985677649L)) {
            LT8.A07(lt8);
            return;
        }
        N11 n11 = (N11) c0m4.get();
        C47837Mp8 c47837Mp8 = new C47837Mp8(lt8);
        C45783Lk4 c45783Lk4 = n11.A06;
        if (c45783Lk4 != null && c45783Lk4.A0h(EnumC46630MIm.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1095358963) == EnumC46630MIm.YES) {
            LT8.A07(c47837Mp8.A00);
        }
        C45782Lk3 c45782Lk3 = n11.A05;
        if (c45782Lk3 != null) {
            EnumC46631MIn enumC46631MIn = EnumC46631MIn.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
            if (c45782Lk3.A0h(enumC46631MIn, -1403131719) != null && n11.A05.A0h(enumC46631MIn, -1403131719) == EnumC46631MIn.SHOW_NO_OVERLAY && !n11.A09) {
                n11.A03 = c47837Mp8;
                return;
            }
        }
        LT8.A07(c47837Mp8.A00);
    }

    @Override // p000X.OYB
    public void CcL(String str, String str2) {
        NQ6 nq6 = this.A01.A0F;
        if (nq6 != null) {
            nq6.A0M = str;
            nq6.A0N = str2;
        }
    }

    @Override // p000X.OYB
    public void DIc(int i) {
        LT8.A0F(this.A01, 11, i);
    }

    @Override // p000X.OYB
    public void onPermissionsGranted() throws JSONException {
        LT8 lt8 = this.A01;
        NQ6 nq6 = lt8.A0F;
        if (nq6 != null) {
            nq6.A0D.A0P = true;
            NQ6.A03(nq6);
        }
        N11 n11 = (N11) C273418w.A0D(lt8.A0r);
        FbUserSession fbUserSession = this.A00;
        MJ3 mj3 = n11.A01;
        if (mj3 == MJ3.PLATFORM) {
            n11.A01();
        } else if (mj3 == MJ3.SANDBOX_ONBOARDING) {
            N11.A00(fbUserSession, n11);
        }
        LT8.A05(lt8);
    }
}
