package p000X;

import com.facebook.messaging.aibot.digest.p023ui.MetaAiDigestFragment;
import com.facebook.messaging.memories.viewer.MemoryPresendViewerFragment;

/* renamed from: X.DOb */
/* loaded from: classes6.dex */
public final class C28151DOb implements InterfaceC44297KuI {

    /* renamed from: $t */
    public final int f1264$t;
    public final Object A00;

    public C28151DOb(Object obj, int i) {
        this.f1264$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC44297KuI
    public void onFinish() {
        switch (this.f1264$t) {
            case 0:
                MetaAiDigestFragment.A06((MetaAiDigestFragment) this.A00);
                return;
            case 1:
                ((C35021GjE) this.A00).A01.A02(C0RG.A00);
                return;
            case 2:
                ((D9D) C273418w.A0D(((MemoryPresendViewerFragment) this.A00).A0G)).A02();
                return;
            default:
                B4X b4x = (B4X) this.A00;
                InterfaceC875145m interfaceC875145m = b4x.A01;
                if (interfaceC875145m != null) {
                    if (!interfaceC875145m.Baj()) {
                        return;
                    }
                    InterfaceC875145m interfaceC875145m2 = b4x.A01;
                    if (interfaceC875145m2 != null) {
                        interfaceC875145m2.Coh(B4X.__redex_internal_original_name);
                        return;
                    }
                }
                C24750yX.A0O("contentViewManager");
                throw C0RU.createAndThrow();
        }
    }
}
