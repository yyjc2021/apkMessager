package p000X;

import androidx.compose.animation.core.Animatable$runAnimation$2;
import androidx.compose.runtime.MutableState;

/* loaded from: classes11.dex */
public final class TLL {
    public AbstractC57330SlU A00;
    public AbstractC57330SlU A01;
    public final C58620TZt A02;
    public final AbstractC57330SlU A03;
    public final AbstractC57330SlU A04;
    public final JPN A05;
    public final InterfaceC60042U5c A06;
    public final MutableState A07;
    public final MutableState A08;
    public final TYP A09;
    public final Object A0A;

    public TLL(InterfaceC60042U5c interfaceC60042U5c, Object obj, Object obj2) {
        this.A06 = interfaceC60042U5c;
        this.A0A = obj2;
        this.A02 = new C58620TZt(null, interfaceC60042U5c, obj, Long.MIN_VALUE, Long.MIN_VALUE, false);
        C58616TZp c58616TZp = C58616TZp.A00;
        this.A07 = AbstractC58634Ta7.A02(c58616TZp, false, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<T of androidx.compose.runtime.SnapshotStateKt__SnapshotMutationPolicyKt.structuralEqualityPolicy>");
        this.A08 = AbstractC58634Ta7.A02(c58616TZp, obj, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<T of androidx.compose.runtime.SnapshotStateKt__SnapshotMutationPolicyKt.structuralEqualityPolicy>");
        this.A05 = new JPN();
        this.A09 = new TYP(obj2, 1.0f, 1500.0f);
        AbstractC57330SlU abstractC57330SlU = this.A02.A02;
        AbstractC57330SlU abstractC57330SlU2 = abstractC57330SlU instanceof S40 ? T9X.A00 : abstractC57330SlU instanceof C56378S3x ? T9X.A02 : abstractC57330SlU instanceof C56379S3y ? T9X.A04 : T9X.A06;
        C24750yX.A0K(abstractC57330SlU2, "null cannot be cast to non-null type V of androidx.compose.animation.core.Animatable");
        this.A03 = abstractC57330SlU2;
        AbstractC57330SlU abstractC57330SlU3 = this.A02.A02;
        AbstractC57330SlU abstractC57330SlU4 = abstractC57330SlU3 instanceof S40 ? T9X.A01 : abstractC57330SlU3 instanceof C56378S3x ? T9X.A03 : abstractC57330SlU3 instanceof C56379S3y ? T9X.A05 : T9X.A07;
        C24750yX.A0K(abstractC57330SlU4, "null cannot be cast to non-null type V of androidx.compose.animation.core.Animatable");
        this.A04 = abstractC57330SlU4;
        this.A00 = abstractC57330SlU2;
        this.A01 = abstractC57330SlU4;
    }

    public static final Object A00(TLL tll, U7F u7f, Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg) {
        C58620TZt c58620TZt = tll.A02;
        Object value = c58620TZt.A05.getValue();
        InterfaceC60042U5c interfaceC60042U5c = tll.A06;
        TYE tye = new TYE(u7f, (AbstractC57330SlU) ((TYT) interfaceC60042U5c).A01.invoke(obj2), interfaceC60042U5c, value, obj);
        long j = c58620TZt.A01;
        return AbstractC42831uN.A00(interfaceC09350Kg, new C43337Kde(EnumC39728Itx.A02, tll.A05, new Animatable$runAnimation$2(tll, tye, obj2, null, null, j), null, 0));
    }
}
