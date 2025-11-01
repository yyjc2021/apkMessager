package p000X;

import com.facebook.messaging.media.viewer.gridview.MediaGridViewFragment;

/* renamed from: X.ATg, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21608ATg implements Runnable {
    public static final String __redex_internal_original_name = "MsysMediaMessageClickHandler$openMedia$1$onChanged$1$1";
    public final /* synthetic */ C0X0 A00;
    public final /* synthetic */ MediaGridViewFragment A01;
    public final /* synthetic */ C21094A8b A02;

    public RunnableC21608ATg(C0X0 c0x0, MediaGridViewFragment mediaGridViewFragment, C21094A8b c21094A8b) {
        this.A00 = c0x0;
        this.A02 = c21094A8b;
        this.A01 = mediaGridViewFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0X0 c0x0 = this.A00;
        c0x0.A0Z.add(this.A02);
        this.A01.A1G(new C0A7(c0x0), "media_grid_view_fragment_e2ee", true);
    }
}
