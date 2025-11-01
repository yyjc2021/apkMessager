package p000X;

import com.facebook.common.callercontext.CallerContext;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes8.dex */
public final class KUB implements Runnable {
    public static final String __redex_internal_original_name = "GDPRNTImagePrefetcher$1";
    public final /* synthetic */ K4Q A00;
    public final /* synthetic */ C124755u4 A01;

    public KUB(K4Q k4q, C124755u4 c124755u4) {
        this.A00 = k4q;
        this.A01 = c124755u4;
    }

    @Override // java.lang.Runnable
    public void run() {
        C124755u4 c124755u4 = this.A01;
        if (c124755u4 != null) {
            K4Q k4q = this.A00;
            CallerContext callerContext = K4Q.A03;
            C118825ig c118825ig = k4q.A02;
            C41623Jke c41623Jke = new C41623Jke();
            c41623Jke.A05 = AbstractC165607oQ.A1B();
            JU1 ju1A00 = C41935Js1.A00(c41623Jke, c124755u4, c118825ig);
            AbstractC42003Jtb.A05(ju1A00, c118825ig);
            Iterator it = new HashSet(ju1A00.A06).iterator();
            while (it.hasNext()) {
                k4q.A00.A0C(C2CD.A01(AnonymousClass001.A0h(it)), K4Q.A03);
            }
        }
    }
}
