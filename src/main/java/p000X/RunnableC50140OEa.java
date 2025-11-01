package p000X;

import android.content.Context;
import android.text.TextUtils;
import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.OEa, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50140OEa implements Runnable {
    public static final String __redex_internal_original_name = "BrowserLiteCookieInjector$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ C48408N3o A01;
    public final /* synthetic */ Map A02;
    public final /* synthetic */ boolean A03;

    public RunnableC50140OEa(Context context, C48408N3o c48408N3o, Map map, boolean z) {
        this.A02 = map;
        this.A00 = context;
        this.A03 = z;
        this.A01 = c48408N3o;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            C49101NgX c49101NgXA00 = C49101NgX.A00();
            Iterator itA12 = AnonymousClass001.A12(this.A02);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                String str = (String) entryA13.getKey();
                AbstractCollection abstractCollection = (AbstractCollection) entryA13.getValue();
                if (!TextUtils.isEmpty(str) && abstractCollection != null) {
                    Iterator it = abstractCollection.iterator();
                    while (it.hasNext()) {
                        String str2 = (String) it.next();
                        c49101NgXA00.Cxt(new C48158Mus(this.A00, c49101NgXA00, this.A01, str, str2, this.A03), str, str2);
                    }
                }
            }
            if (this.A03) {
                NHI.A01(c49101NgXA00);
            }
        } catch (Exception unused) {
        }
    }
}
