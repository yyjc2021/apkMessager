package p000X;

import com.facebook.fbservice.service.BlueServiceLogic;
import com.facebook.photos.upload.service.annotations.UploadServiceQueue;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.SingletonImmutableSet;
import java.util.Iterator;

/* renamed from: X.511, reason: invalid class name */
/* loaded from: classes4.dex */
public final class AnonymousClass511 {
    public static final ImmutableSet A03 = new SingletonImmutableSet(UploadServiceQueue.class);
    public volatile boolean A02;
    public final C273418w A01 = C273518x.A00(16478);
    public long A00 = -1;

    public final boolean A00() {
        ImmutableSet immutableSet = A03;
        C24750yX.A0D(immutableSet);
        if (!immutableSet.isEmpty()) {
            Iterator<E> it = immutableSet.iterator();
            while (it.hasNext()) {
                if (!((BlueServiceLogic) C273418w.A0D(this.A01)).A03((Class) it.next())) {
                    return false;
                }
            }
        }
        return this.A02;
    }
}
