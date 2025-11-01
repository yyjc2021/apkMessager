package p000X;

import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function2;

/* renamed from: X.3cj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C75253cj extends C42701u9 {
    public final InterfaceC09350Kg A00;

    @NeverInline
    public C75253cj(InterfaceC09530Lf interfaceC09530Lf, Function2 function2) {
        super(interfaceC09530Lf, false);
        this.A00 = C0AV.A01(this, this, function2);
    }

    @Override // p000X.AbstractC879847y
    public void A0K() {
        try {
            AbstractC42741uD.A00(C0Es.A00, C0AV.A02(this.A00));
        } catch (Throwable th) {
            resumeWith(new C0AK(th));
            throw th;
        }
    }
}
