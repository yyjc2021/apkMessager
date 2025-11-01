package com.facebook.messaging.business.plugins.suggestasyoutype.topsheetcontainer;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.business.plugins.suggestedreply.model.ReplyEntry;
import com.facebook.messaging.business.plugins.suggestedreply.model.SuggestedReplyOpenTopSheetParams;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.HashMap;
import p000X.AbstractC272018e;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36439HSu;
import p000X.AnonymousClass001;
import p000X.C0M4;
import p000X.C0OO;
import p000X.C0X0;
import p000X.C18M;
import p000X.C18O;
import p000X.C37690Hv3;
import p000X.C40839JUq;
import p000X.C41664JlN;
import p000X.C41863Jqj;
import p000X.C62112rg;
import p000X.EBB;
import p000X.EnumC39794Iv1;
import p000X.EnumC56828SXq;
import p000X.IYB;
import p000X.JXV;
import p000X.K0A;
import p000X.KBE;
import p000X.KBF;

/* loaded from: classes8.dex */
public final class SAYTTopSheetContainerImplementation {
    public Context A00;
    public C0X0 A01;
    public FbUserSession A02;
    public C0M4 A03;
    public C0M4 A04;
    public LithoView A05;
    public C41863Jqj A06;
    public SuggestedReplyOpenTopSheetParams A07;
    public EBB A08;
    public MigColorScheme A09;

    public static void A00(Context context, FbUserSession fbUserSession, C41664JlN c41664JlN, EBB ebb, MigColorScheme migColorScheme) {
        ebb.BSc("biim_suggest_as_you_type");
        c41664JlN.A00();
        ebb.DAZ(new K0A(fbUserSession, context, 24), migColorScheme, context.getString(2132033744), context.getString(2132033745));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void A01(SAYTTopSheetContainerImplementation sAYTTopSheetContainerImplementation, SuggestedReplyOpenTopSheetParams suggestedReplyOpenTopSheetParams) {
        Context context;
        Object kbf;
        if (sAYTTopSheetContainerImplementation.A05 == null || suggestedReplyOpenTopSheetParams == null || (context = sAYTTopSheetContainerImplementation.A00) == null || sAYTTopSheetContainerImplementation.A08 == null) {
            return;
        }
        C40839JUq c40839JUq = (C40839JUq) AbstractC272018e.A05(115323);
        LithoView lithoView = sAYTTopSheetContainerImplementation.A05;
        FbUserSession fbUserSession = sAYTTopSheetContainerImplementation.A02;
        MigColorScheme migColorScheme = sAYTTopSheetContainerImplementation.A09;
        C0X0 c0x0 = sAYTTopSheetContainerImplementation.A01;
        HashMap mapA0w = AnonymousClass001.A0w();
        int i = 0;
        while (true) {
            ImmutableList immutableList = suggestedReplyOpenTopSheetParams.A02;
            if (i >= immutableList.size()) {
                lithoView.A10(c40839JUq.A00(context, c0x0, fbUserSession, suggestedReplyOpenTopSheetParams, migColorScheme, mapA0w));
                JXV jxv = (JXV) sAYTTopSheetContainerImplementation.A04.get();
                FbUserSession fbUserSession2 = sAYTTopSheetContainerImplementation.A02;
                long j = suggestedReplyOpenTopSheetParams.A00;
                C62112rg c62112rgA0A = C18O.A0A(jxv.A01(), C18M.A00(1036));
                if (c62112rgA0A.isSampled()) {
                    AbstractC36436HSr.A1I(c62112rgA0A);
                    C37690Hv3 c37690Hv3 = new C37690Hv3();
                    c37690Hv3.A07("suggestion_source", "");
                    AbstractC36439HSu.A1H(c37690Hv3, c62112rgA0A, fbUserSession2);
                    c62112rgA0A.A7f("consumer_id", Long.toString(j));
                    c62112rgA0A.A5q(EnumC56828SXq.SUGGEST_AS_YOU_TYPE, "suggestion_type");
                    c62112rgA0A.Beo();
                    return;
                }
                return;
            }
            ReplyEntry replyEntry = (ReplyEntry) immutableList.get(i);
            if (!mapA0w.containsKey(replyEntry.A01)) {
                C0OO.A00(sAYTTopSheetContainerImplementation.A07);
                EnumC39794Iv1 enumC39794Iv1 = replyEntry.A01;
                C0OO.A00(enumC39794Iv1);
                EBB ebb = sAYTTopSheetContainerImplementation.A08;
                C41664JlN c41664JlN = (C41664JlN) sAYTTopSheetContainerImplementation.A03.get();
                Context context2 = sAYTTopSheetContainerImplementation.A00;
                long j2 = sAYTTopSheetContainerImplementation.A07.A00;
                IYB iyb = (IYB) sAYTTopSheetContainerImplementation.A04.get();
                MigColorScheme migColorScheme2 = sAYTTopSheetContainerImplementation.A09;
                int iOrdinal = enumC39794Iv1.ordinal();
                if (iOrdinal == 3) {
                    kbf = new KBF(context2, fbUserSession, iyb, c41664JlN, ebb, migColorScheme2, j2);
                } else {
                    if (iOrdinal != 2) {
                        throw AnonymousClass001.A0L("Unknown Reply Type");
                    }
                    kbf = new KBE(context2, fbUserSession, iyb, c41664JlN, ebb, migColorScheme2, j2);
                }
                mapA0w.put(enumC39794Iv1, kbf);
            }
            i++;
        }
    }
}
