package p000X;

import android.content.Context;
import java.io.IOException;

/* renamed from: X.07i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C066607i {
    public static Boolean A00;

    public static final synchronized boolean A00(Context context) {
        Boolean bool;
        C24750yX.A0G(context, 0);
        if (A00 == null) {
            try {
                A00 = false;
                context.getAssets().open("app_modules.json").close();
                A00 = true;
            } catch (IOException unused) {
            }
        }
        bool = A00;
        return bool != null ? bool.booleanValue() : false;
    }
}
