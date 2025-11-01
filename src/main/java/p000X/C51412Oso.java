package p000X;

import androidx.lifecycle.ViewModel;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Oso, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51412Oso extends ViewModel {
    public WeakReference A00;

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        WeakReference weakReference = this.A00;
        if (weakReference == null) {
            C24750yX.A0O("completeTransition");
            throw C0RU.createAndThrow();
        }
        Function0 function0 = (Function0) weakReference.get();
        if (function0 != null) {
            function0.invoke();
        }
    }
}
