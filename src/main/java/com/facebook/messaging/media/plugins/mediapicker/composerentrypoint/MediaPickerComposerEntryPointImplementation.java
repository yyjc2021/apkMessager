package com.facebook.messaging.media.plugins.mediapicker.composerentrypoint;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import p000X.AbstractC90674Kz;
import p000X.C0X0;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.EBB;

/* loaded from: classes5.dex */
public final class MediaPickerComposerEntryPointImplementation {
    public final Context A00;
    public final C0X0 A01;
    public final FbUserSession A02;
    public final AbstractC90674Kz A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final EBB A07;
    public final ThreadKey A08;
    public final Capabilities A09;

    public MediaPickerComposerEntryPointImplementation(Context context, C0X0 c0x0, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, EBB ebb, ThreadKey threadKey, Capabilities capabilities) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        C24750yX.A0G(abstractC90674Kz, 3);
        C24750yX.A0G(ebb, 4);
        C24750yX.A0G(threadKey, 5);
        C24750yX.A0G(c0x0, 6);
        C24750yX.A0G(capabilities, 7);
        this.A00 = context;
        this.A02 = fbUserSession;
        this.A03 = abstractC90674Kz;
        this.A07 = ebb;
        this.A08 = threadKey;
        this.A01 = c0x0;
        this.A09 = capabilities;
        this.A06 = C273318u.A00(69239);
        this.A05 = C273518x.A00(68226);
        this.A04 = C273318u.A00(164073);
    }
}
