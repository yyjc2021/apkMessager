package p000X;

import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.mapbox.mapboxsdk.location.LocationComponentCompassEngine;
import dalvik.annotation.optimization.NeverInline;
import java.io.Serializable;

/* renamed from: X.1lc */
/* loaded from: classes2.dex */
public final class C38551lc implements Serializable {
    public static C38551lc A00 = new C38551lc();
    public static final long serialVersionUID = 1;
    public final int _maxNestingDepth = SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
    public final long _maxDocLen = -1;
    public final int _maxNumLen = SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
    public final int _maxStringLen = 20000000;
    public final int _maxNameLen = 50000;
    public final long _maxTokenCount = -1;

    @Deprecated
    public C38551lc() {
    }

    public static void A00(String str, Object... objArr) throws C79403mW {
        throw new C79403mW(String.format(str, objArr));
    }

    public void A01(int i) {
        if (Math.abs(i) <= 100000) {
            return;
        }
        A00("BigDecimal scale (%d) magnitude exceeds the maximum allowed (%d)", AnonymousClass001.A1a(Integer.valueOf(i), LocationComponentCompassEngine.SENSOR_DELAY_MICROS));
        throw C0RU.createAndThrow();
    }

    public void A02(int i) {
        int i2 = this._maxNumLen;
        if (i <= i2) {
            return;
        }
        A00("Number value length (%d) exceeds the maximum allowed (%d, from %s)", C18P.A1a(Integer.valueOf(i), Integer.valueOf(i2), "getMaxNumberLength"));
        throw C0RU.createAndThrow();
    }

    public void A03(int i) {
        int i2 = this._maxNumLen;
        if (i <= i2) {
            return;
        }
        A00("Number value length (%d) exceeds the maximum allowed (%d, from %s)", C18P.A1a(Integer.valueOf(i), Integer.valueOf(i2), "getMaxNumberLength"));
        throw C0RU.createAndThrow();
    }

    public void A04(int i) throws C79403mW {
        int i2 = this._maxNameLen;
        if (i <= i2) {
            return;
        }
        A00("Name length (%d) exceeds the maximum allowed (%d, from %s)", C18P.A1a(Integer.valueOf(i), Integer.valueOf(i2), "getMaxNameLength"));
        throw C0RU.createAndThrow();
    }

    public void A05(int i) throws C79403mW {
        int i2 = this._maxNestingDepth;
        if (i <= i2) {
            return;
        }
        A00("Document nesting depth (%d) exceeds the maximum allowed (%d, from %s)", C18P.A1a(Integer.valueOf(i), Integer.valueOf(i2), "getMaxNestingDepth"));
        throw C0RU.createAndThrow();
    }

    public void A06(long j) throws C79403mW {
        long j2 = this._maxDocLen;
        if (j <= j2 || j2 <= 0) {
            return;
        }
        A00("Document length (%d) exceeds the maximum allowed (%d, from %s)", C18P.A1a(Long.valueOf(j), Long.valueOf(j2), "getMaxDocumentLength"));
        throw C0RU.createAndThrow();
    }

    @NeverInline
    public void A07(long j) throws C79403mW {
        long j2 = this._maxTokenCount;
        if (j <= j2) {
            return;
        }
        A00("Token count (%d) exceeds the maximum allowed (%d, from %s)", C18P.A1a(Long.valueOf(j), Long.valueOf(j2), "getMaxTokenCount"));
        throw C0RU.createAndThrow();
    }
}
