package p000X;

import android.util.Pair;
import androidx.media3.common.util.Util;
import com.google.common.collect.ImmutableMap;
import java.util.Arrays;
import java.util.regex.Matcher;

/* renamed from: X.6KY */
/* loaded from: classes4.dex */
public final class C6KY {
    public static final C6KY A02 = new C6KY(new int[]{2}, 8);
    public static final C6KY A03 = new C6KY(new int[]{2, 5, 6}, 8);
    public static final ImmutableMap A04;
    public final int A00;
    public final int[] A01;

    static {
        ImmutableMap.Builder builder = new ImmutableMap.Builder(4);
        builder.put(5, 6);
        builder.put(17, 6);
        builder.put(7, 6);
        builder.put(18, 6);
        builder.put(6, 8);
        builder.put(8, 8);
        builder.put(14, 8);
        A04 = builder.build();
    }

    public C6KY(int[] iArr, int i) {
        if (iArr != null) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            this.A01 = iArrCopyOf;
            Arrays.sort(iArrCopyOf);
        } else {
            this.A01 = new int[0];
        }
        this.A00 = i;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:100:0x000f  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Pair A00(C132756Mc c132756Mc) throws NumberFormatException {
        String strA00;
        boolean zEquals;
        ImmutableMap immutableMap;
        String str = c132756Mc.A0b;
        if (str != null) {
            String str2 = c132756Mc.A0W;
            int iA00 = 8;
            switch (str.hashCode()) {
                case -2123537834:
                    iA00 = str.equals("audio/eac3-joc") ? 18 : 0;
                    immutableMap = A04;
                    if (immutableMap.containsKey(Integer.valueOf(iA00))) {
                        if (iA00 == 18) {
                            if (!C18O.A1S(Arrays.binarySearch(this.A01, 18))) {
                                iA00 = 6;
                            }
                        } else if (iA00 == 8 && !C18O.A1S(Arrays.binarySearch(this.A01, 8))) {
                            iA00 = 7;
                        }
                        if (C18O.A1S(Arrays.binarySearch(this.A01, iA00))) {
                            int iA01 = c132756Mc.A06;
                            if (iA01 == -1 || iA00 == 18) {
                                int i = c132756Mc.A0L;
                                int i2 = i != -1 ? i : 48000;
                                if (Util.A00 >= 29) {
                                    iA01 = AbstractC53816Qbr.A00(iA00, i2);
                                } else {
                                    Object orDefault = immutableMap.getOrDefault(Integer.valueOf(iA00), AbstractC93734aB.A10());
                                    AbstractC116205dI.A01(orDefault);
                                    iA01 = AnonymousClass001.A01(orDefault);
                                }
                            } else if (iA01 <= this.A00) {
                            }
                            if (Util.A00 <= 28) {
                                if (iA01 == 7) {
                                    iA01 = 8;
                                } else if (iA01 == 3 || iA01 == 4 || iA01 == 5) {
                                    iA01 = 6;
                                }
                            }
                            int iA002 = Util.A00(iA01);
                            if (iA002 != 0) {
                                return Pair.create(Integer.valueOf(iA00), Integer.valueOf(iA002));
                            }
                        }
                    }
                    return null;
                case -1365340241:
                    strA00 = AbstractC50862Ofx.A00(67);
                    zEquals = str.equals(strA00);
                    if (!zEquals) {
                    }
                    immutableMap = A04;
                    if (immutableMap.containsKey(Integer.valueOf(iA00))) {
                    }
                    return null;
                case -1095064472:
                    zEquals = str.equals("audio/vnd.dts");
                    iA00 = 7;
                    if (!zEquals) {
                    }
                    immutableMap = A04;
                    if (immutableMap.containsKey(Integer.valueOf(iA00))) {
                    }
                    return null;
                case -53558318:
                    if (str.equals("audio/mp4a-latm") && str2 != null) {
                        Matcher matcher = AbstractC116985ea.A01.matcher(str2);
                        if (matcher.matches()) {
                            String strGroup = matcher.group(1);
                            if (strGroup == null) {
                                AbstractC116205dI.A01(strGroup);
                                break;
                            } else {
                                String strGroup2 = matcher.group(2);
                                try {
                                    Integer.parseInt(strGroup, 16);
                                    iA00 = AbstractC133406Or.A00(strGroup2 != null ? Integer.parseInt(strGroup2) : 0);
                                } catch (NumberFormatException unused) {
                                    break;
                                }
                            }
                        }
                    }
                    immutableMap = A04;
                    if (immutableMap.containsKey(Integer.valueOf(iA00))) {
                    }
                    return null;
                case 187078296:
                    zEquals = str.equals("audio/ac3");
                    iA00 = 5;
                    if (!zEquals) {
                    }
                    immutableMap = A04;
                    if (immutableMap.containsKey(Integer.valueOf(iA00))) {
                    }
                    return null;
                case 187078297:
                    if (str.equals("audio/ac4")) {
                        iA00 = 17;
                    }
                    immutableMap = A04;
                    if (immutableMap.containsKey(Integer.valueOf(iA00))) {
                    }
                    return null;
                case 550520934:
                    if (str.equals(AbstractC50862Ofx.A00(68))) {
                        iA00 = 30;
                    }
                    immutableMap = A04;
                    if (immutableMap.containsKey(Integer.valueOf(iA00))) {
                    }
                    return null;
                case 1504578661:
                    zEquals = str.equals("audio/eac3");
                    iA00 = 6;
                    if (!zEquals) {
                    }
                    immutableMap = A04;
                    if (immutableMap.containsKey(Integer.valueOf(iA00))) {
                    }
                    return null;
                case 1504831518:
                    zEquals = str.equals("audio/mpeg");
                    iA00 = 9;
                    if (!zEquals) {
                    }
                    immutableMap = A04;
                    if (immutableMap.containsKey(Integer.valueOf(iA00))) {
                    }
                    return null;
                case 1504891608:
                    if (str.equals("audio/opus")) {
                        iA00 = 20;
                    }
                    immutableMap = A04;
                    if (immutableMap.containsKey(Integer.valueOf(iA00))) {
                    }
                    return null;
                case 1505942594:
                    strA00 = "audio/vnd.dts.hd";
                    zEquals = str.equals(strA00);
                    if (!zEquals) {
                    }
                    immutableMap = A04;
                    if (immutableMap.containsKey(Integer.valueOf(iA00))) {
                    }
                    return null;
                case 1556697186:
                    if (str.equals("audio/true-hd")) {
                        iA00 = 14;
                    }
                    immutableMap = A04;
                    if (immutableMap.containsKey(Integer.valueOf(iA00))) {
                    }
                    return null;
            }
        }
        AbstractC116205dI.A01(str);
        throw C0RU.createAndThrow();
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C6KY) {
                C6KY c6ky = (C6KY) obj;
                if (!Arrays.equals(this.A01, c6ky.A01) || this.A00 != c6ky.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return this.A00 + (Arrays.hashCode(this.A01) * 31);
    }

    public String toString() {
        return AbstractC10760Rg.A0I(this.A00, "AudioCapabilities[maxChannelCount=", ", supportedEncodings=", Arrays.toString(this.A01), "]");
    }
}
