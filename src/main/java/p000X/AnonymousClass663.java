package p000X;

/* renamed from: X.663 */
/* loaded from: classes4.dex */
public final class AnonymousClass663 implements C4FA {
    public static final AnonymousClass663 A00 = new AnonymousClass663();

    @Override // p000X.C4FA
    /* renamed from: BX5 */
    public boolean isEquivalentTo(C4FA c4fa) {
        C24750yX.A0G(c4fa, 1);
        return C2HV.A03(this, c4fa);
    }

    @Override // p000X.C4FA
    public C2HS Bdb(C2HH c2hh, long j) {
        long jA03 = C2HI.A03(j);
        if (jA03 != C2HK.A01) {
            return new C2HS(null, jA03);
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Expected exact SizeConstraints where minWidth==maxWidth and minHeight==maxHeight but got ");
        sbA0k.append((Object) C49502Gb.A04(j));
        throw AnonymousClass001.A0L(AnonymousClass001.A0g(sbA0k, '.'));
    }

    @Override // p000X.C4BZ
    public /* bridge */ /* synthetic */ boolean isEquivalentTo(Object obj) {
        C24750yX.A0G(obj, 1);
        return C2HV.A03(this, obj);
    }
}
