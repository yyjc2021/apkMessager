package p000X;

import java.util.concurrent.CancellationException;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function1;

/* renamed from: X.3br */
/* loaded from: classes2.dex */
public final class C74783br extends AbstractC24390xg implements InterfaceC880948m {
    public static final C74783br A00 = new C74783br();

    public C74783br() {
        super(InterfaceC880948m.A00);
    }

    @Override // p000X.InterfaceC880948m
    @Deprecated(level = EnumC12680ac.A04, message = "NonCancellable can be used only as an argument for 'withContext', direct usages of its API are prohibited")
    public InterfaceC88414Aa AAS(AbstractC879847y abstractC879847y) {
        return C42481tm.A00;
    }

    @Override // p000X.InterfaceC880948m, p000X.C4CZ
    @Deprecated(level = EnumC12680ac.A04, message = "NonCancellable can be used only as an argument for 'withContext', direct usages of its API are prohibited")
    public void ADv(CancellationException cancellationException) {
    }

    @Override // p000X.InterfaceC880948m
    @Deprecated(level = EnumC12680ac.A04, message = "NonCancellable can be used only as an argument for 'withContext', direct usages of its API are prohibited")
    public CancellationException Adu() {
        throw AnonymousClass001.A0P("This job is always active");
    }

    @Override // p000X.InterfaceC880948m
    @Deprecated(level = EnumC12680ac.A04, message = "NonCancellable can be used only as an argument for 'withContext', direct usages of its API are prohibited")
    public InterfaceC76093eU BUu(Function1 function1) {
        return C42481tm.A00;
    }

    @Override // p000X.InterfaceC880948m
    @Deprecated(level = EnumC12680ac.A04, message = "NonCancellable can be used only as an argument for 'withContext', direct usages of its API are prohibited")
    public InterfaceC76093eU BUv(Function1 function1, boolean z, boolean z2) {
        return C42481tm.A00;
    }

    @Override // p000X.InterfaceC880948m
    public boolean BV1() {
        return true;
    }

    @Override // p000X.InterfaceC880948m
    public boolean BVw() {
        return false;
    }

    @Override // p000X.InterfaceC880948m
    @Deprecated(level = EnumC12680ac.A04, message = "NonCancellable can be used only as an argument for 'withContext', direct usages of its API are prohibited")
    public Object Bcs(InterfaceC09350Kg interfaceC09350Kg) {
        throw AnonymousClass001.A0q("This job is always active");
    }

    @Override // p000X.InterfaceC880948m
    public boolean isCancelled() {
        return false;
    }

    @Override // p000X.InterfaceC880948m
    @Deprecated(level = EnumC12680ac.A04, message = "NonCancellable can be used only as an argument for 'withContext', direct usages of its API are prohibited")
    public boolean start() {
        return false;
    }

    public String toString() {
        return "NonCancellable";
    }
}
