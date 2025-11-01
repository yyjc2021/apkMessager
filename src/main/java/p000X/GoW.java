package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.messaging.omnipicker.OmnipickerActivity;
import com.facebook.messaging.omnipicker.OmnipickerMultiSelectActivity;
import com.facebook.messaging.omnipicker.datamodel.M4OmnipickerParam;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class GoW implements HRX {
    @Override // p000X.HRX
    public Intent B3A(Context context, M4OmnipickerParam m4OmnipickerParam, ImmutableList immutableList) {
        FLD fld = m4OmnipickerParam.A01;
        if (fld == FLD.A03) {
            Intent intentA0E = C18N.A0E(context, OmnipickerActivity.class);
            intentA0E.putExtra("prepicked_users", immutableList);
            intentA0E.putExtra("entry_point", fld);
            return intentA0E;
        }
        Intent intentA0E2 = C18N.A0E(context, OmnipickerMultiSelectActivity.class);
        intentA0E2.putExtra("prepicked_users", immutableList);
        intentA0E2.putExtra("omnipicker_param", m4OmnipickerParam);
        return intentA0E2;
    }
}
