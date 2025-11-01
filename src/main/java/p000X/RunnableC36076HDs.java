package p000X;

import android.content.Context;
import android.net.Uri;

/* renamed from: X.HDs, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36076HDs implements Runnable {
    public static final String __redex_internal_original_name = "MontageFbStoriesEditorLauncherImpl$onOpenMontageEditorFromEndCard$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ Uri A01;
    public final /* synthetic */ String A02;

    public RunnableC36076HDs(Context context, Uri uri, String str) {
        this.A01 = uri;
        this.A00 = context;
        this.A02 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((HQw) AbstractC272018e.A05(196684)).BdF(this.A00, this.A01, this.A02);
    }
}
