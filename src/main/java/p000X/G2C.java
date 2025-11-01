package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.groups.plugins.core.creategroupwithmenuitem.CreateGroupWithMenuItemImplementation;
import com.facebook.messaging.model.threads.ThreadSummary;

/* loaded from: classes7.dex */
public final class G2C {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ CreateGroupWithMenuItemImplementation A01;
    public final /* synthetic */ ThreadSummary A02;

    public G2C(FbUserSession fbUserSession, CreateGroupWithMenuItemImplementation createGroupWithMenuItemImplementation, ThreadSummary threadSummary) {
        this.A02 = threadSummary;
        this.A01 = createGroupWithMenuItemImplementation;
        this.A00 = fbUserSession;
    }
}
