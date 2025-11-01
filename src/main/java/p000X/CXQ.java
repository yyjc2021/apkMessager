package p000X;

import android.R;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public final class CXQ {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;

    public final void A00(Context context, C0X0 c0x0, FbUserSession fbUserSession, ThreadKey threadKey, ThreadThemeInfo threadThemeInfo, String str, String str2, boolean z) {
        FragmentActivity activity;
        boolean zA0Q = C24750yX.A0Q(0, context, fbUserSession);
        if (z) {
            String strValueOf = String.valueOf(threadThemeInfo.A0S);
            String str3 = str;
            View viewFindViewById = null;
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            graphQlQueryParamSetA0U.A06("theme_id", strValueOf);
            if (str == null) {
                str3 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
            }
            graphQlQueryParamSetA0U.A06("surface", str3);
            ListenableFuture listenableFutureA0t = AbstractC22359AkK.A0t(fbUserSession, C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(B88.class, "NMEBrandedThreadsConfigMutation", null, null, "fbandroid", 724693612, 0, 3328631814L, 3328631814L, false, zA0Q)));
            C28510Dc0 c28510Dc0 = new C28510Dc0((Function1) C29759Dxs.A00, 0);
            C1E5 c1e5 = C1E5.A01;
            C2AH c2ahA02 = C2AA.A02(c28510Dc0, listenableFutureA0t, c1e5);
            List listA11 = AbstractC22353AkE.A11(c0x0);
            C24750yX.A0C(listA11);
            Fragment fragment = (Fragment) AbstractC12100Xa.A0V(listA11);
            if (fragment != null && (activity = fragment.getActivity()) != null) {
                viewFindViewById = activity.findViewById(R.id.content);
            }
            C1E6.A0E(new C28531DcL(context, viewFindViewById, fbUserSession, AbstractC165647oU.A0L(this.A00, 69529), AbstractC22354AkF.A0U(context), this, threadThemeInfo, str), c2ahA02, c1e5);
            return;
        }
        if (threadKey != null) {
            C27199CqU c27199CqU = (C27199CqU) C273418w.A0D(this.A04);
            C56772gW c56772gW = new C56772gW();
            long j = threadThemeInfo.A0S;
            c56772gW.A0S = j;
            c56772gW.A0T = threadThemeInfo.A0T;
            ThreadThemeInfo threadThemeInfo2 = new ThreadThemeInfo(c56772gW);
            MailboxFeature mailboxFeatureA0Z = AbstractC22355AkG.A0Z(fbUserSession, 65701);
            String strA01 = ((C112785Qg) C273418w.A0D(c27199CqU.A01)).A01(threadKey);
            long j2 = threadThemeInfo2.A0S;
            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeatureA0Z, 0);
            C1070751e c1070751e = new C1070751e(interfaceExecutorC879147rA0P);
            int iA03 = AbstractC62092re.A03(c1070751e, "updateThemeForThreadWithThreadIdentifier");
            C18N.A1U(C18P.A1V(c1070751e, interfaceExecutorC879147rA0P, new C56317S0l(c1070751e, mailboxFeatureA0Z, strA01, iA03, zA0Q ? 1 : 0, j2), false), iA03);
            c1070751e.addResultCallback(new C22570Anp(57, context, c27199CqU, fbUserSession));
            String strBLV = threadThemeInfo.BLV();
            C24750yX.A0C(strBLV);
            EnumC26012CNm enumC26012CNmA00 = AbstractC26364CcG.A00(strBLV);
            if (threadKey.A15()) {
                C273418w.A0G(this.A02);
                AbstractC22359AkK.A0r(fbUserSession).A01(new DT5(enumC26012CNmA00, fbUserSession, str2, 4, j), threadKey.A01);
                return;
            }
            C273418w.A0G(this.A03);
            C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "messenger_customthreads_picker_save");
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A7f("picker_location", str2);
                AbstractC22354AkF.A19(c62112rgA0A);
                AbstractC22358AkJ.A18(c62112rgA0A, threadKey);
                c62112rgA0A.A5q(enumC26012CNmA00, "theme_type");
                c62112rgA0A.A7f("new_theme_color", String.valueOf(j));
                c62112rgA0A.Beo();
            }
        }
    }
}
