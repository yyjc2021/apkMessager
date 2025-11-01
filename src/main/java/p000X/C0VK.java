package p000X;

import androidx.lifecycle.AtomicReference$$ExternalSyntheticBackportWithForwarding0;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.0VK, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0VK extends AbstractC11820Vw {
    public final AtomicReference A00 = new AtomicReference(null);

    @Override // p000X.AbstractC11820Vw
    public /* bridge */ /* synthetic */ boolean A00(Object obj) {
        AtomicReference atomicReference = this.A00;
        if (atomicReference.get() != null) {
            return false;
        }
        atomicReference.set(AbstractC07270Ab.A00);
        return true;
    }

    @Override // p000X.AbstractC11820Vw
    public /* bridge */ /* synthetic */ InterfaceC09350Kg[] A01(Object obj) {
        this.A00.set(null);
        return C0Au.A00;
    }

    public final Object A02(InterfaceC09350Kg interfaceC09350Kg) {
        String str = C42811uK.__redex_internal_original_name;
        C42811uK c42811uK = new C42811uK(1, C0AV.A02(interfaceC09350Kg));
        c42811uK.A0G();
        if (!AtomicReference$$ExternalSyntheticBackportWithForwarding0.m44m(this.A00, AbstractC07270Ab.A00, c42811uK)) {
            c42811uK.resumeWith(C0Es.A00);
        }
        Object objA0F = c42811uK.A0F();
        return objA0F != C0AY.A02 ? C0Es.A00 : objA0F;
    }

    @NeverInline
    public final void A03() {
        C0AO c0ao;
        AtomicReference atomicReference = this.A00;
        while (true) {
            Object obj = atomicReference.get();
            if (obj == null || obj == (c0ao = AbstractC07270Ab.A01)) {
                return;
            }
            C0AO c0ao2 = AbstractC07270Ab.A00;
            if (obj == c0ao2) {
                if (AtomicReference$$ExternalSyntheticBackportWithForwarding0.m44m(atomicReference, obj, c0ao)) {
                    return;
                }
            } else if (AtomicReference$$ExternalSyntheticBackportWithForwarding0.m44m(atomicReference, obj, c0ao2)) {
                ((C42811uK) obj).resumeWith(C0Es.A00);
                return;
            }
        }
    }
}
