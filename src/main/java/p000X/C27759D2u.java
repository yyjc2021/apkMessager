package p000X;

import android.net.Uri;
import com.mapbox.mapboxsdk.constants.MapboxConstants;

/* renamed from: X.D2u */
/* loaded from: classes6.dex */
public final class C27759D2u {
    public final C273418w A00 = AbstractC93734aB.A0W();
    public final C273418w A01 = C273518x.A00(16782);

    public static final Uri A00(C27759D2u c27759D2u, String str) {
        if (str == null) {
            return null;
        }
        return ((C51182Of) C273418w.A0D(c27759D2u.A01)).A03(new C53512a1(null, C18N.A0a(str), null, EnumC53502a0.USER_KEY, null, null, null, 0), MapboxConstants.ANIMATION_DURATION_SHORT, MapboxConstants.ANIMATION_DURATION_SHORT);
    }
}
