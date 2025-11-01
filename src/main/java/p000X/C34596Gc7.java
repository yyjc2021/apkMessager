package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.user.model.User;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Gc7, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34596Gc7 implements OT8 {

    /* renamed from: $t */
    public final int f1823$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    @NeverInline
    public C34596Gc7(int i, Object obj, Object obj2, Object obj3) {
        this.f1823$t = i;
        this.A00 = obj2;
        this.A02 = obj3;
        this.A01 = obj;
    }

    @Override // p000X.OT8
    public final void onDismiss() {
        switch (this.f1823$t) {
            case 0:
                InterfaceC44543KyP interfaceC44543KyP = (InterfaceC44543KyP) this.A02;
                if (interfaceC44543KyP != null) {
                    AbstractC36680HbT.A00((C36624HaZ) this.A01, C44871L9k.A01, interfaceC44543KyP);
                }
                ((AbstractC36523HXa) this.A00).A01().A01("bk.action.bloks.DismissBottomSheet");
                break;
            case 1:
                C0M4 c0m4 = ((C26768CjF) C273418w.A0D(((C27267Crf) this.A00).A01.A00)).A00.A00;
                FbSharedPreferences fbSharedPreferencesA0R = C18N.A0R(c0m4);
                User userA0Y = C18P.A0Y();
                C28081Cg c28081Cg = C28061Ce.A01;
                C28061Ce c28061Ce = C1DM.A6t;
                C28061Ce c28061CeA03 = c28081Cg.A03(c28061Ce, userA0Y.A17);
                int iA05 = C18N.A05(fbSharedPreferencesA0R, C28061Ce.A00(c28061CeA03, c28061CeA03));
                C48c c48cA0U = C18P.A0U(c0m4);
                C28061Ce c28061CeA032 = c28081Cg.A03(c28061Ce, C18P.A0Y().A17);
                C18O.A1H(c48cA0U, C28061Ce.A00(c28061CeA032, c28061CeA032), iA05);
                GET.A00("INTERSTITIAL_DISMISS");
                break;
        }
    }
}
