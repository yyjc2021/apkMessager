package com.facebook.messaging.threadlist.threaditemmenu.plugins.core.unpinmenuitem;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.inbox.units.InboxTrackableItem;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22360AkL;
import p000X.AbstractC33111FkA;
import p000X.AbstractC33393Fom;
import p000X.AbstractC62092re;
import p000X.AbstractC68873Dk;
import p000X.AbstractC93754aD;
import p000X.C05A;
import p000X.C0RG;
import p000X.C1C7;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C34420GQm;
import p000X.C35646Gwv;
import p000X.C82J;
import p000X.EnumC34131dQ;
import p000X.EnumC35341fo;
import p000X.F89;
import p000X.GBu;
import p000X.GSZ;
import p000X.GyX;
import p000X.GyY;
import p000X.GyZ;
import p000X.InterfaceExecutorC879147r;

/* loaded from: classes7.dex */
public final class UnpinMenuItemImplementation {
    public Context A00;
    public EnumC35341fo A01;

    public final C34420GQm A00() {
        GSZ gsz = new GSZ();
        gsz.A00 = 41;
        gsz.A05(EnumC34131dQ.A61);
        Context context = this.A00;
        GSZ.A02(context, gsz, 2132034094);
        GSZ.A01(context, gsz, this.A01 == EnumC35341fo.A06 ? 2132020526 : 2132034095);
        return C34420GQm.A00(gsz, "msgr unpin");
    }

    public final void A01(FbUserSession fbUserSession, InboxTrackableItem inboxTrackableItem, ThreadSummary threadSummary) throws NumberFormatException {
        C24750yX.A0I(fbUserSession, threadSummary);
        C82J c82j = (C82J) C1C7.A05(fbUserSession, 66846);
        EnumC35341fo enumC35341fo = this.A01;
        C24750yX.A0G(enumC35341fo, 2);
        long jA00 = AbstractC33393Fom.A00(threadSummary);
        if (!threadSummary.A0i.A17()) {
            ((F89) C273418w.A0D(c82j.A05)).A00(GyZ.A00, new C35646Gwv(22, jA00, c82j, ((GBu) C273418w.A0D(c82j.A03)).A00(c82j.A00, C0RG.A0N), threadSummary), jA00);
        } else if (enumC35341fo == EnumC35341fo.A06) {
            MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(c82j.A05);
            GyX gyX = GyX.A00;
            GyY gyY = GyY.A00;
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeatureA0Z.mMailboxApiHandleMetaProvider.ARm(0);
            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
            MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, gyY);
            mailboxFutureImplA04.D4A(gyX);
            AbstractC22360AkL.A1J(mailboxFutureImplA04, mailboxFutureImplA06, interfaceExecutorC879147rARm, new C35646Gwv(23, jA00, mailboxFutureImplA06, mailboxFeatureA0Z, mailboxFutureImplA04), false);
        }
        if (inboxTrackableItem != null) {
            AbstractC68873Dk.A00(fbUserSession).A04(inboxTrackableItem, "longpressinbox:unfavorite", C05A.A07(AbstractC93754aD.A1b("at", AbstractC33111FkA.A00(C0RG.A15))));
        }
    }
}
