package p000X;

import android.content.Context;
import com.facebook.orca.R;
import com.facebook.privacy.e2ee.genericimpl.store.PublicKeyStoreImplKt;
import com.facebook.quicklog.MarkerEditor;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.HXh, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36530HXh {
    public static final AtomicInteger A03 = AbstractC36437HSs.A16();
    public final Map A00 = new C06A(0);
    public final int A01;
    public final QuickPerformanceLogger A02;

    public C36530HXh(Context context, QuickPerformanceLogger quickPerformanceLogger) {
        this.A02 = quickPerformanceLogger;
        this.A01 = AbstractC36525HXc.A00(context);
    }

    public void A00(C118825ig c118825ig, String str) {
        Map map = this.A00;
        C36955Hg5 c36955Hg5 = (C36955Hg5) map.remove(str);
        if (c36955Hg5 != null) {
            int i = c36955Hg5.A04;
            double d = c36955Hg5.A00;
            long j = c36955Hg5.A05;
            QuickPerformanceLogger quickPerformanceLogger = c36955Hg5.A09;
            int i2 = c36955Hg5.A07;
            MarkerEditor markerEditorWithMarker = quickPerformanceLogger.withMarker(36713009, i2);
            markerEditorWithMarker.annotate("sfd", i);
            markerEditorWithMarker.annotate("lfd", d);
            markerEditorWithMarker.annotate(PublicKeyStoreImplKt.KEYS_UPDATE_TIMESTAMP, TimeUnit.NANOSECONDS.toMillis(j));
            markerEditorWithMarker.annotate("max_cac", c36955Hg5.A03);
            markerEditorWithMarker.annotate("bloks_logging_id", c36955Hg5.A0C);
            markerEditorWithMarker.annotate("module", c36955Hg5.A0A);
            markerEditorWithMarker.annotate("animation_key", c36955Hg5.A0B);
            Map map2 = c36955Hg5.A0D;
            if (map2 != null) {
                Iterator itA12 = AnonymousClass001.A12(map2);
                while (itA12.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                    markerEditorWithMarker.annotate(AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
                }
            }
            markerEditorWithMarker.markerEditingCompleted();
            c36955Hg5.A01 = -1;
            c36955Hg5.A06 = false;
            quickPerformanceLogger.markerEnd(36713009, i2, (short) 2);
            List list = HYL.A04(c118825ig).A0F;
            synchronized (list) {
                list.remove(c36955Hg5);
            }
            Iterator itA0u = C18O.A0u(map);
            while (itA0u.hasNext()) {
                C36955Hg5 c36955Hg52 = (C36955Hg5) itA0u.next();
                c36955Hg52.A02--;
            }
        }
    }

    public void A01(C118825ig c118825ig, String str, String str2, Map map) {
        Map map2 = this.A00;
        int size = map2.size();
        Iterator itA0u = C18O.A0u(map2);
        while (itA0u.hasNext()) {
            C36955Hg5 c36955Hg5 = (C36955Hg5) itA0u.next();
            int i = c36955Hg5.A02 + 1;
            c36955Hg5.A02 = i;
            c36955Hg5.A03 = Math.max(c36955Hg5.A03, i);
        }
        int i2 = this.A01;
        C36955Hg5 c36955Hg52 = new C36955Hg5(this.A02, str2, (String) c118825ig.A02.ALG().get(R.id._name_removed__res_0x7f0b0232), str, map, i2, A03.getAndIncrement(), size);
        map2.put(str, c36955Hg52);
        HYP hypA04 = HYL.A04(c118825ig);
        if (!hypA04.A0O) {
            List list = hypA04.A0F;
            synchronized (list) {
                list.add(c36955Hg52);
            }
        }
        c36955Hg52.A06 = true;
        c36955Hg52.A09.markerStart(36713009, c36955Hg52.A07);
    }
}
