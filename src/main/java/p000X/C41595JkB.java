package p000X;

import android.content.Context;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.p116ui.media.contentsearch.ContentSearchResultsView;

/* renamed from: X.JkB */
/* loaded from: classes8.dex */
public final class C41595JkB {
    public final /* synthetic */ KHW A00;
    public final /* synthetic */ ContentSearchResultsView A01;

    public C41595JkB(KHW khw, ContentSearchResultsView contentSearchResultsView) {
        this.A00 = khw;
        this.A01 = contentSearchResultsView;
    }

    public static void A00(MediaResource mediaResource, C41595JkB c41595JkB) {
        if (mediaResource != null) {
            C6Hx c6Hx = ((C42018Jtu) c41595JkB.A00.A00).A0G;
            Context context = c41595JkB.A01.getContext();
            C2F8 c2f8A01 = C2F8.A01(mediaResource.A0G);
            C2CA c2ca = new C2CA();
            c2ca.A08 = true;
            c2f8A01.A04 = new C2C8(c2ca);
            C6Hx.A00(context, null, c2f8A01.A04(), c6Hx);
        }
    }
}
