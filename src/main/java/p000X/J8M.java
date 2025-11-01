package p000X;

import android.os.Handler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class J8M {
    public Integer A00;
    public C06E A01;
    public Function1 A02;

    public final void A00() {
        Integer num = this.A00;
        Integer num2 = C0RG.A0N;
        if (num != num2) {
            this.A00 = num2;
            this.A01.clear();
            this.A02.invoke(this);
        }
    }

    public final void A01() {
        int size;
        C06E c06e = this.A01;
        C43801KlZ c43801KlZ = C43801KlZ.A00;
        Iterator<E> it = c06e.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (!AnonymousClass001.A1U(c43801KlZ.invoke(it.next()))) {
                i++;
            } else if (i != -1) {
                size = i + 1;
            }
        }
        size = c06e.size();
        List<E> listSubList = c06e.subList(0, size);
        ArrayList arrayListA0g = AbstractC12100Xa.A0g(listSubList);
        listSubList.clear();
        if (arrayListA0g.isEmpty()) {
            A00();
        } else {
            ((Handler) C2IO.A01.getValue()).post(new KU2(this, arrayListA0g));
        }
    }
}
