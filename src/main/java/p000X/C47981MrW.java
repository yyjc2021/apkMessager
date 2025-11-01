package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import java.util.concurrent.ExecutorService;

/* renamed from: X.MrW, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C47981MrW {
    public C47378Mh9 A00;
    public ExecutorService A01;

    public static Activity A00(Context context, C47981MrW c47981MrW) {
        if (context == null || !(context instanceof ContextWrapper)) {
            return null;
        }
        return context instanceof Activity ? (Activity) context : A00(AbstractC36435HSq.A0R(context), c47981MrW);
    }
}
