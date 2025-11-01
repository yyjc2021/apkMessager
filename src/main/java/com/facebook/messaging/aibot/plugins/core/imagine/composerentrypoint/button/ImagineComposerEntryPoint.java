package com.facebook.messaging.aibot.plugins.core.imagine.composerentrypoint.button;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import p000X.C0X0;
import p000X.C24750yX;
import p000X.EBB;

/* loaded from: classes5.dex */
public final class ImagineComposerEntryPoint {
    public String A00;
    public final Context A01;
    public final C0X0 A02;
    public final FbUserSession A03;
    public final EBB A04;
    public final ThreadKey A05;
    public final Capabilities A06;

    public ImagineComposerEntryPoint(Context context, C0X0 c0x0, FbUserSession fbUserSession, EBB ebb, ThreadKey threadKey, Capabilities capabilities) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(ebb, 2);
        C24750yX.A0G(capabilities, 3);
        C24750yX.A0G(threadKey, 4);
        C24750yX.A0G(fbUserSession, 5);
        C24750yX.A0G(c0x0, 6);
        this.A01 = context;
        this.A04 = ebb;
        this.A06 = capabilities;
        this.A05 = threadKey;
        this.A03 = fbUserSession;
        this.A02 = c0x0;
    }
}
