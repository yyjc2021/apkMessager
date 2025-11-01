package p000X;

import androidx.compose.runtime.MutableState;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.TYp, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58592TYp implements InterfaceC60138UAd {
    public final MutableState A02;
    public final MutableState A03;
    public final MutableState A04;
    public final Function1 A05;
    public final U7M A01 = new C58589TYm(this);
    public final C27084Cob A00 = new C27084Cob();

    public C58592TYp(Function1 function1) {
        this.A05 = function1;
        Boolean boolA0g = C18N.A0g();
        C58616TZp c58616TZp = C58616TZp.A00;
        this.A04 = AbstractC58634Ta7.A02(c58616TZp, boolA0g, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<T of androidx.compose.runtime.SnapshotStateKt__SnapshotMutationPolicyKt.structuralEqualityPolicy>");
        this.A03 = AbstractC58634Ta7.A02(c58616TZp, boolA0g, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<T of androidx.compose.runtime.SnapshotStateKt__SnapshotMutationPolicyKt.structuralEqualityPolicy>");
        this.A02 = AbstractC58634Ta7.A02(c58616TZp, boolA0g, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<T of androidx.compose.runtime.SnapshotStateKt__SnapshotMutationPolicyKt.structuralEqualityPolicy>");
    }

    @Override // p000X.InterfaceC60138UAd
    public float AP0(float f) {
        return C18N.A00(this.A05.invoke(Float.valueOf(f)));
    }

    @Override // p000X.InterfaceC60138UAd
    public /* synthetic */ boolean Adp() {
        return true;
    }

    @Override // p000X.InterfaceC60138UAd
    public /* synthetic */ boolean Adq() {
        return true;
    }

    @Override // p000X.InterfaceC60138UAd
    public boolean Bax() {
        return MutableState.A02(this.A04);
    }

    @Override // p000X.InterfaceC60138UAd
    public Object Cu8(EnumC39729Ity enumC39729Ity, InterfaceC09350Kg interfaceC09350Kg, Function2 function2) {
        Object objA00 = AbstractC42831uN.A00(interfaceC09350Kg, new C22389Akp(this, enumC39729Ity, function2, (InterfaceC09350Kg) null, 3));
        return objA00 != C0AY.A02 ? C0Es.A00 : objA00;
    }
}
