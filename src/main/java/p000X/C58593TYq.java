package p000X;

import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import kotlin.jvm.functions.Function2;

/* renamed from: X.TYq, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58593TYq implements InterfaceC60138UAd {
    public static final U9A A08 = C58632Ta5.A00(new C59839TyV(0), 21);
    public float A00;
    public final InterfaceC60167UBx A03;
    public final InterfaceC60167UBx A04 = new ParcelableSnapshotMutableIntState(0);
    public final InterfaceC60160UBq A02 = new C58601TYz();
    public InterfaceC60167UBx A01 = new ParcelableSnapshotMutableIntState(Integer.MAX_VALUE);
    public final InterfaceC60138UAd A05 = new C58592TYp(C59831TyN.A00(this, 4));
    public final U7V A07 = new S5R(null, C59819TyB.A00(this, 8));
    public final U7V A06 = new S5R(null, C59819TyB.A00(this, 9));

    public C58593TYq(int i) {
        this.A03 = new ParcelableSnapshotMutableIntState(i);
    }

    @Override // p000X.InterfaceC60138UAd
    public float AP0(float f) {
        return this.A05.AP0(f);
    }

    @Override // p000X.InterfaceC60138UAd
    public boolean Adp() {
        return AnonymousClass001.A1U(this.A06.getValue());
    }

    @Override // p000X.InterfaceC60138UAd
    public boolean Adq() {
        return AnonymousClass001.A1U(this.A07.getValue());
    }

    @Override // p000X.InterfaceC60138UAd
    public boolean Bax() {
        return this.A05.Bax();
    }

    @Override // p000X.InterfaceC60138UAd
    public Object Cu8(EnumC39729Ity enumC39729Ity, InterfaceC09350Kg interfaceC09350Kg, Function2 function2) {
        Object objCu8 = this.A05.Cu8(enumC39729Ity, interfaceC09350Kg, function2);
        return objCu8 != C0AY.A02 ? C0Es.A00 : objCu8;
    }
}
