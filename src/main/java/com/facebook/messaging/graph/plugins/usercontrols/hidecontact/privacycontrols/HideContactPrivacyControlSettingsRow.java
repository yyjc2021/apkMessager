package com.facebook.messaging.graph.plugins.usercontrols.hidecontact.privacycontrols;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC22352AkD;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C18O;
import p000X.C273418w;
import p000X.C27486Cvv;
import p000X.C27602CyP;
import p000X.C34350GJk;
import p000X.C62112rg;
import p000X.EnumC56824SXm;
import p000X.Gv5;
import p000X.TRw;

/* loaded from: classes7.dex */
public final class HideContactPrivacyControlSettingsRow {
    public Context A00;
    public LifecycleOwner A01;
    public FbUserSession A02;
    public C273418w A03;
    public C273418w A04;

    public final C27602CyP A00() {
        C273418w.A0G(this.A03);
        Context context = this.A00;
        return C34350GJk.A00(TRw.A00(context), Gv5.A03(this, 26), C18N.A0t(context, 2132023521), context.getString(2132023520), "hidden_contacts");
    }

    public final void A01() {
        C27486Cvv c27486Cvv = (C27486Cvv) C273418w.A0D(this.A04);
        String strA0e = C18O.A0e();
        c27486Cvv.A01 = strA0e;
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c27486Cvv.A00), "msg_setting_privacy_event");
        if (c62112rgA0A.isSampled()) {
            if (strA0e == null) {
                throw AnonymousClass001.A0O();
            }
            c62112rgA0A.A7f("msg_setting_privacy_session_id", strA0e);
            AbstractC22352AkD.A1D(c62112rgA0A, "item_impression");
            c62112rgA0A.A6X("position", 2L);
            c62112rgA0A.A5q(EnumC56824SXm.HIDDEN_CONTACTS, "item");
            c62112rgA0A.Beo();
        }
    }
}
