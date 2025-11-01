package p000X;

import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.base.Platform;
import com.google.common.collect.HashMultimap;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.RegularImmutableSet;

/* renamed from: X.5fW */
/* loaded from: classes4.dex */
public final class C117415fW {
    public final C4B1 A02 = new HashMultimap();
    public final C4B1 A00 = new HashMultimap();
    public final C4B1 A01 = new HashMultimap();

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r1v0 X.5fW) */
    public static synchronized ImmutableSet A00(C117415fW c117415fW, GLD gld) {
        ImmutableSet immutableSetA08;
        synchronized (c117415fW) {
            immutableSetA08 = ImmutableSet.A08(c117415fW.A02.AWR(gld));
        }
        return immutableSetA08;
    }

    public static boolean A01(C117415fW c117415fW, GLD gld, String str) {
        ImmutableCollection immutableCollectionA00;
        synchronized (c117415fW) {
            immutableCollectionA00 = RegularImmutableSet.A05;
            C4B1 c4b1 = c117415fW.A01;
            c4b1.remove(gld, str);
            c117415fW.A00.remove(str, gld);
            if (ImmutableSet.A08(c4b1.AWR(gld)).isEmpty()) {
                immutableCollectionA00 = A00(c117415fW, gld);
            }
        }
        C4GG it = immutableCollectionA00.iterator();
        boolean zA01 = false;
        while (it.hasNext()) {
            zA01 |= ((C47g) it.next()).A01();
        }
        return zA01;
    }

    public synchronized void A02(C47g c47g, MediaResource mediaResource) {
        GLD gldA00 = GLD.A00(mediaResource);
        String str = mediaResource.A10;
        this.A02.Cjv(gldA00, c47g);
        if (!Platform.stringIsNullOrEmpty(str)) {
            this.A01.Cjv(gldA00, str);
            this.A00.Cjv(str, gldA00);
        }
        c47g.addListener(new RunnableC36067HDj(c47g, this, gldA00), C1E5.A01);
    }
}
