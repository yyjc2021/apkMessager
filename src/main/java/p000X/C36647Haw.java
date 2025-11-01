package p000X;

import android.content.Context;
import com.facebook.orca.R;

/* renamed from: X.Haw, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36647Haw implements C4FA {
    public final InterfaceC89304El A00;
    public final C118825ig A01;
    public final Object A02;

    public C36647Haw(InterfaceC89304El interfaceC89304El, C118825ig c118825ig, Object obj) {
        C18P.A1I(c118825ig, interfaceC89304El);
        this.A01 = c118825ig;
        this.A00 = interfaceC89304El;
        this.A02 = obj;
    }

    @Override // p000X.C4FA
    public boolean BX5(C4FA c4fa) {
        return AbstractC114055Wq.A00(this, c4fa);
    }

    @Override // p000X.C4FA
    public C2HS Bdb(C2HH c2hh, long j) {
        C24750yX.A0G(c2hh, 0);
        C118825ig c118825ig = this.A01;
        L00 l00 = (L00) c118825ig.A01.get(R.id._name_removed__res_0x7f0b024a);
        int andIncrement = AbstractC36715Hc3.A03.getAndIncrement();
        if (l00 != null) {
            l00.ASO(6, andIncrement);
            l00.ASH(6, andIncrement, "instance", andIncrement);
        }
        Object obj = c2hh.A02;
        C36667HbG c36667HbG = obj instanceof C36667HbG ? (C36667HbG) obj : null;
        C36653Hb2 c36653Hb2 = C36667HbG.A04;
        Context context = c118825ig.A00;
        C24750yX.A0C(context);
        C36667HbG c36667HbGA02 = c36653Hb2.A02(context, c36667HbG, new C36652Hb1(this.A00, this.A02, null), c118825ig, AbstractC36654Hb3.A00(c118825ig), -1, j);
        if (l00 != null) {
            l00.ASM(6, andIncrement);
        }
        C2IB c2ib = c36667HbGA02.A01;
        return new C2HS(c2ib.A01(), c2ib.A00(), c36667HbGA02);
    }

    @Override // p000X.C4BZ
    public /* bridge */ /* synthetic */ boolean isEquivalentTo(Object obj) {
        return AbstractC114055Wq.A00(this, (C4FA) obj);
    }
}
