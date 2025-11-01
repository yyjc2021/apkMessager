package p000X;

import android.util.Pair;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.45h */
/* loaded from: classes3.dex */
public abstract class AbstractC874845h extends AbstractC90174Ip implements C4AQ, C4BZ, Cloneable {
    public static final AtomicInteger A0E = new AtomicInteger(0);
    public int A00;
    public C89744Gn A01;
    public C57162hE A02;
    public AbstractC874845h A04;
    public C44101wk A05;
    public String A06;
    public String A07;
    public List A08;
    public Map A09;
    public boolean A0A;
    public boolean A0B;
    public final String A0D;
    public final int A0C = A0E.getAndIncrement();
    public AbstractC64162vT A03 = A0j();

    public AbstractC874845h(String str) {
        this.A0D = str;
        this.A07 = str;
    }

    public static HashMap A03(AbstractC874845h abstractC874845h) {
        HashMap map = new HashMap();
        if (abstractC874845h != null) {
            List list = abstractC874845h.A08;
            if (list == null) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Children of current section ");
                sbA0k.append(abstractC874845h);
                throw AnonymousClass001.A0Q(" is null!", sbA0k);
            }
            int size = list.size();
            for (int i = 0; i < size; i++) {
                AbstractC874845h abstractC874845h2 = (AbstractC874845h) list.get(i);
                map.put(abstractC874845h2.A06, new Pair(abstractC874845h2, Integer.valueOf(i)));
            }
        }
        return map;
    }

    @NeverInline
    public static void A04(AbstractC874845h abstractC874845h) {
        abstractC874845h.A0A = true;
        AbstractC874845h abstractC874845h2 = abstractC874845h.A04;
        if (abstractC874845h2 != null) {
            A04(abstractC874845h2);
        }
    }

    public AbstractC64162vT A0j() {
        return null;
    }

    public AbstractC874845h A0k(boolean z) {
        try {
            AbstractC874845h abstractC874845h = (AbstractC874845h) super.clone();
            if (!z) {
                if (abstractC874845h.A08 != null) {
                    abstractC874845h.A08 = new ArrayList();
                }
                abstractC874845h.A00 = 0;
                abstractC874845h.A0A = false;
                abstractC874845h.A09 = null;
            }
            return abstractC874845h;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    public void A0l(C41681s6 c41681s6, C44501xT c44501xT) {
    }

    public abstract boolean A0m(AbstractC874845h abstractC874845h, boolean z);

    @Override // p000X.C4AQ
    public C44F Amq() {
        return this;
    }

    @Override // p000X.C4BZ
    public /* bridge */ /* synthetic */ boolean isEquivalentTo(Object obj) {
        return A0m((AbstractC874845h) obj, this.A0B);
    }

    public String toString() {
        return this.A0D;
    }
}
