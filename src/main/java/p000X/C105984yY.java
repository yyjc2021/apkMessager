package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.4yY */
/* loaded from: classes4.dex */
public final class C105984yY {
    public final FbSharedPreferences A00;
    public final C29051Hk A01;

    @NeverInline
    public C105984yY() {
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) C272118f.A01(65663);
        C29051Hk c29051Hk = (C29051Hk) C272118f.A01(131079);
        this.A00 = fbSharedPreferences;
        this.A01 = c29051Hk;
    }

    public static C28051Cd A00(C105984yY c105984yY) {
        return (C28051Cd) c105984yY.A01.A06(AbstractC28041Cc.A0B, "conditionalWorker/", true).A06("executed/");
    }

    public static C28051Cd A01(C105984yY c105984yY) {
        return (C28051Cd) c105984yY.A01.A06(AbstractC28041Cc.A0B, "conditionalWorker/", true).A06("failures/");
    }

    public void A02(InterfaceC93454Zf interfaceC93454Zf, long j) {
        C28051Cd c28051Cd = (C28051Cd) this.A01.A06(AbstractC28041Cc.A0B, "conditionalWorker/", true).A06(interfaceC93454Zf.getFriendlyName());
        C48c c48cEdit = this.A00.edit();
        c48cEdit.CkB(c28051Cd, j);
        c48cEdit.commit();
    }

    public boolean A03(InterfaceC93454Zf interfaceC93454Zf) {
        return this.A00.Ac7((C28051Cd) A00(this).A06(interfaceC93454Zf.getFriendlyName()), false);
    }
}
