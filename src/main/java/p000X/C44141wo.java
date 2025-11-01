package p000X;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import redex.C$StoreFenceHelper;

/* renamed from: X.1wo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public class C44141wo implements AnonymousClass476 {
    public final LinearLayoutManager A00;

    public C44141wo(LinearLayoutManager linearLayoutManager) {
        C24750yX.A0G(linearLayoutManager, 1);
        this.A00 = linearLayoutManager;
    }

    @Override // p000X.AnonymousClass476
    public int A9O(int i, int i2, int i3, int i4) {
        float f = i4;
        float f2 = i2;
        if (this.A00.A01 == 0) {
            f = i3;
            f2 = i;
        }
        int iCeil = (int) Math.ceil(f / f2);
        int i5 = 2;
        if (iCeil >= 2) {
            i5 = 10;
            if (iCeil <= 10) {
                return iCeil;
            }
        }
        return i5;
    }

    @Override // p000X.AnonymousClass476
    public /* bridge */ /* synthetic */ InterfaceC44513Kxv AMF(int i, int i2) {
        int i3 = this.A00.A01;
        C3RG c3rg = new C3RG();
        c3rg.A02 = i;
        c3rg.A00 = i2;
        c3rg.A01 = i3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c3rg;
    }

    @Override // p000X.AnonymousClass461
    public int AUJ() {
        return this.A00.A1q();
    }

    @Override // p000X.AnonymousClass461
    public int AUL() {
        return this.A00.A1r();
    }

    @Override // p000X.AnonymousClass461
    public int AUO() {
        return this.A00.A1s();
    }

    @Override // p000X.AnonymousClass461
    public int AUP() {
        return this.A00.A1t();
    }

    @Override // p000X.AnonymousClass476
    public int AeU(C4Ln c4Ln, int i) {
        return this.A00.A01 != 0 ? View.MeasureSpec.makeMeasureSpec(0, 0) : i;
    }

    @Override // p000X.AnonymousClass476
    public int AeY(C4Ln c4Ln, int i) {
        return this.A00.A01 == 0 ? View.MeasureSpec.makeMeasureSpec(0, 0) : i;
    }

    @Override // p000X.AnonymousClass476
    public AbstractC882949k Avr() {
        return this.A00;
    }

    @Override // p000X.AnonymousClass476
    public int BCD() {
        return this.A00.A01;
    }

    @Override // p000X.AnonymousClass476
    public void CuE(int i, int i2) {
        this.A00.CuE(i, i2);
    }

    @Override // p000X.AnonymousClass476
    public void D3y(InterfaceC90524Kj interfaceC90524Kj) {
    }

    @Override // p000X.AnonymousClass461
    public int getItemCount() {
        return this.A00.A0W();
    }

    public C44141wo(Context context, int i, boolean z, boolean z2) {
        C44151wp c44151wp = new C44151wp(context, i, z);
        c44151wp.A23(z2);
        this(c44151wp);
        this.A00.A0D = false;
    }
}
