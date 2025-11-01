package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.media.mediapicker.mediapickerenvironment.MediaPickerEnvironment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.composer.model.MontageComposerFragmentParams;

/* renamed from: X.J7b, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40261J7b {
    public Context A00;
    public C0X0 A01;
    public FbUserSession A02;
    public C273418w A03;
    public ThreadKey A04;
    public ThreadSummary A05;

    public final MontageComposerFragmentParams.Builder A00() {
        FbUserSession fbUserSession = this.A02;
        ThreadKey threadKey = this.A04;
        C6HY c6hy = C6HY.A02;
        C81463qK c81463qK = (C81463qK) C273418w.A0D(this.A03);
        Context context = this.A00;
        AbstractC93764aE.A0k(0, fbUserSession, c81463qK, context);
        C6HV c6hv = C6HV.A18;
        J7G j7g = (J7G) C1C7.A05(fbUserSession, 101167);
        MontageComposerFragmentParams.Builder builder = new MontageComposerFragmentParams.Builder();
        builder.A0E = c6hv;
        builder.A0D = c6hy;
        builder.A05 = threadKey;
        builder.A04(AbstractC147896v0.A06(fbUserSession, c81463qK, j7g, c6hv));
        builder.A0A = C6HZ.A02;
        MediaPickerEnvironment mediaPickerEnvironment = MediaPickerEnvironment.A0Q;
        builder.A02 = mediaPickerEnvironment;
        C6HV c6hv2 = C6HV.A16;
        builder.A03(AbstractC147896v0.A08(c81463qK, c6hv2));
        builder.A0Y = false;
        C147906v1 c147906v1 = new C147906v1(mediaPickerEnvironment);
        boolean z = false;
        if (threadKey != null && threadKey.A16()) {
            z = true;
        }
        c147906v1.A0N = !z;
        boolean z2 = false;
        if (threadKey != null && threadKey.A16()) {
            z2 = true;
        }
        c147906v1.A0O = !z2;
        c147906v1.A0L = true;
        c147906v1.A00 = threadKey;
        builder.A02 = new MediaPickerEnvironment(c147906v1);
        EnumC131566Hd enumC131566HdA01 = AbstractC147896v0.A01(context, fbUserSession, c6hv);
        C24750yX.A0G(enumC131566HdA01, 0);
        builder.A09 = enumC131566HdA01;
        MontageComposerFragmentParams montageComposerFragmentParamsA00 = builder.A00();
        MontageComposerFragmentParams.Builder builder2 = new MontageComposerFragmentParams.Builder();
        builder2.A01(montageComposerFragmentParamsA00);
        builder2.A0E = c6hv2;
        return builder2;
    }
}
