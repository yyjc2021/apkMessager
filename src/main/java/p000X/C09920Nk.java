package p000X;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* renamed from: X.0Nk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C09920Nk extends ViewModel {
    public static final ViewModelProvider.Factory A02 = new ViewModelProvider.Factory() { // from class: X.0Nl
        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public /* synthetic */ ViewModel create(InterfaceC09800Mt interfaceC09800Mt, AbstractC63202tV abstractC63202tV) {
            return ViewModelProvider.Factory.CC.$default$create(this, interfaceC09800Mt, abstractC63202tV);
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public ViewModel create(Class cls) {
            return new C09920Nk();
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public /* synthetic */ ViewModel create(Class cls, AbstractC63202tV abstractC63202tV) {
            return ViewModelProvider.Factory.CC.$default$create(this, cls, abstractC63202tV);
        }
    };
    public C0AF A00 = new C0AF();
    public boolean A01 = false;

    public C0YQ A01() {
        return (C0YQ) AbstractC07690Bw.A00(this.A00, 0);
    }

    public void A02() {
        this.A01 = false;
    }

    public void A04() {
        this.A01 = true;
    }

    public void A05(C0YQ c0yq) {
        this.A00.A08(0, c0yq);
    }

    public static C09920Nk A00(ViewModelStore viewModelStore) {
        return (C09920Nk) new ViewModelProvider(viewModelStore, A02).get(C09920Nk.class);
    }

    public void A03() {
        C0AF c0af = this.A00;
        int iA00 = c0af.A00();
        for (int i = 0; i < iA00; i++) {
            ((C0YQ) c0af.A05(i)).A01();
        }
    }

    public void A06(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        C0AF c0af = this.A00;
        if (c0af.A00() > 0) {
            printWriter.print(str);
            printWriter.println("Loaders:");
            String strA0Z = AbstractC10760Rg.A0Z(str, "    ");
            for (int i = 0; i < c0af.A00(); i++) {
                C0YQ c0yq = (C0YQ) c0af.A05(i);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(c0af.A02(i));
                printWriter.print(": ");
                printWriter.println(c0yq.toString());
                c0yq.A03(strA0Z, fileDescriptor, printWriter, strArr);
            }
        }
    }

    public boolean A07() {
        return this.A01;
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        C0AF c0af = this.A00;
        int iA00 = c0af.A00();
        for (int i = 0; i < iA00; i++) {
            ((C0YQ) c0af.A05(i)).A00();
        }
        c0af.A06();
    }
}
