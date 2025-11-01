package p000X;

import android.content.Intent;
import com.facebook.messaging.media.mediatraydialogfragment.MediaTrayDialogFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.composer.model.MontageComposerFragmentParams;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.runtimepermissions.RequestPermissionsConfig;
import com.google.common.collect.ImmutableList;

/* loaded from: classes8.dex */
public final class KCM implements InterfaceC44607KzR {
    public final /* synthetic */ MediaTrayDialogFragment A00;

    public KCM(MediaTrayDialogFragment mediaTrayDialogFragment) {
        this.A00 = mediaTrayDialogFragment;
    }

    @Override // p000X.InterfaceC44607KzR
    public void AHh(RequestPermissionsConfig requestPermissionsConfig, InterfaceC44533KyF interfaceC44533KyF, String[] strArr) {
        C51q c51qA00 = ((C51p) AbstractC272018e.A05(49243)).A00(this.A00.requireContext());
        if (requestPermissionsConfig == null) {
            c51qA00.AHf(interfaceC44533KyF, strArr);
        } else {
            c51qA00.AHe(requestPermissionsConfig, interfaceC44533KyF, strArr);
        }
    }

    @Override // p000X.InterfaceC44607KzR
    public void BoJ(MediaResource mediaResource) {
    }

    @Override // p000X.InterfaceC44607KzR
    public void BuW() {
    }

    @Override // p000X.InterfaceC44607KzR
    public void C4A(Intent intent) {
    }

    @Override // p000X.InterfaceC44607KzR
    public void C91(ThreadKey threadKey) {
    }

    @Override // p000X.InterfaceC44607KzR
    public void CP7(MediaResource mediaResource, boolean z) {
    }

    @Override // p000X.InterfaceC44607KzR
    public void CTK(ImmutableList immutableList) {
    }

    @Override // p000X.InterfaceC44607KzR
    public void CfN(C6HV c6hv, MontageComposerFragmentParams.Builder builder) {
    }

    @Override // p000X.InterfaceC44607KzR
    public void Cze(boolean z) {
    }
}
