package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.messaging.montage.model.MontageBucket;

/* loaded from: classes7.dex */
public final class EHM {
    public final /* synthetic */ EGJ A00;

    public EHM(EGJ egj) {
        this.A00 = egj;
    }

    public void A00() {
        EGJ egj = this.A00;
        if (C18N.A1X(C1CO.A05(egj.A0E), 2378184431871007627L) && egj.isAdded()) {
            Context context = egj.getContext();
            View view = egj.mView;
            if (context == null || view == null) {
                return;
            }
            AbstractC22359AkK.A0g(context).A03(view, AbstractC22354AkF.A0i(egj.A1Y), context.getText(2132033218));
        }
    }

    public void A01() {
        MontageBucket montageBucket;
        EGJ egj = this.A00;
        if (egj.A0V == null || (montageBucket = egj.A0S) == null) {
            return;
        }
        if (montageBucket.A00() > 1) {
            egj.A0V.A1R(egj.A0S.A01.A00);
            return;
        }
        FhG fhG = egj.A0c;
        if (fhG != null) {
            fhG.A03();
        }
    }
}
