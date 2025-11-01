package com.facebook.messaging.reactions.plugins.reactions.pushdatahandler;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.accountswitch.model.MessengerAccountType;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.notify.type.MessageReactionNotification;
import com.facebook.push.constants.PushProperty;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableMap;
import p000X.AbstractC272018e;
import p000X.AbstractC38141kx;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93764aE;
import p000X.C0M4;
import p000X.C126255wq;
import p000X.C126325wx;
import p000X.C126395xB;
import p000X.C18O;
import p000X.C1C7;
import p000X.C1GO;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C40351pV;
import p000X.C4MI;
import p000X.C54182bI;
import p000X.C7UP;
import p000X.ECF;
import p000X.ECG;
import p000X.ECH;
import p000X.ECI;
import p000X.ECK;
import p000X.EnumC126355x0;
import p000X.EnumC126405xC;
import p000X.EnumC83273tb;
import p000X.EnumC89274Ei;
import p000X.Ff2;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class MessageReactionPushDataHandlerImpl {
    public final C273418w A02 = AbstractC93764aE.A0F();
    public final C273418w A04 = AbstractC93764aE.A0E();
    public final C273418w A00 = AbstractC93734aB.A0Y();
    public final C273418w A01 = ECG.A0K();
    public final C273418w A03 = C273318u.A00(100470);

    public final EnumC126405xC A00(Context context, FbUserSession fbUserSession, PushProperty pushProperty, AbstractC38141kx abstractC38141kx) {
        C18O.A1K(context, 0, fbUserSession);
        C0M4 c0m4 = this.A02.A00;
        AbstractC38141kx abstractC38141kxA0l = ECH.A0l(c0m4, abstractC38141kx);
        if (abstractC38141kxA0l != null) {
            ThreadKey threadKeyA0N = ECI.A0N(fbUserSession, c0m4, abstractC38141kxA0l);
            c0m4.get();
            String strA00 = C126325wx.A00(abstractC38141kx);
            if (threadKeyA0N != null && strA00 != null) {
                C54182bI c54182bI = (C54182bI) C272118f.A01(67425);
                Ff2 ff2 = (Ff2) C1C7.A02(null, fbUserSession, 100165);
                if (!c54182bI.A00(threadKeyA0N) && !ff2.A00(ECF.A0p(threadKeyA0N, C273418w.A0D(ff2.A01)))) {
                    return EnumC126405xC.A03;
                }
                c0m4.get();
                String strA0q = AbstractC93744aC.A0q(abstractC38141kx, "target_uid", null);
                boolean zA03 = ((C126325wx) c0m4.get()).A03(fbUserSession, abstractC38141kxA0l, strA0q);
                c0m4.get();
                MessengerAccountType messengerAccountType = (strA0q == null || !Objects.equal(AbstractC93744aC.A0q(abstractC38141kxA0l, "tvt", null), EnumC126355x0.A03.value)) ? MessengerAccountType.A03 : MessengerAccountType.A08;
                if (!zA03) {
                    strA0q = null;
                }
                C126255wq c126255wq = (C126255wq) AbstractC272018e.A07(context, 98761);
                ImmutableMap immutableMap = C126255wq.A0A;
                Message messageA04 = c126255wq.A04(fbUserSession, C7UP.A00(pushProperty), abstractC38141kxA0l, strA00, "", strA0q, zA03, false);
                if (messageA04 != null) {
                    EnumC89274Ei enumC89274EiA00 = ((C126395xB) C273418w.A0D(this.A03)).A00((C1GO) C273418w.A0D(this.A00), (C40351pV) C273418w.A0D(this.A01), pushProperty);
                    C4MI c4mi = new C4MI();
                    MessageReactionNotification messageReactionNotification = new MessageReactionNotification(EnumC83273tb.A1p, pushProperty);
                    messageReactionNotification.A02 = messageA04;
                    messageReactionNotification.A08 = strA0q;
                    messageReactionNotification.A01 = messengerAccountType;
                    messageReactionNotification.A05 = null;
                    messageReactionNotification.A07 = null;
                    messageReactionNotification.A06 = null;
                    messageReactionNotification.A04 = enumC89274EiA00;
                    messageReactionNotification.A03 = c4mi;
                    messageReactionNotification.A00 = fbUserSession;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    ECK.A0a(this.A04).Bm9(messageReactionNotification);
                    return EnumC126405xC.A09;
                }
            }
        }
        return EnumC126405xC.A05;
    }
}
