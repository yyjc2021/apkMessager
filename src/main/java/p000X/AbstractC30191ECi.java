package p000X;

import android.content.Intent;
import android.os.BadParcelableException;
import dalvik.annotation.optimization.NeverInline;
import java.io.Serializable;

/* renamed from: X.ECi, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC30191ECi {
    @NeverInline
    public static final EnumC83273tb A00(Intent intent) {
        if (!intent.hasExtra("notification_type")) {
            return null;
        }
        try {
            Serializable serializableExtra = intent.getSerializableExtra("notification_type");
            if (serializableExtra instanceof EnumC83273tb) {
                return (EnumC83273tb) serializableExtra;
            }
            return null;
        } catch (BadParcelableException unused) {
            return null;
        }
    }
}
