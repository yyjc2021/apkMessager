package p000X;

import android.os.Bundle;
import com.facebook.games.dmaconsent.optoutbottomsheet.FBGamingDMAOptoutSheetActivity;

/* loaded from: classes8.dex */
public final class KWJ implements Runnable {
    public static final String __redex_internal_original_name = "FBGamingDMAOptoutSheetActivity$updateChoiceListener$1$1$onProceedWithStandardFlow$1";
    public final /* synthetic */ Bundle A00;
    public final /* synthetic */ FBGamingDMAOptoutSheetActivity A01;
    public final /* synthetic */ C46797MQj A02;

    public KWJ(Bundle bundle, FBGamingDMAOptoutSheetActivity fBGamingDMAOptoutSheetActivity, C46797MQj c46797MQj) {
        this.A02 = c46797MQj;
        this.A01 = fBGamingDMAOptoutSheetActivity;
        this.A00 = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FBGamingDMAOptoutSheetActivity fBGamingDMAOptoutSheetActivity = this.A01;
        fBGamingDMAOptoutSheetActivity.A2g();
        fBGamingDMAOptoutSheetActivity.finish();
    }
}
