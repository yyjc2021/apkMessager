package p000X;

import android.view.View;
import com.facebook.messaging.montage.model.MontageBucket;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.montage.model.MontageUser;
import com.facebook.user.model.UserKey;

/* loaded from: classes7.dex */
public final class EII implements View.OnClickListener {
    public final /* synthetic */ EGJ A00;

    public EII(EGJ egj) {
        this.A00 = egj;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002d  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onClick(View view) {
        int i;
        MontageCard montageCard;
        MontageUser montageUser;
        UserKey userKey;
        FhG fhG;
        int iA05 = C0DX.A05(-1937636706);
        EGJ egj = this.A00;
        if (egj.A1j()) {
            egj.A1m.get();
            C1BN.A09();
            if (C18N.A1X(C1CO.A03(), 72341474196396997L)) {
                if (egj.A0c != null) {
                    ECG.A0V(egj).A00("toolbar_click_user_info");
                    MontageBucket montageBucket = egj.A0S;
                    if (((montageBucket != null && (userKey = montageBucket.A02) != null) || ((montageCard = egj.A0T) != null && (montageUser = montageCard.A08) != null && (userKey = montageUser.A01) != null)) && (fhG = egj.A0c) != null) {
                        fhG.A0B(userKey);
                    }
                }
                i = 2124791205;
            } else {
                i = 1199833699;
            }
        }
        C0DX.A0B(i, iA05);
    }
}
