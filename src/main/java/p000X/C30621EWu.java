package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.checkpoint.CheckpointActivity;
import com.facebook.checkpoint.CheckpointMetadata;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;

/* renamed from: X.EWu */
/* loaded from: classes7.dex */
public final class C30621EWu extends L7A {
    public final C0M4 A00;

    public C30621EWu() {
        super(C271818c.A00(9), C271918d.A00(98523));
        this.A00 = C271818c.A00(65725);
    }

    @Override // p000X.L7A
    public /* bridge */ /* synthetic */ void A01(Context context, Intent intent, Object obj) {
        C0M4 c0m4;
        EFX efx = (EFX) obj;
        Activity activityA0C = ((C1GO) this.A00.get()).A0C();
        if (activityA0C != null) {
            String action = intent.getAction();
            if ("com.facebook.checkpoint.USER_IN_CHECKPOINT".equals(action)) {
                c0m4 = efx.A00;
                ((C34176GAx) c0m4.get()).A02 = true;
                C0M4 c0m42 = efx.A03;
                if (AbstractC93754aD.A1W(c0m42) && !((C4BJ) c0m42.get()).BZ1()) {
                    CheckpointMetadata checkpointMetadata = (CheckpointMetadata) intent.getParcelableExtra("arg_checkpoint_metadata");
                    ((C34187GBo) efx.A01.get()).A01(checkpointMetadata != null ? checkpointMetadata.A00 : ConstantsKt.CAMERA_ID_FRONT, false);
                    GSD gsd = (GSD) efx.A02.get();
                    Bundle extras = intent.getExtras();
                    C02M.A05("FbUriIntentHandler.handleUri", 588858303);
                    try {
                        gsd.A04(activityA0C, extras, "/checkpoint/block", null, true);
                        C02M.A00(235924627);
                        return;
                    } catch (Throwable th) {
                        C02M.A00(-579661457);
                        throw th;
                    }
                }
            } else {
                if (!"com.facebook.checkpoint.USER_IN_CHECKPOINT_NATIVE".equals(action)) {
                    return;
                }
                c0m4 = efx.A00;
                ((C34176GAx) c0m4.get()).A02 = true;
                C0M4 c0m43 = efx.A03;
                if (AbstractC93754aD.A1W(c0m43) && !((C4BJ) c0m43.get()).BZ1()) {
                    CheckpointMetadata checkpointMetadata2 = (CheckpointMetadata) intent.getParcelableExtra("arg_checkpoint_metadata");
                    ((C34187GBo) efx.A01.get()).A01(checkpointMetadata2 != null ? checkpointMetadata2.A00 : ConstantsKt.CAMERA_ID_FRONT, true);
                    Intent intentA0E = C18N.A0E(activityA0C, CheckpointActivity.class);
                    intentA0E.addFlags(268435456);
                    AbstractC10200Or.A09(activityA0C, intentA0E);
                    return;
                }
            }
            C34176GAx c34176GAx = (C34176GAx) c0m4.get();
            c34176GAx.A01 = null;
            c34176GAx.A02 = false;
        }
    }
}
