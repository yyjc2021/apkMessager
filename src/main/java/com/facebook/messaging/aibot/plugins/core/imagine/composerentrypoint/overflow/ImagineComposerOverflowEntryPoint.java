package com.facebook.messaging.aibot.plugins.core.imagine.composerentrypoint.overflow;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import p000X.C0X0;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.EBB;

/* loaded from: classes5.dex */
public final class ImagineComposerOverflowEntryPoint {
    public String A00;
    public final Context A01;
    public final C0X0 A02;
    public final FbUserSession A03;
    public final C273418w A04;
    public final C273418w A05;
    public final EBB A06;
    public final ThreadKey A07;
    public final Capabilities A08;

    public ImagineComposerOverflowEntryPoint(Context context, C0X0 c0x0, FbUserSession fbUserSession, EBB ebb, ThreadKey threadKey, Capabilities capabilities) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(ebb, 2);
        C24750yX.A0G(capabilities, 3);
        C24750yX.A0G(threadKey, 4);
        C24750yX.A0G(fbUserSession, 5);
        C24750yX.A0G(c0x0, 6);
        this.A01 = context;
        this.A06 = ebb;
        this.A08 = capabilities;
        this.A07 = threadKey;
        this.A03 = fbUserSession;
        this.A02 = c0x0;
        this.A04 = C273518x.A00(67762);
        this.A05 = C273318u.A00(69308);
    }
}
