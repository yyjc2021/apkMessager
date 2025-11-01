package p000X;

import android.view.ViewGroup;
import com.facebook.messaging.composer.ComposerActionButton;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.4Qj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C91814Qj extends HU3 {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ ViewGroup.MarginLayoutParams A02;
    public final /* synthetic */ ComposerActionButton A03;

    @NeverInline
    public C91814Qj(ViewGroup.MarginLayoutParams marginLayoutParams, ComposerActionButton composerActionButton, int i, int i2) {
        this.A02 = marginLayoutParams;
        this.A01 = i;
        this.A03 = composerActionButton;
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
        int i = (int) c113475Ty.A09.A00;
        ViewGroup.MarginLayoutParams marginLayoutParams = this.A02;
        ((ViewGroup.LayoutParams) marginLayoutParams).height = i;
        ((ViewGroup.LayoutParams) marginLayoutParams).width = i;
        int i2 = (this.A01 - i) / 2;
        marginLayoutParams.setMargins(i2, i2, i2, i2);
        this.A03.requestLayout();
    }
}
