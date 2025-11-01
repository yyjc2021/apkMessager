package com.facebook.messaging.powerups.plugins.celebration.threadviewlifecycle;

import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import p000X.C181488gO;
import p000X.InterfaceC22329Ajq;

/* loaded from: classes5.dex */
public abstract class CelebrationPowerupThreadViewLifecycle {
    public static final C181488gO A00(ImmutableList immutableList) {
        Object next;
        Iterator<E> it = immutableList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            InterfaceC22329Ajq interfaceC22329Ajq = (InterfaceC22329Ajq) next;
            if ((interfaceC22329Ajq instanceof C181488gO) && ((C181488gO) interfaceC22329Ajq).A0d) {
                break;
            }
        }
        if (next instanceof C181488gO) {
            return (C181488gO) next;
        }
        return null;
    }
}
