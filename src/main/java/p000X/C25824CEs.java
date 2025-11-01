package p000X;

import android.view.ViewGroup;
import com.facebook.resources.p103ui.FbImageButton;

/* renamed from: X.CEs, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25824CEs extends HU3 {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ ViewGroup.MarginLayoutParams A02;
    public final /* synthetic */ FbImageButton A03;

    public C25824CEs(ViewGroup.MarginLayoutParams marginLayoutParams, FbImageButton fbImageButton, int i, int i2) {
        this.A02 = marginLayoutParams;
        this.A01 = i;
        this.A03 = fbImageButton;
        this.A00 = i2;
    }

    @Override // p000X.HU3, p000X.InterfaceC164477mF
    public void CVU(C113475Ty c113475Ty) {
        ViewGroup.MarginLayoutParams marginLayoutParams = this.A02;
        ((ViewGroup.LayoutParams) marginLayoutParams).height = 0;
        ((ViewGroup.LayoutParams) marginLayoutParams).width = 0;
        this.A03.requestLayout();
    }

    @Override // p000X.HU3, p000X.InterfaceC164477mF
    public void CVX(C113475Ty c113475Ty) {
        ViewGroup.MarginLayoutParams marginLayoutParams = this.A02;
        int i = this.A00;
        marginLayoutParams.setMargins(i, i, i, i);
        this.A03.requestLayout();
    }

    @Override // p000X.HU3, p000X.InterfaceC164477mF
    public void CVa(C113475Ty c113475Ty) {
        C24750yX.A0G(c113475Ty, 0);
        double d = c113475Ty.A09.A00;
        ViewGroup.MarginLayoutParams marginLayoutParams = this.A02;
        int i = (int) d;
        ((ViewGroup.LayoutParams) marginLayoutParams).height = i;
        ((ViewGroup.LayoutParams) marginLayoutParams).width = i;
        int i2 = (this.A01 - i) / 2;
        marginLayoutParams.setMargins(i2, i2, i2, i2);
        this.A03.requestLayout();
    }
}
