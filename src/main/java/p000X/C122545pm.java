package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.prefs.shared.FbSharedPreferences;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.5pm */
/* loaded from: classes4.dex */
public final class C122545pm {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;

    public static final EnumC122555pn A00(C122545pm c122545pm) {
        FbSharedPreferences fbSharedPreferencesA01 = A01(c122545pm);
        C28061Ce c28061Ce = C1DM.A7Y;
        boolean zAc7 = fbSharedPreferencesA01.Ac7(A02(c122545pm, c28061Ce), true);
        C48c c48cEdit = A01(c122545pm).edit();
        c48cEdit.Co4(A02(c122545pm, c28061Ce));
        c48cEdit.commit();
        EnumC122555pn enumC122555pn = zAc7 ? EnumC122555pn.A05 : EnumC122555pn.A04;
        c122545pm.A04(enumC122555pn);
        return enumC122555pn;
    }

    public static final FbSharedPreferences A01(C122545pm c122545pm) {
        return (FbSharedPreferences) c122545pm.A02.A00.get();
    }

    public static final C28061Ce A02(C122545pm c122545pm, C28061Ce c28061Ce) {
        return C28061Ce.A01.A03(c28061Ce, ((FbUserSessionImpl) c122545pm.A00).A02);
    }

    @NeverInline
    public final EnumC122555pn A03() {
        String strBGH = A01(this).BGH(A02(this, C1DM.A7Z));
        return strBGH == null ? A00(this) : EnumC122555pn.valueOf(strBGH);
    }

    public final void A04(EnumC122555pn enumC122555pn) {
        C24750yX.A0G(enumC122555pn, 0);
        C48c c48cEdit = A01(this).edit();
        c48cEdit.CkF(A02(this, C1DM.A7Z), enumC122555pn.name());
        c48cEdit.commit();
    }
}
