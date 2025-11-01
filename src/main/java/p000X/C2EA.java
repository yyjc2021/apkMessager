package p000X;

/* renamed from: X.2EA, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2EA {
    public final C4AP A00;
    public final C2EB A01;

    public C2EA(AnonymousClass456 anonymousClass456, C2AW c2aw) {
        C24750yX.A0G(c2aw, 2);
        C0CO.A01(Boolean.valueOf(c2aw.A00 > 0));
        C2BA c2baA00 = C2BA.A00();
        if (anonymousClass456 == null) {
            C24750yX.A08();
            throw C0RU.createAndThrow();
        }
        this.A01 = new C2EB(anonymousClass456, c2aw, c2baA00);
        this.A00 = new C4AP() { // from class: X.2u9
            @Override // p000X.C4AP
            public /* bridge */ /* synthetic */ void Cml(Object obj) {
                C24750yX.A0G(obj, 0);
                this.A00.A01.Cml(obj);
            }
        };
    }
}
