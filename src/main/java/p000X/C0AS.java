package p000X;

import java.io.Serializable;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.0AS */
/* loaded from: classes.dex */
public final class C0AS implements InterfaceC09530Lf, Serializable {
    public final C0LZ element;
    public final InterfaceC09530Lf left;

    public C0AS(C0LZ c0lz, InterfaceC09530Lf interfaceC09530Lf) {
        C24750yX.A0G(interfaceC09530Lf, 1);
        C24750yX.A0G(c0lz, 2);
        this.left = interfaceC09530Lf;
        this.element = c0lz;
    }

    private final Object writeReplace() {
        int i = 2;
        C0AS c0as = this;
        while (true) {
            InterfaceC09530Lf interfaceC09530Lf = c0as.left;
            if (!(interfaceC09530Lf instanceof C0AS) || (c0as = (C0AS) interfaceC09530Lf) == null) {
                break;
            }
            i++;
        }
        final InterfaceC09530Lf[] interfaceC09530LfArr = new InterfaceC09530Lf[i];
        final C0CN c0cn = new C0CN();
        fold(C0Es.A00, new Function2() { // from class: X.10G
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                InterfaceC09530Lf[] interfaceC09530LfArr2 = interfaceC09530LfArr;
                C0CN c0cn2 = c0cn;
                C24750yX.A0G(obj2, 3);
                int i2 = c0cn2.element;
                c0cn2.element = i2 + 1;
                interfaceC09530LfArr2[i2] = obj2;
                return C0Es.A00;
            }
        });
        if (c0cn.element != i) {
            throw AnonymousClass001.A0P("Check failed.");
        }
        C24490xu c24490xu = new C24490xu();
        c24490xu.elements = interfaceC09530LfArr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24490xu;
    }

    @Override // p000X.InterfaceC09530Lf
    public Object fold(Object obj, Function2 function2) {
        C24750yX.A0G(function2, 1);
        return function2.invoke(this.left.fold(obj, function2), this.element);
    }

    @Override // p000X.InterfaceC09530Lf
    public C0LZ get(C0LO c0lo) {
        C24750yX.A0G(c0lo, 0);
        C0AS c0as = this;
        while (true) {
            C0LZ c0lz = c0as.element.get(c0lo);
            if (c0lz != null) {
                return c0lz;
            }
            InterfaceC09530Lf interfaceC09530Lf = c0as.left;
            if (!(interfaceC09530Lf instanceof C0AS)) {
                return interfaceC09530Lf.get(c0lo);
            }
            c0as = (C0AS) interfaceC09530Lf;
        }
    }

    @Override // p000X.InterfaceC09530Lf
    public InterfaceC09530Lf minusKey(C0LO c0lo) {
        C24750yX.A0G(c0lo, 0);
        if (this.element.get(c0lo) != null) {
            return this.left;
        }
        InterfaceC09530Lf interfaceC09530LfMinusKey = this.left.minusKey(c0lo);
        return interfaceC09530LfMinusKey == this.left ? this : interfaceC09530LfMinusKey == C0AR.A00 ? this.element : new C0AS(this.element, interfaceC09530LfMinusKey);
    }

    @Override // p000X.InterfaceC09530Lf
    public InterfaceC09530Lf plus(InterfaceC09530Lf interfaceC09530Lf) {
        C24750yX.A0G(interfaceC09530Lf, 1);
        return interfaceC09530Lf == C0AR.A00 ? this : (InterfaceC09530Lf) interfaceC09530Lf.fold(this, new C18K(1));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0AS)) {
            return false;
        }
        C0AS c0as = (C0AS) obj;
        int i = 2;
        C0AS c0as2 = c0as;
        while (true) {
            InterfaceC09530Lf interfaceC09530Lf = c0as2.left;
            if (!(interfaceC09530Lf instanceof C0AS) || (c0as2 = (C0AS) interfaceC09530Lf) == null) {
                break;
            }
            i++;
        }
        int i2 = 2;
        C0AS c0as3 = this;
        while (true) {
            InterfaceC09530Lf interfaceC09530Lf2 = c0as3.left;
            if (!(interfaceC09530Lf2 instanceof C0AS) || (c0as3 = (C0AS) interfaceC09530Lf2) == null) {
                break;
            }
            i2++;
        }
        if (i != i2) {
            return false;
        }
        C0AS c0as4 = this;
        while (true) {
            C0LZ c0lz = c0as4.element;
            if (!C24750yX.areEqual(c0as.get(c0lz.getKey()), c0lz)) {
                return false;
            }
            InterfaceC09530Lf interfaceC09530Lf3 = c0as4.left;
            if (!(interfaceC09530Lf3 instanceof C0AS)) {
                C24750yX.A0K(interfaceC09530Lf3, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
                C0LZ c0lz2 = (C0LZ) interfaceC09530Lf3;
                return C24750yX.areEqual(c0as.get(c0lz2.getKey()), c0lz2);
            }
            c0as4 = (C0AS) interfaceC09530Lf3;
        }
    }

    public int hashCode() {
        return this.left.hashCode() + this.element.hashCode();
    }

    public String toString() {
        return AbstractC10760Rg.A0O((String) fold("", new C18K(0)), '[', ']');
    }
}
