package p000X;

import kotlin.jvm.functions.Function2;

/* renamed from: X.18K, reason: invalid class name */
/* loaded from: classes.dex */
public final class C18K implements C0RO, Function2 {

    /* renamed from: $t */
    public final int f86$t;

    public C18K(int i) {
        this.f86$t = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f86$t) {
            case 0:
                String str = (String) obj;
                C24750yX.A0I(str, obj2);
                return str.length() == 0 ? obj2.toString() : AnonymousClass001.A0Z(obj2, ", ", AnonymousClass001.A0n(str));
            case 1:
                InterfaceC09530Lf interfaceC09530Lf = (InterfaceC09530Lf) obj;
                C0LZ c0lz = (C0LZ) obj2;
                C24750yX.A0G(interfaceC09530Lf, 0);
                C24750yX.A0G(c0lz, 1);
                InterfaceC09530Lf interfaceC09530LfMinusKey = interfaceC09530Lf.minusKey(c0lz.getKey());
                C0AR c0ar = C0AR.A00;
                if (interfaceC09530LfMinusKey == c0ar) {
                    return c0lz;
                }
                C0AP c0ap = C17K.A00;
                C0LZ c0lz2 = interfaceC09530LfMinusKey.get(c0ap);
                if (c0lz2 == null) {
                    return new C0AS(c0lz, interfaceC09530LfMinusKey);
                }
                InterfaceC09530Lf interfaceC09530LfMinusKey2 = interfaceC09530LfMinusKey.minusKey(c0ap);
                return interfaceC09530LfMinusKey2 == c0ar ? new C0AS(c0lz2, c0lz) : new C0AS(c0lz2, new C0AS(c0lz, interfaceC09530LfMinusKey2));
            case 2:
                return Boolean.valueOf(C24750yX.areEqual(obj, obj2));
            default:
                return null;
        }
    }
}
