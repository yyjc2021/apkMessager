package p000X;

import com.facebook.messaging.montage.model.art.EffectItem;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes5.dex */
public final class ARX implements Runnable {
    public static final String __redex_internal_original_name = "EffectSharedStateImpl$mediaStreamSharedStateListener$2$1$onStreamStopped$1$1";
    public final /* synthetic */ C8Hn A00;
    public final /* synthetic */ C8HU A01;

    public ARX(C8Hn c8Hn, C8HU c8hu) {
        this.A00 = c8Hn;
        this.A01 = c8hu;
    }

    @Override // java.lang.Runnable
    public final void run() {
        List list = this.A00.A00;
        List listA0k = AbstractC12100Xa.A0k(list);
        C8HU c8hu = this.A01;
        Iterator it = listA0k.iterator();
        while (it.hasNext()) {
            C8HU.A01(c8hu, (EffectItem) it.next());
        }
        list.clear();
    }
}
