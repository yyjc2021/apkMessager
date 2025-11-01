package p000X;

import com.facebook.wearable.mediastream.p118ul.voltron.loader.impl.MediaStreamLibraryLoaderImpl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public final class HDR implements Runnable {
    public static final String __redex_internal_original_name = "MediaStreamLibraryLoaderImpl$handleDownloadResult$2$2$1";
    public final /* synthetic */ QZV A00;
    public final /* synthetic */ MediaStreamLibraryLoaderImpl A01;

    public HDR(QZV qzv, MediaStreamLibraryLoaderImpl mediaStreamLibraryLoaderImpl) {
        this.A01 = mediaStreamLibraryLoaderImpl;
        this.A00 = qzv;
    }

    @Override // java.lang.Runnable
    public final void run() {
        List list = this.A01.A03;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            it.next();
        }
        Iterator it2 = arrayListA0t.iterator();
        if (it2.hasNext()) {
            it2.next();
            throw AnonymousClass001.A0R("onSuccess");
        }
    }
}
