package p000X;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* renamed from: X.Pv3, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52881Pv3 {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public LinkedHashMap A04;
    public int A05;
    public int A06;

    public int A00(Object obj, Object obj2) {
        int i = ((BTF) obj2).A00;
        if (i >= 0) {
            return i;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(AnonymousClass000.A00(182));
        sbA0k.append(obj);
        throw C18P.A0d(obj2, InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR, sbA0k);
    }

    public final Object A01(Object obj) {
        if (obj == null) {
            throw AnonymousClass001.A0R(AnonymousClass000.A00(136));
        }
        synchronized (this) {
            Object obj2 = this.A04.get(obj);
            if (obj2 != null) {
                this.A05++;
                return obj2;
            }
            this.A06++;
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x004b, code lost:
    
        throw p000X.C18O.A0W(p000X.AnonymousClass001.A0Y(r3), p000X.AnonymousClass000.A00(162));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A02(int i) {
        while (true) {
            synchronized (this) {
                int i2 = this.A01;
                if (i2 < 0) {
                    break;
                }
                LinkedHashMap linkedHashMap = this.A04;
                if (linkedHashMap.isEmpty() && i2 != 0) {
                    break;
                }
                if (i2 <= i || linkedHashMap.isEmpty()) {
                    break;
                }
                Map.Entry entryA13 = AnonymousClass001.A13(AnonymousClass001.A10(linkedHashMap));
                Object key = entryA13.getKey();
                Object value = entryA13.getValue();
                linkedHashMap.remove(key);
                this.A01 -= A00(key, value);
                this.A00++;
            }
        }
    }

    public final synchronized String toString() {
        int i;
        int i2;
        int i3;
        i = this.A05;
        i2 = this.A06;
        i3 = i2 + i;
        return String.format(Locale.US, AnonymousClass000.A00(177), Integer.valueOf(this.A02), Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3 != 0 ? (i * 100) / i3 : 0));
    }
}
