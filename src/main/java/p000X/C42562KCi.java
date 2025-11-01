package p000X;

import android.view.MotionEvent;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.composer.capturebutton.CaptureButton;

/* renamed from: X.KCi, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42562KCi implements InterfaceC44600KzK {
    public FbUserSession A00;
    public CaptureButton A01;

    @Override // p000X.InterfaceC44600KzK
    public float AcK() {
        return AbstractC36438HSt.A0V(this.A01).bottomMargin;
    }

    @Override // p000X.InterfaceC44600KzK
    public float BB7() {
        return AbstractC36438HSt.A0V(this.A01).rightMargin;
    }

    @Override // p000X.InterfaceC44600KzK
    public View BNo() {
        return this.A01;
    }

    @Override // p000X.InterfaceC44600KzK
    public boolean BR4(MotionEvent motionEvent) {
        return this.A01.A09(motionEvent);
    }

    @Override // p000X.InterfaceC44600KzK
    public boolean BaU() {
        CaptureButton captureButton = this.A01;
        return captureButton.A06() || captureButton.A0C;
    }

    @Override // p000X.InterfaceC44600KzK
    public void Buc() {
        this.A01.A08();
    }

    @Override // p000X.InterfaceC44600KzK
    public boolean CDW() {
        return this.A01.A07();
    }
}
