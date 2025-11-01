package p000X;

import android.app.Activity;
import android.content.Context;
import redex.C$StoreFenceHelper;

/* renamed from: X.Tkm, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59243Tkm implements OXq {
    public final C273418w A00 = C273518x.A00(132540);
    public final C47391MhM A01;
    public final C47392MhN A02;
    public final C59242Tkl A03;

    public C59243Tkm() {
        C47391MhM c47391MhM = (C47391MhM) AbstractC272018e.A05(132549);
        this.A01 = c47391MhM;
        C47392MhN c47392MhN = (C47392MhN) AbstractC272018e.A05(132550);
        this.A02 = c47392MhN;
        TC5 tc5 = new TC5();
        C57682StH c57682StH = (C57682StH) C273418w.A0D(this.A00);
        C59242Tkl c59242Tkl = new C59242Tkl();
        c59242Tkl.A02 = tc5;
        c59242Tkl.A03 = c57682StH;
        c59242Tkl.A01 = c47392MhN;
        c59242Tkl.A00 = c47391MhM;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03 = c59242Tkl;
    }

    @Override // p000X.OXq
    public void A5v(Context context, NFD nfd) {
        C24750yX.A0G(context, 1);
        this.A03.A5v(context, nfd);
    }

    @Override // p000X.OXq
    public Activity AU1(Context context) {
        C24750yX.A0G(context, 0);
        return (Activity) AnonymousClass039.A00(context, Activity.class);
    }

    @Override // p000X.OXq
    public TC5 B2C() {
        TC5 tc5 = this.A03.A02;
        C24750yX.A0C(tc5);
        return tc5;
    }
}
