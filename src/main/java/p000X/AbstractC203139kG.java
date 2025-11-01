package p000X;

import android.os.Handler;
import kotlin.jvm.functions.Function0;

/* renamed from: X.9kG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC203139kG {
    public static final void A00(Handler handler, Function0 function0) {
        C24750yX.A0G(handler, 0);
        if (AbstractC165637oT.A1W(handler.getLooper())) {
            function0.invoke();
        } else {
            handler.post(new AQT(function0));
        }
    }
}
