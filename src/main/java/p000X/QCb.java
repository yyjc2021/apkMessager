package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import com.google.common.collect.ImmutableList;

/* loaded from: classes10.dex */
public abstract class QCb {
    public static int A00;
    public static int A01;

    public static final int A00(ImmutableList immutableList, int i) {
        int i2 = 0;
        int size = immutableList.size() - 1;
        int iA0D = AbstractC50866Og1.A0D(immutableList, 0);
        int iA0D2 = AbstractC50866Og1.A0D(immutableList, size);
        if (i >= 0 && i >= iA0D) {
            if (i > iA0D2) {
                return size;
            }
            int i3 = 0;
            while (i3 <= size) {
                int i4 = size - i3;
                if (i4 == 0) {
                    return i3;
                }
                i2 = (i4 / 2) + i3;
                if (i < AbstractC50866Og1.A0D(immutableList, i2)) {
                    size = i2 - 1;
                } else if (i >= AbstractC50866Og1.A0D(immutableList, i2 + 1)) {
                    i3 = i2 + 1;
                }
            }
            throw AnonymousClass001.A0P(StringFormatUtil.formatStrLocaleSafe("binarySearchActivePhraseForTime failed: keyTime: %d, lBound %d, rBound %d, lTime:%d, rTime:%d", Integer.valueOf(i), Integer.valueOf(i3), Integer.valueOf(size), Integer.valueOf(AbstractC50866Og1.A0D(immutableList, i3)), Integer.valueOf(AbstractC50866Og1.A0D(immutableList, size))));
        }
        C18960nH.A0E("LyricsUtil", StringFormatUtil.formatStrLocaleSafe("binarySearchActivePhraseForTime bad keyTime: keyTime: %d, lBound %d, rBound %d, lTime:%d, rTime:%d", Integer.valueOf(i), 0, Integer.valueOf(size), Integer.valueOf(AbstractC50866Og1.A0D(immutableList, 0)), Integer.valueOf(AbstractC50866Og1.A0D(immutableList, size))));
        return i2;
    }
}
