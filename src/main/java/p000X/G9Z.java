package p000X;

import com.facebook.omnistore.Cursor;
import com.facebook.omnistore.OmnistoreIOException;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.google.common.collect.ImmutableList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes7.dex */
public final class G9Z {
    public final C59752nT A01 = (C59752nT) C272118f.A01(98410);
    public final C273418w A00 = AbstractC165607oQ.A0O();

    /* JADX WARN: Removed duplicated region for block: B:85:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ImmutableList A00(Integer num) {
        C0NH c0nhA06;
        String str;
        Iterator itA10;
        C24750yX.A0G(num, 0);
        HashMap mapA0w = AnonymousClass001.A0w();
        try {
            Cursor cursorQueryWithIndexSorted = this.A01.A00(num).queryWithIndexSorted("select primary_key from {0}", new String[0], "timestamp_precise", 1, 1, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
            C24750yX.A0C(cursorQueryWithIndexSorted);
            while (cursorQueryWithIndexSorted.step()) {
                try {
                    C32423FJq c32423FJqA00 = C32423FJq.A00(cursorQueryWithIndexSorted.getBlob());
                    C32421FJo c32421FJoA0C = c32423FJqA00.A0C();
                    if (c32421FJoA0C == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    String strA0C = c32421FJoA0C.A0C();
                    if (strA0C == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    ImmutableList.Builder builderA0x = (ImmutableList.Builder) mapA0w.get(strA0C);
                    if (builderA0x == null) {
                        builderA0x = AbstractC93734aB.A0x();
                        mapA0w.put(strA0C, builderA0x);
                    }
                    builderA0x.add((Object) c32423FJqA00);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        C0GM.A00(cursorQueryWithIndexSorted, th);
                        throw th2;
                    }
                }
            }
            cursorQueryWithIndexSorted.close();
        } catch (OmnistoreIOException e) {
            e = e;
            c0nhA06 = C273418w.A06(this.A00);
            str = "IO error loading montage threads";
            c0nhA06.softReport("MontageLoader", str, e);
            ImmutableList.Builder builder = ImmutableList.builder();
            itA10 = AnonymousClass001.A10(mapA0w);
            while (itA10.hasNext()) {
            }
            return C1C4.A01(builder);
        } catch (Exception e2) {
            e = e2;
            c0nhA06 = C273418w.A06(this.A00);
            str = "loadFBMMontageThreadInfo";
            c0nhA06.softReport("MontageLoader", str, e);
            ImmutableList.Builder builder2 = ImmutableList.builder();
            itA10 = AnonymousClass001.A10(mapA0w);
            while (itA10.hasNext()) {
            }
            return C1C4.A01(builder2);
        }
        ImmutableList.Builder builder22 = ImmutableList.builder();
        itA10 = AnonymousClass001.A10(mapA0w);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            Object key = entryA13.getKey();
            ImmutableList.Builder builder3 = (ImmutableList.Builder) entryA13.getValue();
            if (mapA0w.containsKey(key)) {
                builder22.add((Object) GFD.A00(C1C4.A01(builder3)));
            }
        }
        return C1C4.A01(builder22);
    }
}
