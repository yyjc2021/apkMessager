package p000X;

import android.net.Uri;
import java.util.Iterator;

/* renamed from: X.ARg */
/* loaded from: classes5.dex */
public final class RunnableC21556ARg implements Runnable {
    public static final String __redex_internal_original_name = "AudioCache$removeUriFromCache$1";
    public final /* synthetic */ Uri A00;
    public final /* synthetic */ C6UZ A01;

    public RunnableC21556ARg(Uri uri, C6UZ c6uz) {
        this.A01 = c6uz;
        this.A00 = uri;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C82503sC c82503sC = (C82503sC) C273418w.A0D(this.A01.A01);
        Uri uri = this.A00;
        AbstractC93754aD.A1J(uri);
        C54003QlR c54003QlR = c82503sC.A01;
        if (c54003QlR != null && AbstractC54002ao.A01(c54003QlR.A05(), uri)) {
            C54003QlR c54003QlR2 = c82503sC.A01;
            if (c54003QlR2 != null) {
                c54003QlR2.A0A();
                return;
            }
            return;
        }
        Iterator it = c82503sC.A07.iterator();
        C24750yX.A0C(it);
        while (it.hasNext()) {
            C54003QlR c54003QlR3 = (C54003QlR) it.next();
            if (AbstractC54002ao.A01(c54003QlR3.A05(), uri)) {
                c54003QlR3.A06();
                c54003QlR3.A0A();
                it.remove();
                return;
            }
        }
    }
}
