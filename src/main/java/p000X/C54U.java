package p000X;

import android.net.Uri;
import com.facebook.common.callercontext.CallerContext;

/* renamed from: X.54U */
/* loaded from: classes4.dex */
public final class C54U {
    public static final C54V A03 = new C54V();
    public final C0M4 A01 = C273518x.A00(16518);
    public final C0M4 A00 = C273518x.A00(98397);
    public final C0M4 A02 = C273518x.A00(115173);

    public final boolean A00(Uri uri, CallerContext callerContext, C40150J2o c40150J2o, String str) {
        C40745JQo c40745JQo = (C40745JQo) this.A02.get();
        String strValueOf = String.valueOf(uri);
        String str2 = c40150J2o != null ? c40150J2o.A01 : null;
        C24750yX.A0G(strValueOf, 0);
        if (c40745JQo.A00 != 0) {
            AbstractC93744aC.A0O(c40745JQo.A01).flowMarkPoint(c40745JQo.A00, "load_image", AbstractC10760Rg.A13("placeholderStateFeatureTag = ", str2, ", dialtoneFeatureTag = ", str, ", imageUri = ", strValueOf));
        }
        if (c40150J2o == null) {
            return false;
        }
        C0M4 c0m4 = this.A00;
        return AbstractC93734aB.A0S(c0m4).A0X(uri, callerContext, c40150J2o) || AbstractC93734aB.A0S(c0m4).A0W(uri, callerContext) || AbstractC93734aB.A0S(c0m4).A0Y(uri, callerContext, str) || AbstractC93734aB.A0t(((C41801sJ) AbstractC93734aB.A0S(c0m4)).A0B).A06("rewrite_all_photos");
    }
}
