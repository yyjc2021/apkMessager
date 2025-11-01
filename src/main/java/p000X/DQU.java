package p000X;

import android.content.Context;
import com.facebook.messaging.storagemanagement.mediamanager.activity.MediaManagerActivity;
import com.facebook.messaging.storagemanagement.mediamanager.model.MediaItem;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes6.dex */
public final class DQU implements E8B {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ C24428Bfd A01;

    @NeverInline
    public DQU(Context context, C24428Bfd c24428Bfd) {
        this.A01 = c24428Bfd;
        this.A00 = context;
    }

    @Override // p000X.E8B
    public void CEF(MediaItem mediaItem) {
        CXp cXp = this.A01.A02;
        Context context = this.A00;
        C24750yX.A0G(context, 0);
        ((C27627Cyt) C273418w.A0D(cXp.A0E)).A00("MEDIA_GALLERY_SEE_ALL_CLICK");
        AbstractC22362AkN.A15(context, C18N.A0E(context, MediaManagerActivity.class), cXp.A0B);
    }
}
