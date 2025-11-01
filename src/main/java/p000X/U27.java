package p000X;

import com.facebook.privacy.e2ee.KeyPairVersion;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public final class U27 extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f3469$t;
    public final float A00;
    public final float A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U27(int i, float f, float f2) {
        super(1);
        this.f3469$t = i;
        this.A00 = f;
        this.A01 = f2;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.f3469$t) {
            case 0:
            case 1:
                throw AnonymousClass001.A0R("setName");
            case 2:
            case 3:
            case 4:
            default:
                C36443HSz c36443HSz = (C36443HSz) obj;
                C24750yX.A0G(c36443HSz, 0);
                c36443HSz.A04(AbstractC36841HeB.A00(this.A00), 3);
                c36443HSz.A04(AbstractC36841HeB.A00(this.A01), 4);
                return c36443HSz;
            case 5:
                UCD ucd = (UCD) obj;
                C24750yX.A0G(ucd, 0);
                UB7 ub7A00 = C58450TGl.A00(ucd);
                float fA04 = AbstractC56224RyX.A04(ucd.BEG(), KeyPairVersion.UINT32MAX);
                float fA01 = AbstractC36439HSu.A01(0L);
                float fIntBitsToFloat = Float.intBitsToFloat(0);
                TNO tno = new TNO(fA01 - fA04, fIntBitsToFloat - fA04, fA01 + fA04, fIntBitsToFloat + fA04);
                C58656TaT c58656TaT = new C58656TaT();
                float f = this.A00;
                float f2 = this.A01;
                try {
                    ub7A00.Ctj(tno, c58656TaT);
                    ucd.APe();
                    float fA042 = AbstractC56224RyX.A04(ucd.BEG(), KeyPairVersion.UINT32MAX);
                    long j = TVs.A04;
                    float fDFA = (fA042 / 2.0f) + ucd.DFA(f);
                    long jAeI = ucd.AeI();
                    if (f2 >= 0.0f) {
                        fA042 = -fA042;
                    }
                    ucd.APd(C56430S6d.A00, fDFA, 5, j, C58570TUn.A02(jAeI, AbstractC56226RyZ.A0R(fA042 + ucd.DFA(f2), 0.0f)));
                    ub7A00.CsS();
                    return C0Es.A00;
                } catch (Throwable th) {
                    ub7A00.CsS();
                    throw th;
                }
        }
    }
}
