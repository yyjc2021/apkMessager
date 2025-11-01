package p000X;

import com.facebook.messaging.business.inboxads.common.InboxAdsItem;
import com.google.common.base.Predicate;

/* renamed from: X.28Y, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C28Y implements Predicate {
    public static final C28Y A00 = new C28Y();

    @Override // com.google.common.base.Predicate
    public /* bridge */ /* synthetic */ boolean apply(Object obj) {
        return obj instanceof InboxAdsItem;
    }
}
