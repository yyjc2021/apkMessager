package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.sync.SyncInitializer;
import java.util.Collection;

/* renamed from: X.4fj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C96584fj extends AbstractC70923Ob implements C4GU {
    public final /* synthetic */ SyncInitializer A00;

    public C96584fj(SyncInitializer syncInitializer) {
        this.A00 = syncInitializer;
    }

    public static void A00(EnumC96604fl enumC96604fl, C96584fj c96584fj, String str, Collection collection) {
        FbUserSession fbUserSessionA06 = C1BN.A06(C18Q.A09());
        SyncInitializer syncInitializer = c96584fj.A00;
        ((C26R) syncInitializer.A04.get()).A00.A01();
        SyncInitializer.A00(fbUserSessionA06, enumC96604fl, syncInitializer, str, collection);
    }

    @Override // p000X.AbstractC70923Ob
    public void A01(C1A9 c1a9, int i) {
        A00(EnumC96604fl.GATEKEEPER_CHANGED, this, "onGatekeeperChange", this.A00.A08.AWR(Integer.valueOf(i)));
    }

    @Override // p000X.C4GU
    public void onSharedPreferenceChanged(FbSharedPreferences fbSharedPreferences, C28051Cd c28051Cd) {
        A00(EnumC96604fl.PREFKEY_CHANGED, this, "onSharedPreferenceChanged", this.A00.A09.AWR(c28051Cd));
    }
}
