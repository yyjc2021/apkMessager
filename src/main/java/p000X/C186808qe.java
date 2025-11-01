package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.8qe */
/* loaded from: classes5.dex */
public final class C186808qe extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f464$t;
    public final String A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C186808qe(String str, int i) {
        super(1);
        this.f464$t = i;
        this.A00 = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.f464$t) {
            case 0:
                InterfaceC22262Aii interfaceC22262Aii = (InterfaceC22262Aii) obj;
                C24750yX.A0G(interfaceC22262Aii, 0);
                interfaceC22262Aii.CYX(this.A00);
                break;
            case 1:
                C170907yP c170907yP = (C170907yP) obj;
                C24750yX.A0G(c170907yP, 0);
                c170907yP.A00 = this.A00;
                break;
            case 2:
                C170907yP c170907yP2 = (C170907yP) obj;
                C24750yX.A0G(c170907yP2, 0);
                c170907yP2.A01 = this.A00;
                break;
            case 3:
                AnonymousClass813 anonymousClass813 = (AnonymousClass813) obj;
                C24750yX.A0G(anonymousClass813, 0);
                anonymousClass813.A04 = this.A00;
                break;
            default:
                AnonymousClass813 anonymousClass8132 = (AnonymousClass813) obj;
                C24750yX.A0G(anonymousClass8132, 0);
                anonymousClass8132.A05 = this.A00;
                break;
        }
        return C0Es.A00;
    }
}
