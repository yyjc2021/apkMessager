package p000X;

import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.Ih8, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39136Ih8 extends AbstractC1521779z {
    public final /* synthetic */ C41681s6 A00;
    public final /* synthetic */ C45441zC A01;
    public final /* synthetic */ AtomicBoolean A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C39136Ih8(C41681s6 c41681s6, C45441zC c45441zC, AtomicBoolean atomicBoolean) {
        super(false);
        this.A02 = atomicBoolean;
        this.A01 = c45441zC;
        this.A00 = c41681s6;
    }

    @Override // p000X.HVH
    public Class A05() {
        return C133606Pl.class;
    }

    @Override // p000X.HVH
    public /* bridge */ /* synthetic */ void A06(InterfaceC21871Abq interfaceC21871Abq) {
        if (this.A02.get() || C18N.A00(this.A01.A00) != 1.0f) {
            return;
        }
        C41681s6 c41681s6 = this.A00;
        if (c41681s6.A02 != null) {
            c41681s6.A0S(AbstractC22352AkD.A0U(C18N.A1Z(), 2), "updateState:CoverImagePluginVitoComponent.forceCoverImageDismiss");
        }
    }

    public C39136Ih8() {
        super(false);
    }
}
