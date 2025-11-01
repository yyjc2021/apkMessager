package com.facebook.messaging.communitymessaging.plugins.multireact.reactiondecoration;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import p000X.C0X0;
import p000X.C113245Sz;
import p000X.C181488gO;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27791Ba;
import p000X.EnumC52332Tp;
import p000X.InterfaceC187048r6;

/* loaded from: classes5.dex */
public final class MultiReactPillDecoration {
    public final Context A00;
    public final C0X0 A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final InterfaceC187048r6 A09;
    public final C181488gO A0A;
    public final Capabilities A0B;

    public MultiReactPillDecoration(Context context, C0X0 c0x0, FbUserSession fbUserSession, InterfaceC187048r6 interfaceC187048r6, C181488gO c181488gO, Capabilities capabilities) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(interfaceC187048r6, 3);
        C24750yX.A0G(c0x0, 5);
        this.A00 = context;
        this.A0A = c181488gO;
        this.A09 = interfaceC187048r6;
        this.A0B = capabilities;
        this.A01 = c0x0;
        this.A02 = fbUserSession;
        this.A05 = C273318u.A01(context, 131404);
        this.A07 = C273518x.A00(67853);
        this.A08 = C27791Ba.A00(context, 67263);
        this.A06 = C273518x.A00(16710);
        this.A03 = C273318u.A00(68575);
        this.A04 = C273518x.A00(68126);
    }

    public static final boolean A00(MultiReactPillDecoration multiReactPillDecoration) {
        Boolean boolValueOf;
        multiReactPillDecoration.A07.A00.get();
        ThreadSummary threadSummary = multiReactPillDecoration.A0A.A05;
        EnumC52332Tp enumC52332Tp = null;
        ThreadKey threadKey = threadSummary != null ? threadSummary.A0i : null;
        Capabilities capabilities = multiReactPillDecoration.A0B;
        if (threadSummary != null) {
            boolValueOf = Boolean.valueOf(threadSummary.A2W);
            enumC52332Tp = threadSummary.A0U;
        } else {
            boolValueOf = null;
        }
        return C113245Sz.A00(enumC52332Tp, threadKey, capabilities, boolValueOf);
    }
}
