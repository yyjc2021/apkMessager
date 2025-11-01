package p000X;

import android.app.Activity;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.oxygen.preloads.integration.install.layout.OpenAppConfig;

/* renamed from: X.Ct1 */
/* loaded from: classes6.dex */
public final class C27342Ct1 {
    public int A00;
    public Activity A01;
    public LifecycleOwner A02;
    public FbUserSession A03;
    public OpenAppConfig A04;
    public C23105AxC A05;
    public boolean A06;

    public static final void A00(C27342Ct1 c27342Ct1) {
        c27342Ct1.A05.A01(new CDG(C0RG.A00, AbstractC93754aD.A0y("launchCounter", String.valueOf(c27342Ct1.A00), C18N.A17("isLaunched", String.valueOf(c27342Ct1.A06)))));
    }
}
