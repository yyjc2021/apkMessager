package p000X;

import com.facebook.graphservice.interfaces.Tree;
import com.google.common.collect.ImmutableList;

/* loaded from: classes8.dex */
public final class I8V extends HT4 implements InterfaceC50614ObU, L0V, L0a, L0U, InterfaceC39441nf, L0N {
    public I8V(int i, int[] iArr) {
        super(i, iArr);
    }

    public static C64Z A00(I8V i8v) {
        String typeName;
        if (i8v == null || (typeName = i8v.getTypeName()) == null || !(i8v instanceof Tree) || !i8v.isValidGraphServicesJNIModel()) {
            return null;
        }
        return (C64Z) C58482jf.A00().newTreeBuilder(typeName, C64Z.class, 2050259240, i8v);
    }

    public static C64Z A01(String str) {
        return (C64Z) C58482jf.A00().newTreeBuilder(str, C64Z.class, 2050259240);
    }

    public static I8V A02(I8V i8v) {
        Tree result;
        if (i8v == null || !i8v.isValidGraphServicesJNIModel()) {
            C64Z c64zA00 = A00(i8v);
            if (c64zA00 == null) {
                return null;
            }
            result = c64zA00.getResult(I8V.class, 2050259240);
        } else {
            result = i8v.reinterpret(I8V.class, 2050259240);
        }
        return (I8V) result;
    }

    public /* bridge */ /* synthetic */ I8K A0w() {
        return (I8K) A0L(-1792605784, I8K.class, -552454147);
    }

    @Override // p000X.InterfaceC50614ObU
    public /* bridge */ /* synthetic */ C45909LmF AYn() {
        return (C45909LmF) A0L(-1413853096, C45909LmF.class, -1710392982);
    }

    @Override // p000X.L0U
    public ImmutableList AdN() {
        return A0c(-1237473350, C121885oW.class, 423528630);
    }

    @Override // p000X.L0a
    public /* bridge */ /* synthetic */ C38023I4q AfD() {
        return (C38023I4q) A0L(-1040194294, C38023I4q.class, 98323935);
    }

    @Override // p000X.L0V
    public /* bridge */ /* synthetic */ C38018I4l B4G() {
        return (C38018I4l) A0U(C38018I4l.class, -2080170556);
    }

    @Override // p000X.InterfaceC50614ObU
    public MJ7 BAP() {
        return (MJ7) A0h(MJ7.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1704809566);
    }

    @Override // p000X.InterfaceC50614ObU
    public /* bridge */ /* synthetic */ C45908LmE BAQ() {
        return (C45908LmE) A0L(1746691097, C45908LmE.class, -685673103);
    }

    @Override // p000X.L0a
    public /* bridge */ /* synthetic */ C38016I4j BAw() {
        return (C38016I4j) A0L(-1337026665, C38016I4j.class, -2077864540);
    }
}
