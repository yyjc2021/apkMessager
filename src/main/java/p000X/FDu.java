package p000X;

import com.facebook.messaging.extensions.ExtensionNotificationView;

/* loaded from: classes7.dex */
public final class FDu extends HU3 {
    public final /* synthetic */ ExtensionNotificationView A00;

    public FDu(ExtensionNotificationView extensionNotificationView) {
        this.A00 = extensionNotificationView;
    }

    @Override // p000X.HU3, p000X.InterfaceC164477mF
    public void CVU(C113475Ty c113475Ty) {
        C24750yX.A0G(c113475Ty, 0);
        if (c113475Ty.A01 != 0.0d) {
            this.A00.setVisibility(0);
        }
    }

    @Override // p000X.HU3, p000X.InterfaceC164477mF
    public void CVW(C113475Ty c113475Ty) {
        C24750yX.A0G(c113475Ty, 0);
        if (c113475Ty.A01 == 0.0d) {
            this.A00.setVisibility(8);
        }
    }

    @Override // p000X.HU3, p000X.InterfaceC164477mF
    public void CVa(C113475Ty c113475Ty) {
        C24750yX.A0G(c113475Ty, 0);
        float f = (float) c113475Ty.A09.A00;
        this.A00.setTranslationY(Math.round((-(r2.A00 + r2.getPaddingTop() + r2.getPaddingBottom())) * (1.0f - f)));
    }
}
