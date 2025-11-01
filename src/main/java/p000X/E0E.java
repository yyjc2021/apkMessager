package p000X;

import android.app.Application;
import androidx.lifecycle.ViewModelProvider;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public final class E0E extends C0RQ implements Function1 {
    public static final E0E A00 = new E0E();

    public E0E() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        AbstractC63202tV abstractC63202tV = (AbstractC63202tV) obj;
        C24750yX.A0G(abstractC63202tV, 0);
        ViewModelProvider.Factory factory = C23101Ax8.A02;
        Object objA00 = abstractC63202tV.A00(ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY);
        if (objA00 != null) {
            return new C23101Ax8((Application) objA00);
        }
        throw C18N.A0j();
    }
}
