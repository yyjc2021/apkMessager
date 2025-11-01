package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.xapp.messaging.threadview.model.wearablesattribution.WearablesAttributionMessageMetadata;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* renamed from: X.7xF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C170227xF {
    public final FbUserSession A02;
    public volatile ImmutableList A03;
    public final ReentrantReadWriteLock A01 = new ReentrantReadWriteLock();
    public volatile Integer A04 = C0RG.A00;
    public final CopyOnWriteArraySet A00 = new CopyOnWriteArraySet();

    public C170227xF(FbUserSession fbUserSession) {
        this.A02 = fbUserSession;
    }

    public final C193859Dd A00(WearablesAttributionMessageMetadata wearablesAttributionMessageMetadata) {
        ImmutableList immutableList = this.A03;
        Object obj = null;
        if (immutableList == null) {
            return null;
        }
        Iterator<E> it = immutableList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (C24750yX.areEqual(((HT4) next).A0t(351769917), wearablesAttributionMessageMetadata.A01)) {
                obj = next;
                break;
            }
        }
        return (C193859Dd) obj;
    }

    public final void A01() {
        int readHoldCount;
        boolean z;
        ReentrantReadWriteLock reentrantReadWriteLock = this.A01;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i = 0;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            readHoldCount = reentrantReadWriteLock.getReadHoldCount();
            for (int i2 = 0; i2 < readHoldCount; i2++) {
                lock.unlock();
            }
        } else {
            readHoldCount = 0;
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            if (this.A04 == C0RG.A00 || this.A04 == C0RG.A0N) {
                this.A04 = C0RG.A01;
                z = true;
            } else {
                z = false;
            }
            if (z) {
                C199719cH c199719cH = (C199719cH) AbstractC29061Hl.A06(this.A02, 67018);
                L9C l9c = new L9C(this, 30);
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                graphQlQueryParamSetA0U.A06("callerPlatform", "MESSENGER");
                C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C193869De.class, null, "WearablesDeviceInfo", null, "fbandroid", null, 1090331939, 0, 3151240447L, 3151240447L, false, true));
                ((AbstractC91064Mx) c84793wtA0F).A03 = 86400000L;
                c84793wtA0F.A04 = 604800000L;
                c84793wtA0F.A0F(true);
                c84793wtA0F.A0E = true;
                SettableFuture settableFutureA0T = AbstractC93744aC.A0T(c199719cH.A00, c84793wtA0F);
                C273418w.A0J(c199719cH.A01, new C8sM(l9c, 0), settableFutureA0T);
            }
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }
}
