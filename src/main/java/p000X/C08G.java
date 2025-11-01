package p000X;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import android.window.OnBackInvokedCallback;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.08G, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C08G {
    public static final OnBackInvokedCallback A00(final Function0 function0, final Function0 function02, final Function1 function1, final Function1 function12) {
        return new OnBackAnimationCallback() { // from class: X.08H
            @Override // android.window.OnBackAnimationCallback
            public void onBackProgressed(BackEvent backEvent) {
                C24750yX.A0G(backEvent, 0);
                function12.invoke(new C0RH(backEvent));
            }

            @Override // android.window.OnBackAnimationCallback
            public void onBackStarted(BackEvent backEvent) {
                C24750yX.A0G(backEvent, 0);
                function1.invoke(new C0RH(backEvent));
            }

            @Override // android.window.OnBackAnimationCallback
            public void onBackCancelled() {
                function02.invoke();
            }

            @Override // android.window.OnBackInvokedCallback
            public void onBackInvoked() {
                function0.invoke();
            }
        };
    }
}
