package com.facebook.messaging.publicchats.plugins.threadlist.voiceswitchconsentdialog;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import p000X.AbstractC29061Hl;
import p000X.C118315hS;
import p000X.C141006ie;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C29B;
import p000X.C35331fn;
import p000X.C84p;
import p000X.EnumC28021Bz;
import p000X.FKV;
import p000X.InterfaceC88804Cb;

/* loaded from: classes2.dex */
public final class VoiceSwitchConsentDialogImplementation {
    public static final C273418w A06 = C273318u.A00(68401);
    public static final C273418w A07 = C18N.A0L();
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C29B A04;
    public final InterfaceC88804Cb A05;

    public VoiceSwitchConsentDialogImplementation(Context context, FbUserSession fbUserSession, InterfaceC88804Cb interfaceC88804Cb, C29B c29b) {
        C18P.A1J(context, interfaceC88804Cb);
        this.A00 = context;
        this.A04 = c29b;
        this.A05 = interfaceC88804Cb;
        this.A01 = fbUserSession;
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 69567);
        this.A02 = C273518x.A00(68126);
    }

    public static final void A00(VoiceSwitchConsentDialogImplementation voiceSwitchConsentDialogImplementation) {
        C29B c29b = voiceSwitchConsentDialogImplementation.A04;
        ThreadSummary threadSummary = c29b.A01;
        if (threadSummary != null) {
            C141006ie c141006ie = new C141006ie();
            ThreadKey threadKey = threadSummary.A0i;
            C24750yX.A0C(threadKey);
            c141006ie.A08 = threadKey;
            c141006ie.A09 = C84p.A02(c29b, null, "thread_list");
            EnumC28021Bz enumC28021Bz = EnumC28021Bz.A2V;
            c141006ie.A02(enumC28021Bz);
            c141006ie.A0D = FKV.A02;
            c141006ie.A0b = true;
            ThreadViewParams threadViewParams = new ThreadViewParams(c141006ie);
            ((C118315hS) C273418w.A0D(voiceSwitchConsentDialogImplementation.A02)).A0E(voiceSwitchConsentDialogImplementation.A01, ((C35331fn) C273418w.A0D(voiceSwitchConsentDialogImplementation.A03)).A00, enumC28021Bz, Long.valueOf(threadKey.A04), "messenger_inbox:thread_list");
            voiceSwitchConsentDialogImplementation.A05.Cg9(c29b, threadViewParams);
        }
    }
}
