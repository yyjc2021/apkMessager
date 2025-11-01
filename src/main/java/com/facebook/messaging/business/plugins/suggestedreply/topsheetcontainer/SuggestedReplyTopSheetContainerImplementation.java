package com.facebook.messaging.business.plugins.suggestedreply.topsheetcontainer;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.business.plugins.suggestedreply.model.ReplyEntry;
import com.facebook.messaging.business.plugins.suggestedreply.model.SuggestedReplyOpenTopSheetParams;
import com.facebook.messaging.composer.model.ComposerTopSheetOpenParams;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.HashMap;
import p000X.AbstractC272018e;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36439HSu;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C0X0;
import p000X.C18M;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C37692Hv5;
import p000X.C40839JUq;
import p000X.C41586Jk2;
import p000X.C62112rg;
import p000X.EBB;
import p000X.EnumC39794Iv1;
import p000X.EnumC56828SXq;
import p000X.JXV;
import p000X.KBD;

/* loaded from: classes8.dex */
public final class SuggestedReplyTopSheetContainerImplementation {
    public Context A00;
    public C0X0 A01;
    public FbUserSession A02;
    public C273418w A03;
    public LithoView A04;
    public ComposerTopSheetOpenParams A05;
    public EBB A06;
    public MigColorScheme A07;

    public static final void A00(FbUserSession fbUserSession, SuggestedReplyTopSheetContainerImplementation suggestedReplyTopSheetContainerImplementation) {
        ComposerTopSheetOpenParams composerTopSheetOpenParams;
        Context context;
        EBB ebb;
        if (suggestedReplyTopSheetContainerImplementation.A04 == null || (composerTopSheetOpenParams = suggestedReplyTopSheetContainerImplementation.A05) == null || (context = suggestedReplyTopSheetContainerImplementation.A00) == null || (ebb = suggestedReplyTopSheetContainerImplementation.A06) == null || !(composerTopSheetOpenParams instanceof SuggestedReplyOpenTopSheetParams)) {
            return;
        }
        SuggestedReplyOpenTopSheetParams suggestedReplyOpenTopSheetParams = (SuggestedReplyOpenTopSheetParams) composerTopSheetOpenParams;
        C40839JUq c40839JUq = (C40839JUq) AbstractC272018e.A05(115323);
        LithoView lithoView = suggestedReplyTopSheetContainerImplementation.A04;
        C24750yX.A0F(lithoView);
        MigColorScheme migColorScheme = suggestedReplyTopSheetContainerImplementation.A07;
        C0X0 c0x0 = suggestedReplyTopSheetContainerImplementation.A01;
        C41586Jk2 c41586Jk2 = (C41586Jk2) C273418w.A0D(suggestedReplyTopSheetContainerImplementation.A03);
        MigColorScheme migColorScheme2 = suggestedReplyTopSheetContainerImplementation.A07;
        HashMap mapA0w = AnonymousClass001.A0w();
        KBD kbd = new KBD(context, fbUserSession, c41586Jk2, ebb, migColorScheme2, suggestedReplyOpenTopSheetParams.A00);
        mapA0w.put(EnumC39794Iv1.A05, kbd);
        mapA0w.put(EnumC39794Iv1.A02, kbd);
        lithoView.A10(c40839JUq.A00(context, c0x0, fbUserSession, suggestedReplyOpenTopSheetParams, migColorScheme, mapA0w));
        if (suggestedReplyOpenTopSheetParams.A04) {
            JXV jxv = (JXV) AbstractC272018e.A05(115337);
            FbUserSession fbUserSession2 = suggestedReplyTopSheetContainerImplementation.A02;
            long j = suggestedReplyOpenTopSheetParams.A00;
            String str = ((ReplyEntry) AbstractC93744aC.A0g(suggestedReplyOpenTopSheetParams.A02, 0)).A09;
            C24750yX.A0H(fbUserSession2, 0, str);
            C62112rg c62112rgA0A = C18O.A0A(jxv.A01(), C18M.A00(1038));
            if (c62112rgA0A.isSampled()) {
                AbstractC36436HSr.A1I(c62112rgA0A);
                C37692Hv5 c37692Hv5 = new C37692Hv5();
                c37692Hv5.A07("suggestion_source", str);
                AbstractC36439HSu.A1H(c37692Hv5, c62112rgA0A, fbUserSession2);
                c62112rgA0A.A7f("consumer_id", String.valueOf(j));
                c62112rgA0A.A5q(EnumC56828SXq.SUGGESTED_REPLY, "suggestion_type");
                c62112rgA0A.Beo();
            }
        }
    }
}
