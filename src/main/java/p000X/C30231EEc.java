package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.EEc, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30231EEc {
    public final TET A00;
    public final C4M3 A01;
    public final ECW A02;
    public final EEX A03;

    public C30231EEc(String str) {
        C24750yX.A0G(str, 1);
        this.A02 = ECW.A00(this, 45);
        this.A00 = new TET();
        this.A01 = new C30272EGa(this, 2);
        this.A03 = new EEX(this, 20);
    }

    public static final C5EG A00(InterfaceC163557ke interfaceC163557ke, C30231EEc c30231EEc) {
        if (!(interfaceC163557ke instanceof AnonymousClass575)) {
            return null;
        }
        AnonymousClass575 anonymousClass575 = (AnonymousClass575) interfaceC163557ke;
        InterfaceC162267iS interfaceC162267iS = anonymousClass575.A01;
        if (!(interfaceC162267iS instanceof C5EG)) {
            return A00(anonymousClass575.A00, c30231EEc);
        }
        if (interfaceC162267iS != null) {
            return (C5EG) interfaceC162267iS;
        }
        C24750yX.A0K(interfaceC162267iS, "null cannot be cast to non-null type com.facebook.messaging.search.lists.item.tracking.SearchTrackingDecoration<DATA_MODEL of com.facebook.messaging.search.lists.item.tracking.TrackableListItemImpressionAccumulator, IMPRESSION_ITEM of com.facebook.messaging.search.lists.item.tracking.TrackableListItemImpressionAccumulator>");
        throw C0RU.createAndThrow();
    }

    public final ImmutableList A01(ImmutableList immutableList) {
        C24750yX.A0G(immutableList, 1);
        AnonymousClass033 anonymousClass033 = this.A00.A00;
        anonymousClass033.A01();
        if (anonymousClass033.A01() == 0) {
            return C18N.A0c();
        }
        ImmutableList immutableListA05 = AbstractC88604Ay.A01(immutableList).A04(this.A03).A03(this.A02).A05();
        immutableListA05.size();
        return immutableListA05;
    }
}
