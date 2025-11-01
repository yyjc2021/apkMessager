package p000X;

import android.app.Activity;
import android.view.Window;
import com.facebook.base.activity.FbFragmentActivity;

/* renamed from: X.Hcb */
/* loaded from: classes8.dex */
public final class C36747Hcb extends AbstractC36456HTr {

    /* renamed from: $t */
    public final int f2172$t;
    public final Object A00;
    public final Object A01;

    public C36747Hcb(Object obj, Object obj2, int i) {
        this.f2172$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // p000X.HTe, p000X.C4GX
    public void C03(Activity activity) {
        if (1 - this.f2172$t == 0) {
            ((FbFragmentActivity) this.A00).Co8(this);
        }
    }

    @Override // p000X.HTe, p000X.C4GX
    public void CVj(Activity activity) {
        if (this.f2172$t == 0) {
            C36453HTn c36453HTn = (C36453HTn) this.A00;
            Window window = activity.getWindow();
            if (window == null) {
                AnonymousClass066.A00(window);
                throw C0RU.createAndThrow();
            }
            C36453HTn.A00(window, c36453HTn);
            ((C35301fk) c36453HTn.A01.get()).A00((C4KZ) this.A01);
        }
    }

    @Override // p000X.HTe, p000X.C4GX
    public void CWu(Activity activity) {
        if (this.f2172$t == 0) {
            ((C35301fk) ((C36453HTn) this.A00).A01.get()).A01((C4KZ) this.A01);
        }
    }
}
