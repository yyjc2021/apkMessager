package p000X;

import android.util.SparseIntArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0eP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C14930eP implements InterfaceC14870eJ {
    @Override // p000X.InterfaceC14870eJ
    public /* bridge */ /* synthetic */ void Cr1(AbstractC14600ds abstractC14600ds, InterfaceC14920eO interfaceC14920eO) throws JSONException {
        C0Iq c0Iq = (C0Iq) abstractC14600ds;
        int length = c0Iq.timeInStateS.length;
        if (length != 0) {
            boolean[] zArr = new boolean[length];
            JSONObject jSONObjectA15 = AnonymousClass001.A15();
            int length2 = c0Iq.timeInStateS.length;
            for (int i = 0; i < length2; i++) {
                SparseIntArray sparseIntArray = c0Iq.timeInStateS[i];
                if (sparseIntArray.size() != 0 && !zArr[i]) {
                    int i2 = 1 << i;
                    for (int i3 = i + 1; i3 < length2; i3++) {
                        if (C0Iq.A01(sparseIntArray, c0Iq.timeInStateS[i3])) {
                            i2 |= 1 << i3;
                            zArr[i3] = true;
                        }
                    }
                    try {
                        String hexString = Integer.toHexString(i2);
                        JSONObject jSONObjectA152 = AnonymousClass001.A15();
                        int size = sparseIntArray.size();
                        for (int i4 = 0; i4 < size; i4++) {
                            jSONObjectA152.put(Integer.toString(sparseIntArray.keyAt(i4)), sparseIntArray.valueAt(i4));
                        }
                        jSONObjectA15.put(hexString, jSONObjectA152);
                    } catch (JSONException e) {
                        AbstractC09940Nm.A00("CpuFrequencyMetricsReporter", "Unable to store event", e);
                    }
                }
            }
            if (jSONObjectA15.length() != 0) {
                interfaceC14920eO.A55("cpu_time_in_state_s", jSONObjectA15.toString());
            }
        }
    }
}
