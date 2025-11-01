package p000X;

import java.io.File;
import java.util.HashMap;
import java.util.Iterator;

/* renamed from: X.8F1, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8F1 {
    public final C8ET A00;

    public C8F1(C8ET c8et) {
        this.A00 = c8et;
    }

    public void A00(Boolean bool, Exception exc) {
        this.A00.A00.softReport("FbMsqrdRendererModelLoaderCallback", AnonymousClass001.A0Z(bool, "onSegmentationLoadModelFailed, is multiclass: ", AnonymousClass001.A0k()), exc);
    }

    public void A01(Exception exc, HashMap map) {
        long length;
        StringBuilder sbA0n = AnonymousClass001.A0n("onFaceTrackerLoadModelFailed");
        Iterator itA0t = C18O.A0t(map);
        while (itA0t.hasNext()) {
            Object next = itA0t.next();
            String strA17 = AbstractC93734aB.A17(next, map);
            if (strA17 != null) {
                File file = new File(strA17);
                length = file.exists() ? file.length() : 0L;
            } else {
                length = -1;
            }
            sbA0n.append(" ");
            sbA0n.append(AbstractC93734aB.A17(next, map));
            sbA0n.append(":");
            sbA0n.append(length);
        }
        this.A00.A00.softReport("FbMsqrdRendererModelLoaderCallback", sbA0n.toString(), exc);
    }
}
