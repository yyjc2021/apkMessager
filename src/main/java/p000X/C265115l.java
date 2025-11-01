package p000X;

/* renamed from: X.15l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C265115l implements InterfaceC258412u {
    public C265015k A00;

    @Override // p000X.InterfaceC258412u
    public int Aar() {
        int iMax;
        C265015k c265015k = this.A00;
        synchronized (c265015k) {
            int iA02 = AnonymousClass001.A02(C265015k.A05.get(c265015k.A03.get()));
            iMax = iA02 <= 900 ? Math.max(iA02, 60) : 900;
        }
        return iMax;
    }

    @Override // p000X.InterfaceC258412u
    public int ApR() {
        return 60;
    }

    @Override // p000X.InterfaceC258412u
    public int B5h() {
        return 60;
    }
}
