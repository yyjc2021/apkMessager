package p000X;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.54K, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C54K {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.54O] */
    @NeverInline
    public static final InterfaceC162187iK A00(final InterfaceC163537kc interfaceC163537kc) {
        C24750yX.A0G(interfaceC163537kc, 0);
        if (!(interfaceC163537kc instanceof InterfaceC162187iK)) {
            interfaceC163537kc = new InterfaceC162187iK(interfaceC163537kc) { // from class: X.54O
                public final InterfaceC163537kc A00;

                {
                    this.A00 = interfaceC163537kc;
                }

                @Override // p000X.InterfaceC162187iK
                public Drawable AKA(Resources resources, C53F c53f, C4LQ c4lq) {
                    C24750yX.A0G(c4lq, 1);
                    InterfaceC163537kc interfaceC163537kc2 = this.A00;
                    if (interfaceC163537kc2.DEH(c4lq)) {
                        return interfaceC163537kc2 instanceof InterfaceC162187iK ? ((InterfaceC162187iK) interfaceC163537kc2).AKA(resources, c53f, c4lq) : interfaceC163537kc2.AK8(c4lq);
                    }
                    return null;
                }
            };
        }
        return (InterfaceC162187iK) interfaceC163537kc;
    }
}
