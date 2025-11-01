package p000X;

import com.facebook.messaging.msys.contacts.plugins.user.threadviewotheruser.ThreadViewOtherUserLoaderImplementation;
import com.google.common.collect.ImmutableList;

/* renamed from: X.ARs, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21568ARs implements Runnable {
    public static final String __redex_internal_original_name = "ThreadViewOtherUserLoaderImplementation$storedProcedureListener$1$onObservedStoredProcedureChanged$1$1";
    public final /* synthetic */ ThreadViewOtherUserLoaderImplementation A00;
    public final /* synthetic */ ImmutableList A01;

    public RunnableC21568ARs(ThreadViewOtherUserLoaderImplementation threadViewOtherUserLoaderImplementation, ImmutableList immutableList) {
        this.A00 = threadViewOtherUserLoaderImplementation;
        this.A01 = immutableList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ThreadViewOtherUserLoaderImplementation threadViewOtherUserLoaderImplementation = this.A00;
        ImmutableList immutableList = this.A01;
        if (threadViewOtherUserLoaderImplementation.A09.get()) {
            C24750yX.A0F(immutableList);
            Object objA0a = AbstractC12100Xa.A0a(immutableList, 0);
            if (objA0a != null) {
                threadViewOtherUserLoaderImplementation.A07.A03(objA0a, "otherUser");
            }
        }
    }
}
