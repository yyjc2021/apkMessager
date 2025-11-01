package p000X;

import android.app.Activity;
import android.view.ViewTreeObserver;
import android.view.Window;
import com.facebook.common.dextricks.OdexSchemeArtXdex;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.4gm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C97164gm implements C45X {
    public final C0M4 A01 = C271818c.A00(65725);
    public final ViewTreeObserverOnPreDrawListenerC97174gn A00 = new ViewTreeObserverOnPreDrawListenerC97174gn();

    @Override // p000X.C45X
    public String BEC() {
        return "EnableAnrTimer";
    }

    @Override // p000X.C45X
    public void init() {
        int i;
        Window window;
        int iA03 = C0DX.A03(559931411);
        AbstractC93764aE.A0i();
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        if (mobileConfigUnsafeContext.Ac4(36313853998473080L)) {
            long j = OdexSchemeArtXdex.STATE_MIXED_ATTEMPTED;
            long jAxI = mobileConfigUnsafeContext.AxI(36595328975440617L);
            if (jAxI <= OdexSchemeArtXdex.STATE_MIXED_ATTEMPTED) {
                j = jAxI;
            }
            AnonymousClass001.A09().post(new RunnableC59699Tvl(mobileConfigUnsafeContext.AxI(36595328975506154L), (int) j, mobileConfigUnsafeContext.Ac4(36313853998669689L)));
            if (mobileConfigUnsafeContext.Ac4(36313853998866298L)) {
                Activity activityA0B = AbstractC93754aD.A0B(this.A01);
                if (activityA0B != null && (window = activityA0B.getWindow()) != null) {
                    ViewTreeObserver viewTreeObserver = window.getDecorView().getViewTreeObserver();
                    ViewTreeObserverOnPreDrawListenerC97174gn viewTreeObserverOnPreDrawListenerC97174gn = this.A00;
                    viewTreeObserver.removeOnPreDrawListener(viewTreeObserverOnPreDrawListenerC97174gn);
                    viewTreeObserver.addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC97174gn);
                }
                AnonymousClass001.A09().post(new RunnableC42956KSi(this));
            }
            i = -1171003337;
        } else {
            i = -1427194588;
        }
        C0DX.A09(i, iA03);
    }
}
