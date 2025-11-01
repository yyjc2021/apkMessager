package p000X;

import android.os.Process;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* renamed from: X.1M5, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1M5 extends C4Ki {
    @Override // p000X.C4Ki
    public int A00() {
        return 8;
    }

    @Override // p000X.C4Ki
    public C48K A01(C1MI c1mi, int i) {
        if (c1mi != null) {
            final int i2 = c1mi.A02;
            return new C48K(i2) { // from class: X.1Tr
                public C03R A00 = new C03R(false, 0);
                public final int A01;

                {
                    this.A01 = i2;
                }

                @Override // p000X.C48K
                public int A02() {
                    return 8;
                }

                @Override // p000X.C48K
                public C1MA A04() {
                    C1MA c1ma = new C1MA();
                    String strValueOf = String.valueOf(((Number) this.A00.second).intValue());
                    Map map = c1ma.A02;
                    map.put("old_priority", strValueOf);
                    map.put("new_priority", String.valueOf(this.A01));
                    map.put("is_boosted", String.valueOf(((Boolean) this.A00.first).booleanValue()));
                    this.A00 = new C03R(false, 0);
                    return c1ma;
                }

                @Override // p000X.C48K
                public void A05() {
                    AtomicInteger atomicInteger = C1VJ.A01;
                    if (atomicInteger.get() != 0) {
                        int iDecrementAndGet = atomicInteger.decrementAndGet();
                        if (iDecrementAndGet == 0) {
                            AbstractC13400bm.A01(Process.myPid(), C1VJ.A02, -449275990);
                            C1VJ.A00.set(false);
                        } else if (iDecrementAndGet < 0) {
                            atomicInteger.compareAndSet(iDecrementAndGet, 0);
                        }
                    }
                }

                @Override // p000X.C48K
                public boolean A06() {
                    boolean z;
                    Integer numValueOf;
                    int i3 = this.A01;
                    int iMyPid = Process.myPid();
                    AtomicBoolean atomicBoolean = C1VJ.A00;
                    int i4 = 0;
                    if (atomicBoolean.compareAndSet(false, true)) {
                        C1VJ.A02 = Process.getThreadPriority(iMyPid);
                        int i5 = C1VJ.A02;
                        if (C1VJ.A02 <= i3) {
                            atomicBoolean.set(false);
                            z = false;
                            numValueOf = Integer.valueOf(C1VJ.A02);
                        } else {
                            i4 = i5;
                            AbstractC13400bm.A01(iMyPid, i3, 250754509);
                            C1VJ.A01.incrementAndGet();
                            z = true;
                            numValueOf = Integer.valueOf(i4);
                        }
                    } else {
                        AbstractC13400bm.A01(iMyPid, i3, 250754509);
                        C1VJ.A01.incrementAndGet();
                        z = true;
                        numValueOf = Integer.valueOf(i4);
                    }
                    this.A00 = new C03R(z, numValueOf);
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
