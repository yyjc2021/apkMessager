package p000X;

/* renamed from: X.5U3, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5U3 extends C42841uO implements Runnable {
    public static final String __redex_internal_original_name = "TimeoutCoroutine";
    public final long A00;

    public C5U3(InterfaceC09350Kg interfaceC09350Kg, long j) {
        super(interfaceC09350Kg, interfaceC09350Kg.getContext());
        this.A00 = j;
    }

    @Override // p000X.AbstractC879847y
    public String A0H() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(AnonymousClass001.A0X(this));
        sbA0k.append("(timeMillis=");
        sbA0k.append(this.A00);
        return C18P.A0o(sbA0k);
    }

    @Override // java.lang.Runnable
    public void run() {
        long j = this.A00;
        AbstractC43451vZ.A04(((AbstractC63412tu) this).A00);
        A0T(new C77013hp(AbstractC10760Rg.A0X("Timed out waiting for ", j, " ms"), this));
    }
}
