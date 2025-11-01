package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/* renamed from: X.6bE */
/* loaded from: classes4.dex */
public final class C136866bE {
    public final List A01 = new ArrayList();
    public InterfaceC162347ia A00 = new C136876bF();

    @NeverInline
    public final void A00(ThreadKey threadKey, MediaResource mediaResource) {
        C24750yX.A0G(mediaResource, 0);
        List list = this.A01;
        Comparator comparator = MediaResource.A1H;
        C5VS c5vsA01 = C5VS.A01(mediaResource);
        c5vsA01.A0K = threadKey;
        list.add(AbstractC93734aB.A0p(c5vsA01));
        this.A00.Bpq();
    }
}
