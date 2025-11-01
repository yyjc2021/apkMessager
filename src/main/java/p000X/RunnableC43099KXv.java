package p000X;

import android.content.Context;
import com.facebook.messaging.montage.composer.plugins.fbstorieseditor.impl.MontageFbStoriesEditorLauncherImpl;

/* renamed from: X.KXv, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43099KXv implements Runnable {
    public static final String __redex_internal_original_name = "MontageFbStoriesEditorLauncherImpl$onMontagePhotoCapture$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ C2D2 A01;
    public final /* synthetic */ MontageFbStoriesEditorLauncherImpl A02;
    public final /* synthetic */ String A03;

    public RunnableC43099KXv(Context context, C2D2 c2d2, MontageFbStoriesEditorLauncherImpl montageFbStoriesEditorLauncherImpl, String str) {
        this.A02 = montageFbStoriesEditorLauncherImpl;
        this.A01 = c2d2;
        this.A00 = context;
        this.A03 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((HQw) AbstractC272018e.A05(196684)).BdD(this.A00, this.A02.A00, this.A01, this.A03);
    }
}
