package p000X;

import androidx.recyclerview.widget.LinearLayoutManager;

/* renamed from: X.DiK, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28883DiK implements Runnable {
    public static final String __redex_internal_original_name = "MessageExpansionScrollHandlerImpl$listenLayoutChangesForTheMessage$1$layoutChangeListener$1$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ LinearLayoutManager A02;
    public final /* synthetic */ BSh A03;
    public final /* synthetic */ C144786pO A04;

    public RunnableC28883DiK(LinearLayoutManager linearLayoutManager, BSh bSh, C144786pO c144786pO, int i, int i2) {
        this.A04 = c144786pO;
        this.A01 = i;
        this.A02 = linearLayoutManager;
        this.A03 = bSh;
        this.A00 = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A04.A04.A04(this.A01, (((AbstractC882949k) this.A02).A00 - this.A03.A00) - this.A00);
    }
}
