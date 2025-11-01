package p000X;

import android.app.Activity;
import android.content.Intent;
import java.io.Serializable;
import java.util.HashMap;

/* renamed from: X.Fhl, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33010Fhl {
    public static final HashMap A00(Activity activity) {
        Intent intent;
        if (activity == null || (intent = activity.getIntent()) == null || !intent.hasExtra("extra_original_bundle")) {
            return null;
        }
        Serializable serializableExtra = intent.getSerializableExtra("extra_original_bundle");
        C24750yX.A0K(serializableExtra, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.Any>");
        return (HashMap) serializableExtra;
    }
}
