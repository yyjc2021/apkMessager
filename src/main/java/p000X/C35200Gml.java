package p000X;

import android.content.Context;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.montage.model.MontageBirthdayBucketPreview;
import com.facebook.messaging.montage.viewer.MontageViewerFragment;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.user.model.UserKey;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.Gml, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35200Gml implements InterfaceC30079E7q {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ MontageBirthdayBucketPreview A01;
    public final /* synthetic */ MontageViewerFragment A02;

    public C35200Gml(Context context, MontageBirthdayBucketPreview montageBirthdayBucketPreview, MontageViewerFragment montageViewerFragment) {
        this.A02 = montageViewerFragment;
        this.A01 = montageBirthdayBucketPreview;
        this.A00 = context;
    }

    @Override // p000X.InterfaceC30079E7q
    public void CTR(final Message message, String str) {
        MontageViewerFragment montageViewerFragment = this.A02;
        montageViewerFragment.A0h = true;
        final MontageBirthdayBucketPreview montageBirthdayBucketPreview = this.A01;
        final UserKey userKey = montageBirthdayBucketPreview.A00.A0n;
        MontageViewerFragment.A0O(montageViewerFragment);
        Context context = this.A00;
        HN5 hn5 = new HN5() { // from class: X.Gmd
            @Override // p000X.HN5
            public final void CQk(FV1 fv1) {
                C35200Gml c35200Gml = this;
                Message message2 = message;
                UserKey userKey2 = userKey;
                MontageBirthdayBucketPreview montageBirthdayBucketPreview2 = montageBirthdayBucketPreview;
                MontageViewerFragment montageViewerFragment2 = c35200Gml.A02;
                C5QQ c5qq = (C5QQ) ECG.A0t(montageViewerFragment2.A0B);
                EnumC143056mU enumC143056mU = montageViewerFragment2.A0K;
                C30290EGu c30290EGuA0L = ECJ.A0L(montageViewerFragment2);
                C24750yX.A0G(userKey2, 1);
                FLZ flzA00 = AbstractC33182FlJ.A00(enumC143056mU, AnonymousClass001.A1N(((C46M) C273418w.A0D(c30290EGuA0L.A05)).BcN(userKey2) ? 1 : 0));
                Preconditions.checkNotNull(montageViewerFragment2.A06);
                ListenableFuture listenableFutureA0O = c5qq.A0O(C5QV.A0y, message2, NavigationTrigger.A03(flzA00.loggingName), "messenger_montage_viewer");
                C1E6.A0C(montageViewerFragment2.A1R, new EGA(19, montageBirthdayBucketPreview2, userKey2, c35200Gml), listenableFutureA0O);
            }
        };
        C30294EGz c30294EGz = montageViewerFragment.A0E;
        Preconditions.checkState(AnonymousClass001.A1S(c30294EGz));
        Preconditions.checkState(c30294EGz.A02 != null);
        MontageViewerFragment.A0J(context, new C35193Gme(message, hn5, montageViewerFragment, 0), montageViewerFragment);
    }
}
