package p000X;

/* renamed from: X.3TK, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3TK implements C48F {
    public C48F A00;
    public C1Qd A01;

    @Override // p000X.C48F
    public long BMa(InterfaceC09780Mr interfaceC09780Mr) {
        if (3 != this.A00.BMa(interfaceC09780Mr)) {
            return 0L;
        }
        String strAZB = interfaceC09780Mr.AZB(this.A01.A00);
        if (strAZB == null) {
            strAZB = "";
        }
        return "Forbidden".equals(strAZB) ? 1L : 0L;
    }

    @Override // p000X.C4I0
    public String getName() {
        return "is_action_id_fail_and_failure_throwable_forbidden";
    }
}
