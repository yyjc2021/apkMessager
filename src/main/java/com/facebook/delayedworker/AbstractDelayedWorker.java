package com.facebook.delayedworker;

import android.content.Context;
import com.facebook.p116ui.media.cache.FileCacheDelayedWorker;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC93734aB;
import p000X.AbstractC93764aE;
import p000X.C0LR;
import p000X.InterfaceC76643fi;

/* loaded from: classes4.dex */
public abstract class AbstractDelayedWorker implements C0LR {
    public Context A00;

    public void A00() {
    }

    public void A01() {
        FileCacheDelayedWorker fileCacheDelayedWorker = (FileCacheDelayedWorker) this;
        Set set = fileCacheDelayedWorker.A01;
        long jMax = 0;
        if (set != null) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                jMax = Math.max(((InterfaceC76643fi) it.next()).AFk(), jMax);
            }
        }
        AbstractC93764aE.A0i();
        fileCacheDelayedWorker.A00.A00.A01(FileCacheDelayedWorker.class, jMax > 0 ? AbstractC93734aB.A07(5184000000L - jMax) + 86400 : 5184000L);
    }

    @Override // p000X.C0LR
    public Context getContext() {
        return this.A00;
    }
}
