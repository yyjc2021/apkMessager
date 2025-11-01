package com.facebook.messaging.internalprefs.fxpf;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import java.util.Map;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165637oT;
import p000X.AbstractC22357AkI;
import p000X.AbstractC30035E5y;
import p000X.AnonymousClass001;
import p000X.C0A7;
import p000X.C0DX;
import p000X.C18N;
import p000X.C30034E5x;
import p000X.Kq6;
import p000X.Kq7;

/* loaded from: classes8.dex */
public final class DebugActivity extends FbFragmentActivity {
    public static final Map A00 = AbstractC165637oT.A0z("ThirdPartyOAuthDebugFragment", Kq7.class, C18N.A17("UnifiedLauncherDebugFragment", Kq6.class), C18N.A17(AbstractC30035E5y.__redex_internal_original_name, C30034E5x.class));

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        RuntimeException runtimeExceptionA0T;
        int i;
        int iA00 = C0DX.A00(-1406250282);
        super.onCreate(bundle);
        setContentView(C01932._name_removed__res_0x7f1e0420);
        String stringExtra = getIntent().getStringExtra("fragment_name");
        if (stringExtra != null) {
            Class cls = (Class) A00.get(stringExtra);
            if (cls != null) {
                C0A7 c0a7A0F = AbstractC22357AkI.A0F(this);
                c0a7A0F.A0O((Fragment) cls.newInstance(), R.id._name_removed__res_0x7f0b08f6);
                c0a7A0F.A06();
                C0DX.A07(139804147, iA00);
                return;
            }
            runtimeExceptionA0T = AbstractC10760Rg.A06("Unknown fragment name: ", stringExtra);
            i = -865381512;
        } else {
            runtimeExceptionA0T = AnonymousClass001.A0T("No fragment name provided");
            i = -379561665;
        }
        C0DX.A07(i, iA00);
        throw runtimeExceptionA0T;
    }
}
