package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.facebook.messaging.media.plugins.swipeablemediatray.composerlifecycle.SwipeableMediaTrayComposerLifecycleImplementation;
import com.facebook.messaging.montage.composer.model.MontageComposerFragmentParams;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.p116ui.media.attachments.source.MediaResourceSendSource;
import java.io.FileNotFoundException;

/* renamed from: X.Dfu, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28733Dfu implements Runnable {
    public static final String __redex_internal_original_name = "SwipeableMediaTrayComposerLifecycleImplementation$onActivityResult$1";
    public final /* synthetic */ Intent A00;
    public final /* synthetic */ SwipeableMediaTrayComposerLifecycleImplementation A01;

    public RunnableC28733Dfu(Intent intent, SwipeableMediaTrayComposerLifecycleImplementation swipeableMediaTrayComposerLifecycleImplementation) {
        this.A01 = swipeableMediaTrayComposerLifecycleImplementation;
        this.A00 = intent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MediaResource mediaResourceA0p;
        SwipeableMediaTrayComposerLifecycleImplementation swipeableMediaTrayComposerLifecycleImplementation = this.A01;
        Intent intent = this.A00;
        String type = intent.getType();
        Context context = swipeableMediaTrayComposerLifecycleImplementation.A00;
        C32994Fgt c32994Fgt = (C32994Fgt) C273318u.A05(context, 100992);
        C6HV c6hv = C6HV.A17;
        MediaResourceSendSource mediaResourceSendSource = new MediaResourceSendSource(AbstractC157977az.A01(c6hv, 3, true), C5VZ.A07, "GooglePhotos");
        try {
            C0MD c0md = new C0MD();
            Uri data = intent.getData();
            C24750yX.A0K(data, AbstractC76793hO.A00(196));
            C0MD.A05(context, data, c0md, null, null);
            Uri uriFromFile = Uri.fromFile(c0md.A0A());
            C24750yX.A0F(uriFromFile);
            C5VS c5vsA00 = c32994Fgt.A00(uriFromFile, uriFromFile, type);
            c5vsA00.A09(mediaResourceSendSource);
            mediaResourceA0p = AbstractC93734aB.A0p(c5vsA00);
        } catch (FileNotFoundException unused) {
            mediaResourceA0p = null;
        }
        MontageComposerFragmentParams.Builder builder = new MontageComposerFragmentParams.Builder();
        builder.A0E = c6hv;
        builder.A0A = C6HZ.A05;
        builder.A04(AnonymousClass001.A0t());
        builder.A0b = true;
        builder.A0O = C18P.A0i();
        builder.A0G = mediaResourceA0p;
        builder.A0D = C6HY.A09;
        C180208df c180208dfA00 = C136696ax.A00(swipeableMediaTrayComposerLifecycleImplementation.A03);
        builder.A05 = c180208dfA00 != null ? c180208dfA00.A01 : null;
        builder.A06 = c180208dfA00 != null ? c180208dfA00.A02 : null;
        AbstractC157367Zs.A01(swipeableMediaTrayComposerLifecycleImplementation.A01, builder.A00(), NavigationTrigger.A03("messenger_montage_swipeable_media_picker"), 0);
    }
}
