package p000X;

import android.content.Context;

/* renamed from: X.2Fp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C49392Fp implements C4E5 {
    public final InterfaceC90334Jk A00;
    public final int A01;
    public final AbstractC63052tF A02;
    public final Integer A03;
    public final boolean A04;

    public C49392Fp(AbstractC63052tF abstractC63052tF, InterfaceC90334Jk interfaceC90334Jk, int i, boolean z) {
        C24750yX.A0G(abstractC63052tF, 3);
        this.A01 = i;
        this.A04 = z;
        this.A02 = abstractC63052tF;
        this.A00 = interfaceC90334Jk;
        this.A03 = C0RG.A00;
    }

    @Override // p000X.C4E5
    public boolean ADZ() {
        return this.A04;
    }

    @Override // p000X.C4E5
    public /* bridge */ /* synthetic */ Object AJp(Context context) {
        C24750yX.A0G(context, 0);
        return this.A00.A8C(context);
    }

    @Override // p000X.C4E5
    public Object B6a() {
        return this.A00.getClass();
    }

    @Override // p000X.C4E5
    public AbstractC63052tF B6b() {
        return this.A02;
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
        return this.A01;
    }
}
