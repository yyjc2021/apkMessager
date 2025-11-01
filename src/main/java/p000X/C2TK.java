package p000X;

import android.content.Context;
import android.view.View;

/* renamed from: X.2TK */
/* loaded from: classes2.dex */
public final class C2TK implements C4E5 {
    public final int A00;
    public final AbstractC63052tF A01;
    public final InterfaceC90334Jk A02;
    public final Integer A03;
    public final boolean A04;

    public C2TK(AbstractC63052tF abstractC63052tF, InterfaceC90334Jk interfaceC90334Jk, int i, boolean z) {
        C24750yX.A0G(abstractC63052tF, 3);
        this.A00 = i;
        this.A04 = z;
        this.A01 = abstractC63052tF;
        this.A02 = interfaceC90334Jk;
        this.A03 = C0RG.A01;
    }

    @Override // p000X.C4E5
    /* renamed from: A00 */
    public View AJp(Context context) {
        C24750yX.A0G(context, 0);
        return (View) this.A02.A8C(context);
    }

    @Override // p000X.C4E5
    public boolean ADZ() {
        return this.A04;
    }

    @Override // p000X.C4E5
    public Object B6a() {
        return this.A02.getClass();
    }

    @Override // p000X.C4E5
    public AbstractC63052tF B6b() {
        return this.A01;
    }

    @Override // p000X.C4E5
    public Integer B9e() {
        return this.A03;
    }

    @Override // p000X.C4E5
    public /* synthetic */ C2K3 Byd(int i) {
        return C2K4.A00(this, i);
    }

    @Override // p000X.C4E5
    public int Chd() {
        return this.A00;
    }
}
