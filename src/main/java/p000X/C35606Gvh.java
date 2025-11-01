package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.wellbeing.selfremediation.restrict.plugins.threadsettingsrow.RestrictThreadSettingsRow;
import com.facebook.user.model.User;

/* renamed from: X.Gvh, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35606Gvh implements E8N {
    public final /* synthetic */ ThreadKey A00;
    public final /* synthetic */ ThreadSummary A01;
    public final /* synthetic */ GLK A02;
    public final /* synthetic */ User A03;

    public C35606Gvh(ThreadKey threadKey, ThreadSummary threadSummary, GLK glk, User user) {
        this.A02 = glk;
        this.A03 = user;
        this.A00 = threadKey;
        this.A01 = threadSummary;
    }

    @Override // p000X.E8N
    public final void C17(boolean z) {
        if (z) {
            RestrictThreadSettingsRow.A01(this.A00, this.A01, this.A02, this.A03, false);
        }
    }
}
