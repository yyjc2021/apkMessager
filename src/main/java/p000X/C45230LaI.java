package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.quicksilver.webviewservice.QuicksilverSandboxConsentBottomSheetActivity;
import com.facebook.resources.p103ui.FbTextView;

/* renamed from: X.LaI */
/* loaded from: classes9.dex */
public final class C45230LaI extends C3CN {

    /* renamed from: $t */
    public final int f2756$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public C45230LaI(Drawable drawable, C0DK c0dk, QuicksilverSandboxConsentBottomSheetActivity quicksilverSandboxConsentBottomSheetActivity, FbTextView fbTextView, int i) {
        this.f2756$t = i;
        this.A00 = quicksilverSandboxConsentBottomSheetActivity;
        this.A01 = drawable;
        this.A02 = c0dk;
        this.A03 = fbTextView;
    }

    @Override // p000X.C3CN
    public void A00(C2D2 c2d2) {
        QuicksilverSandboxConsentBottomSheetActivity.A1C((Drawable) this.A01, (C0DK) this.A02, (FbTextView) this.A03);
    }
}
