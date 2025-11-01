package p000X;

import android.content.Context;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes7.dex */
public final class Gm4 implements HP9 {

    /* renamed from: $t */
    public final int f1868$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    public Gm4(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.f1868$t = i;
        this.A04 = obj4;
        this.A00 = obj3;
        this.A03 = obj;
        this.A01 = obj5;
        this.A02 = obj2;
    }

    @Override // p000X.HP9
    public void C4R() {
        int i = this.f1868$t;
        C41681s6 c41681s6 = (C41681s6) this.A00;
        C1GB c1gb = c41681s6.A02;
        if (i != 0) {
            if (c1gb != null) {
                c41681s6.A0S(new C52122Sr(C18N.A1Z(), 4), "updateState:MeetingPlanComponent.hideLoadingSpinner");
            }
            C273418w.A0G((C273418w) this.A02);
        } else if (c1gb != null) {
            c41681s6.A0S(new C52122Sr(C18N.A1Z(), 4), "updateState:MeetingPlanComponent.hideLoadingSpinner");
        }
        MigColorScheme migColorScheme = (MigColorScheme) this.A01;
        Context contextA00 = C41681s6.A00(c41681s6);
        C24750yX.A0I(contextA00, migColorScheme);
        C23061AwO c23061AwO = new C23061AwO(contextA00, migColorScheme);
        c23061AwO.A0P(c41681s6.A0P(2132025459));
        c23061AwO.A0J(c41681s6.A0P(2132025458));
        c23061AwO.A0G(null, c41681s6.A0P(2132025457));
        AbstractC22355AkG.A17(c23061AwO);
    }

    @Override // p000X.HP9
    public void onSuccess() {
        ((C33802Fvx) this.A04).A00.onBackPressed();
    }
}
