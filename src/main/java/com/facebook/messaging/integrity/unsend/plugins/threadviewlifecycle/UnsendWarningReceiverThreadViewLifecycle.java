package com.facebook.messaging.integrity.unsend.plugins.threadviewlifecycle;

import com.facebook.messaging.model.messages.Message;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import p000X.C181278g2;
import p000X.C181488gO;
import p000X.C24750yX;
import p000X.C4IA;
import p000X.InterfaceC22329Ajq;

/* loaded from: classes5.dex */
public abstract class UnsendWarningReceiverThreadViewLifecycle {
    public static final C181488gO A00(C181278g2 c181278g2, ImmutableList immutableList) {
        Object next;
        Iterator<E> it = immutableList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            InterfaceC22329Ajq interfaceC22329Ajq = (InterfaceC22329Ajq) next;
            if (interfaceC22329Ajq instanceof C181488gO) {
                Message message = ((C181488gO) interfaceC22329Ajq).A03;
                C24750yX.A0B(message);
                if (C4IA.A03(message) && !c181278g2.A00(message)) {
                    break;
                }
            }
        }
        if (next instanceof C181488gO) {
            return (C181488gO) next;
        }
        return null;
    }
}
