package p000X;

import android.view.View;
import com.facebook.orca.R;

/* renamed from: X.AtL, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22889AtL extends AbstractC36634Haj {
    public final /* synthetic */ C118825ig A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22889AtL(C118825ig c118825ig) {
        super(c118825ig);
        this.A00 = c118825ig;
    }

    @Override // p000X.AbstractC36634Haj
    public /* bridge */ /* synthetic */ Object A05(View view, Object obj, Object obj2) {
        EBX ebx;
        HTZ htz = (HTZ) obj;
        C24750yX.A0G(htz, 2);
        HTZ htzA08 = htz.A08();
        if (htzA08 != null && (ebx = (EBX) this.A00.A01.get(R.id._name_removed__res_0x7f0b0259)) != null) {
            InterfaceC50500OVr interfaceC50500OVrA00 = AbstractC33121bL.A00(htzA08, htzA08.A05);
            if (ebx instanceof E9C) {
                interfaceC50500OVrA00 = new LG5(interfaceC50500OVrA00, obj2);
            }
            ebx.BxE(interfaceC50500OVrA00);
        }
        return null;
    }

    @Override // p000X.AbstractC36634Haj
    public /* bridge */ /* synthetic */ boolean A06(Object obj, Object obj2, Object obj3, Object obj4) {
        HTZ htz = (HTZ) obj;
        HTZ htz2 = (HTZ) obj2;
        C24750yX.A0G(htz, 0);
        C24750yX.A0G(htz2, 1);
        C118825ig c118825ig = this.A00;
        EBX ebx = (EBX) c118825ig.A01.get(R.id._name_removed__res_0x7f0b0259);
        if (ebx instanceof E9C) {
            return ((E9C) ebx).D94(c118825ig, htz, htz2, obj3, obj4);
        }
        HTZ htzA08 = htz.A08();
        return (htzA08 != null && htzA08.equals(htz2.A08()) && obj3 == obj4) ? false : true;
    }

    @Override // p000X.InterfaceC89214Ea
    public /* bridge */ /* synthetic */ void DGL(Object obj, Object obj2, Object obj3, Object obj4) {
    }
}
