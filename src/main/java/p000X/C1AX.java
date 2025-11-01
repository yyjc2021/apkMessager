package p000X;

import com.facebook.inject.FbInjector;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.1AX */
/* loaded from: classes2.dex */
public final class C1AX {
    public final C0M4 A00 = new C271818c(16386);
    public final C0M4 A01;

    public C1AX() {
        this.A01 = new C271918d(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 16460);
    }

    @NeverInline
    public C1AL A00(EnumC275319x enumC275319x, String str) {
        C02M.A05("ExecutorFactory.createNonUserAwareScheduledExecutor", -575298801);
        try {
            C1AL c1alAKJ = ((InterfaceC89034De) this.A00.get()).AKJ(enumC275319x, str, 2);
            C02M.A00(287097384);
            return c1alAKJ;
        } catch (Throwable th) {
            C02M.A00(-551787570);
            throw th;
        }
    }

    public C1AL A01(EnumC275319x enumC275319x, String str) {
        C02M.A05("ExecutorFactory.createUserAwareScheduledExecutor", 91218550);
        try {
            C1AL c1alAKI = ((InterfaceC89034De) this.A00.get()).AKI((InterfaceC75573dH) this.A01.get(), enumC275319x, str, 2);
            C02M.A00(-319742055);
            return c1alAKI;
        } catch (Throwable th) {
            C02M.A00(1472809883);
            throw th;
        }
    }

    public C1AL A02(EnumC275319x enumC275319x, String str, int i) {
        C02M.A05("ExecutorFactory.createUserAwareExecutor", -63576761);
        try {
            C1AL c1alAKI = ((InterfaceC89034De) this.A00.get()).AKI((InterfaceC75573dH) this.A01.get(), enumC275319x, str, i);
            C02M.A00(191115352);
            return c1alAKI;
        } catch (Throwable th) {
            C02M.A00(-242217759);
            throw th;
        }
    }

    public C1JL A03(EnumC275319x enumC275319x, String str) {
        C02M.A05("ExecutorFactory.createSerialUserAwareExecutor", -1765303093);
        try {
            C1JL c1jlALn = ((InterfaceC89034De) this.A00.get()).ALn((InterfaceC75573dH) this.A01.get(), enumC275319x, str);
            C02M.A00(658936481);
            return c1jlALn;
        } catch (Throwable th) {
            C02M.A00(1439659557);
            throw th;
        }
    }

    public C52252Te A04(EnumC275319x enumC275319x, String str, int i) {
        C02M.A05("ExecutorFactory.createUserAwarePrioritizedExecutorService", -35355220);
        try {
            C52252Te c52252Te = new C52252Te(str, A02(enumC275319x, str, Integer.MAX_VALUE), i);
            C02M.A00(830402280);
            return c52252Te;
        } catch (Throwable th) {
            C02M.A00(904025159);
            throw th;
        }
    }
}
