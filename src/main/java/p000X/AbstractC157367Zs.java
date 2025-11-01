package p000X;

import android.app.Activity;
import android.content.Context;
import com.facebook.messaging.media.mediapicker.mediapickerenvironment.MediaPickerEnvironment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.composer.MontageComposerFragment;
import com.facebook.messaging.montage.composer.model.MontageComposerFragmentParams;
import com.facebook.messaging.send.trigger.NavigationTrigger;

/* renamed from: X.7Zs */
/* loaded from: classes4.dex */
public abstract class AbstractC157367Zs {
    public static final void A00(Context context, C0X0 c0x0, ThreadKey threadKey, C6HV c6hv, MontageComposerFragmentParams.Builder builder, NavigationTrigger navigationTrigger, InterfaceC141096ir interfaceC141096ir) {
        C24750yX.A0G(c6hv, 1);
        C18P.A1K(context, c0x0);
        C24750yX.A0G(interfaceC141096ir, 6);
        boolean zA05 = C6HW.A05(c6hv);
        ((AbstractC186918qp) AbstractC272018e.A05(100811)).A03(AnonymousClass001.A1S(AnonymousClass039.A00(context, Activity.class)), zA05);
        C147906v1 c147906v1 = new C147906v1(MediaPickerEnvironment.A0Q);
        c147906v1.A00 = threadKey;
        c147906v1.A0N = true;
        c147906v1.A0L = true;
        c147906v1.A0C = true;
        MediaPickerEnvironment mediaPickerEnvironment = new MediaPickerEnvironment(c147906v1);
        if (builder.A0A != C6HZ.A04) {
            builder.A0A = C6HZ.A02;
        }
        builder.A02 = mediaPickerEnvironment;
        builder.A0E = c6hv;
        if (AnonymousClass039.A00(context, Activity.class) != null) {
            builder.A0D = C6HY.A02;
            builder.A05 = threadKey;
            interfaceC141096ir.DCR(builder.A00(), navigationTrigger);
        } else {
            builder.A0D = C6HY.A03;
            builder.A05 = threadKey;
            A01(c0x0, builder.A00(), navigationTrigger, 0);
        }
    }

    public static final void A01(C0X0 c0x0, MontageComposerFragmentParams montageComposerFragmentParams, NavigationTrigger navigationTrigger, int i) {
        C24750yX.A0G(navigationTrigger, 0);
        C24750yX.A0H(montageComposerFragmentParams, 1, c0x0);
        C4C1 c4c1A06 = (C4C1) c0x0.A0a("montage_composer");
        if (c4c1A06 == null) {
            c4c1A06 = MontageComposerFragment.A06(montageComposerFragmentParams, navigationTrigger);
        }
        if (c4c1A06.isAdded()) {
            return;
        }
        C0A7 c0a7 = new C0A7(c0x0);
        if (i == 0) {
            c4c1A06.A1G(c0a7, "montage_composer", true);
        } else {
            c0a7.A0S(c4c1A06, "montage_composer", i);
            c0a7.A07();
        }
    }
}
