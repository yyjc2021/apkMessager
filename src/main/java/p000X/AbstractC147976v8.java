package p000X;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.fragment.app.Fragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.composer.MontageComposerActivity;
import com.facebook.messaging.montage.composer.model.MontageComposerFragmentParams;
import com.facebook.messaging.send.trigger.NavigationTrigger;

/* renamed from: X.6v8 */
/* loaded from: classes4.dex */
public abstract class AbstractC147976v8 {
    public static final InterfaceC164507mI A00(Context context, Bundle bundle, Fragment fragment, ThreadKey threadKey, C147966v7 c147966v7) {
        InterfaceC164507mI interfaceC164507mIA00;
        C24750yX.A0G(fragment, 2);
        Parcelable parcelable = bundle.getParcelable("trigger2");
        if (parcelable == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        NavigationTrigger navigationTrigger = (NavigationTrigger) parcelable;
        Object objA01 = AbstractC08260Ek.A01(MontageComposerFragmentParams.CREATOR, bundle.getParcelable("fragment_params"), MontageComposerFragmentParams.class);
        if (objA01 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        MontageComposerFragmentParams montageComposerFragmentParams = (MontageComposerFragmentParams) objA01;
        if (AbstractC31971Xk.A00(context)) {
            C0X0 childFragmentManager = fragment.getChildFragmentManager();
            C24750yX.A0C(childFragmentManager);
            MontageComposerFragmentParams.Builder builderA00 = montageComposerFragmentParams.A00();
            builderA00.A0W = true;
            builderA00.A0D = C6HY.A03;
            MontageComposerFragmentParams montageComposerFragmentParamsA00 = builderA00.A00();
            C24750yX.A0F(c147966v7);
            C24750yX.A0F(threadKey);
            interfaceC164507mIA00 = new DYa(childFragmentManager, threadKey, montageComposerFragmentParamsA00, c147966v7, navigationTrigger);
        } else {
            C147526uN c147526uN = new C147526uN();
            c147526uN.A01(bundle);
            c147526uN.A02 = fragment;
            c147526uN.A00 = 7376;
            c147526uN.A03 = MontageComposerActivity.class;
            interfaceC164507mIA00 = c147526uN.A00();
        }
        return interfaceC164507mIA00;
    }
}
