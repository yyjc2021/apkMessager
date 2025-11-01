package p000X;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.io.Serializable;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public final class H9M implements Comparable, InterfaceC36431HSl, Serializable, Cloneable {
    public static final Map A00;
    public static final C58942lE A01 = ECF.A0z("used_avatars", (byte) 2, 1);
    public static final C58942lE A02 = ECF.A0z("userId", (byte) 11, 2);
    public BitSet __isset_bit_vector = AbstractC93734aB.A1D(1);
    public boolean used_avatars;
    public String userId;

    static {
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put(1, new H9J(new H9F((byte) 2), "used_avatars", (byte) 3));
        mapA0w.put(2, new H9J(new H9F((byte) 11), "userId", (byte) 2));
        Map mapUnmodifiableMap = Collections.unmodifiableMap(mapA0w);
        A00 = mapUnmodifiableMap;
        H9J.A00.put(H9M.class, mapUnmodifiableMap);
    }

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        String string;
        String str;
        String str2 = "";
        if (z) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            for (int i2 = 0; i2 < i; i2++) {
                sbA0k.append("  ");
            }
            string = sbA0k.toString();
            str = "\n";
            str2 = " ";
        } else {
            string = "";
            str = "";
        }
        StringBuilder sb = new StringBuilder("EnteredAvatarsModeInputState");
        sb.append(str2);
        AnonymousClass001.A1F("(", str, string, sb);
        sb.append("used_avatars");
        sb.append(str2);
        sb.append(":");
        sb.append(str2);
        int i3 = i + 1;
        sb.append(GTE.A03(Boolean.valueOf(this.used_avatars), i3, z));
        String str3 = this.userId;
        if (str3 != null) {
            sb.append(AbstractC10760Rg.A0Z(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, str));
            sb.append(string);
            AnonymousClass001.A1F("userId", str2, ":", sb);
            sb.append(str2);
            sb.append(GTE.A03(str3, i3, z));
        }
        sb.append(AbstractC10760Rg.A0Z(str, GTE.A04(string)));
        return AnonymousClass001.A0e(")", sb);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        abstractC30253EFc.A0y(A01);
        abstractC30253EFc.A14(this.used_avatars);
        if (this.userId != null) {
            abstractC30253EFc.A0y(A02);
            abstractC30253EFc.A12(this.userId);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        H9M h9m = (H9M) obj;
        if (h9m == null) {
            throw new NullPointerException();
        }
        if (h9m == this) {
            return 0;
        }
        int iCompareTo = Boolean.valueOf(this.__isset_bit_vector.get(0)).compareTo(Boolean.valueOf(h9m.__isset_bit_vector.get(0)));
        if (iCompareTo == 0) {
            boolean z = this.used_avatars;
            if (z == h9m.used_avatars) {
                iCompareTo = Boolean.valueOf(AnonymousClass001.A1S(this.userId)).compareTo(Boolean.valueOf(AnonymousClass001.A1S(h9m.userId)));
                if (iCompareTo == 0) {
                    String str = this.userId;
                    String str2 = h9m.userId;
                    if (str == null) {
                        if (str2 == null) {
                            return 0;
                        }
                        iCompareTo = -1;
                    } else if (str2 == null) {
                        iCompareTo = 1;
                    } else {
                        if (str == str2) {
                            return 0;
                        }
                        iCompareTo = str.compareTo(str2);
                    }
                    if (iCompareTo == 0) {
                        return 0;
                    }
                }
            } else {
                iCompareTo = -1;
                if (z) {
                    return 1;
                }
            }
        }
        return iCompareTo;
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H9M) {
                    H9M h9m = (H9M) obj;
                    if (this.used_avatars == h9m.used_avatars) {
                        String str = this.userId;
                        boolean zA1S = AnonymousClass001.A1S(str);
                        String str2 = h9m.userId;
                        if (!GTE.A0D(str, str2, zA1S, AnonymousClass001.A1S(str2))) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A05(Boolean.valueOf(this.used_avatars), this.userId);
    }

    public String toString() {
        return DFG(1, true);
    }
}
