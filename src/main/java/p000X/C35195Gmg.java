package p000X;

import android.content.Context;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.model.MontageBucket;
import com.facebook.messaging.montage.viewer.MontageViewerFragment;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.user.model.UserKey;
import com.google.common.base.Preconditions;

/* renamed from: X.Gmg, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35195Gmg implements HN5 {

    /* renamed from: $t */
    public final int f1873$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final String A03;

    public C35195Gmg(Object obj, Object obj2, Object obj3, String str, int i) {
        this.f1873$t = i;
        this.A00 = obj3;
        this.A01 = obj2;
        this.A03 = str;
        this.A02 = obj;
    }

    @Override // p000X.HN5
    public final void CQk(FV1 fv1) {
        MontageBucket montageBucket;
        int i = this.f1873$t;
        Object obj = this.A00;
        if (i == 0) {
            MontageViewerFragment montageViewerFragment = (MontageViewerFragment) obj;
            Message message = (Message) this.A01;
            String str = this.A03;
            Context context = (Context) this.A02;
            ThreadKey threadKey = fv1.A00;
            if (threadKey != null) {
                Message messageA00 = ((C32889Fe3) montageViewerFragment.A1J.get()).A00(ECF.A0K(montageViewerFragment), message, threadKey, str);
                C5QV c5qv = C5QV.A0v;
                C30294EGz c30294EGz = montageViewerFragment.A0E;
                MontageViewerFragment.A0I(context, c5qv, messageA00, montageViewerFragment, (c30294EGz == null || (montageBucket = c30294EGz.A03) == null) ? null : montageBucket.A02);
                return;
            }
            return;
        }
        EHS ehs = (EHS) obj;
        String str2 = this.A03;
        UserKey userKey = (UserKey) this.A01;
        Object obj2 = this.A02;
        MontageViewerFragment montageViewerFragment2 = (MontageViewerFragment) ehs.A00;
        Message messageA0J = ((A6P) montageViewerFragment2.A1N.get()).A0J(ECF.A0K(montageViewerFragment2), fv1.A00, str2);
        C5QQ c5qq = (C5QQ) ECG.A0t(montageViewerFragment2.A0B);
        EnumC143056mU enumC143056mU = montageViewerFragment2.A0K;
        C30290EGu c30290EGuA0L = ECJ.A0L(montageViewerFragment2);
        C24750yX.A0G(userKey, 1);
        FLZ flzA00 = AbstractC33182FlJ.A00(enumC143056mU, AnonymousClass001.A1N(((C46M) C273418w.A0D(c30290EGuA0L.A05)).BcN(userKey) ? 1 : 0));
        Preconditions.checkNotNull(montageViewerFragment2.A06);
        C1E6.A0C(montageViewerFragment2.A1R, new EGA(18, obj2, userKey, ehs), c5qq.A0O(C5QV.A0y, messageA0J, NavigationTrigger.A03(flzA00.loggingName), "messenger_montage_viewer"));
    }
}
