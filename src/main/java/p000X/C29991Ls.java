package p000X;

import android.os.Process;
import android.util.Pair;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* renamed from: X.1Ls, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C29991Ls extends C4Ki {
    @Override // p000X.C4Ki
    public int A00() {
        return 9;
    }

    @Override // p000X.C4Ki
    public C48K A01(C1MI c1mi, int i) {
        if (c1mi == null) {
            return C1L8.A00;
        }
        final int i2 = c1mi.A02;
        return new C48K(i2) { // from class: X.1Tt
            public Pair A00 = new Pair(false, 0);
            public final int A01;

            {
                this.A01 = i2;
            }

            @Override // p000X.C48K
            public int A02() {
                return 9;
            }

            @Override // p000X.C48K
            public C1MA A04() {
                C1MA c1ma = new C1MA();
                String string = this.A00.second.toString();
                Map map = c1ma.A02;
                map.put("old_priority", string);
                map.put("new_priority", String.valueOf(this.A01));
                map.put("is_boosted", this.A00.first.toString());
                this.A00 = C18O.A09(false, 0);
                return c1ma;
            }

            @Override // p000X.C48K
            public void A05() {
                AtomicInteger atomicInteger = AbstractC185958pB.A01;
                if (atomicInteger.get() != 0) {
                    int iDecrementAndGet = atomicInteger.decrementAndGet();
                    if (iDecrementAndGet != 0) {
                        if (iDecrementAndGet < 0) {
                            atomicInteger.compareAndSet(iDecrementAndGet, 0);
                        }
                    } else {
                        if (AbstractC185958pB.A03 == null || AbstractC185958pB.A03.intValue() < 0) {
                            return;
                        }
                        AbstractC13400bm.A01(AbstractC185958pB.A03.intValue(), AbstractC185958pB.A02, -1704830144);
                        AbstractC185958pB.A00.set(false);
                    }
                }
            }

            @Override // p000X.C48K
            public boolean A06() throws Throwable {
                boolean z;
                int i3 = this.A01;
                if (AbstractC185958pB.A03 == null) {
                    int[] iArrA00 = AbstractC103504si.A00("(ComponentLayout)");
                    AbstractC185958pB.A03 = Integer.valueOf(iArrA00.length != 1 ? -1 : iArrA00[0]);
                }
                int iIntValue = AbstractC185958pB.A03.intValue();
                int i4 = 0;
                if (C18O.A1S(iIntValue)) {
                    if (AbstractC185958pB.A00.compareAndSet(false, true)) {
                        AbstractC185958pB.A02 = Process.getThreadPriority(iIntValue);
                        i4 = AbstractC185958pB.A02;
                    }
                    AbstractC13400bm.A01(iIntValue, i3, -1711567446);
                    AbstractC185958pB.A01.incrementAndGet();
                    z = true;
                } else {
                    z = false;
                }
                this.A00 = C18O.A09(z, i4);
                return true;
            }
        };
    }

    @Override // p000X.C4Ki
    public C1MI A02(JSONObject jSONObject, int i) {
        int iOptInt = jSONObject.optInt("priority");
        C1MI c1mi = new C1MI();
        c1mi.A02 = iOptInt;
        return c1mi;
    }
}
