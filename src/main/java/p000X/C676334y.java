package p000X;

/* renamed from: X.34y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C676334y extends AbstractC89684Gh implements C48F {
    @Override // p000X.C48F
    public long BMa(InterfaceC09780Mr interfaceC09780Mr) {
        try {
            String strAZB = interfaceC09780Mr.AZB(this.A00);
            if (strAZB != null) {
                if (Boolean.parseBoolean(strAZB)) {
                    return 1L;
                }
            }
        } catch (NullPointerException | NumberFormatException unused) {
        }
        return 0L;
    }
}
