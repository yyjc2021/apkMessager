package p000X;

import com.facebook.graphservice.interfaces.Tree;
import com.google.common.collect.ImmutableList;

/* renamed from: X.LmM, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C45914LmM extends HT4 implements InterfaceC50616ObW, InterfaceC39441nf {
    public C45914LmM(int i, int[] iArr) {
        super(i, iArr);
    }

    public static C64Z A00(C45914LmM c45914LmM) {
        String typeName;
        if (c45914LmM == null || (typeName = c45914LmM.getTypeName()) == null || !(c45914LmM instanceof Tree) || !c45914LmM.isValidGraphServicesJNIModel()) {
            return null;
        }
        return (C64Z) C58482jf.A00().newTreeBuilder(typeName, C64Z.class, -1445189448, c45914LmM);
    }

    @Override // p000X.InterfaceC50616ObW
    public /* bridge */ /* synthetic */ InterfaceC50590Ob6 Agu() {
        return (C45910LmG) A0L(-386955096, C45910LmG.class, -1173629842);
    }

    @Override // p000X.InterfaceC50616ObW
    public ImmutableList B7q() {
        return A0c(-1559577924, C45911LmH.class, -1595589671);
    }

    @Override // p000X.InterfaceC50616ObW
    public /* bridge */ /* synthetic */ InterfaceC50592Ob8 BBj() {
        return (C45912LmI) A0L(1601454640, C45912LmI.class, -599672447);
    }

    @Override // p000X.InterfaceC50616ObW
    public ImmutableList BHp() {
        return A0c(3552281, C45913LmJ.class, 1360499393);
    }
}
