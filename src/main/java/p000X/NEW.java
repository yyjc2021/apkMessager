package p000X;

import android.app.Activity;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashMap;

/* loaded from: classes9.dex */
public final class NEW {
    public static final NEW A00 = new NEW();
    public static final HashMap A01 = AnonymousClass001.A0w();

    @NeverInline
    public final synchronized Activity A00(String str) {
        C24750yX.A0G(str, 0);
        return (Activity) A01.get(str);
    }
}
