package p000X;

import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;

/* renamed from: X.5T1 */
/* loaded from: classes4.dex */
public final class C5T1 {
    public ThreadKey A00;
    public boolean A02;
    public boolean A03;
    public ImmutableList A01 = ImmutableList.m410of();
    public boolean A04 = true;
    public boolean A05 = false;

    public MessagesCollection A00() {
        return new MessagesCollection(this);
    }

    public void A01(ImmutableList immutableList) {
        if (immutableList != null) {
            this.A01 = immutableList;
        } else {
            Preconditions.checkNotNull(immutableList);
            throw C0RU.createAndThrow();
        }
    }
}
