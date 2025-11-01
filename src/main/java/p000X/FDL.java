package p000X;

import android.app.Activity;
import android.content.Context;
import com.facebook.messaging.location.nearbyplacespicker.NearbyPlacesPickerDialogFragment;
import com.facebook.messaging.location.picker.LocationPickerDialogFragment;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.montage.composer.MontageComposerActivity;
import com.facebook.messaging.montage.composer.model.MontageComposerFragmentParams;
import com.facebook.messaging.montage.model.art.ArtItem;
import com.facebook.messaging.montage.model.art.ArtPickerCategory;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.sharing.broadcastflow.intent.model.BroadcastFlowIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.ForwardIntentModel;
import com.facebook.p116ui.media.attachments.model.MediaResource;

/* loaded from: classes7.dex */
public final class FDL extends AbstractC21295AGb {

    /* renamed from: $t */
    public final int f1742$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public FDL(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f1742$t = i;
        this.A00 = obj3;
        this.A02 = obj;
        this.A01 = obj2;
        this.A03 = obj4;
    }

    @Override // p000X.AbstractC21295AGb, p000X.InterfaceC44533KyF
    public void onPermissionsGranted() {
        Message message;
        if (this.f1742$t == 0) {
            JT9 jt9 = (JT9) this.A03;
            NearbyPlacesPickerDialogFragment nearbyPlacesPickerDialogFragment = new NearbyPlacesPickerDialogFragment();
            nearbyPlacesPickerDialogFragment.A00 = new C40759JRe(jt9, (ArtItem) this.A00, (ArtPickerCategory) this.A01);
            ((LocationPickerDialogFragment) nearbyPlacesPickerDialogFragment).A01 = "FB_STORY";
            nearbyPlacesPickerDialogFragment.A1G(AbstractC22358AkJ.A0L(jt9.A00), "LOCATION_SHARE_FRAGMENT_TAG", true);
            return;
        }
        C35482Gt3 c35482Gt3 = (C35482Gt3) this.A00;
        C6HV c6hv = (C6HV) this.A01;
        MediaResource mediaResource = (MediaResource) this.A03;
        String strA00 = AbstractC165597oP.A00(620);
        Context context = c35482Gt3.A0C.getContext();
        if (context != null) {
            ((AbstractC186918qp) C273418w.A0D(c35482Gt3.A04)).A03(true, false);
            MontageComposerFragmentParams.Builder builder = new MontageComposerFragmentParams.Builder();
            builder.A0D = C6HY.A02;
            builder.A0E = c6hv;
            builder.A04(AnonymousClass001.A0t());
            builder.A0A = C6HZ.A05;
            builder.A0G = mediaResource;
            BroadcastFlowIntentModel broadcastFlowIntentModel = c35482Gt3.A0A;
            if (broadcastFlowIntentModel instanceof ForwardIntentModel) {
                C24750yX.A0K(broadcastFlowIntentModel, "null cannot be cast to non-null type com.facebook.messaging.sharing.broadcastflow.intent.model.ForwardIntentModel");
                message = ((ForwardIntentModel) broadcastFlowIntentModel).A00;
            } else {
                message = null;
            }
            builder.A04 = message;
            AbstractC10200Or.A06((Activity) context, MontageComposerActivity.A1A(context, builder.A00(), NavigationTrigger.A03(strA00)), 100);
        }
    }

    @Override // p000X.AbstractC21295AGb, p000X.InterfaceC44533KyF
    public void onPermissionsNotGranted(String[] strArr, String[] strArr2) {
    }
}
