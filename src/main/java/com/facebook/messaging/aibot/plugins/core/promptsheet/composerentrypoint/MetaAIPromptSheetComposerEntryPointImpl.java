package com.facebook.messaging.aibot.plugins.core.promptsheet.composerentrypoint;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import p000X.C0X0;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.EBB;

/* loaded from: classes5.dex */
public final class MetaAIPromptSheetComposerEntryPointImpl {
    public final Context A00;
    public final C0X0 A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final EBB A08;
    public final ThreadKey A09;
    public final MigColorScheme A0A;

    public MetaAIPromptSheetComposerEntryPointImpl(Context context, C0X0 c0x0, FbUserSession fbUserSession, EBB ebb, ThreadKey threadKey, MigColorScheme migColorScheme) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(c0x0, 2);
        C24750yX.A0G(fbUserSession, 3);
        C24750yX.A0G(ebb, 4);
        C24750yX.A0G(migColorScheme, 5);
        C24750yX.A0G(threadKey, 6);
        this.A00 = context;
        this.A01 = c0x0;
        this.A02 = fbUserSession;
        this.A08 = ebb;
        this.A0A = migColorScheme;
        this.A09 = threadKey;
        this.A03 = C273518x.A00(67762);
        this.A07 = C273518x.A00(68224);
        this.A04 = C273318u.A01(context, 82658);
        this.A06 = C273318u.A00(69308);
        this.A05 = C273318u.A00(67858);
    }
}
