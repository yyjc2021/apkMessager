package p000X;

/* renamed from: X.1BT */
/* loaded from: classes2.dex */
public final class C1BT implements InterfaceC75573dH {
    public InterfaceC76673fl A00;

    @Override // p000X.InterfaceC75573dH
    public Runnable CRF(Runnable runnable) {
        C02M.A05("ExecutorsUserScopeExecutorNotify.onRunnableAdded", 1287255588);
        try {
            C1C0 c1c0 = (C1C0) AbstractC272018e.A08(null, this.A00, 67033);
            C1C1 c1c1A00 = c1c0.A00();
            if (c1c1A00.A00.get("ViewerContext") == null) {
                C02M.A00(-1234676705);
                return runnable;
            }
            RunnableC74033aR runnableC74033aR = new RunnableC74033aR(this, c1c1A00, c1c0, runnable);
            C02M.A00(475901953);
            return runnableC74033aR;
        } catch (Throwable th) {
            C02M.A00(-884837387);
            throw th;
        }
    }
}
