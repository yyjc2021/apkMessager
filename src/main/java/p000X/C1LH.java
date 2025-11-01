package p000X;

import android.os.Process;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* renamed from: X.1LH, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1LH extends C4Ki {
    @Override // p000X.C4Ki
    public int A00() {
        return 6;
    }

    @Override // p000X.C4Ki
    public C48K A01(C1MI c1mi, int i) {
        if (c1mi != null) {
            final int i2 = c1mi.A02;
            return new C48K(i2) { // from class: X.1Tu
                public C03R A00 = new C03R(false, 0);
                public final int A01;

                {
                    this.A01 = i2;
                }

                @Override // p000X.C48K
                public int A02() {
                    return 6;
                }

                @Override // p000X.C48K
                public C1MA A04() {
                    C1MA c1ma = new C1MA();
                    String strValueOf = String.valueOf(AnonymousClass001.A01(this.A00.second));
                    Map map = c1ma.A02;
                    map.put("old_priority", strValueOf);
                    map.put("new_priority", String.valueOf(this.A01));
                    map.put("is_boosted", String.valueOf(AnonymousClass001.A1U(this.A00.first)));
                    this.A00 = C18O.A0y(false, 0);
                    return c1ma;
                }

                @Override // p000X.C48K
                public void A05() throws Throwable {
                    AtomicInteger atomicInteger = AbstractC185968pC.A01;
                    if (atomicInteger.get() != 0) {
                        int iDecrementAndGet = atomicInteger.decrementAndGet();
                        if (iDecrementAndGet != 0) {
                            if (iDecrementAndGet < 0) {
                                atomicInteger.compareAndSet(iDecrementAndGet, 0);
                            }
                        } else {
                            int iA00 = AbstractC103494sh.A00();
                            if (iA00 >= 0) {
                                AbstractC13400bm.A01(iA00, AbstractC185968pC.A02, 1666378167);
                                AbstractC185968pC.A00.set(false);
                            }
                        }
                    }
                }

                @Override // p000X.C48K
                public boolean A06() throws Throwable {
                    boolean z;
                    int i3 = this.A01;
                    int iA00 = AbstractC103494sh.A00();
                    int i4 = 0;
                    if (iA00 >= 0) {
                        if (AbstractC185968pC.A00.compareAndSet(false, true)) {
                            AbstractC185968pC.A02 = Process.getThreadPriority(iA00);
                            i4 = AbstractC185968pC.A02;
                        }
                        AbstractC13400bm.A01(iA00, i3, 536341708);
                        AbstractC185968pC.A01.incrementAndGet();
                        z = true;
                    } else {
                        z = false;
                    }
                    this.A00 = C18O.A0y(z, i4);
                    return true;
                }
            };
        }
        C1L8 c1l8 = C1L8.A00;
        C24750yX.A0F(c1l8);
        return c1l8;
    }

    @Override // p000X.C4Ki
    public C1MI A02(JSONObject jSONObject, int i) {
        C24750yX.A0G(jSONObject, 1);
        int iOptInt = jSONObject.optInt("priority");
        C1MI c1mi = new C1MI();
        c1mi.A02 = iOptInt;
        return c1mi;
    }
}
