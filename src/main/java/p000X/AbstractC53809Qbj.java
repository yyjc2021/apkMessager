package p000X;

import android.util.Pair;
import com.google.common.collect.ImmutableList;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* renamed from: X.Qbj */
/* loaded from: classes10.dex */
public abstract class AbstractC53809Qbj {
    /* JADX WARN: Code restructure failed: missing block: B:59:0x006d, code lost:
    
        return r6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int A00(ByteBuffer byteBuffer, int i) {
        while (true) {
            if (i > byteBuffer.limit() - 4) {
                if (i <= byteBuffer.limit() - 3) {
                    AbstractC116205dI.A08(AnonymousClass001.A1O(byteBuffer.getShort(i)), "Invalid NAL units");
                    byte b = byteBuffer.get(i + 2);
                    if (b != 1) {
                        AbstractC116205dI.A08(b == 0, "Invalid NAL units");
                    }
                } else {
                    while (i < byteBuffer.limit()) {
                        AbstractC116205dI.A08(AnonymousClass001.A1O(byteBuffer.get(i)), "Invalid NAL units");
                        i++;
                    }
                }
                return byteBuffer.limit();
            }
            int i2 = byteBuffer.getInt(i);
            if ((i2 & (-256)) == 256) {
                break;
            }
            AbstractC116205dI.A08(AnonymousClass001.A1O(i2 & (-256)), "Invalid Nal units");
            if ((i2 & 255) == 1) {
                return i + 1;
            }
            if ((i2 & 255) == 0) {
                z = true;
            }
            AbstractC116205dI.A08(z, "Invalid Nal units");
            i++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:74:0x002c, code lost:
    
        r1 = A00(r3, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0034, code lost:
    
        if (r1 == r3.limit()) goto L107;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ImmutableList A01(ByteBuffer byteBuffer) {
        int iA00;
        if (byteBuffer.remaining() == 0) {
            return ImmutableList.m410of();
        }
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        byteBufferAsReadOnlyBuffer.order(ByteOrder.BIG_ENDIAN);
        int iA002 = A00(byteBufferAsReadOnlyBuffer, byteBufferAsReadOnlyBuffer.position()) + 3;
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        int i = iA002;
        loop0: while (true) {
            boolean z = true;
            while (true) {
                if (iA002 >= byteBufferAsReadOnlyBuffer.limit()) {
                    break loop0;
                }
                if (!z) {
                    break;
                }
                while (true) {
                    if (iA002 <= byteBufferAsReadOnlyBuffer.limit() - 4) {
                        int i2 = byteBufferAsReadOnlyBuffer.getInt(iA002);
                        if ((i2 & (-256)) == 0 || (i2 & (-256)) == 256) {
                            break;
                        }
                        if ((i2 & 16777215) == 0 || (16777215 & i2) == 1) {
                            break;
                        }
                        iA002 = (65535 & i2) == 0 ? iA002 + 2 : (i2 & 255) == 0 ? iA002 + 3 : iA002 + 4;
                    } else if (iA002 == byteBufferAsReadOnlyBuffer.limit() - 3) {
                        short s = byteBufferAsReadOnlyBuffer.getShort(iA002);
                        byte b = byteBufferAsReadOnlyBuffer.get(iA002 + 2);
                        if (s != 0 || (b != 0 && b != 1)) {
                            iA002 = byteBufferAsReadOnlyBuffer.limit();
                        }
                    }
                }
                iA002++;
                ByteBuffer byteBufferDuplicate = byteBufferAsReadOnlyBuffer.duplicate();
                byteBufferDuplicate.position(i);
                builderA0x.add((Object) AbstractC50863Ofy.A0y(byteBufferDuplicate, (iA002 - i) + i));
                z = false;
            }
            i = iA00 + 3;
            iA002 = i;
        }
        return builderA0x.build();
    }

    public static boolean A02(C132756Mc c132756Mc) {
        String str = c132756Mc.A0b;
        AbstractC116205dI.A01(str);
        if (str.equals("video/dolby-vision")) {
            Pair pairA01 = AbstractC54089QoR.A01(c132756Mc);
            AbstractC116205dI.A01(pairA01);
            if (AbstractC50864Ofz.A07(pairA01) == 10) {
                return false;
            }
        } else if (!str.equals("video/avc") && !str.equals("video/hevc")) {
            return false;
        }
        return true;
    }
}
