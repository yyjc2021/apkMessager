package p000X;

import android.os.HandlerThread;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.3rQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C82083rQ {
    public final int A00;
    public final int A01;
    public final List A02;
    public final AtomicInteger A03 = new AtomicInteger(0);

    public C82083rQ(int i, int i2) {
        this.A00 = i;
        this.A01 = i2;
        C1BC c1bc = (C1BC) C272118f.A01(16458);
        C066307b c066307bA09 = AbstractC066207a.A09(0, this.A00);
        ArrayList arrayList = new ArrayList(AnonymousClass177.A1Q(c066307bA09, 10));
        Iterator it = c066307bA09.iterator();
        while (it.hasNext()) {
            HandlerThread handlerThreadA02 = c1bc.A02(AbstractC10760Rg.A0V("LayoutHandlerPoolThread", ((AbstractC09700Me) it).A00()), this.A01);
            C24750yX.A0C(handlerThreadA02);
            if (!handlerThreadA02.isAlive()) {
                handlerThreadA02.start();
            }
            Looper looper = handlerThreadA02.getLooper();
            C24750yX.A0C(looper);
            arrayList.add(new HandlerC44511xU(looper));
        }
        this.A02 = arrayList;
    }
}
