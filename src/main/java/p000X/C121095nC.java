package p000X;

import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.facebook.media.attachment.Kaleidoscope;
import redex.C$StoreFenceHelper;

/* renamed from: X.5nC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C121095nC implements AnonymousClass476 {
    public GridLayoutManager A00;
    public InterfaceC90524Kj A01;

    @Override // p000X.AnonymousClass476
    public int A9O(int i, int i2, int i3, int i4) {
        double d;
        double d2;
        GridLayoutManager gridLayoutManager = this.A00;
        int i5 = gridLayoutManager.A02;
        if (((LinearLayoutManager) gridLayoutManager).A01 == 0) {
            d = i3;
            d2 = i;
        } else {
            d = i4;
            d2 = i2;
        }
        return ((int) Math.ceil(d / d2)) * i5;
    }

    @Override // p000X.AnonymousClass476
    public InterfaceC44513Kxv AMF(int i, int i2) {
        GridLayoutManager gridLayoutManager = this.A00;
        int i3 = ((LinearLayoutManager) gridLayoutManager).A01;
        int i4 = gridLayoutManager.A02;
        C3RH c3rh = new C3RH();
        c3rh.A03 = i;
        c3rh.A00 = i2;
        c3rh.A01 = i3;
        c3rh.A02 = i4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c3rh;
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
        int iBF3;
        C24750yX.A0G(c4Ln, 1);
        GridLayoutManager gridLayoutManager = this.A00;
        if (((LinearLayoutManager) gridLayoutManager).A01 != 0) {
            return View.MeasureSpec.makeMeasureSpec(0, 0);
        }
        Number number = (Number) c4Ln.AiD("OVERRIDE_SIZE");
        if (number != null) {
            iBF3 = number.intValue();
        } else if (c4Ln.BXt()) {
            iBF3 = View.MeasureSpec.getSize(i);
        } else {
            iBF3 = c4Ln.BF3() * (View.MeasureSpec.getSize(i) / gridLayoutManager.A02);
        }
        return View.MeasureSpec.makeMeasureSpec(iBF3, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
    }

    @Override // p000X.AnonymousClass476
    public int AeY(C4Ln c4Ln, int i) {
        int iBF3;
        C24750yX.A0G(c4Ln, 1);
        GridLayoutManager gridLayoutManager = this.A00;
        if (((LinearLayoutManager) gridLayoutManager).A01 == 0) {
            return View.MeasureSpec.makeMeasureSpec(0, 0);
        }
        Number number = (Number) c4Ln.AiD("OVERRIDE_SIZE");
        if (number != null) {
            iBF3 = number.intValue();
        } else if (c4Ln.BXt()) {
            iBF3 = View.MeasureSpec.getSize(i);
        } else {
            iBF3 = c4Ln.BF3() * (View.MeasureSpec.getSize(i) / gridLayoutManager.A02);
        }
        return View.MeasureSpec.makeMeasureSpec(iBF3, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
    }

    @Override // p000X.AnonymousClass476
    public AbstractC882949k Avr() {
        return this.A00;
    }

    @Override // p000X.AnonymousClass476
    public int BCD() {
        return ((LinearLayoutManager) this.A00).A01;
    }

    @Override // p000X.AnonymousClass476
    public void CuE(int i, int i2) {
        this.A00.CuE(i, i2);
    }

    @Override // p000X.AnonymousClass476
    public void D3y(InterfaceC90524Kj interfaceC90524Kj) {
        this.A01 = interfaceC90524Kj;
    }

    @Override // p000X.AnonymousClass461
    public int getItemCount() {
        return this.A00.A0W();
    }
}
