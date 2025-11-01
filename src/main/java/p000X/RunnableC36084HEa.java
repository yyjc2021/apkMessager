package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.message.multiselect.event.DeleteBulkDeleteMessageEvent;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* renamed from: X.HEa, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36084HEa implements Runnable {
    public static final String __redex_internal_original_name = "LiveLocationPluginSpecKt$onDeleteLiveLocationEvent$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ ThreadKey A01;
    public final /* synthetic */ C137236bs A02;
    public final /* synthetic */ DeleteBulkDeleteMessageEvent A03;

    @NeverInline
    public RunnableC36084HEa(FbUserSession fbUserSession, ThreadKey threadKey, C137236bs c137236bs, DeleteBulkDeleteMessageEvent deleteBulkDeleteMessageEvent) {
        this.A03 = deleteBulkDeleteMessageEvent;
        this.A02 = c137236bs;
        this.A00 = fbUserSession;
        this.A01 = threadKey;
    }

    @Override // java.lang.Runnable
    public final void run() {
        List list = this.A03.A00;
        if ((list instanceof Collection) && list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (AbstractC204189md.A00((InterfaceC164647mX) it.next())) {
                FbUserSession fbUserSession = this.A00;
                ThreadKey threadKey = this.A01;
                C271818c c271818cA00 = C271818c.A00(16959);
                new C119495kE((C119485kD) AbstractC29061Hl.A06(fbUserSession, 82893), (Executor) c271818cA00.get(), (Executor) c271818cA00.get()).AXT(new C34586Gbx(fbUserSession, AbstractC29061Hl.A02(fbUserSession, 65708), threadKey));
                return;
            }
        }
    }
}
