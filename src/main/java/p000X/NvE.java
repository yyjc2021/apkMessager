package p000X;

import android.app.Activity;
import java.util.Collections;

/* loaded from: classes9.dex */
public final class NvE implements InterfaceC162697jC {

    /* renamed from: $t */
    public final int f2944$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public NvE(int i, Object obj, Object obj2, Object obj3) {
        this.f2944$t = i;
        this.A02 = obj2;
        this.A00 = obj;
        this.A01 = obj3;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00db  */
    @Override // p000X.InterfaceC162697jC
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void CU3(MI9 mi9) {
        if (this.f2944$t == 0) {
            C24750yX.A0G(mi9, 0);
            if (mi9 != MI9.A0P) {
                ((C47797MoQ) this.A00).A00.resumeWith(new BTR(MG3.A02, ""));
                return;
            }
            C104674vK c104674vK = (C104674vK) this.A02;
            NGU nguA03 = c104674vK.A03();
            if (nguA03 != null) {
                nguA03.A03(new C47948Mqz((C47797MoQ) this.A00, c104674vK), ((C194959Hk) this.A01).A01);
                return;
            }
            return;
        }
        C24750yX.A0G(mi9, 0);
        C104784vV c104784vV = (C104784vV) this.A02;
        if (!mi9.isError) {
            C1BN.A0A();
            if (C18N.A1X(C1CO.A08(), 36314262024626403L) || (C18N.A1X(C104494uz.A00(), 36314262024233182L) && ((AbstractC22714AqG) c104784vV).A00.A08.AW6().A01())) {
                Activity activityA07 = AbstractC44812L6r.A07(c104784vV.A00);
                if (activityA07 == null) {
                    activityA07 = (Activity) this.A00;
                }
                C104774vU c104774vU = c104784vV.A03;
                C24750yX.A0C(Collections.singletonList(MFj.A02));
                try {
                    NGU nguA032 = c104774vU.A03();
                    if (nguA032 == null || !nguA032.A01.A08()) {
                        throw AnonymousClass001.A0P("Billing client is not available or not ready");
                    }
                    if (activityA07 == null || activityA07.isFinishing() || activityA07.isDestroyed()) {
                        throw AnonymousClass001.A0P("Cannot launch in app messages - no Activity available");
                    }
                    c104774vU.A03();
                } catch (Exception e) {
                    e.getMessage();
                }
            }
        }
        if (mi9 == MI9.A0P) {
            if (c104784vV.A01.A03()) {
                boolean z = ((AbstractC22714AqG) c104784vV).A00.A08.AW6().A02();
                boolean zA1X = C18N.A1X(C104494uz.A00(), 36314262023774425L);
                if (z || zA1X) {
                    c104784vV.A04.A07((InterfaceC162697jC) this.A01);
                    return;
                }
            }
        }
        ((InterfaceC162697jC) this.A01).CU3(mi9);
    }
}
