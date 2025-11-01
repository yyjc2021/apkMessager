package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.6pU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C144846pU {
    public ThreadKey A00;
    public C144856pV A01;

    public final synchronized C144856pV A00(ThreadKey threadKey) {
        C144856pV c144856pV;
        if (!C24750yX.areEqual(this.A00, threadKey)) {
            this.A00 = threadKey;
            this.A01 = new C144856pV();
        }
        c144856pV = this.A01;
        if (c144856pV == null) {
            C24750yX.A0O("currentRepository");
            throw C0RU.createAndThrow();
        }
        return c144856pV;
    }
}
