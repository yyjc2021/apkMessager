package p000X;

import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;

/* renamed from: X.GHb */
/* loaded from: classes7.dex */
public final class C34297GHb {
    public final C273418w A00 = AbstractC165607oQ.A0N();

    public static final MontageBucketPreview A00(AnonymousClass644 anonymousClass644, User user) {
        Object obj = null;
        if (anonymousClass644 == null) {
            return null;
        }
        ImmutableList immutableList = anonymousClass644.A00.A00;
        C24750yX.A0B(immutableList);
        Iterator<E> it = immutableList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (C24750yX.areEqual(user.A0n, ((MontageBucketPreview) next).A06)) {
                obj = next;
                break;
            }
        }
        return (MontageBucketPreview) obj;
    }
}
