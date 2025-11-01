package p000X;

import androidx.compose.runtime.MutableState;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Tb1 */
/* loaded from: classes11.dex */
public final class C58689Tb1 implements UC8, UC9, UC7 {
    public final MutableState A00;
    public final MutableState A01;
    public final UBY A02;

    public C58689Tb1(UBY uby) {
        this.A02 = uby;
        C58616TZp c58616TZp = C58616TZp.A00;
        this.A01 = AbstractC58634Ta7.A02(c58616TZp, uby, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<T of androidx.compose.runtime.SnapshotStateKt__SnapshotMutationPolicyKt.structuralEqualityPolicy>");
        this.A00 = AbstractC58634Ta7.A02(c58616TZp, uby, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<T of androidx.compose.runtime.SnapshotStateKt__SnapshotMutationPolicyKt.structuralEqualityPolicy>");
    }

    @Override // p000X.UCC
    public /* synthetic */ boolean A8A(Function1 function1) {
        return AbstractC165627oS.A1Z(this, function1);
    }

    @Override // p000X.UCC
    public /* synthetic */ Object AVB(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }

    @Override // p000X.UC8
    public InterfaceC60141UAh Bjt(UCI uci, UCG ucg, long j) {
        MutableState mutableState = this.A01;
        int iAvu = ((UBY) mutableState.getValue()).Avu(ucg, ucg.Avp());
        int iBKG = ((UBY) mutableState.getValue()).BKG(ucg);
        int iBB4 = ((UBY) mutableState.getValue()).BB4(ucg, ucg.Avp()) + iAvu;
        int iAcH = ((UBY) mutableState.getValue()).AcH(ucg) + iBKG;
        TUX tuxBju = uci.Bju(TVn.A07(j, -iBB4, -iAcH));
        return UCG.A00(ucg, new C59822TyE(tuxBju, iAvu, iBKG, 0), TVn.A02(j, tuxBju.A01 + iBB4), TVn.A01(j, tuxBju.A00 + iAcH));
    }

    @Override // p000X.UC9
    public void CFg(InterfaceC60091U7l interfaceC60091U7l) {
        UBY uby = (UBY) interfaceC60091U7l.AhW(AbstractC57743SuR.A00);
        UBY uby2 = this.A02;
        TZD tzd = new TZD();
        tzd.A01 = uby2;
        tzd.A00 = uby;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01.D60(tzd);
        this.A00.D60(new TZE(uby, uby2));
    }

    @Override // p000X.UCC
    public /* synthetic */ UCC DEr(UCC ucc) {
        return AbstractC57382SmM.A00(this, ucc);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C58689Tb1) {
            return C24750yX.areEqual(((C58689Tb1) obj).A02, this.A02);
        }
        return false;
    }

    public int hashCode() {
        return this.A02.hashCode();
    }
}
