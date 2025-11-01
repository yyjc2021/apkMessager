package p000X;

import android.os.Handler;
import android.util.SparseArray;

/* renamed from: X.Ha9 */
/* loaded from: classes8.dex */
public final class C36598Ha9 implements InterfaceC44480KxM {
    public static final Handler A04 = AnonymousClass001.A09();
    public final C36597Ha8 A00;

    @Deprecated
    public final AbstractC36708Hbw A01;
    public final C36600HaB A02;
    public final InterfaceC44109KrF A03;

    public C36598Ha9(InterfaceC44109KrF interfaceC44109KrF, AbstractC36708Hbw abstractC36708Hbw, C36600HaB c36600HaB, C41967Jsc c41967Jsc) {
        this.A02 = c36600HaB;
        this.A03 = interfaceC44109KrF;
        this.A01 = abstractC36708Hbw;
        this.A00 = new C36597Ha8(c41967Jsc);
    }

    public InterfaceC44109KrF A00(Class cls) {
        InterfaceC44109KrF interfaceC44109KrF = this.A03;
        if (cls.isInstance(interfaceC44109KrF)) {
            return interfaceC44109KrF;
        }
        return null;
    }

    @Override // p000X.InterfaceC44480KxM
    public SparseArray ALG() {
        return AbstractC36435HSq.A0f();
    }

    @Override // p000X.InterfaceC44480KxM
    public InterfaceC44582Kz2 Abr() {
        return this.A02;
    }
}
