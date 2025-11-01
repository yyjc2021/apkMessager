package p000X;

import android.content.Intent;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.media.folder.Folder;
import com.facebook.resources.p103ui.FbImageButton;

/* renamed from: X.KBx, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42551KBx implements InterfaceC44574Kyu {
    public final FbUserSession A00;
    public final /* synthetic */ JXR A01;

    public C42551KBx(FbUserSession fbUserSession, JXR jxr) {
        this.A01 = jxr;
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC44574Kyu
    public void C49(Intent intent) {
        LinearLayoutManager linearLayoutManager;
        JM2 jm2 = this.A01.A0A;
        if (jm2 != null) {
            C41999JtV c41999JtV = jm2.A00;
            JXS jxs = c41999JtV.A0S;
            if (jxs != null && c41999JtV.A0O.A0F && (linearLayoutManager = (LinearLayoutManager) jxs.A00.A0K) != null) {
                linearLayoutManager.CuE(1, 0);
            }
            InterfaceC44615KzZ interfaceC44615KzZ = c41999JtV.A0R;
            if (interfaceC44615KzZ != null) {
                interfaceC44615KzZ.C48(intent);
            }
        }
    }

    @Override // p000X.InterfaceC44574Kyu
    public void C6X(Folder folder) {
        JXR jxr = this.A01;
        JXR.A00(folder, jxr, jxr.A0G);
    }

    @Override // p000X.InterfaceC44574Kyu
    public void CUH() {
        JXR jxr = this.A01;
        C40260J7a c40260J7a = jxr.A0C;
        if (c40260J7a != null) {
            c40260J7a.A00(true);
        }
        FbImageButton fbImageButton = jxr.A0F;
        if (fbImageButton != null) {
            fbImageButton.setVisibility(8);
        }
    }

    @Override // p000X.InterfaceC44574Kyu
    public void onCancel() {
        InterfaceC44615KzZ interfaceC44615KzZ;
        JXR jxr = this.A01;
        C40260J7a c40260J7a = jxr.A0C;
        if (c40260J7a != null) {
            c40260J7a.A00(false);
        }
        JM2 jm2 = jxr.A0A;
        if (jm2 != null && (interfaceC44615KzZ = jm2.A00.A0R) != null) {
            interfaceC44615KzZ.C6b();
        }
        FbImageButton fbImageButton = jxr.A0F;
        if (fbImageButton == null || !jxr.A07.A0C) {
            return;
        }
        fbImageButton.setVisibility(0);
    }

    @Override // p000X.InterfaceC44574Kyu
    public void onDismiss() {
        InterfaceC44615KzZ interfaceC44615KzZ;
        JXR jxr = this.A01;
        C40260J7a c40260J7a = jxr.A0C;
        if (c40260J7a != null) {
            c40260J7a.A00(false);
        }
        JM2 jm2 = jxr.A0A;
        if (jm2 != null && (interfaceC44615KzZ = jm2.A00.A0R) != null) {
            interfaceC44615KzZ.C6b();
        }
        FbImageButton fbImageButton = jxr.A0F;
        if (fbImageButton == null || !jxr.A07.A0C) {
            return;
        }
        fbImageButton.setVisibility(0);
    }
}
