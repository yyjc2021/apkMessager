package p000X;

import android.view.View;

/* renamed from: X.KVz, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43051KVz implements Runnable {
    public static final String __redex_internal_original_name = "AlertController$5";
    public final /* synthetic */ View A00;
    public final /* synthetic */ View A01;
    public final /* synthetic */ C41642Jky A02;

    public RunnableC43051KVz(View view, View view2, C41642Jky c41642Jky) {
        this.A02 = c41642Jky;
        this.A01 = view;
        this.A00 = view2;
    }

    @Override // java.lang.Runnable
    public void run() {
        C41642Jky.A00(this.A02.A0L, this.A01, this.A00);
    }
}
