package p000X;

import com.facebook.messaging.montage.composer.MontageComposerFragment;
import com.facebook.messaging.montage.composer.model.MentionReshareModel;
import com.facebook.messaging.montage.composer.model.MontageComposerFragmentParams;
import com.facebook.p116ui.media.attachments.model.MediaResource;

/* loaded from: classes8.dex */
public final class KWZ implements Runnable {
    public static final String __redex_internal_original_name = "MontageComposerFragment$4";
    public final /* synthetic */ int A00;
    public final /* synthetic */ MontageComposerFragment A01;
    public final /* synthetic */ MediaResource A02;

    public KWZ(MontageComposerFragment montageComposerFragment, MediaResource mediaResource, int i) {
        this.A01 = montageComposerFragment;
        this.A02 = mediaResource;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        C40821JTx c40821JTx;
        MentionReshareModel mentionReshareModel;
        MontageComposerFragment montageComposerFragment = this.A01;
        C42349K4c c42349K4c = montageComposerFragment.A04;
        C0M4 c0m4 = c42349K4c.A0n;
        C41709JmE c41709JmE = (C41709JmE) c0m4.get();
        c0m4.get();
        if (!c41709JmE.A02(AbstractC105624xc.A01(c42349K4c.A01, new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, true))) {
            MontageComposerFragmentParams montageComposerFragmentParams = montageComposerFragment.A0B;
            if ((!C6HW.A07(montageComposerFragmentParams.A0E) || montageComposerFragmentParams.A0C == null) && !C6HV.A04.equals(montageComposerFragment.A0A)) {
                if (montageComposerFragment.A0B.A0A == C6HZ.A05) {
                    montageComposerFragment.A10();
                    return;
                }
                return;
            }
        }
        MontageComposerFragmentParams montageComposerFragmentParams2 = montageComposerFragment.A0B;
        if (!C6HW.A07(montageComposerFragmentParams2.A0E) || (mentionReshareModel = montageComposerFragmentParams2.A0C) == null) {
            c40821JTx = null;
        } else {
            C40820JTw c40820JTw = new C40820JTw();
            c40820JTw.A00 = mentionReshareModel.A00;
            c40821JTx = new C40821JTx(c40820JTw);
        }
        montageComposerFragment.A04.A0Z(c40821JTx, this.A02, this.A00);
    }
}
