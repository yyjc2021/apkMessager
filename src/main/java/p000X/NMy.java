package p000X;

import android.app.Activity;
import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes9.dex */
public final class NMy {
    public static final NMy A00 = new NMy();
    public static final C06E A03 = new C06E();
    public static final HashMap A02 = AnonymousClass001.A0w();
    public static final HashMap A01 = AnonymousClass001.A0w();

    public static final String A00(Context context, AbstractC27805D5f abstractC27805D5f, C47829Mow c47829Mow, String str, String str2, String str3, String str4, String str5) {
        return String.valueOf(NL5.A00.A01(c47829Mow, C0RG.A00, C05A.A0E(), new C50320OMc(context, abstractC27805D5f, str, str2, str3, str4, str5)));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002a A[Catch: all -> 0x0074, TryCatch #0 {, blocks: (B:5:0x0005, B:7:0x0017, B:8:0x0020, B:10:0x002a, B:11:0x002d, B:12:0x0037, B:14:0x003d, B:16:0x0051, B:17:0x0055, B:18:0x0059, B:20:0x005f, B:22:0x006b, B:23:0x006e), top: B:29:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003d A[Catch: all -> 0x0074, TryCatch #0 {, blocks: (B:5:0x0005, B:7:0x0017, B:8:0x0020, B:10:0x002a, B:11:0x002d, B:12:0x0037, B:14:0x003d, B:16:0x0051, B:17:0x0055, B:18:0x0059, B:20:0x005f, B:22:0x006b, B:23:0x006e), top: B:29:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005f A[Catch: all -> 0x0074, TryCatch #0 {, blocks: (B:5:0x0005, B:7:0x0017, B:8:0x0020, B:10:0x002a, B:11:0x002d, B:12:0x0037, B:14:0x003d, B:16:0x0051, B:17:0x0055, B:18:0x0059, B:20:0x005f, B:22:0x006b, B:23:0x006e), top: B:29:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final synchronized void A01(C47829Mow c47829Mow, String str, Throwable th) {
        AbstractC27805D5f abstractC27805D5f;
        Iterator it;
        if (c47829Mow != null) {
            C1BN.A0A();
            if (C18N.A1X(C1CO.A08(), 36323839797449452L)) {
                NL5.A00(c47829Mow, C0RG.A00, th, C05A.A0E());
            }
            abstractC27805D5f = (AbstractC27805D5f) A02.remove(str);
            if (abstractC27805D5f != null) {
                abstractC27805D5f.A06();
            }
            C06E c06e = A03;
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            for (Object obj : c06e) {
                if (AbstractC18140lj.A0d((String) obj, AbstractC10760Rg.A0M(str, '$'), false)) {
                    arrayListA0t.add(obj);
                }
            }
            it = arrayListA0t.iterator();
            while (it.hasNext()) {
                String strA0h = AnonymousClass001.A0h(it);
                Activity activityA00 = NEW.A00.A00(strA0h);
                if (activityA00 != null) {
                    activityA00.finish();
                }
                c06e.remove(strA0h);
            }
        } else {
            abstractC27805D5f = (AbstractC27805D5f) A02.remove(str);
            if (abstractC27805D5f != null) {
            }
            C06E c06e2 = A03;
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            while (r4.hasNext()) {
            }
            it = arrayListA0t2.iterator();
            while (it.hasNext()) {
            }
        }
    }
}
