package p000X;

import java.util.Collection;
import java.util.Map;

/* renamed from: X.KJy, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42751KJy implements InterfaceC44484KxQ {
    public Map A00;

    @Override // p000X.InterfaceC44484KxQ
    public Runnable AH2(C118825ig c118825ig, HYP hyp, String str) {
        C18P.A1I(str, hyp);
        ((Collection) AbstractC165637oT.A0u(str, this.A00)).add(AbstractC93734aB.A1C(hyp));
        return new KU4(this, str);
    }

    @Override // p000X.InterfaceC44484KxQ
    public Object At8() {
        return null;
    }
}
