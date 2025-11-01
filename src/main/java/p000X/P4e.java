package p000X;

import android.content.Context;
import android.os.Bundle;
import java.lang.ref.WeakReference;

/* loaded from: classes10.dex */
public abstract class P4e extends AbstractC39022Ieu {
    public static final String __redex_internal_original_name = "PermissionsFragment";
    public WeakReference A00;

    public final void A00(String str, String str2, String str3, String str4, String str5, String str6) {
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("IgSessionManager.SESSION_TOKEN_KEY", str);
        if (str2 != null) {
            bundleA0G.putString("challenge_id", str2);
        }
        if (str3 != null) {
            bundleA0G.putString("challenge_use_case", str3);
        }
        if (str4 != null) {
            bundleA0G.putString("av_session_id", str4);
        }
        if (str5 != null) {
            bundleA0G.putString("flow_id", str5);
        }
        if (str6 != null) {
            bundleA0G.putString("product_surface", str6);
        }
        setArguments(bundleA0G);
    }

    @Override // p000X.AbstractC39022Ieu, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        C24750yX.A0G(context, 0);
        super.onAttach(context);
        if (context instanceof HOO) {
            this.A00 = AbstractC93734aB.A1C(context);
        }
    }
}
