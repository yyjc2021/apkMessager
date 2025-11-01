package p000X;

import android.net.Uri;
import android.os.SystemClock;
import androidx.lifecycle.AtomicReference$$ExternalSyntheticBackportWithForwarding0;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.nio.MappedByteBuffer;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0po, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C20430po {
    public static AtomicReference A03 = new AtomicReference();
    public String A00;
    public final C20670qJ A01;
    public final Object A02;

    public C20430po(C20670qJ c20670qJ) {
        Object objA0S = AnonymousClass001.A0S();
        this.A02 = objA0S;
        this.A01 = c20670qJ;
        if (AtomicReference$$ExternalSyntheticBackportWithForwarding0.m44m(A03, null, this)) {
            A03(this, C0RG.A03, null, null, "", ' ', AbstractC12420a0.A00(C0RG.A00), false, true, false, false, false);
            A0D(EnumC20420pn.A0Z);
            A06(' ');
            A0E(null);
            synchronized (this.A02) {
                this.A01.A00.put(206, (byte) 48);
                A02(this);
            }
            A0C(0L, "", false);
            A07(-1);
            int i = 0;
            String strSubstring = XplatRemoteAsset.UNKNOWN.length() > 1000 ? XplatRemoteAsset.UNKNOWN.substring(0, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE) : XplatRemoteAsset.UNKNOWN;
            synchronized (this.A02) {
                MappedByteBuffer mappedByteBuffer = this.A01.A00;
                mappedByteBuffer.putShort(753, (short) 0);
                byte[] bytes = strSubstring.getBytes();
                while (true) {
                    int length = bytes.length;
                    if (i < length) {
                        mappedByteBuffer.put(i + 755, bytes[i]);
                        i++;
                    } else {
                        mappedByteBuffer.putShort(753, (short) length);
                        A02(this);
                    }
                }
            }
            A0B(0L, 0L, true);
            A0A(0L, 0L, true);
            synchronized (objA0S) {
                c20670qJ.A00.put(2242, (byte) 0);
            }
            A08(0L);
        }
    }

    private void A00(int i, int i2, long j, long j2) {
        boolean z = false;
        if (i2 != -103) {
            z = true;
            if (i2 < 0) {
                throw AnonymousClass001.A0L(String.format("Offset %d cannot be negative", AnonymousClass001.A1Z(i2)));
            }
        }
        if (j < 0) {
            throw new IllegalArgumentException();
        }
        synchronized (this.A02) {
            MappedByteBuffer mappedByteBuffer = this.A01.A00;
            mappedByteBuffer.put(i, (byte) 1);
            if (z) {
                mappedByteBuffer.put(i2, (byte) 1);
            }
            mappedByteBuffer.putLong(i + 1, j);
            if (z) {
                mappedByteBuffer.putLong(i2 + 1, j);
            }
            mappedByteBuffer.putLong(i + 9, j2);
            if (z) {
                mappedByteBuffer.putLong(i2 + 9, j2);
            }
            mappedByteBuffer.put(i, (byte) 0);
            if (z) {
                mappedByteBuffer.put(i2, (byte) 0);
            }
        }
    }

    public static void A01(long j) {
        if (j < 0) {
            throw AnonymousClass001.A0L(String.format("Timestamp %d is invalid since it is negative", Long.valueOf(j)));
        }
    }

    public static void A04(C20430po c20430po, String str, int i, int i2, boolean z) {
        if (str == null) {
            str = "";
        }
        synchronized (c20430po.A02) {
            c20430po.A01.A00.put(i, z ? (byte) 1 : (byte) 0);
            A05(c20430po, str, i2, 128, false);
            A02(c20430po);
        }
    }

    public void A06(char c) {
        synchronized (this.A02) {
            this.A01.A00.put(166, (byte) c);
            A02(this);
        }
    }

    public void A07(int i) {
        synchronized (this.A02) {
            MappedByteBuffer mappedByteBuffer = this.A01.A00;
            mappedByteBuffer.putInt(749, i);
            mappedByteBuffer.putLong(1753, System.currentTimeMillis());
            mappedByteBuffer.putLong(1761, SystemClock.uptimeMillis());
            A02(this);
        }
    }

    public void A08(long j) {
        synchronized (this.A02) {
            this.A01.A00.putLong(1769, j);
            A02(this);
        }
    }

    public void A09(long j) {
        synchronized (this.A02) {
            A05(this, Long.toString(j), 180, 15, false);
        }
    }

    public void A0A(long j, long j2, boolean z) {
        if (j < 0) {
            A01(j);
        }
        if (j2 < 0) {
            A01(j2);
        }
        A00(241, z ? 258 : -103, j, j2);
        synchronized (this.A02) {
            A02(this);
        }
    }

    public void A0B(long j, long j2, boolean z) {
        if (j < 0) {
            A01(j);
        }
        if (j2 < 0) {
            A01(j2);
        }
        A00(207, z ? 224 : -103, j, j2);
        synchronized (this.A02) {
            A02(this);
        }
    }

    public void A0C(long j, String str, boolean z) {
        int i = z ? 49 : 48;
        synchronized (this.A02) {
            MappedByteBuffer mappedByteBuffer = this.A01.A00;
            mappedByteBuffer.put(275, (byte) i);
            mappedByteBuffer.putLong(276, j);
            A05(this, str, 284, 80, false);
            A02(this);
        }
    }

    public void A0D(EnumC20420pn enumC20420pn) {
        char c = enumC20420pn.mSymbol;
        if (c < 0 || c > '\u007f') {
            throw AnonymousClass001.A0P("State byte should be ASCII");
        }
        synchronized (this.A02) {
            this.A01.A00.put(0, (byte) c);
            A02(this);
        }
    }

    public void A0E(Boolean bool) {
        int i;
        synchronized (this.A02) {
            if (bool != null) {
                i = 48;
                if (bool.booleanValue()) {
                    i = 49;
                }
            } else {
                i = 32;
            }
            this.A01.A00.put(205, (byte) i);
            A02(this);
        }
    }

    public static void A02(C20430po c20430po) {
        c20430po.A09(System.currentTimeMillis());
    }

    public static void A05(C20430po c20430po, String str, int i, int i2, boolean z) {
        int length;
        int i3 = 0;
        if (str.length() > i2) {
            str = str.substring(0, i2);
        }
        synchronized (c20430po.A02) {
            MappedByteBuffer mappedByteBuffer = c20430po.A01.A00;
            byte[] bytes = str.getBytes();
            if (z) {
                mappedByteBuffer.putShort(i, (short) 0);
            } else {
                mappedByteBuffer.put(i, (byte) 0);
            }
            while (true) {
                length = bytes.length;
                if (i3 >= length) {
                    break;
                }
                int i4 = 2;
                if (!z) {
                    i4 = 1;
                }
                mappedByteBuffer.put(i4 + i + i3, bytes[i3]);
                i3++;
            }
            if (z) {
                mappedByteBuffer.putShort(i, (short) length);
            } else {
                mappedByteBuffer.put(i, (byte) length);
            }
        }
    }

    public static void A03(C20430po c20430po, Integer num, Integer num2, Integer num3, String str, char c, char c2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        char cA00 = C0a6.A00(num);
        if (c >= 0 && c <= '\u007f') {
            synchronized (c20430po.A02) {
                MappedByteBuffer mappedByteBuffer = c20430po.A01.A00;
                mappedByteBuffer.put(1, (byte) cA00);
                mappedByteBuffer.put(196, (byte) c2);
                mappedByteBuffer.put(2, (byte) c);
                mappedByteBuffer.put(198, (byte) (z ? 49 : 48));
                if (z2 || num.compareTo(C0RG.A0j) < 0) {
                    mappedByteBuffer.put(202, (byte) 48);
                    mappedByteBuffer.put(200, (byte) 48);
                    mappedByteBuffer.put(2254, (byte) 48);
                }
                byte b = -1;
                int i = StringTreeSet.OFFSET_BASE_ENCODING;
                if (num2 != null) {
                    int iIntValue = num2.intValue();
                    if (iIntValue > 127) {
                        iIntValue = StringTreeSet.OFFSET_BASE_ENCODING;
                    }
                    mappedByteBuffer.put(203, (byte) iIntValue);
                } else {
                    mappedByteBuffer.put(203, (byte) -1);
                }
                if (num3 != null) {
                    int iIntValue2 = num3.intValue();
                    if (iIntValue2 <= 127) {
                        i = iIntValue2;
                    }
                    b = (byte) i;
                }
                mappedByteBuffer.put(204, b);
                if (z3) {
                    mappedByteBuffer.put(1985, (byte) (z4 ? 49 : 48));
                    mappedByteBuffer.put(1986, (byte) (z5 ? 49 : 48));
                }
                if (str != null) {
                    A05(c20430po, str, 1987, 255, false);
                }
                if (C20470ps.A02 == null) {
                    synchronized (C20470ps.class) {
                        if (C20470ps.A02 == null) {
                            C20470ps.A02 = new C20470ps();
                        }
                    }
                }
                C20470ps c20470ps = C20470ps.A02;
                if (c20470ps != null) {
                    Uri uri = (Uri) c20470ps.A00.get();
                    Uri uri2 = (Uri) c20470ps.A01.get();
                    String strSubstring = "N/A";
                    String string = uri != null ? uri.toString() : "N/A";
                    if (uri2 != null) {
                        strSubstring = uri2.toString();
                    }
                    if (string.length() > 485) {
                        string = string.substring(0, 485);
                    }
                    if (strSubstring.length() > 485) {
                        strSubstring = strSubstring.substring(0, 485);
                    }
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("first", string);
                        jSONObject.put("last", strSubstring);
                    } catch (JSONException unused) {
                    }
                    String string2 = jSONObject.toString();
                    if (!string2.isEmpty() && string2.length() < 1000) {
                        A05(c20430po, string2, 2255, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE, true);
                    }
                }
                A02(c20430po);
            }
            return;
        }
        throw AnonymousClass001.A0P("State byte should be ASCII");
    }
}
