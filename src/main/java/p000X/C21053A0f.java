package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.facebook.stash.core.FileStash;
import com.google.common.util.concurrent.SettableFuture;
import java.io.File;

/* renamed from: X.A0f, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21053A0f {
    public final Context A01 = C18N.A0D();
    public final C0K4 A00 = AnonymousClass016.A01(AYD.A00);

    public static final SettableFuture A00(C21053A0f c21053A0f, String str, int i) {
        SettableFuture settableFutureA0f = C18N.A0f();
        C0K4 c0k4 = c21053A0f.A00;
        File file = ((FileStash) c0k4.getValue()).getFile(str);
        if (file != null && file.length() > 0) {
            settableFutureA0f.set(Uri.fromFile(file));
            return settableFutureA0f;
        }
        File fileInsertFile = ((FileStash) c0k4.getValue()).insertFile(str);
        Drawable drawableA01 = AbstractC125515vV.A01(c21053A0f.A01.getDrawable(i));
        C24750yX.A0K(drawableA01, "null cannot be cast to non-null type com.facebook.fbui.drawable.NetworkDrawable");
        ((C2FW) drawableA01).A0C(new C37902Hzs(fileInsertFile, settableFutureA0f, 1));
        return settableFutureA0f;
    }
}
