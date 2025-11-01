package p000X;

/* renamed from: X.6IT */
/* loaded from: classes4.dex */
public final class C6IT extends C7c1 {
    public final EnumC105054wK A00;
    public final boolean A01;

    public C6IT(EnumC105054wK enumC105054wK, boolean z) {
        C24750yX.A0G(enumC105054wK, 2);
        this.A01 = z;
        this.A00 = enumC105054wK;
    }

    @Override // p000X.C7c1
    public String toString() {
        StringBuilder sbA0o = AnonymousClass001.A0o("VideoMuteChangeRequest: ");
        sbA0o.append(this.A01);
        AnonymousClass001.A1G(sbA0o);
        sbA0o.append(this.A00);
        return C24750yX.A03(sbA0o);
    }
}
