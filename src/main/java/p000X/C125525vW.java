package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.messaging.media.mediapicker.mediapickerenvironment.MediaPickerEnvironment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.composer.MontageComposerActivity;
import com.facebook.messaging.montage.composer.model.MontageComposerFragmentParams;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;

/* renamed from: X.5vW */
/* loaded from: classes4.dex */
public final class C125525vW {
    public final C273418w A01 = C273318u.A00(83179);
    public final C273418w A00 = C273518x.A00(69506);

    public static final MontageComposerFragmentParams.Builder A00(ThreadKey threadKey, C6HZ c6hz, C125525vW c125525vW, ImmutableSet immutableSet) {
        MontageComposerFragmentParams.Builder builder = new MontageComposerFragmentParams.Builder();
        builder.A0E = C6HV.A0v;
        builder.A0D = C6HY.A02;
        builder.A05 = threadKey;
        builder.A02(immutableSet);
        builder.A04(c125525vW.A02(c6hz));
        builder.A0A = c6hz;
        builder.A0Y = false;
        builder.A0a = !(threadKey.A16());
        return builder;
    }

    public static final MontageComposerFragmentParams.Builder A01(ThreadKey threadKey, C6HZ c6hz, C125525vW c125525vW, ImmutableSet immutableSet) {
        MontageComposerFragmentParams.Builder builder = new MontageComposerFragmentParams.Builder();
        builder.A0E = C6HV.A0v;
        builder.A0D = C6HY.A02;
        builder.A05 = threadKey;
        builder.A02(immutableSet);
        builder.A04(c125525vW.A02(c6hz));
        builder.A0A = c6hz;
        builder.A0Y = false;
        boolean z = false;
        if (threadKey != null && threadKey.A16()) {
            z = true;
        }
        builder.A0a = !z;
        return builder;
    }

    private final ImmutableList A02(C6HZ c6hz) {
        int iOrdinal = c6hz.ordinal();
        if (iOrdinal == 1) {
            return AbstractC147896v0.A07((C81463qK) this.A01.A00.get());
        }
        ImmutableList immutableListM410of = iOrdinal != 0 ? ImmutableList.m410of() : ImmutableList.m411of((Object) C6HZ.A04);
        C24750yX.A0C(immutableListM410of);
        return immutableListM410of;
    }

    public final Bundle A03(Context context, ThreadKey threadKey, ImmutableSet immutableSet) {
        boolean zA0V = C24750yX.A0V(context, threadKey);
        MontageComposerFragmentParams.Builder builderA00 = A00(threadKey, C6HZ.A04, this, immutableSet);
        C147906v1 c147906v1 = new C147906v1(MediaPickerEnvironment.A0Q);
        c147906v1.A00 = threadKey;
        boolean zA16 = threadKey.A16();
        c147906v1.A0O = !(zA16 == zA0V);
        c147906v1.A0N = !AnonymousClass001.A1P(zA16 ? 1 : 0, zA0V ? 1 : 0);
        builderA00.A02 = new MediaPickerEnvironment(c147906v1);
        Bundle extras = MontageComposerActivity.A1A(context, builderA00.A00(), NavigationTrigger.A03("messenger_montage_media_picker")).getExtras();
        if (extras != null) {
            return extras;
        }
        throw AnonymousClass001.A0O();
    }

    public final Bundle A04(Context context, ThreadKey threadKey, ImmutableSet immutableSet) {
        C24750yX.A0G(context, 0);
        MontageComposerFragmentParams.Builder builderA01 = A01(threadKey, C6HZ.A04, this, immutableSet);
        C147906v1 c147906v1 = new C147906v1(MediaPickerEnvironment.A0Q);
        c147906v1.A00 = threadKey;
        boolean z = false;
        if (threadKey != null && threadKey.A16()) {
            z = true;
        }
        c147906v1.A0O = !z;
        boolean z2 = false;
        if (threadKey != null && threadKey.A16()) {
            z2 = true;
        }
        c147906v1.A0N = !z2;
        builderA01.A02 = new MediaPickerEnvironment(c147906v1);
        Bundle extras = MontageComposerActivity.A1A(context, builderA01.A00(), NavigationTrigger.A03("messenger_montage_media_picker")).getExtras();
        if (extras != null) {
            return extras;
        }
        throw AnonymousClass001.A0O();
    }

    public final MontageComposerFragmentParams A05(ThreadKey threadKey, ImmutableSet immutableSet) {
        C24750yX.A0G(threadKey, 0);
        MontageComposerFragmentParams.Builder builderA00 = A00(threadKey, C6HZ.A05, this, immutableSet);
        builderA00.A0E = C6HV.A17;
        builderA00.A0b = true;
        return builderA00.A00();
    }
}
