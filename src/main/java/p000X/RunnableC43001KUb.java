package p000X;

import android.content.res.Resources;
import android.view.View;
import com.facebook.messaging.media.viewer.fragment.mediaview.MediaViewFragment;
import com.facebook.messaging.photos.service.MediaMessageItem;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.KUb, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43001KUb implements Runnable {
    public static final String __redex_internal_original_name = "MediaViewFragment$onInterventionsUpdated$2";
    public final /* synthetic */ MediaViewFragment A00;
    public final /* synthetic */ List A01;

    public RunnableC43001KUb(MediaViewFragment mediaViewFragment, List list) {
        this.A00 = mediaViewFragment;
        this.A01 = list;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        C39238IkA c39238IkA;
        Object next;
        C40899JXc c40899JXc;
        C40995JaQ c40995JaQ = this.A00.A0I;
        if (c40995JaQ == null) {
            C24750yX.A0O("mediaViewPagerController");
            throw C0RU.createAndThrow();
        }
        List list = this.A01;
        C37629Hu2 c37629Hu2 = c40995JaQ.A09;
        c37629Hu2.A0E = C40995JaQ.A00(c40995JaQ);
        c37629Hu2.A06();
        int i = c40995JaQ.A01;
        int i2 = i - 1;
        int i3 = i + 1;
        if (i2 > i3) {
            return;
        }
        while (true) {
            View viewA01 = c40995JaQ.A01(i2);
            if ((viewA01 instanceof C39238IkA) && (c39238IkA = (C39238IkA) viewA01) != null) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it.next();
                        if (C24750yX.areEqual(((MediaMessageItem) next).AyR(), c39238IkA.A0P.AyR())) {
                            break;
                        }
                    }
                }
                MediaMessageItem mediaMessageItem = (MediaMessageItem) next;
                if (mediaMessageItem != null) {
                    c39238IkA.A0P = mediaMessageItem;
                    c37629Hu2.A0L(c40995JaQ.A02, null, c39238IkA, mediaMessageItem);
                    if (i2 == c40995JaQ.A01 && (c40899JXc = c40995JaQ.A0B) != null) {
                        c40899JXc.A00(i2);
                    }
                }
            }
            if (i2 == i3) {
                return;
            } else {
                i2++;
            }
        }
    }
}
