package p000X;

import com.facebook.messaging.model.threads.GroupThreadAssociatedFbGroup;
import com.facebook.messaging.model.threads.GroupThreadAssociatedObject;
import com.facebook.messaging.model.threads.GroupThreadData;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.Fp5, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33405Fp5 {
    public static final String A00(ThreadSummary threadSummary) {
        GroupThreadData groupThreadDataAqk;
        if (threadSummary == null || (groupThreadDataAqk = threadSummary.Aqk()) == null || !groupThreadDataAqk.A01()) {
            return null;
        }
        GroupThreadAssociatedObject groupThreadAssociatedObject = groupThreadDataAqk.A04;
        if (groupThreadAssociatedObject == null) {
            throw AnonymousClass001.A0O();
        }
        GroupThreadAssociatedFbGroup groupThreadAssociatedFbGroup = groupThreadAssociatedObject.A00;
        return String.valueOf(groupThreadAssociatedFbGroup != null ? Long.valueOf(groupThreadAssociatedFbGroup.A03) : null);
    }
}
