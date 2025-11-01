package p000X;

import android.view.View;

/* renamed from: X.Ase, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22846Ase extends AbstractC36634Haj {
    public final C118825ig A00;
    public final AbstractC22836AsU A01;

    public C22846Ase(C118825ig c118825ig, AbstractC22836AsU abstractC22836AsU) {
        super(c118825ig);
        this.A01 = abstractC22836AsU;
        this.A00 = c118825ig;
    }

    @Override // p000X.AbstractC36634Haj
    public /* bridge */ /* synthetic */ Object A05(View view, Object obj, Object obj2) {
        return this.A01.A0Q(view, this.A00, (HTZ) obj, obj2);
    }

    @Override // p000X.AbstractC36634Haj
    public /* bridge */ /* synthetic */ boolean A06(Object obj, Object obj2, Object obj3, Object obj4) {
        return this.A01.A0T((HTZ) obj, (HTZ) obj2, obj3, obj4);
    }

    @Override // p000X.InterfaceC89214Ea
    public /* bridge */ /* synthetic */ void DGL(Object obj, Object obj2, Object obj3, Object obj4) {
        this.A01.A0S((View) obj, this.A00, (HTZ) obj2, obj4);
    }
}
