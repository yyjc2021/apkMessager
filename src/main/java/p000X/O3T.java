package p000X;

import android.app.Activity;
import android.content.Intent;
import com.google.android.play.core.common.PlayCoreDialogWrapperActivity;
import com.google.android.play.core.review.ReviewInfo;
import com.google.android.play.core.review.zza;
import com.google.android.play.core.review.zzc;

/* loaded from: classes9.dex */
public final class O3T implements OVT {
    public final /* synthetic */ AnonymousClass994 A00;
    public final /* synthetic */ OSU A01;

    public O3T(AnonymousClass994 anonymousClass994, OSU osu) {
        this.A00 = anonymousClass994;
        this.A01 = osu;
    }

    @Override // p000X.OVT
    public final void BwU(AnonymousClass416 anonymousClass416) {
        AnonymousClass416 anonymousClass4162;
        C24750yX.A0G(anonymousClass416, 0);
        if (anonymousClass416.A0F()) {
            ReviewInfo reviewInfo = (ReviewInfo) anonymousClass416.A05();
            AnonymousClass994 anonymousClass994 = this.A00;
            Activity activityA1Q = anonymousClass994.A1Q();
            if (activityA1Q != null) {
                O3x o3x = (O3x) this.A01;
                zza zzaVar = (zza) reviewInfo;
                if (zzaVar.A01) {
                    anonymousClass4162 = new AnonymousClass416();
                    anonymousClass4162.A0D(null);
                } else {
                    Intent intentA0E = C18N.A0E(activityA1Q, PlayCoreDialogWrapperActivity.class);
                    intentA0E.putExtra("confirmation_intent", zzaVar.A00);
                    intentA0E.putExtra("window_flags", AbstractC22355AkG.A0B(activityA1Q).getWindowSystemUiVisibility());
                    AnonymousClass415 anonymousClass415 = new AnonymousClass415();
                    intentA0E.putExtra("result_receiver", new zzc(o3x.A00, anonymousClass415));
                    activityA1Q.startActivity(intentA0E);
                    anonymousClass4162 = anonymousClass415.A00;
                }
                C24750yX.A0C(anonymousClass4162);
                anonymousClass4162.A08(new O3U(anonymousClass994, 0));
            }
        }
    }
}
