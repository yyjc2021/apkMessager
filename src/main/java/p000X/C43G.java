package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.http.interfaces.RequestPriority;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.collect.ImmutableList;

/* renamed from: X.43G */
/* loaded from: classes3.dex */
public final class C43G implements C45X, CallerContextable {
    public static final String __redex_internal_original_name = "OnUpgradeGkRefresher";
    public final C0M4 A03 = new C271818c(65663);
    public final C0M4 A01 = new C271818c(131160);
    public final C0M4 A00 = new C271818c(32921);
    public final C0M4 A04 = new C271818c(32920);
    public final C0M4 A02 = new C271918d(32918);

    @Override // p000X.C45X
    public String BEC() {
        return __redex_internal_original_name;
    }

    @Override // p000X.C45X
    public void init() {
        int i;
        int iA03 = C0DX.A03(1877093467);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        if (((FbUserSessionImpl) C1BN.A06(interfaceC90234Iy)).A04) {
            i = 950680793;
        } else {
            C28051Cd c28051Cd = (C28051Cd) ((C43I) this.A02.get()).A01().A06(C43K.class.getName());
            C48c c48cEdit = ((FbSharedPreferences) this.A03.get()).edit();
            c48cEdit.CkB(c28051Cd, ((InterfaceC17960lN) this.A01.get()).now());
            c48cEdit.commit();
            C43L c43l = new C43L((C43K) this.A04.get());
            try {
                C43M c43m = (C43M) this.A00.get();
                CallerContext callerContextA06 = CallerContext.A06(C43G.class);
                ImmutableList immutableListM411of = ImmutableList.m411of((Object) c43l);
                C863740i c863740i = new C863740i();
                c863740i.A01 = RequestPriority.CAN_WAIT;
                c43m.A00(callerContextA06, c863740i, immutableListM411of, "onUpgradeGkRefresh");
            } catch (Exception e) {
                C18960nH.A06(C43G.class, "Failed to refresh Gks on app upgrade.", e);
            }
            i = -1572099170;
        }
        C0DX.A09(i, iA03);
    }
}
