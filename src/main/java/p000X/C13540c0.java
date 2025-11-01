package p000X;

import java.lang.reflect.Array;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0c0 */
/* loaded from: classes.dex */
public final class C13540c0 extends AbstractC13140bM implements InterfaceC13520by {
    public int A00;
    public long[][] A01;
    public final C13020bA A02;
    public final boolean A03;

    private void A00() {
        long[][] jArr;
        int length;
        C13020bA c13020bA = this.A02;
        if (c13020bA == null || (length = (jArr = this.A01).length) == 0) {
            return;
        }
        long[] jArr2 = jArr[this.A00];
        jArr2[0] = c13020bA.A00;
        jArr2[1] = c13020bA.A05;
        jArr2[2] = c13020bA.A06;
        jArr2[3] = c13020bA.A02;
        jArr2[4] = c13020bA.A03;
        jArr2[5] = c13020bA.A01;
        jArr2[6] = c13020bA.A04;
        jArr2[7] = Runtime.getRuntime().totalMemory();
        jArr2[8] = Runtime.getRuntime().freeMemory();
        jArr2[9] = Runtime.getRuntime().maxMemory();
        int i = this.A00 + 1;
        this.A00 = i;
        this.A00 = i % length;
    }

    public static void A01(StringBuilder sb, long[] jArr, int i) {
        sb.append(jArr[i]);
        sb.append(',');
    }

    @Override // p000X.AbstractC13140bM
    public void A02(JSONObject jSONObject, long j) {
        long[][] jArr = this.A01;
        int length = jArr.length;
        if (length == 0) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray();
            jSONObject.put("gc_history", jSONArray);
            int i = this.A00;
            StringBuilder sbA0k = AnonymousClass001.A0k();
            long j2 = j - 60000;
            int i2 = i;
            do {
                int i3 = i2 + 1;
                long[] jArr2 = jArr[i2];
                long j3 = jArr2[0];
                if (j3 != 0 && j3 >= j2) {
                    sbA0k.append(j3);
                    sbA0k.append(',');
                    A01(sbA0k, jArr2, 1);
                    A01(sbA0k, jArr2, 2);
                    A01(sbA0k, jArr2, 3);
                    A01(sbA0k, jArr2, 4);
                    A01(sbA0k, jArr2, 5);
                    A01(sbA0k, jArr2, 6);
                    A01(sbA0k, jArr2, 7);
                    A01(sbA0k, jArr2, 8);
                    sbA0k.append(jArr2[9]);
                    jSONArray.put(sbA0k.toString());
                    sbA0k.setLength(0);
                }
                i2 = i3 % length;
            } while (i2 != i);
        } catch (Throwable unused) {
        }
    }

    @Override // p000X.InterfaceC13520by
    public void AEK(AbstractC13570c4 abstractC13570c4, StackTraceElement[] stackTraceElementArr) {
        C13020bA c13020bA = this.A02;
        if (c13020bA != null) {
            c13020bA.A00();
            if (this.A03) {
                A00();
            }
            abstractC13570c4.A04 = c13020bA.A05;
            abstractC13570c4.A06 = c13020bA.A06;
            abstractC13570c4.A01 = c13020bA.A02;
            abstractC13570c4.A02 = c13020bA.A03;
            abstractC13570c4.A05 = c13020bA.A07;
        }
    }

    @Override // p000X.InterfaceC13520by
    public void DHL() {
        C13020bA c13020bA = this.A02;
        if (c13020bA == null || !this.A03) {
            return;
        }
        c13020bA.A00();
        A00();
    }

    @Override // p000X.InterfaceC13520by
    public String getName() {
        return "gc";
    }

    public C13540c0(boolean z) {
        this.A00 = 0;
        C13020bA c13020bA = C13020bA.A0E;
        if (c13020bA == null) {
            c13020bA = new C13020bA();
            C13020bA.A0E = c13020bA;
        }
        this.A02 = c13020bA;
        this.A03 = z;
        int[] iArr = {0, 0};
        if (z) {
            // fill-array-data instruction
            iArr[0] = 15;
            iArr[1] = 10;
        }
        this.A01 = (long[][]) Array.newInstance((Class<?>) Long.TYPE, iArr);
    }

    public C13540c0() {
        this(false);
    }
}
