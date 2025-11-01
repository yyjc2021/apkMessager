package com.facebook.push.adm;

import com.amazon.device.messaging.ADMMessageReceiver;
import p000X.AbstractC58892l4;
import p000X.C18960nH;

/* loaded from: classes9.dex */
public class MessageAlertReceiver extends ADMMessageReceiver {
    public static boolean A00;

    static {
        try {
            Class.forName("com.amazon.device.messaging.ADMMessageHandlerJobBase");
            A00 = true;
        } catch (ClassNotFoundException e) {
            C18960nH.A05(MessageAlertReceiver.class, "ADMMessageHandlerJobBase is not available. Need to fall back to legacy implementation", e);
        }
    }

    public MessageAlertReceiver() {
        super(ADMBroadcastReceiver.class);
        if (A00) {
            registerJobServiceClass(ADMBroadcastReceiverJobBase.class, 8734);
        }
        AbstractC58892l4.A02();
    }
}
