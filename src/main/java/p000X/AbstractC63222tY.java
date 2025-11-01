package p000X;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableCollection;
import com.google.common.util.concurrent.ListenableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.logging.Level;

/* renamed from: X.2tY */
/* loaded from: classes2.dex */
public abstract class AbstractC63222tY extends AbstractC89284Ej {
    public static final C28161Cw A03 = new C28161Cw(AbstractC63222tY.class);
    public ImmutableCollection A00;
    public final boolean A01;
    public final boolean A02;

    public AbstractC63222tY(ImmutableCollection futures, boolean allMustSucceed, boolean collectsValues) {
        int size = futures.size();
        this.seenExceptions = null;
        this.remaining = size;
        this.A00 = futures;
        this.A01 = allMustSucceed;
        this.A02 = collectsValues;
    }

    public static void A00(ImmutableCollection immutableCollection, AbstractC63222tY abstractC63222tY) {
        int iA00 = AbstractC89284Ej.A00.A00(abstractC63222tY);
        boolean z = iA00 >= 0;
        if (!z) {
            Preconditions.checkState(z, "Less than 0 remaining futures");
            throw C0RU.createAndThrow();
        }
        if (iA00 == 0) {
            if (immutableCollection != null) {
                C4GG it = immutableCollection.iterator();
                int i = 0;
                while (it.hasNext()) {
                    Future future = (Future) it.next();
                    if (!future.isCancelled()) {
                        abstractC63222tY.A02(future, i);
                    }
                    i++;
                }
            }
            abstractC63222tY.seenExceptions = null;
            abstractC63222tY.A04();
            abstractC63222tY.A05(C0RG.A01);
        }
    }

    @NeverInline
    public static void A01(AbstractC63222tY abstractC63222tY, ListenableFuture listenableFuture, int i) {
        try {
            if (listenableFuture.isCancelled()) {
                abstractC63222tY.A00 = null;
                abstractC63222tY.cancel(false);
            } else {
                abstractC63222tY.A02(listenableFuture, i);
            }
        } finally {
            A00(null, abstractC63222tY);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:129:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A02(Future index, int future) {
        List list;
        try {
            Object objA00 = C1FZ.A00(index);
            if (!(this instanceof C2XC) || (list = ((C2XC) this).A00) == null) {
                return;
            }
            list.set(future, new C5L1(objA00));
        } catch (ExecutionException e) {
            th = e.getCause();
            Preconditions.checkNotNull(th);
            if (!this.A01 && !setException(th)) {
                Set set = this.seenExceptions;
                if (set == null) {
                    Set setNewSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
                    Preconditions.checkNotNull(setNewSetFromMap);
                    if (!isCancelled()) {
                        Throwable thTryInternalFastPathGetFailure = tryInternalFastPathGetFailure();
                        thTryInternalFastPathGetFailure.getClass();
                        while (setNewSetFromMap.add(thTryInternalFastPathGetFailure) && (thTryInternalFastPathGetFailure = thTryInternalFastPathGetFailure.getCause()) != null) {
                        }
                    }
                    C3CS c3cs = AbstractC89284Ej.A00;
                    if (c3cs instanceof C679337u) {
                        synchronized (this) {
                            if (this.seenExceptions == null) {
                                this.seenExceptions = setNewSetFromMap;
                            }
                        }
                    } else {
                        AbstractC42711uA.A00(this, null, setNewSetFromMap, ((C1RD) c3cs).A01);
                    }
                    set = this.seenExceptions;
                    set.getClass();
                }
                for (Throwable cause = th; cause != null; cause = cause.getCause()) {
                    if (!set.add(cause)) {
                        if (!(th instanceof Error)) {
                        }
                    }
                }
            } else if (!(th instanceof Error)) {
                return;
            }
            A03.A00().log(Level.SEVERE, !(th instanceof Error) ? "Input Future failed with Error" : "Got more than one input Future failure. Logging failures after the first", th);
        } catch (Throwable th) {
            th = th;
            Preconditions.checkNotNull(th);
            if (!this.A01) {
                if (!(th instanceof Error)) {
                }
            }
            A03.A00().log(Level.SEVERE, !(th instanceof Error) ? "Input Future failed with Error" : "Got more than one input Future failure. Logging failures after the first", th);
        }
    }

    public final void A03() {
        this.A00.getClass();
        if (this.A00.isEmpty()) {
            A04();
            return;
        }
        boolean z = this.A01;
        ImmutableCollection immutableCollection = this.A00;
        if (!z) {
            ImmutableCollection immutableCollection2 = this.A02 ? immutableCollection : null;
            C1RH c1rh = new Runnable() { // from class: X.1RH
                public static final String __redex_internal_original_name = "AggregateFuture$$ExternalSyntheticLambda1";
                public final /* synthetic */ ImmutableCollection A00;
                public final /* synthetic */ AbstractC63222tY A01;

                public /* synthetic */ C1RH(ImmutableCollection immutableCollection22, final AbstractC63222tY this) {
                    abstractC63222tY = this;
                    immutableCollection = immutableCollection22;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC63222tY.A00(immutableCollection, abstractC63222tY);
                }
            };
            C4GG it = immutableCollection.iterator();
            while (it.hasNext()) {
                ListenableFuture listenableFuture = (ListenableFuture) it.next();
                if (listenableFuture.isDone()) {
                    A00(immutableCollection22, this);
                } else {
                    listenableFuture.addListener(c1rh, C1E5.A01);
                }
            }
            return;
        }
        C4GG it2 = immutableCollection.iterator();
        final int i = 0;
        while (it2.hasNext()) {
            final ListenableFuture listenableFuture2 = (ListenableFuture) it2.next();
            int i2 = i + 1;
            if (listenableFuture2.isDone()) {
                A01(this, listenableFuture2, i);
            } else {
                listenableFuture2.addListener(new Runnable() { // from class: X.5T9
                    public static final String __redex_internal_original_name = "AggregateFuture$$ExternalSyntheticLambda0";

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC63222tY.A01(this.A01, listenableFuture2, i);
                    }
                }, C1E5.A01);
            }
            i = i2;
        }
    }

    public abstract void A04();

    public abstract void A05(Integer reason);

    @Override // p000X.AbstractC62992t9
    public final void afterDone() {
        ImmutableCollection immutableCollection = this.A00;
        A05(C0RG.A00);
        boolean zIsCancelled = isCancelled();
        if (immutableCollection == null || (!zIsCancelled || !true)) {
            return;
        }
        boolean zWasInterrupted = wasInterrupted();
        C4GG it = immutableCollection.iterator();
        while (it.hasNext()) {
            ((Future) it.next()).cancel(zWasInterrupted);
        }
    }

    @Override // p000X.AbstractC62992t9
    public final String pendingToString() {
        ImmutableCollection immutableCollection = this.A00;
        return immutableCollection != null ? AnonymousClass001.A0Z(immutableCollection, "futures=", AnonymousClass001.A0k()) : super.pendingToString();
    }
}
