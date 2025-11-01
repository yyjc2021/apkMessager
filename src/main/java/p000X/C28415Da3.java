package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.threadview.messagelist.event.OnInitialMessagesRendered;
import com.facebook.xapp.messaging.threadview.messagelist.event.OnMessageListDataRendered;
import com.facebook.xapp.messaging.threadview.messagelist.event.OnNewMessagesRendered;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.Da3, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28415Da3 implements InterfaceC30531Og {
    public FbUserSession A00;
    public C273418w A01;
    public ThreadKey A02;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0127  */
    @Override // p000X.InterfaceC30531Og
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        int i;
        String str2;
        int i2;
        short sA00;
        String str3;
        boolean z;
        C81093pf c81093pfA0O;
        boolean zA0Q = C24750yX.A0Q(0, interfaceC872644c, str);
        switch (str.hashCode()) {
            case -2047405704:
                if (str.equals("com.facebook.xapp.messaging.aibot.threadview.events.OnBotMessageFinishedStreaming")) {
                    i = 283775198;
                    str2 = "bot_response_received";
                    DAQ.A01(str2, i);
                    return;
                }
                throw C18P.A0c(str);
            case -1991585123:
                if (AbstractC22353AkE.A1b(str)) {
                    Integer num = C0RG.A00;
                    C24750yX.A0G(num, 0);
                    i2 = DAQ.A01 ? 283778136 : 283774108;
                    sA00 = AbstractC26262CaX.A00(num);
                    C273418w.A0C(DAQ.A04).markerEnd(i2, sA00);
                    return;
                }
                throw C18P.A0c(str);
            case -1604835060:
                if (str.equals("com.facebook.xapp.messaging.threadview.messagelist.event.OnSendingMessageSent")) {
                    i = 283775198;
                    str2 = "user_message_sent";
                    DAQ.A01(str2, i);
                    return;
                }
                throw C18P.A0c(str);
            case -1261602635:
                str3 = "com.facebook.xapp.messaging.events.common.lifecycle.OnDestroy";
                if (str.equals(str3)) {
                    i2 = 283775198;
                    sA00 = 467;
                    C273418w.A0C(DAQ.A04).markerEnd(i2, sA00);
                    return;
                }
                throw C18P.A0c(str);
            case 540395578:
                if (str.equals("com.facebook.xapp.messaging.threadview.messagelist.event.OnNewMessagesRendered")) {
                    OnNewMessagesRendered onNewMessagesRendered = (OnNewMessagesRendered) interfaceC872644c;
                    C24750yX.A0G(onNewMessagesRendered, 0);
                    for (Object obj : onNewMessagesRendered.A00) {
                        InterfaceC21902AcM interfaceC21902AcMAzT = ((InterfaceC164647mX) obj).AzT();
                        if (interfaceC21902AcMAzT != C5W3.A0V && interfaceC21902AcMAzT != C5W3.A02 && this.A02.A16()) {
                            if (obj != null) {
                                c81093pfA0O = AbstractC22357AkI.A0O(this.A01);
                                if (c81093pfA0O.A07) {
                                    return;
                                }
                                c81093pfA0O.A07 = zA0Q;
                                c81093pfA0O.A0D("first_message_shown");
                                C81093pf.A01(c81093pfA0O);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                throw C18P.A0c(str);
            case 1956440992:
                str3 = "com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadClosed";
                if (str.equals(str3)) {
                }
                throw C18P.A0c(str);
            case 1964135485:
                if (str.equals("com.facebook.xapp.messaging.threadview.messagelist.event.OnMessageListDataRendered")) {
                    OnMessageListDataRendered onMessageListDataRendered = (OnMessageListDataRendered) interfaceC872644c;
                    C24750yX.A0G(onMessageListDataRendered, 0);
                    if (this.A02.A13()) {
                        Integer num2 = onMessageListDataRendered.A00;
                        if (num2 == null) {
                            z = false;
                        } else {
                            int iIntValue = num2.intValue();
                            if (iIntValue == 2) {
                                if (!DAQ.A03) {
                                    DAQ.A01("welcome_message_arrived", 283775198);
                                }
                                DAQ.A03 = zA0Q;
                            } else {
                                z = true;
                                if (iIntValue != 0) {
                                }
                            }
                            z = false;
                        }
                        AbstractC22357AkI.A0O(this.A01).A0K(z);
                        if (z) {
                            AbstractC22357AkI.A0O(this.A01).A08();
                            return;
                        }
                        return;
                    }
                    return;
                }
                throw C18P.A0c(str);
            case 2077481310:
                if (str.equals("com.facebook.xapp.messaging.threadview.messagelist.event.OnInitialMessagesRendered")) {
                    OnInitialMessagesRendered onInitialMessagesRendered = (OnInitialMessagesRendered) interfaceC872644c;
                    C24750yX.A0G(onInitialMessagesRendered, 0);
                    if (!DAQ.A02) {
                        DAQ.A01("initial_messages_loaded", 283775198);
                    }
                    DAQ.A02 = zA0Q;
                    if (this.A02.A16()) {
                        List list = onInitialMessagesRendered.A00;
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        for (Object obj2 : list) {
                            InterfaceC21902AcM interfaceC21902AcMAzT2 = ((InterfaceC164647mX) obj2).AzT();
                            if (interfaceC21902AcMAzT2 != C5W3.A0V && interfaceC21902AcMAzT2 != C5W3.A02) {
                                arrayListA0t.add(obj2);
                            }
                        }
                        C81093pf c81093pfA0O2 = AbstractC22357AkI.A0O(this.A01);
                        int size = arrayListA0t.size();
                        if (!c81093pfA0O2.A04) {
                            c81093pfA0O2.A04 = zA0Q;
                            c81093pfA0O2.A0D("message_list_shown");
                            c81093pfA0O2.A0G("initial_number_of_messages_rendered", String.valueOf(size));
                            C81093pf.A01(c81093pfA0O2);
                        }
                        if (arrayListA0t.isEmpty()) {
                            return;
                        }
                        c81093pfA0O = AbstractC22357AkI.A0O(this.A01);
                        c81093pfA0O.A07 = zA0Q;
                        c81093pfA0O.A0D("first_message_shown");
                        C81093pf.A01(c81093pfA0O);
                        return;
                    }
                    return;
                }
                throw C18P.A0c(str);
            default:
                throw C18P.A0c(str);
        }
    }
}
