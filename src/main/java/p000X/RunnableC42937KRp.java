package p000X;

import android.view.View;
import android.widget.TextView;
import com.facebook.messaging.montage.composer.MontageComposerFragment;
import com.facebook.messaging.montage.composer.canvas.CanvasEditorView;
import com.facebook.messaging.montage.composer.model.MentionReshareModel;
import com.facebook.messaging.montage.model.MontageUser;
import com.facebook.messaging.photos.editing.MediaOverlayLayer;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.user.model.UserKey;
import com.facebook.user.tiles.UserTileView;

/* renamed from: X.KRp */
/* loaded from: classes8.dex */
public final class RunnableC42937KRp implements Runnable {
    public static final String __redex_internal_original_name = "MontageComposerFragment$3";
    public final /* synthetic */ MontageComposerFragment A00;

    public RunnableC42937KRp(MontageComposerFragment montageComposerFragment) {
        this.A00 = montageComposerFragment;
    }

    @Override // java.lang.Runnable
    public void run() {
        MediaOverlayLayer mediaOverlayLayer;
        MontageComposerFragment montageComposerFragment = this.A00;
        MentionReshareModel mentionReshareModel = montageComposerFragment.A0B.A0C;
        if (mentionReshareModel != null) {
            C42041JuR c42041JuR = montageComposerFragment.A04.A11;
            C42348K4b c42348K4b = c42041JuR.A0o;
            C38792Ia7 c38792Ia7 = c42348K4b.A0U;
            if (c38792Ia7 == null) {
                mediaOverlayLayer = new MediaOverlayLayer();
                c42348K4b.A0W.A05(mediaOverlayLayer);
            } else {
                mediaOverlayLayer = (MediaOverlayLayer) c38792Ia7.A06;
            }
            CanvasEditorView canvasEditorView = c42041JuR.A0a;
            View viewA0C = ECF.A0C(ECH.A06(canvasEditorView), canvasEditorView, C01932._name_removed__res_0x7f1e067a);
            TextView textViewA0D = ECF.A0D(viewA0C, R.id._name_removed__res_0x7f0b1223);
            UserTileView userTileView = (UserTileView) viewA0C.findViewById(R.id._name_removed__res_0x7f0b1224);
            MontageUser montageUser = mentionReshareModel.A01;
            textViewA0D.setText(montageUser.A02);
            UserKey userKey = montageUser.A01;
            userTileView.A03(C53512a1.A02(userKey));
            mediaOverlayLayer.A01 = mentionReshareModel.A02;
            mediaOverlayLayer.A02.add(viewA0C);
            mediaOverlayLayer.A09(mentionReshareModel.A00);
            mediaOverlayLayer.A00 = userKey.f3830id;
            C38792Ia7 c38792Ia72 = c42041JuR.A0o.A0U;
            if (c38792Ia72 != null) {
                c38792Ia72.A0K();
            }
        }
    }
}
