package p000X;

import android.content.Context;
import android.os.Parcelable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.componentcreator.threadview.initparams.ThreadViewAiBotParamsMetadata;
import com.facebook.messaging.msys.thread.componentcreator.threadview.initparams.ThreadViewDisableComposerParamsMetadata;
import com.facebook.messaging.msys.thread.componentcreator.threadview.initparams.ThreadViewDisableProfileImgParamsMetadata;
import com.facebook.messaging.msys.thread.componentcreator.threadview.initparams.ThreadViewDisableTitleParamsMetadata;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.D0j, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC27699D0j {
    public static final ThreadViewAiBotParamsMetadata A00(Context context, EnumC28021Bz enumC28021Bz, Integer num, String str, String str2, C03R c03r, C03R c03r2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8) {
        Integer num2;
        Integer num3 = num;
        C74E c74e = z ? C74E.A04 : C74E.A02;
        Integer num4 = z3 ? null : -16777216;
        int iA04 = c03r2 != null ? AbstractC22356AkH.A04(c03r2) : -1459617793;
        int iA042 = c03r != null ? AbstractC22357AkI.A04(c03r) : -1459617793;
        C56772gW c56772gW = new C56772gW();
        c56772gW.A02(ImmutableList.m412of((Object) Integer.valueOf(iA04), (Object) Integer.valueOf(iA042)));
        c56772gW.A0J = -16777216;
        c56772gW.A04(ImmutableList.m412of((Object) (-854793), (Object) (-854793)));
        MigColorScheme migColorSchemeA0h = AbstractC22354AkF.A0h(context, 66204);
        c56772gW.A0M = migColorSchemeA0h.CsG(C29V.A0D);
        if (c03r2 != null && c03r != null) {
            c56772gW.A0J = migColorSchemeA0h.CsG(C29V.A09);
        }
        ThreadThemeInfo threadThemeInfo = new ThreadThemeInfo(c56772gW);
        if (!z3 || c03r == null) {
            num2 = null;
            if (!z3 || c03r == null) {
                num3 = null;
            }
        } else {
            num2 = (Integer) c03r.first;
        }
        return new ThreadViewAiBotParamsMetadata(enumC28021Bz, c74e, threadThemeInfo, null, null, null, null, num4, num2, num3, null, null, null, null, null, null, str, str2, null, null, null, null, null, null, false, false, false, false, false, false, true, false, false, false, false, false, false, true, false, false, false, false, false, false, true, false, false, true, z4, true, z3, z5, z2, true, true, true, !z3, false, z6, z6, z7, z8);
    }

    public static final C34251de A01(Context context, ThreadKey threadKey, InterfaceC30161EAv interfaceC30161EAv, EnumC28021Bz enumC28021Bz, C03R c03r, C03R c03r2, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean zA1a = AbstractC22361AkM.A1a(context, threadKey, enumC28021Bz);
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        C35821gg c35821ggA00 = C35811gf.A00();
        c35821ggA00.A01(ThreadViewAiBotParamsMetadata.A10, A00(context, enumC28021Bz, null, null, null, c03r, c03r2, false, z, z2, false, z3, z4, false, false));
        AnonymousClass289 anonymousClass289 = ThreadViewDisableTitleParamsMetadata.A01;
        ThreadViewDisableTitleParamsMetadata threadViewDisableTitleParamsMetadata = new ThreadViewDisableTitleParamsMetadata();
        threadViewDisableTitleParamsMetadata.A00 = zA1a;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c35821ggA00.A01(anonymousClass289, threadViewDisableTitleParamsMetadata);
        AnonymousClass289 anonymousClass2892 = ThreadViewDisableComposerParamsMetadata.A01;
        ThreadViewDisableComposerParamsMetadata threadViewDisableComposerParamsMetadata = new ThreadViewDisableComposerParamsMetadata();
        threadViewDisableComposerParamsMetadata.A00 = zA1a;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c35821ggA00.A01(anonymousClass2892, threadViewDisableComposerParamsMetadata);
        AnonymousClass289 anonymousClass2893 = ThreadViewDisableProfileImgParamsMetadata.A01;
        boolean zA13 = threadKey.A13();
        ThreadViewDisableProfileImgParamsMetadata threadViewDisableProfileImgParamsMetadata = new ThreadViewDisableProfileImgParamsMetadata();
        threadViewDisableProfileImgParamsMetadata.A00 = zA13;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c35821ggA00.A01(anonymousClass2893, threadViewDisableProfileImgParamsMetadata);
        C141006ie c141006ie = new C141006ie();
        c141006ie.A08 = threadKey;
        c141006ie.A0E = enumC28021Bz;
        ThreadViewParams threadViewParams = new ThreadViewParams(c141006ie);
        C34251de c34251deA00 = C143516nI.A00(null, threadViewParams.A08, threadViewParams.A0E, c35821ggA00.A00(), null, null, null, R.id._name_removed__res_0x7f0b0d28, false);
        if (interfaceC30161EAv != null) {
            c34251deA00.bottomSheetHostDelegate = interfaceC30161EAv;
        }
        return c34251deA00;
    }
}
