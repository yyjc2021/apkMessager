package p000X;

import android.content.Intent;
import java.io.Serializable;
import java.util.ArrayList;

/* renamed from: X.D5l, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC27810D5l {
    public static Serializable A00(Intent intent) {
        return intent.getSerializableExtra("BlockTypeExtraKey", EnumC22700Aq0.class);
    }

    public static Object A01(Intent intent, Class cls, String str) {
        return intent.getParcelableExtra(str, cls);
    }

    public static ArrayList A02(Intent intent, Class cls, String str) {
        return intent.getParcelableArrayListExtra(str, cls);
    }
}
