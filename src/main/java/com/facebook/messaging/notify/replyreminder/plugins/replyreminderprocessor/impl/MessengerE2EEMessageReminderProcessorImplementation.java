package com.facebook.messaging.notify.replyreminder.plugins.replyreminderprocessor.impl;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.push.constants.PushProperty;
import java.util.List;
import java.util.concurrent.Executor;
import p000X.AbstractC62092re;
import p000X.C18P;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C35655Gxe;
import p000X.C5Y9;
import p000X.C78773lK;
import p000X.EnumC32484FMc;
import p000X.GxT;
import p000X.InterfaceExecutorC879147r;

/* loaded from: classes7.dex */
public final class MessengerE2EEMessageReminderProcessorImplementation {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;

    public static final void A00(Context context, ThreadKey threadKey, EnumC32484FMc enumC32484FMc, MessengerE2EEMessageReminderProcessorImplementation messengerE2EEMessageReminderProcessorImplementation, PushProperty pushProperty, C5Y9 c5y9, String str, List list, Executor executor, long j, long j2) {
        boolean zA05 = ((C78773lK) C272118f.A01(81983)).A05();
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c5y9.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new GxT(mailboxFutureImplA04, c5y9, list, 0, j, j2, zA05), false);
        mailboxFutureImplA04.addResultCallback(executor, new C35655Gxe(context, threadKey, enumC32484FMc, messengerE2EEMessageReminderProcessorImplementation, pushProperty, str, 2, j2));
    }
}
