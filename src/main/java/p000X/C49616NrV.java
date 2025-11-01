package p000X;

import android.content.Context;
import com.google.common.collect.ImmutableList;

/* renamed from: X.NrV */
/* loaded from: classes9.dex */
public final class C49616NrV implements InterfaceC30151EAl {
    public final /* synthetic */ NE4 A00;

    public C49616NrV(NE4 ne4) {
        this.A00 = ne4;
    }

    @Override // p000X.InterfaceC30151EAl
    public void Cr9(int i) {
        Context context = this.A00.A00;
        if (context == null) {
            C24750yX.A0O("context");
            throw C0RU.createAndThrow();
        }
        CrB(C18N.A0t(context, i), null);
    }

    @Override // p000X.InterfaceC30151EAl
    public void CrA(String str) {
        C24750yX.A0G(str, 0);
        CrB(str, null);
    }

    @Override // p000X.InterfaceC30151EAl
    public void CrB(String str, String str2) {
        C24750yX.A0G(str, 0);
        NE4 ne4 = this.A00;
        ne4.A0A = str;
        ne4.A09 = str2;
        NE4.A01(ne4);
    }

    @Override // p000X.InterfaceC30151EAl
    public void CrP(InterfaceC50463OTx interfaceC50463OTx) {
        C22798Arq c22798ArqA04 = null;
        ImmutableList immutableListAz2 = interfaceC50463OTx != null ? interfaceC50463OTx.Az2() : null;
        NE4 ne4 = this.A00;
        if (immutableListAz2 != null && !immutableListAz2.isEmpty()) {
            c22798ArqA04 = ((C61612qq) C273418w.A0D(ne4.A02)).A04((Context) AbstractC272018e.A05(66026), AbstractC93754aD.A0M((Context) AbstractC272018e.A05(66026)), new C49617NrW(immutableListAz2), null, null, 0, false);
        }
        ne4.A08 = c22798ArqA04;
        NE4.A01(ne4);
    }

    @Override // p000X.InterfaceC30151EAl
    public void D4c(boolean z) {
        NE4 ne4 = this.A00;
        ne4.A0B = z;
        NE4.A01(ne4);
    }
}
