package com.facebook.react.bridge;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import p000X.AbstractC17300kB;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.C43271Kc0;

/* loaded from: classes8.dex */
public final class ReactSoftExceptionLogger {
    public static final List A00 = new CopyOnWriteArrayList();

    public static final void logNoThrowSoftExceptionWithMessage(String str, String str2) {
        C24750yX.A0G(str2, 1);
        C43271Kc0 c43271Kc0 = new C43271Kc0(str2);
        C24750yX.A0G(str, 0);
        List list = A00;
        if (list.isEmpty()) {
            AbstractC17300kB.A08(str, "Unhandled SoftException", c43271Kc0);
            return;
        }
        Iterator it = list.iterator();
        if (it.hasNext()) {
            it.next();
            throw AnonymousClass001.A0R("logSoftException");
        }
    }
}
