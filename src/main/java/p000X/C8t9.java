package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.8t9 */
/* loaded from: classes5.dex */
public final class C8t9 extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f554$t;
    public final boolean A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8t9(boolean z, int i) {
        super(1);
        this.f554$t = i;
        this.A00 = z;
    }

    public static boolean A00(Object obj, C8t9 c8t9) {
        C24750yX.A0G(obj, 0);
        return c8t9.A00;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        boolean z;
        switch (this.f554$t) {
            case 1:
            case 3:
                z = !this.A00;
                return Boolean.valueOf(z);
            case 2:
            case 4:
            case 5:
            default:
                z = this.A00;
                return Boolean.valueOf(z);
            case 6:
                InterfaceC186928qq interfaceC186928qq = (InterfaceC186928qq) obj;
                C24750yX.A0G(interfaceC186928qq, 0);
                C9U2 c9u2Aa7 = interfaceC186928qq.Aa7();
                C24750yX.A0K(c9u2Aa7, "null cannot be cast to non-null type com.facebook.rsys.audio.proxyimpl.AndroidAudioProxy");
                ((C9U0) c9u2Aa7).A02.A00.setMicrophoneMute(!this.A00);
                break;
            case 7:
                AbstractC165617oR.A0b(obj).Bo8(this.A00);
                break;
            case 8:
                AbstractC165617oR.A0b(obj).BqN(this.A00);
                break;
            case 9:
                AbstractC165617oR.A0b(obj).CBq(this.A00);
                break;
            case 10:
                AbstractC165617oR.A0b(obj).CBs(this.A00);
                break;
            case 11:
                C154997Lu c154997Lu = (C154997Lu) obj;
                c154997Lu.A00 = A00(c154997Lu, this);
                break;
            case 12:
                C27632Cyy c27632Cyy = (C27632Cyy) obj;
                AbstractC165637oT.A1C(c27632Cyy);
                c27632Cyy.A02().A0J(true);
                c27632Cyy.A02().A0K(this.A00);
                break;
            case 13:
                AnonymousClass813 anonymousClass813 = (AnonymousClass813) obj;
                anonymousClass813.A06 = A00(anonymousClass813, this);
                break;
            case 14:
                AnonymousClass813 anonymousClass8132 = (AnonymousClass813) obj;
                anonymousClass8132.A07 = A00(anonymousClass8132, this);
                break;
            case 15:
                AnonymousClass813 anonymousClass8133 = (AnonymousClass813) obj;
                anonymousClass8133.A08 = A00(anonymousClass8133, this);
                break;
            case 16:
                C25838CGg c25838CGg = (C25838CGg) obj;
                c25838CGg.A00 = A00(c25838CGg, this);
                break;
            case 17:
                C147636uZ c147636uZ = (C147636uZ) obj;
                c147636uZ.A00 = A00(c147636uZ, this);
                break;
            case 18:
                C25840CGi c25840CGi = (C25840CGi) obj;
                c25840CGi.A02 = A00(c25840CGi, this);
                break;
            case 19:
                AbstractC22425AlP abstractC22425AlP = (AbstractC22425AlP) obj;
                abstractC22425AlP.A07 = A00(abstractC22425AlP, this);
                break;
            case 20:
                AbstractC22425AlP abstractC22425AlP2 = (AbstractC22425AlP) obj;
                abstractC22425AlP2.A08 = A00(abstractC22425AlP2, this);
                break;
        }
        return C0Es.A00;
    }
}
