package com.facebook.presence.note.plugins.notesnotif.pushdatahandler;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.notify.NotesNotification;
import com.facebook.push.constants.PushProperty;
import p000X.AbstractC38141kx;
import p000X.AbstractC93744aC;
import p000X.C0FA;
import p000X.C110905Ic;
import p000X.C126235wo;
import p000X.C126325wx;
import p000X.C273418w;
import p000X.ECF;
import p000X.ECI;
import p000X.EnumC126405xC;
import p000X.EnumC83273tb;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class NotesNotificationPushDataHandlerImpl {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C126235wo A03;

    public final EnumC126405xC A00(PushProperty pushProperty, AbstractC38141kx abstractC38141kx) throws NumberFormatException {
        AbstractC38141kx abstractC38141kxA0h = ECI.A0h(this.A01, abstractC38141kx);
        if (abstractC38141kxA0h != null) {
            String strA0J = C0FA.A0J(ECF.A13(abstractC38141kx), null);
            String strA0q = AbstractC93744aC.A0q(abstractC38141kx, "message", null);
            C273418w.A0G(this.A01);
            String strA0q2 = AbstractC93744aC.A0q(abstractC38141kxA0h, "n_c", null);
            C273418w.A0G(this.A01);
            String strA0q3 = AbstractC93744aC.A0q(abstractC38141kxA0h, "n_i", null);
            ThreadKey threadKeyA02 = ((C126325wx) C273418w.A0D(this.A01)).A02(this.A00, abstractC38141kxA0h);
            if (threadKeyA02 != null && strA0q != null && strA0q2 != null && strA0q2.length() != 0) {
                NotesNotification notesNotification = new NotesNotification(EnumC83273tb.A1o, pushProperty);
                notesNotification.A00 = threadKeyA02;
                notesNotification.A04 = strA0J;
                notesNotification.A01 = strA0q;
                notesNotification.A02 = strA0q2;
                notesNotification.A03 = strA0q3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C126235wo.A00(this.A03).BmY(notesNotification);
                return EnumC126405xC.A09;
            }
            ((C110905Ic) C273418w.A0D(this.A02)).A09(pushProperty, "null_layload_notes_notif");
        }
        return EnumC126405xC.A05;
    }
}
