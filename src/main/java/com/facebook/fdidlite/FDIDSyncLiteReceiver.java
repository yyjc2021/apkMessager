package com.facebook.fdidlite;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import java.io.IOException;
import java.util.HashMap;
import p000X.AbstractC22520tV;
import p000X.AbstractC23520vF;
import p000X.AbstractC23550vK;
import p000X.C061204t;
import p000X.C0NL;
import p000X.C24750yX;

/* loaded from: classes.dex */
public final class FDIDSyncLiteReceiver extends AbstractC22520tV {
    @Override // p000X.C0Mf
    public void A05(Context context, Intent intent, C0NL c0nl) throws IOException {
        String creatorPackage;
        long jLongValue;
        C24750yX.A0H(context, 0, c0nl);
        Bundle resultExtras = c0nl.getResultExtras(true);
        C061204t c061204t = AbstractC23520vF.A00;
        C24750yX.A0G(resultExtras, 1);
        PendingIntent pendingIntent = (PendingIntent) resultExtras.getParcelable("auth");
        if (pendingIntent == null || (creatorPackage = pendingIntent.getCreatorPackage()) == null || !AbstractC23520vF.A01(context, creatorPackage)) {
            return;
        }
        HashMap mapA00 = AbstractC23550vK.A00(context);
        String str = (String) mapA00.get("phone_id");
        if (mapA00.get("phone_id_ts") == null) {
            jLongValue = 0;
        } else {
            Number number = (Number) mapA00.get("phone_id_ts");
            C24750yX.A0F(number);
            jLongValue = number.longValue();
        }
        String str2 = (String) mapA00.get("origin");
        Bundle bundle = new Bundle();
        bundle.putLong("timestamp", jLongValue);
        bundle.putString("origin", str2);
        if (str != null) {
            c0nl.setResult(-1, str, bundle);
        } else {
            c0nl.setResult(0, "FDIDSyncLiteReceiver", bundle);
        }
    }
}
