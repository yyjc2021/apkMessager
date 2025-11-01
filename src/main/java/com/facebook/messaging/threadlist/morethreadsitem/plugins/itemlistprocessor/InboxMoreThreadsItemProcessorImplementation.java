package com.facebook.messaging.threadlist.morethreadsitem.plugins.itemlistprocessor;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import p000X.AbstractC12100Xa;
import p000X.AnonymousClass001;
import p000X.C1C4;
import p000X.C24750yX;
import p000X.C477428f;

/* loaded from: classes2.dex */
public abstract class InboxMoreThreadsItemProcessorImplementation {
    public static final ImmutableList A00(ImmutableList immutableList) {
        C24750yX.A0G(immutableList, 0);
        Iterator<E> it = immutableList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (next instanceof C477428f) {
                if (next != null && !C24750yX.areEqual(AbstractC12100Xa.A0X(immutableList), next)) {
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    Iterator<E> it2 = immutableList.iterator();
                    while (it2.hasNext()) {
                        Object next2 = it2.next();
                        if (!C24750yX.areEqual(next2, next)) {
                            arrayListA0t.add(next2);
                        }
                    }
                    ImmutableList.Builder builder = ImmutableList.builder();
                    builder.addAll(arrayListA0t);
                    builder.add(next);
                    return C1C4.A01(builder);
                }
            }
        }
        return immutableList;
    }
}
