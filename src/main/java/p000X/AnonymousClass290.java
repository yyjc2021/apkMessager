package p000X;

import com.facebook.messaging.business.inboxads.common.InboxAdsItem;
import com.google.common.base.Predicate;

/* renamed from: X.290, reason: invalid class name */
/* loaded from: classes2.dex */
public final class AnonymousClass290 implements Predicate {
    public static final AnonymousClass290 A00 = new AnonymousClass290();

    @Override // com.google.common.base.Predicate
    public /* bridge */ /* synthetic */ boolean apply(Object obj) {
        return obj instanceof InboxAdsItem;
    }
}
