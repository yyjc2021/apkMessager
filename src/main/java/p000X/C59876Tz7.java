package p000X;

import androidx.compose.foundation.CombinedClickableElement;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* renamed from: X.Tz7, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59876Tz7 implements Function3 {
    public final /* synthetic */ InterfaceC60043U5d A00;
    public final /* synthetic */ TGG A01;
    public final /* synthetic */ Function0 A02;
    public final /* synthetic */ Function0 A03;
    public final /* synthetic */ boolean A04;
    public final /* synthetic */ boolean A05 = true;

    public C59876Tz7(InterfaceC60043U5d interfaceC60043U5d, TGG tgg, Function0 function0, Function0 function02, boolean z) {
        this.A00 = interfaceC60043U5d;
        this.A04 = z;
        this.A01 = tgg;
        this.A02 = function0;
        this.A03 = function02;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        InterfaceC10960Sg interfaceC10960SgA0R = AbstractC56224RyX.A0R(obj2, obj3);
        interfaceC10960SgA0R.DCf(-1525724089);
        C11000Sk c11000Sk = (C11000Sk) interfaceC10960SgA0R;
        Object objA0G = C11000Sk.A0G(c11000Sk);
        if (objA0G == C10950Sf.A00) {
            objA0G = new C58601TYz();
            C11000Sk.A0n(c11000Sk, objA0G);
        }
        InterfaceC60160UBq interfaceC60160UBq = (InterfaceC60160UBq) objA0G;
        UCC uccDEr = TIY.A00(this.A00, interfaceC60160UBq, UCC.A00).DEr(new CombinedClickableElement(null, interfaceC60160UBq, this.A01, this.A02, this.A03, false, this.A04));
        C11000Sk.A0p(c11000Sk, false);
        return uccDEr;
    }
}
