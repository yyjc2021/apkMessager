package p000X;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.Map;

/* renamed from: X.RXd, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC55016RXd implements Map.Entry {
    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return AbstractC53271Q9x.A00(getKey(), entry.getKey()) && AbstractC53271Q9x.A00(getValue(), entry.getValue());
    }

    @Override // java.util.Map.Entry
    public Object getKey() {
        return this instanceof PMZ ? ((PMZ) this).zza : ((PMY) this).A01;
    }

    @Override // java.util.Map.Entry
    public Object getValue() {
        if (this instanceof PMZ) {
            return ((PMZ) this).zzb;
        }
        PMY pmy = (PMY) this;
        C55226Rcr c55226Rcr = pmy.A02;
        Map mapA03 = c55226Rcr.A03();
        if (mapA03 != null) {
            return mapA03.get(pmy.A01);
        }
        PMY.A00(pmy);
        int i = pmy.A00;
        if (i == -1) {
            return null;
        }
        Object[] objArr = c55226Rcr.A05;
        objArr.getClass();
        return objArr[i];
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return AnonymousClass001.A00(getKey()) ^ AbstractC93734aB.A02(getValue());
    }

    @Override // java.util.Map.Entry
    public Object setValue(Object obj) {
        if (this instanceof PMZ) {
            throw AnonymousClass001.A0p();
        }
        PMY pmy = (PMY) this;
        C55226Rcr c55226Rcr = pmy.A02;
        Map mapA03 = c55226Rcr.A03();
        if (mapA03 != null) {
            return mapA03.put(pmy.A01, obj);
        }
        PMY.A00(pmy);
        int i = pmy.A00;
        if (i == -1) {
            c55226Rcr.put(pmy.A01, obj);
            return null;
        }
        Object[] objArr = c55226Rcr.A05;
        objArr.getClass();
        Object obj2 = objArr[i];
        int i2 = pmy.A00;
        Object[] objArr2 = c55226Rcr.A05;
        objArr2.getClass();
        objArr2[i2] = obj;
        return obj2;
    }

    public final String toString() {
        String strValueOf = String.valueOf(getKey());
        String strValueOf2 = String.valueOf(getValue());
        int length = String.valueOf(strValueOf).length();
        StringBuilder sbA0l = AnonymousClass001.A0l(length + 1 + String.valueOf(strValueOf2).length());
        sbA0l.append(strValueOf);
        return C18P.A0n(InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR, strValueOf2, sbA0l);
    }
}
