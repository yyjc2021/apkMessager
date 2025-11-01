package p000X;

import android.content.Intent;
import com.facebook.pushlite.model.PushInfraMetaData;
import java.util.UUID;

/* renamed from: X.4Hw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC90014Hw {
    public static final int A00(Intent intent) {
        String str = PushInfraMetaData.Companion.A01(intent).A0E;
        if (str != null) {
            return UUID.fromString(str).hashCode();
        }
        return 1;
    }
}
