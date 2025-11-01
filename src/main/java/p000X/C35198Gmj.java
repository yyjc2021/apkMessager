package p000X;

import android.content.Context;
import android.widget.FrameLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.media.mediapicker.mediapickerenvironment.MediaPickerEnvironment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.composer.model.MontageComposerFragmentParams;
import com.facebook.messaging.montage.model.MontageBirthdayBucketPreview;
import com.facebook.messaging.montage.viewer.MontageViewerFragment;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.base.Preconditions;
import org.json.JSONException;

/* renamed from: X.Gmj, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35198Gmj implements HN5 {

    /* renamed from: $t */
    public final int f1875$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final String A03;
    public final String A04;

    public C35198Gmj(Object obj, Object obj2, Object obj3, String str, String str2, int i) {
        this.f1875$t = i;
        this.A00 = obj3;
        this.A03 = str;
        this.A04 = str2;
        this.A01 = obj2;
        this.A02 = obj;
    }

    @Override // p000X.HN5
    public final void CQk(FV1 fv1) throws JSONException, NumberFormatException {
        if (this.f1875$t != 0) {
            EHS ehs = (EHS) this.A00;
            String str = this.A03;
            String str2 = this.A04;
            C5QV c5qv = (C5QV) this.A01;
            Context context = (Context) this.A02;
            MontageViewerFragment montageViewerFragment = (MontageViewerFragment) ehs.A00;
            C5QF c5qfA04 = A6P.A04(ECF.A0K(montageViewerFragment), fv1.A00, (A6P) montageViewerFragment.A1N.get());
            C5QF.A00(c5qfA04, str);
            c5qfA04.A1k = str2;
            MontageViewerFragment.A0H(context, c5qv, AbstractC93734aB.A0g(c5qfA04), montageViewerFragment);
            MontageViewerFragment.A0O(montageViewerFragment);
            return;
        }
        MontageViewerFragment montageViewerFragment2 = (MontageViewerFragment) this.A00;
        String str3 = this.A03;
        String str4 = this.A04;
        Context context2 = (Context) this.A01;
        C25691C4m c25691C4m = (C25691C4m) this.A02;
        ThreadKey threadKey = fv1.A00;
        if (threadKey != null) {
            if (str3 == null) {
                str3 = "";
            }
            Capabilities capabilities = AbstractC33634Fst.A00;
            C30294EGz c30294EGz = montageViewerFragment2.A0E;
            if (c30294EGz != null && c30294EGz.A02 != null) {
                LithoView lithoView = (LithoView) montageViewerFragment2.A0V.A01();
                C41681s6 c41681s6 = lithoView.A0A;
                C30294EGz c30294EGz2 = montageViewerFragment2.A0E;
                Preconditions.checkNotNull(c30294EGz2);
                MontageBirthdayBucketPreview montageBirthdayBucketPreview = c30294EGz2.A02;
                Preconditions.checkNotNull(montageBirthdayBucketPreview);
                if (montageViewerFragment2.A0X == null) {
                    montageViewerFragment2.A0X = new C137236bs(c41681s6.A0C);
                    C27458CvS c27458CvS = (C27458CvS) montageViewerFragment2.A1D.get();
                    C137236bs c137236bs = montageViewerFragment2.A0X;
                    FbUserSession fbUserSessionA0K = ECF.A0K(montageViewerFragment2);
                    FrameLayout frameLayout = (FrameLayout) montageViewerFragment2.A0W.A01();
                    C866641o c866641o = (C866641o) montageViewerFragment2.A1P.get();
                    EnumC143056mU enumC143056mU = montageViewerFragment2.A0K;
                    C147906v1 c147906v1 = new C147906v1();
                    c147906v1.A0O = true;
                    c147906v1.A0L = true;
                    c147906v1.A00 = threadKey;
                    MediaPickerEnvironment mediaPickerEnvironment = new MediaPickerEnvironment(c147906v1);
                    MontageComposerFragmentParams.Builder builder = new MontageComposerFragmentParams.Builder();
                    C6HV c6hvA0K = ECJ.A0K(threadKey, builder, montageViewerFragment2);
                    builder.A0W = EnumC40731qI.A03 == montageViewerFragment2.A0Y;
                    builder.A02 = mediaPickerEnvironment;
                    builder.A0E = c6hvA0K;
                    c27458CvS.A00(frameLayout, montageViewerFragment2, fbUserSessionA0K, c41681s6, lithoView, montageViewerFragment2.A1U, c866641o, threadKey, builder.A00(), new C35200Gml(context2, montageBirthdayBucketPreview, montageViewerFragment2), montageViewerFragment2.A1b, enumC143056mU, capabilities, c137236bs, str3);
                }
                montageViewerFragment2.A0g = str4;
                montageViewerFragment2.A0V.A04();
                montageViewerFragment2.A0S.A04();
                AbstractC167517se.A02(montageViewerFragment2.A0X, C7VS.A00(str3));
            }
        }
        c25691C4m.A1h();
    }
}
