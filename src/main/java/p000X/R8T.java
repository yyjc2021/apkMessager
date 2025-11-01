package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.view.View;

/* loaded from: classes10.dex */
public final class R8T implements InterfaceC56017RuN {
    public int A00;
    public int A01;
    public Context A02;
    public View A03;
    public C54043Qmt A04;

    @Override // p000X.InterfaceC56017RuN
    public int Adj() {
        return this.A00;
    }

    @Override // p000X.InterfaceC56017RuN
    public int Adk() {
        return this.A01;
    }

    @Override // p000X.InterfaceC56017RuN
    public void B6x(QQJ qqj) {
    }

    @Override // p000X.InterfaceC56017RuN
    public Bitmap B71() {
        return null;
    }

    @Override // p000X.InterfaceC56017RuN
    public View BNo() {
        return this.A03;
    }

    @Override // p000X.InterfaceC56017RuN
    public boolean BVY() {
        View view = this.A03;
        if (view != null) {
            int width = view.getWidth();
            int height = this.A03.getHeight();
            if (width > 0 && height > 0) {
                this.A01 = width;
                this.A00 = height;
            }
        }
        return this.A01 > 0 && this.A00 > 0;
    }

    @Override // p000X.InterfaceC56017RuN
    public boolean BYa() {
        return true;
    }

    @Override // p000X.InterfaceC56017RuN
    public void Cx9(C54043Qmt c54043Qmt) {
        this.A04 = c54043Qmt;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0009  */
    @Override // p000X.InterfaceC56017RuN
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CxA(int i, int i2) {
        boolean z;
        if (this.A01 > 0) {
            z = this.A00 > 0;
        }
        this.A01 = i;
        this.A00 = i2;
        if (z) {
            return;
        }
        C54043Qmt c54043Qmt = this.A04;
        if (c54043Qmt.A0H) {
            return;
        }
        c54043Qmt.A05();
    }

    @Override // p000X.InterfaceC56017RuN
    public void D5j(Matrix matrix) {
    }

    @Override // p000X.InterfaceC56017RuN
    public void D5l(boolean z) {
    }

    @Override // p000X.InterfaceC56017RuN
    public void D6b(View view) {
        this.A03 = view;
    }

    @Override // p000X.InterfaceC56017RuN
    public Context getContext() {
        View view = this.A03;
        return view != null ? view.getContext() : this.A02;
    }

    @Override // p000X.InterfaceC56017RuN
    public int getHeight() {
        View view = this.A03;
        return (view == null || view.getHeight() <= 0) ? this.A00 : this.A03.getHeight();
    }

    @Override // p000X.InterfaceC56017RuN
    public int getWidth() {
        View view = this.A03;
        return (view == null || view.getWidth() <= 0) ? this.A01 : this.A03.getWidth();
    }

    @Override // p000X.InterfaceC56017RuN
    public void release() {
    }
}
