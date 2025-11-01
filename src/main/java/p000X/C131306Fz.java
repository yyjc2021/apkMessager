package p000X;

/* renamed from: X.6Fz */
/* loaded from: classes4.dex */
public final class C131306Fz {
    public final C273418w A00 = C273518x.A00(65727);
    public final C273418w A01 = C273518x.A00(65750);

    public final C6G0 A00() {
        C6G0 c6g0;
        String className;
        if (C18960nH.A01.BYv(3) && (className = Thread.currentThread().getStackTrace()[4].getClassName()) != null) {
            C24750yX.A0C(className.substring(AbstractC18130li.A05(className, '.', className.length() - 1) + 1));
        }
        try {
            c6g0 = C6G0.A06;
            if (c6g0 == null) {
                return C6G1.A00();
            }
        } catch (AssertionError unused) {
            C0NH c0nh = (C0NH) this.A00.A00.get();
            C0Js c0Js = (C0Js) this.A01.A00.get();
            if (C6G0.A06 == null) {
                synchronized (C6G0.class) {
                    if (C6G0.A06 == null) {
                        if (c0nh == null || c0Js == null) {
                            throw new AssertionError("Please init with valid values");
                        }
                        C6G0.A06 = new C6G0(c0nh, c0Js);
                    }
                }
            }
            c6g0 = C6G0.A06;
            if (c6g0 == null) {
                C24750yX.A0F(c6g0);
            }
        }
        return c6g0;
    }
}
