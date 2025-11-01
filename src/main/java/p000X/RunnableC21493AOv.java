package p000X;

import com.facebook.messaging.composer.OneLineComposerView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* renamed from: X.AOv, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21493AOv implements Runnable {
    public static final String __redex_internal_original_name = "OneLineComposerView$InsertMediaItemFromKeyboardRunnable";
    public ThreadKey A00;
    public MediaResource A01;
    public WeakReference A02;

    @Override // java.lang.Runnable
    public void run() {
        WeakReference weakReference = this.A02;
        if (weakReference.get() != null) {
            EBB ebb = (EBB) weakReference.get();
            MediaResource mediaResource = this.A01;
            C136646ar c136646ar = ((C136726b0) ebb).A00;
            ArrayList arrayListA0v = AnonymousClass001.A0v(((OneLineComposerView) c136646ar.A0B).A0w);
            arrayListA0v.add(mediaResource);
            c136646ar.A0B.D1G(arrayListA0v);
        }
    }
}
