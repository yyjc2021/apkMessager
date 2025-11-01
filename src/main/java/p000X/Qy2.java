package p000X;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import java.util.Arrays;
import kotlin.jvm.functions.Function1;

/* loaded from: classes10.dex */
public final class Qy2 implements ViewModelProvider.Factory {
    public C52422Pn3[] A00;

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(Class cls) {
        throw AnonymousClass001.A0q(AbstractC22351AkC.A00(47));
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(InterfaceC09800Mt interfaceC09800Mt, AbstractC63202tV abstractC63202tV) {
        return ViewModelProvider.Factory.CC.$default$create(this, interfaceC09800Mt, abstractC63202tV);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(Class cls, AbstractC63202tV abstractC63202tV) {
        ViewModel viewModel;
        C24750yX.A0I(cls, abstractC63202tV);
        C08O c08oA1G = AbstractC93734aB.A1G(cls);
        C52422Pn3[] c52422Pn3Arr = this.A00;
        C52422Pn3[] c52422Pn3Arr2 = (C52422Pn3[]) Arrays.copyOf(c52422Pn3Arr, c52422Pn3Arr.length);
        C24750yX.A0G(c52422Pn3Arr2, 2);
        int length = c52422Pn3Arr2.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            C52422Pn3 c52422Pn3 = c52422Pn3Arr2[i];
            if (C24750yX.areEqual(c52422Pn3.A01, c08oA1G)) {
                Function1 function1 = c52422Pn3.A00;
                if (function1 != null && (viewModel = (ViewModel) function1.invoke(abstractC63202tV)) != null) {
                    return viewModel;
                }
            } else {
                i++;
            }
        }
        throw AbstractC10760Rg.A04("No initializer set for given class ", AbstractC069208n.A00(c08oA1G.A00));
    }
}
