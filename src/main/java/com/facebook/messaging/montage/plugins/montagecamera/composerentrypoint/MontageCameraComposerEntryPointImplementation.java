package com.facebook.messaging.montage.plugins.montagecamera.composerentrypoint;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.composer.model.MontageComposerFragmentParams;
import p000X.AbstractC147896v0;
import p000X.AbstractC272018e;
import p000X.AbstractC93754aD;
import p000X.C0RU;
import p000X.C114775aW;
import p000X.C136646ar;
import p000X.C136726b0;
import p000X.C180058dK;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C2N6;
import p000X.C48202Ak;
import p000X.C6HV;
import p000X.C81463qK;
import p000X.EBB;
import p000X.EnumC34131dQ;

/* loaded from: classes5.dex */
public final class MontageCameraComposerEntryPointImplementation {
    public final Context A00;
    public final FbUserSession A01;
    public final EBB A02;
    public final ThreadSummary A03;

    public MontageCameraComposerEntryPointImplementation(Context context, FbUserSession fbUserSession, EBB ebb, ThreadSummary threadSummary) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(context, 2);
        C24750yX.A0G(ebb, 4);
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A03 = threadSummary;
        this.A02 = ebb;
    }

    public final C180058dK A00() {
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A1c;
        String string = this.A00.getString(2132020544);
        if (string != null) {
            return new C180058dK(null, enumC34131dQ, null, null, null, string, "camera", false, false, false);
        }
        C2N6.A07(string, "name");
        throw C0RU.createAndThrow();
    }

    public final void A01() {
        C81463qK c81463qK = (C81463qK) AbstractC272018e.A05(83179);
        C48202Ak c48202Ak = (C48202Ak) AbstractC93754aD.A0l(67037);
        C114775aW c114775aW = (C114775aW) C272118f.A01(68226);
        MontageComposerFragmentParams.Builder builder = new MontageComposerFragmentParams.Builder();
        builder.A04(AbstractC147896v0.A07(c81463qK));
        FbUserSession fbUserSession = this.A01;
        C6HV c6hv = C6HV.A0v;
        ThreadSummary threadSummary = this.A03;
        builder.A03(AbstractC147896v0.A04(fbUserSession, threadSummary, c81463qK, c6hv));
        if (c48202Ak.A01() && threadSummary != null) {
            builder.A06 = threadSummary;
        }
        C136646ar.A0P(((C136726b0) this.A02).A00, c6hv, builder);
        c114775aW.A0C("composer_tab_selected");
    }
}
