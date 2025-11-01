package p000X;

import java.util.ArrayList;
import java.util.List;

/* renamed from: X.Ng0 */
/* loaded from: classes9.dex */
public final class C49070Ng0 implements OTC {
    public final /* synthetic */ C49119Ngq A00;

    public C49070Ng0(C49119Ngq c49119Ngq) {
        this.A00 = c49119Ngq;
    }

    @Override // p000X.OTC
    public void D1U(boolean z) {
        C49119Ngq c49119Ngq = this.A00;
        List list = c49119Ngq.A0D;
        if (list == null || list.isEmpty()) {
            return;
        }
        if (list.get(0) instanceof C49086NgH) {
            if (z) {
                return;
            }
            AnonymousClass001.A0v(list).remove(0);
        } else if (z) {
            ArrayList arrayListA0v = AnonymousClass001.A0v(list);
            C49086NgH c49086NgH = c49119Ngq.A03.A0D;
            C24750yX.A0K(c49086NgH, "null cannot be cast to non-null type com.facebook.browser.lite.bondi.features.base.IStaticAction");
            arrayListA0v.add(0, c49086NgH);
        }
    }
}
