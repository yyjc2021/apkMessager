package p000X;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.1g4 */
/* loaded from: classes2.dex */
public abstract class C1g4 {
    public static final FbUserSession A00(Bundle bundle, C19p c19p, InterfaceC90234Iy interfaceC90234Iy) {
        String strA0x;
        int i;
        C24750yX.A0G(c19p, 0);
        FbUserSession fbUserSessionA04 = c19p.A04(bundle);
        boolean z = fbUserSessionA04 == c19p.A02();
        FbUserSession fbUserSessionA01 = AbstractC35491g3.A01(interfaceC90234Iy);
        if (!C24750yX.areEqual(fbUserSessionA01, fbUserSessionA04)) {
            String str = ((FbUserSessionImpl) fbUserSessionA01).A02;
            String str2 = ((FbUserSessionImpl) fbUserSessionA04).A02;
            AbstractC056702i.A00();
            C1Ed c1EdA06 = C1CO.A06();
            if (z) {
                if (c1EdA06.Ac4(18302118369569975L)) {
                    strA0x = AbstractC10760Rg.A0x("Session without Bundle (Foreground) with userId: ", str2, " not matching VCM userId: ", str);
                    i = 817890790;
                    AbstractC77903je.A00(i, strA0x);
                }
            } else if (c1EdA06.Ac4(18302118369504438L)) {
                strA0x = AbstractC10760Rg.A0x("Session From Bundle with userId: ", str2, " not matching VCM userId: ", str);
                i = 817900915;
                AbstractC77903je.A00(i, strA0x);
            }
        }
        return fbUserSessionA01;
    }

    @NeverInline
    public static final FbUserSession A01(Fragment fragment, C19p c19p, InterfaceC90234Iy interfaceC90234Iy) {
        Intent intent;
        C24750yX.A0H(c19p, 0, interfaceC90234Iy);
        FragmentActivity activity = fragment.getActivity();
        return A00((activity == null || (intent = activity.getIntent()) == null) ? null : intent.getExtras(), c19p, interfaceC90234Iy);
    }
}
