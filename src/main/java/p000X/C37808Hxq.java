package p000X;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

/* renamed from: X.Hxq, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37808Hxq extends LWM {
    public final /* synthetic */ JXP A00;

    public C37808Hxq(JXP jxp) {
        this.A00 = jxp;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0041  */
    @Override // p000X.C46G
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Bo2(Activity activity, Intent intent, int i, int i2) {
        Integer num;
        JXP jxp = this.A00;
        if (jxp.A0B && i == 4975) {
            jxp.A0B = false;
            jxp.A03.get();
            if (GHI.A01) {
                if (i2 != -1) {
                    C0M4 c0m4 = jxp.A02;
                    Integer numA04 = ((C99214kJ) c0m4.get()).A04();
                    Integer num2 = C0RG.A0N;
                    if (numA04 != num2 && C99214kJ.A00((C99214kJ) c0m4.get(), C0RG.A0C, null, null, true) != num2) {
                        num = C0RG.A01;
                    }
                }
                num = C0RG.A00;
            } else if (i2 == -1) {
                num = C0RG.A00;
            }
            jxp.A0A = num;
        }
    }

    @Override // p000X.AbstractC36456HTr, p000X.C49N
    public void CLN(Bundle bundle) {
        JXP jxp = this.A00;
        boolean z = false;
        if (bundle != null && bundle.getBoolean("GooglePlayServicesLocationUpsellDialogController:waiting_for_dialog_result", false)) {
            z = true;
        }
        jxp.A0B = z;
    }

    @Override // p000X.HTe, p000X.C4GX
    public void CQZ(Activity activity) {
        C18N.A14(this.A00.A05).execute(new KRG(this));
    }

    @Override // p000X.AbstractC36456HTr, p000X.C49N
    public void onSaveInstanceState(Bundle bundle) {
        if (this.A00.A0B) {
            bundle.putBoolean("GooglePlayServicesLocationUpsellDialogController:waiting_for_dialog_result", true);
        }
    }
}
