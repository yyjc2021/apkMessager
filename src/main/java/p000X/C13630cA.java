package p000X;

import android.os.Process;
import java.io.File;
import java.lang.reflect.Array;
import org.json.JSONArray;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.0cA */
/* loaded from: classes.dex */
public final class C13630cA extends AbstractC13140bM implements InterfaceC13520by {
    public int A00 = 0;
    public C13040bC A01;
    public C13040bC A02;
    public long[][] A03;
    public final boolean A04;

    private void A00() {
        long[][] jArr;
        int length;
        if (!this.A04 || (length = (jArr = this.A03).length) == 0) {
            return;
        }
        C13040bC c13040bC = this.A01;
        c13040bC.A00();
        C13040bC c13040bC2 = this.A02;
        c13040bC2.A00();
        long[] jArr2 = jArr[this.A00];
        jArr2[0] = c13040bC.A00;
        System.arraycopy(c13040bC.A04, 0, jArr2, 1, 2);
        System.arraycopy(c13040bC2.A04, 0, jArr2, 3, 2);
        int i = this.A00 + 1;
        this.A00 = i;
        this.A00 = i % length;
    }

    @Override // p000X.AbstractC13140bM
    public void A02(JSONObject jSONObject, long j) {
        long[][] jArr = this.A03;
        int length = jArr.length;
        if (length == 0) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray();
            jSONObject.put("io_history", jSONArray);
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
                    for (int i4 = 1; i4 < jArr2.length; i4++) {
                        sbA0k.append(',');
                        sbA0k.append(jArr2[i4]);
                    }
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
        if (this.A04) {
            A00();
        }
    }

    @Override // p000X.InterfaceC13520by
    public void DHL() {
        if (this.A04) {
            A00();
        }
    }

    @Override // p000X.InterfaceC13520by
    public String getName() {
        return "io";
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C13630cA() {
        boolean z;
        boolean z2;
        int iMyPid = Process.myPid();
        C13040bC c13040bC = new C13040bC();
        c13040bC.A03 = new long[2];
        c13040bC.A04 = new long[2];
        c13040bC.A00 = 0L;
        String strA0q = AbstractC10760Rg.A0q("/proc/", "/task/", "/io", Process.myPid(), iMyPid);
        c13040bC.A01 = strA0q;
        File fileA0G = AnonymousClass001.A0G(strA0q);
        if (fileA0G.exists()) {
            z = fileA0G.canRead();
        }
        c13040bC.A02 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = c13040bC;
        C13040bC c13040bC2 = new C13040bC();
        this.A02 = c13040bC2;
        if (this.A01.A02) {
            z2 = c13040bC2.A02;
        }
        this.A04 = z2;
        this.A03 = (long[][]) Array.newInstance((Class<?>) Long.TYPE, z2 ? new int[]{15, 5} : new int[]{0, 0});
    }
}
