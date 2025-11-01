package com.facebook.messaging.dataclasses.threadmetadata;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import p000X.AnonymousClass177;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C31U;
import p000X.C89174Dt;
import p000X.L7K;

/* loaded from: classes2.dex */
public final class ThreadMetadata extends C89174Dt {
    public final ImmutableList A00() {
        ImmutableList immutableListA03 = this.A00.A03();
        if (immutableListA03 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(AnonymousClass177.A1Q(immutableListA03, 10));
        Iterator<E> it = immutableListA03.iterator();
        while (it.hasNext()) {
            L7K l7k = (L7K) it.next();
            if (l7k == null) {
                C24750yX.A08();
                throw C0RU.createAndThrow();
            }
            arrayList.add(new C31U(l7k));
        }
        return ImmutableList.copyOf((Collection) arrayList);
    }
}
