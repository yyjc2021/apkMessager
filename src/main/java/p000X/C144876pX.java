package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.6pX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C144876pX {
    public ThreadKey A00;
    public C144886pY A01;

    public final synchronized C144886pY A00(ThreadKey threadKey) {
        C144886pY c144886pY;
        C24750yX.A0G(threadKey, 0);
        if (!C24750yX.areEqual(this.A00, threadKey)) {
            this.A00 = threadKey;
            this.A01 = new C144886pY();
        }
        c144886pY = this.A01;
        if (c144886pY == null) {
            C24750yX.A0O("currentEventStore");
            throw C0RU.createAndThrow();
        }
        return c144886pY;
    }
}
