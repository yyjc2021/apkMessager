package p000X;

import android.view.View;
import com.facebook.messaging.communitymessaging.threadedreplies.plugins.creation.viewsubthreadmenuitem.ViewSubthreadMenuItemImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.Gjc, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35045Gjc implements InterfaceC36339HOo {
    public final /* synthetic */ View A00;
    public final /* synthetic */ ViewSubthreadMenuItemImplementation A01;
    public final /* synthetic */ C33738Fun A02;
    public final /* synthetic */ Fh7 A03;
    public final /* synthetic */ ThreadKey A04;

    public C35045Gjc(View view, ViewSubthreadMenuItemImplementation viewSubthreadMenuItemImplementation, C33738Fun c33738Fun, Fh7 fh7, ThreadKey threadKey) {
        this.A02 = c33738Fun;
        this.A01 = viewSubthreadMenuItemImplementation;
        this.A04 = threadKey;
        this.A03 = fh7;
        this.A00 = view;
    }

    @Override // p000X.InterfaceC36339HOo
    public void CCQ() {
        this.A02.A00.DDQ();
        this.A03.A01(this.A01.A00, this.A00);
    }

    @Override // p000X.InterfaceC36339HOo
    public void CCp(ThreadSummary threadSummary) {
        this.A02.A00.DDQ();
        ViewSubthreadMenuItemImplementation.A00(this.A01, this.A04);
    }
}
