package p000X;

import android.content.Intent;
import com.facebook.messaging.composer.OneLineComposerView;
import com.facebook.messaging.media.plugins.mediapicker.composerkeyboard.MediaPickerComposerKeyboardFactoryImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.composer.model.MontageComposerFragmentParams;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.runtimepermissions.RequestPermissionsConfig;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class DO6 implements InterfaceC44607KzR {
    public final /* synthetic */ MediaPickerComposerKeyboardFactoryImplementation A00;

    public DO6(MediaPickerComposerKeyboardFactoryImplementation mediaPickerComposerKeyboardFactoryImplementation) {
        this.A00 = mediaPickerComposerKeyboardFactoryImplementation;
    }

    @Override // p000X.InterfaceC44607KzR
    public void AHh(RequestPermissionsConfig requestPermissionsConfig, InterfaceC44533KyF interfaceC44533KyF, String[] strArr) {
        InterfaceC165107nL interfaceC165107nL = this.A00.A05;
        if (requestPermissionsConfig == null) {
            interfaceC165107nL.AHf(interfaceC44533KyF, strArr);
        } else {
            interfaceC165107nL.AHe(requestPermissionsConfig, interfaceC44533KyF, strArr);
        }
    }

    @Override // p000X.InterfaceC44607KzR
    public void BoJ(MediaResource mediaResource) {
        EBB ebb = this.A00.A04;
        C136646ar c136646ar = ((C136726b0) ebb).A00;
        ArrayList arrayListA0v = AnonymousClass001.A0v(((OneLineComposerView) c136646ar.A0B).A0w);
        arrayListA0v.add(mediaResource);
        c136646ar.A0B.D1G(arrayListA0v);
        ((C136726b0) ebb).A00.A0B.CxV(C0RG.A0Y);
    }

    @Override // p000X.InterfaceC44607KzR
    public void BuW() {
        EBB ebb = this.A00.A04;
        ((C136726b0) ebb).A00.A0B.D1G(AnonymousClass001.A0t());
        ((C136726b0) ebb).A00.A0B.CxV(C0RG.A0C);
    }

    @Override // p000X.InterfaceC44607KzR
    public void C4A(Intent intent) {
        this.A00.A04.BdG(intent, 1112);
    }

    @Override // p000X.InterfaceC44607KzR
    public void C91(ThreadKey threadKey) {
        C22367AkT c22367AkTA0G = C18O.A0G();
        if (c22367AkTA0G != null) {
            MediaPickerComposerKeyboardFactoryImplementation mediaPickerComposerKeyboardFactoryImplementation = this.A00;
            c22367AkTA0G.A0A(mediaPickerComposerKeyboardFactoryImplementation.A00, mediaPickerComposerKeyboardFactoryImplementation.A01, null, threadKey, CKZ.A07, null, "", new C22554AnZ(mediaPickerComposerKeyboardFactoryImplementation, 31), true, false);
        }
    }

    @Override // p000X.InterfaceC44607KzR
    public void CP7(MediaResource mediaResource, boolean z) {
        EBB ebb = this.A00.A04;
        C136646ar c136646ar = ((C136726b0) ebb).A00;
        ArrayList arrayListA0v = AnonymousClass001.A0v(((OneLineComposerView) c136646ar.A0B).A0w);
        AbstractC22359AkK.A1S(mediaResource, arrayListA0v);
        c136646ar.A0B.D1G(arrayListA0v);
        ((C136726b0) ebb).A00.A0B.CxV(z ? C0RG.A0C : C0RG.A0Y);
    }

    @Override // p000X.InterfaceC44607KzR
    public void CTK(ImmutableList immutableList) {
        this.A00.A04.Cv7(C5QV.A1M, immutableList, null);
    }

    @Override // p000X.InterfaceC44607KzR
    public void CfN(C6HV c6hv, MontageComposerFragmentParams.Builder builder) {
        C24750yX.A0G(c6hv, 0);
        C136646ar.A0P(((C136726b0) this.A00.A04).A00, c6hv, builder);
    }

    @Override // p000X.InterfaceC44607KzR
    public void Cze(boolean z) {
        ((OneLineComposerView) ((C136726b0) this.A00.A04).A00.A0B).A16 = z;
    }
}
