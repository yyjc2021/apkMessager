package com.facebook.messaging.threadlist.threaditemmenu.plugins.core.pinmenuitem;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.inbox.units.InboxTrackableItem;
import com.facebook.messaging.model.threads.ThreadSummary;
import p000X.AbstractC33111FkA;
import p000X.AbstractC68873Dk;
import p000X.AbstractC93754aD;
import p000X.C05A;
import p000X.C0RG;
import p000X.C140346hS;
import p000X.C18O;
import p000X.C1C7;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C30259EFm;
import p000X.C34420GQm;
import p000X.C82J;
import p000X.EnumC34131dQ;
import p000X.EnumC35341fo;
import p000X.GSZ;
import p000X.GTZ;

/* loaded from: classes7.dex */
public final class PinMenuItemImplementation {
    public Context A00;
    public EnumC35341fo A01;

    public final C34420GQm A00() {
        GSZ gsz = new GSZ();
        gsz.A00 = 40;
        gsz.A05(EnumC34131dQ.A60);
        Context context = this.A00;
        GSZ.A02(context, gsz, 2132034092);
        GSZ.A01(context, gsz, this.A01 == EnumC35341fo.A06 ? 2132020525 : 2132034093);
        return C34420GQm.A00(gsz, "msgr pin");
    }

    public final void A01(FbUserSession fbUserSession, InboxTrackableItem inboxTrackableItem, ThreadSummary threadSummary) throws NumberFormatException {
        C18O.A1K(fbUserSession, 0, threadSummary);
        C82J c82j = (C82J) C1C7.A05(fbUserSession, 66846);
        Context context = this.A00;
        EnumC35341fo enumC35341fo = this.A01;
        GTZ gtz = new GTZ(8, fbUserSession, this, inboxTrackableItem);
        C24750yX.A0H(context, 0, enumC35341fo);
        ((C140346hS) C273418w.A0D(c82j.A06)).A00().addResultCallback(new C30259EFm(7, context, gtz, threadSummary, c82j, enumC35341fo));
        if (inboxTrackableItem != null) {
            AbstractC68873Dk.A00(fbUserSession).A04(inboxTrackableItem, "longpressinbox:favorite", C05A.A07(AbstractC93754aD.A1b("at", AbstractC33111FkA.A00(C0RG.A0u))));
        }
    }
}
