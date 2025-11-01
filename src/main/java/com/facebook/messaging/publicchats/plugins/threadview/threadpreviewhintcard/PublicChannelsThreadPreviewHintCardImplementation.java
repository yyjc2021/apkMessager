package com.facebook.messaging.publicchats.plugins.threadview.threadpreviewhintcard;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.GroupThreadData;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.feature.threadpreview.params.ThreadPreviewParams;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import p000X.A7n;
import p000X.A83;
import p000X.A84;
import p000X.A8B;
import p000X.AbstractC29061Hl;
import p000X.AbstractC50862Ofx;
import p000X.C135196Vp;
import p000X.C179708cY;
import p000X.C187208rO;
import p000X.C18N;
import p000X.C22369AkV;
import p000X.C23910BQn;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C2Mz;
import p000X.C2TH;
import p000X.C30185ECc;
import p000X.EnumC28021Bz;
import p000X.EnumC94054aj;
import p000X.InterfaceC165037nE;
import p000X.Pj8;
import p000X.SJ0;

/* loaded from: classes5.dex */
public final class PublicChannelsThreadPreviewHintCardImplementation {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public ThreadSummary A09;
    public InterfaceC165037nE A0A;
    public C135196Vp A0B;
    public ThreadViewParams A0C;
    public MigColorScheme A0D;
    public CharSequence A0E;

    public static final C23910BQn A00(PublicChannelsThreadPreviewHintCardImplementation publicChannelsThreadPreviewHintCardImplementation, boolean z) {
        GroupThreadData groupThreadDataAqk;
        String strA0t;
        View.OnClickListener onClickListener;
        int i;
        C135196Vp c135196Vp;
        if (C18N.A1X(C273418w.A08(publicChannelsThreadPreviewHintCardImplementation.A04), 36318990788148060L)) {
            Context context = publicChannelsThreadPreviewHintCardImplementation.A00;
            C24750yX.A0G(context, 0);
            strA0t = C18N.A0t(context, 2132021664);
            onClickListener = A83.A00;
        } else {
            if (A04(publicChannelsThreadPreviewHintCardImplementation)) {
                Context context2 = publicChannelsThreadPreviewHintCardImplementation.A00;
                if (z) {
                    C24750yX.A0G(context2, 0);
                    i = 2132021664;
                } else {
                    C24750yX.A0G(context2, 0);
                    i = 2132021663;
                }
                return new C23910BQn(new A7n(1, publicChannelsThreadPreviewHintCardImplementation, z), (z && (c135196Vp = publicChannelsThreadPreviewHintCardImplementation.A0B) != null && c135196Vp.A00.A00) ? EnumC94054aj.A03 : EnumC94054aj.A02, C18N.A0t(context2, i), null, true, z);
            }
            ThreadSummary threadSummary = publicChannelsThreadPreviewHintCardImplementation.A09;
            if (threadSummary == null || (groupThreadDataAqk = threadSummary.Aqk()) == null || !groupThreadDataAqk.A0F) {
                boolean zA03 = A03(publicChannelsThreadPreviewHintCardImplementation);
                Context context3 = publicChannelsThreadPreviewHintCardImplementation.A00;
                if (zA03) {
                    return new C23910BQn(A8B.A00(publicChannelsThreadPreviewHintCardImplementation, 28), EnumC94054aj.A02, C18N.A0t(context3, 2132023337), null, true, true);
                }
                C24750yX.A0G(context3, 0);
                String strA0t2 = C18N.A0t(context3, 2132021664);
                A8B a8bA00 = A8B.A00(publicChannelsThreadPreviewHintCardImplementation, 29);
                C135196Vp c135196Vp2 = publicChannelsThreadPreviewHintCardImplementation.A0B;
                return new C23910BQn(a8bA00, (c135196Vp2 == null || !c135196Vp2.A00.A00) ? EnumC94054aj.A02 : EnumC94054aj.A03, strA0t2, null, true, true);
            }
            strA0t = C18N.A0t(publicChannelsThreadPreviewHintCardImplementation.A00, 2132023336);
            onClickListener = A84.A00;
        }
        return new C23910BQn(onClickListener, EnumC94054aj.A02, strA0t, null, false, false);
    }

    public static final String A01(PublicChannelsThreadPreviewHintCardImplementation publicChannelsThreadPreviewHintCardImplementation) {
        ThreadPreviewParams threadPreviewParams;
        Pj8 pj8;
        String str;
        ThreadViewParams threadViewParams = publicChannelsThreadPreviewHintCardImplementation.A0C;
        if (threadViewParams != null && (threadPreviewParams = threadViewParams.A0F) != null && (pj8 = threadPreviewParams.A01) != null && (str = pj8.mValue) != null) {
            return str;
        }
        String str2 = Pj8.A0r.mValue;
        C24750yX.A0C(str2);
        return str2;
    }

    public static final void A02(PublicChannelsThreadPreviewHintCardImplementation publicChannelsThreadPreviewHintCardImplementation) {
        String strName;
        EnumC28021Bz enumC28021Bz;
        ThreadSummary threadSummary = publicChannelsThreadPreviewHintCardImplementation.A09;
        if (threadSummary != null) {
            C179708cY c179708cY = (C179708cY) C273418w.A0D(publicChannelsThreadPreviewHintCardImplementation.A06);
            ThreadKey threadKey = threadSummary.A0i;
            C24750yX.A0C(threadKey);
            c179708cY.A05(threadKey);
            C179708cY c179708cY2 = (C179708cY) C273418w.A0D(publicChannelsThreadPreviewHintCardImplementation.A06);
            FbUserSession fbUserSession = publicChannelsThreadPreviewHintCardImplementation.A01;
            c179708cY2.A07(threadKey, "attempt_to_join_channel_started");
            ThreadSummary threadSummary2 = publicChannelsThreadPreviewHintCardImplementation.A09;
            if (threadSummary2 != null && threadSummary2.A2F) {
                if (C2TH.A08(threadSummary)) {
                    ((C30185ECc) C273418w.A0D(publicChannelsThreadPreviewHintCardImplementation.A03)).A0H(fbUserSession, A01(publicChannelsThreadPreviewHintCardImplementation), threadKey.A04);
                } else if (C2TH.A07(threadSummary)) {
                    C22369AkV c22369AkV = C22369AkV.A00;
                    long j = threadKey.A04;
                    String strA01 = A01(publicChannelsThreadPreviewHintCardImplementation);
                    ThreadViewParams threadViewParams = publicChannelsThreadPreviewHintCardImplementation.A0C;
                    if (threadViewParams == null || (enumC28021Bz = threadViewParams.A0E) == null || (strName = enumC28021Bz.name()) == null) {
                        strName = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                    }
                    c22369AkV.A0B(j, strA01, strName);
                }
            }
            ((SJ0) AbstractC29061Hl.A06(fbUserSession, 68617)).A01(null, new C187208rO(publicChannelsThreadPreviewHintCardImplementation, 26), A01(publicChannelsThreadPreviewHintCardImplementation), threadKey.A04);
        }
    }

    public static final boolean A03(PublicChannelsThreadPreviewHintCardImplementation publicChannelsThreadPreviewHintCardImplementation) {
        GroupThreadData groupThreadDataAqk;
        ThreadSummary threadSummary = publicChannelsThreadPreviewHintCardImplementation.A09;
        return ((threadSummary == null || (groupThreadDataAqk = threadSummary.Aqk()) == null) ? null : groupThreadDataAqk.A05) == C2Mz.A02;
    }

    public static final boolean A04(PublicChannelsThreadPreviewHintCardImplementation publicChannelsThreadPreviewHintCardImplementation) {
        ThreadSummary threadSummary = publicChannelsThreadPreviewHintCardImplementation.A09;
        if (threadSummary == null || !threadSummary.A2F) {
            return C24750yX.areEqual(A01(publicChannelsThreadPreviewHintCardImplementation), AbstractC50862Ofx.A00(40)) && C18N.A1X(C273418w.A08(publicChannelsThreadPreviewHintCardImplementation.A04), 36318990782577453L);
        }
        return true;
    }
}
