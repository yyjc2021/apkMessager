package p000X;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.Asg, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22848Asg implements InterfaceC89214Ea {
    public final C22867Asz A00;
    public final C22872At4 A01;

    public C22848Asg(C22867Asz c22867Asz, C22872At4 c22872At4) {
        this.A01 = c22872At4;
        this.A00 = c22867Asz;
    }

    @Override // p000X.InterfaceC89214Ea
    public /* bridge */ /* synthetic */ Object ABW(Context context, Object obj, Object obj2, Object obj3) {
        RecyclerView recyclerView = (RecyclerView) obj;
        C22872At4 c22872At4 = this.A01;
        C22867Asz c22867Asz = this.A00;
        c22872At4.A08 = c22867Asz.A00 == 1 ? c22867Asz.A01.A02.Abr().BCE() : null;
        c22872At4.A07 = recyclerView;
        recyclerView.A1J(c22872At4.A06);
        int i = c22872At4.A00;
        if (i != -1) {
            if (!c22872At4.A0A) {
                recyclerView.A0w(i);
            } else if (c22872At4.A09.equals("")) {
                recyclerView.A0z(i);
            } else {
                AnonymousClass673 anonymousClass673 = new AnonymousClass673(context);
                anonymousClass673.A00 = 0;
                anonymousClass673.A03 = true;
                anonymousClass673.A01 = 0;
                anonymousClass673.A0D(c22872At4.A09);
                anonymousClass673.A00 = c22872At4.A03;
                anonymousClass673.A03 = c22872At4.A0C;
                ((C4O7) anonymousClass673).A00 = c22872At4.A00;
                AbstractC882949k abstractC882949k = recyclerView.A0K;
                if (abstractC882949k != null) {
                    abstractC882949k.A11(anonymousClass673);
                }
            }
            c22872At4.A00 = -1;
            c22872At4.A0A = false;
            c22872At4.A09 = "";
            c22872At4.A03 = 0;
            c22872At4.A0C = true;
        }
        int i2 = c22872At4.A01;
        if (i2 != -1 || c22872At4.A02 != -1) {
            boolean z = c22872At4.A0B;
            int i3 = c22872At4.A02;
            if (z) {
                recyclerView.A13(i2, i3);
            } else {
                recyclerView.scrollBy(i2, i3);
            }
            c22872At4.A01 = -1;
            c22872At4.A02 = -1;
            c22872At4.A0B = false;
        }
        C22863Asv c22863Asv = c22872At4.A08;
        if (c22863Asv == null) {
            return null;
        }
        recyclerView.A1J(c22863Asv);
        return null;
    }

    @Override // p000X.C4H0
    public /* synthetic */ Object ABe(InterfaceC89194Dx interfaceC89194Dx, Object obj, Object obj2, Object obj3) {
        return AbstractC50392Jv.A00(interfaceC89194Dx, this, obj, obj2, obj3);
    }

    @Override // p000X.C4H0
    public /* synthetic */ String Ajd() {
        return C2GW.A01(this);
    }

    @Override // p000X.C4H0
    public /* synthetic */ InterfaceC90814Lr Aux() {
        return C2GW.A00(this);
    }

    @Override // p000X.C4H0
    public /* bridge */ /* synthetic */ boolean D95(Object obj, Object obj2, Object obj3, Object obj4) {
        return true;
    }

    @Override // p000X.C4H0
    public /* synthetic */ void DGK(InterfaceC89194Dx interfaceC89194Dx, Object obj, Object obj2, Object obj3, Object obj4) {
        AbstractC50392Jv.A01(interfaceC89194Dx, this, obj, obj2, obj3, obj4);
    }

    @Override // p000X.InterfaceC89214Ea
    public /* bridge */ /* synthetic */ void DGL(Object obj, Object obj2, Object obj3, Object obj4) {
        RecyclerView recyclerView = (RecyclerView) obj;
        C22872At4 c22872At4 = this.A01;
        RecyclerView recyclerView2 = c22872At4.A07;
        if (recyclerView2 != null) {
            recyclerView2.setImportantForAutofill(0);
        }
        c22872At4.A07 = null;
        recyclerView.A1K(c22872At4.A06);
        C22863Asv c22863Asv = c22872At4.A08;
        if (c22863Asv != null) {
            recyclerView.A1K(c22863Asv);
        }
        c22872At4.A08 = null;
    }
}
