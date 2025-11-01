package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.media.mediapicker.mediapickerenvironment.MediaPickerEnvironment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.composer.MontageComposerActivity;
import com.facebook.messaging.montage.composer.model.MontageComposerFragmentParams;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import redex.C$StoreFenceHelper;

/* renamed from: X.6sx */
/* loaded from: classes4.dex */
public final class C146676sx {
    public final Fragment A00;
    public final C273418w A01;
    public final C131586Hi A02;
    public final C137236bs A03;
    public final C4H5 A04;
    public final C146666sw A05;
    public final FbUserSession A06;

    public C146676sx(Fragment fragment, FbUserSession fbUserSession, C131586Hi c131586Hi, C137236bs c137236bs, C4H5 c4h5, C146666sw c146666sw) {
        C24750yX.A0G(fragment, 1);
        C24750yX.A0G(c131586Hi, 4);
        C24750yX.A0G(fbUserSession, 6);
        this.A00 = fragment;
        this.A03 = c137236bs;
        this.A04 = c4h5;
        this.A02 = c131586Hi;
        this.A05 = c146666sw;
        this.A06 = fbUserSession;
        this.A01 = C273518x.A00(68199);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A00(ThreadKey threadKey, Integer num) {
        boolean z;
        C147536uP c147536uPA00;
        boolean zA0Q = C24750yX.A0Q(0, threadKey, num);
        FbUserSession fbUserSession = this.A06;
        String strA0i = C18P.A0i();
        boolean zA1X = C18N.A1X(C146646su.A00((C146646su) C273418w.A0D(this.A01)), 36324170511242597L);
        if (this.A05 != null) {
            z = C18N.A1X(C1CO.A03(), 72341598750580002L) == zA0Q;
        }
        MontageComposerFragmentParams.Builder builder = new MontageComposerFragmentParams.Builder();
        int iIntValue = num.intValue();
        builder.A0E = iIntValue != 0 ? iIntValue != zA0Q ? iIntValue != 2 ? iIntValue != 3 ? C6HV.A0z : C6HV.A0y : C6HV.A10 : C6HV.A11 : C6HV.A12;
        builder.A0D = zA1X ? C6HY.A09 : C6HY.A02;
        builder.A05 = threadKey;
        builder.A0G = null;
        builder.A02(null);
        C6HZ c6hz = C6HZ.A04;
        builder.A0R = AbstractC93734aB.A0y(c6hz);
        builder.A0A = c6hz;
        builder.A0O = strA0i;
        builder.A0Y = false;
        C137236bs c137236bs = this.A03;
        Context context = c137236bs.A00;
        builder.A0W = AbstractC31971Xk.A00(context);
        builder.A0a = false;
        C147906v1 c147906v1 = new C147906v1(MediaPickerEnvironment.A0Q);
        c147906v1.A07 = false;
        c147906v1.A0A = false;
        c147906v1.A0L = zA0Q;
        c147906v1.A0C = false;
        c147906v1.A0H = false;
        c147906v1.A0E = zA0Q;
        c147906v1.A08 = z;
        c147906v1.A0K = zA0Q;
        c147906v1.A00 = threadKey;
        c147906v1.A0O = false;
        c147906v1.A0N = false;
        builder.A02 = new MediaPickerEnvironment(c147906v1);
        MontageComposerFragmentParams montageComposerFragmentParamsA00 = builder.A00();
        if (zA1X) {
            Fragment fragment = this.A00;
            C0X0 childFragmentManager = fragment.getChildFragmentManager();
            C4H5 c4h5 = this.A04;
            C23071Awc c23071Awc = new C23071Awc();
            c23071Awc.A01 = fbUserSession;
            c23071Awc.A00 = fragment;
            c23071Awc.A02 = c137236bs;
            c23071Awc.A03 = c4h5;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            childFragmentManager.A1I(c23071Awc, false);
            C0X0 childFragmentManager2 = fragment.getChildFragmentManager();
            C24750yX.A0C(childFragmentManager2);
            NavigationTrigger navigationTriggerA03 = NavigationTrigger.A03("messenger_montage_media_picker");
            C159367dW c159367dW = new C159367dW();
            c159367dW.A00 = childFragmentManager2;
            c159367dW.A02 = navigationTriggerA03;
            c159367dW.A01 = montageComposerFragmentParamsA00;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c147536uPA00 = c159367dW;
        } else {
            Intent intentA1A = MontageComposerActivity.A1A(context, montageComposerFragmentParamsA00, NavigationTrigger.A03("messenger_montage_media_picker"));
            C147526uN c147526uN = new C147526uN();
            Bundle extras = intentA1A.getExtras();
            if (extras == null) {
                extras = Bundle.EMPTY;
            }
            C24750yX.A0F(extras);
            c147526uN.A01(extras);
            c147526uN.A02(this.A00);
            c147526uN.A00 = 7378;
            c147526uN.A03 = MontageComposerActivity.class;
            c147536uPA00 = c147526uN.A00();
        }
        C131586Hi c131586Hi = this.A02;
        Integer num2 = C0RG.A01;
        C2M9 c2m9 = threadKey.A06;
        C24750yX.A0B(c2m9);
        c131586Hi.A02(c2m9, num2, null, num, strA0i);
        c147536uPA00.BdM(c137236bs);
    }
}
