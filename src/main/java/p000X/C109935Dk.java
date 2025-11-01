package p000X;

/* renamed from: X.5Dk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C109935Dk implements InterfaceC162297iV {
    public int A00;
    public C29V A01;
    public C29T A02;
    public CharSequence A03;
    public CharSequence A04;
    public boolean A05;

    @Override // p000X.InterfaceC162297iV
    public boolean Bao(InterfaceC162297iV interfaceC162297iV) {
        if (!C24750yX.areEqual(AbstractC93754aD.A0i(interfaceC162297iV), C109935Dk.class)) {
            return false;
        }
        C24750yX.A0K(interfaceC162297iV, "null cannot be cast to non-null type com.facebook.messaging.search.lists.item.snippetlist.MessageWithDateSnippet");
        C109935Dk c109935Dk = (C109935Dk) interfaceC162297iV;
        return C24750yX.areEqual(this.A04, c109935Dk.A04) && C24750yX.areEqual(this.A03, c109935Dk.A03) && this.A00 == c109935Dk.A00;
    }
}
