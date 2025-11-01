package p000X;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.TextUtils;

/* renamed from: X.JtL, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41990JtL {
    public static final C41990JtL A01 = new C41990JtL();
    public static final TextUtils.TruncateAt[] A02 = (TextUtils.TruncateAt[]) AbstractC40542JIj.A00.toArray(new TextUtils.TruncateAt[0]);
    public static final C29W A00 = C29W.A08;

    /* JADX WARN: Code restructure failed: missing block: B:14:0x001b, code lost:
    
        if (r3 != 8388613) goto L3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final C29W A00(int i, int i2) {
        switch (i) {
            case 0:
            case 1:
                int i3 = i2 & 8388615;
                if (i3 != 1) {
                    if (i3 == 3) {
                        return C29W.A05;
                    }
                    if (i3 == 5) {
                        return C29W.A06;
                    }
                    if (i3 != 8388611) {
                        break;
                    }
                    return C29W.A04;
                }
                return C29W.A02;
            case 2:
                return C29W.A08;
            case 3:
                return C29W.A07;
            case 4:
                return C29W.A02;
            case 5:
                return C29W.A04;
            case 6:
                return C29W.A03;
            default:
                return A00;
        }
    }

    private final void A01(TypedArray typedArray, C187058r7 c187058r7, C187058r7 c187058r72, C187058r7 c187058r73, C187058r7 c187058r74, C187058r7 c187058r75, C187058r7 c187058r76, C187058r7 c187058r77, C187058r7 c187058r78, C187058r7 c187058r79, C187058r7 c187058r710, C187058r7 c187058r711, C187058r7 c187058r712, C187058r7 c187058r713, C187058r7 c187058r714, C187058r7 c187058r715, C187058r7 c187058r716, C187058r7 c187058r717, C187058r7 c187058r718, C187058r7 c187058r719, C187058r7 c187058r720, C187058r7 c187058r721, C187058r7 c187058r722, C187058r7 c187058r723, C187058r7 c187058r724, C187058r7 c187058r725, C187058r7 c187058r726, C187058r7 c187058r727) {
        int indexCount = typedArray.getIndexCount();
        String string = null;
        int i = 0;
        int i2 = 1;
        for (int i3 = 0; i3 < indexCount; i3++) {
            int index = typedArray.getIndex(i3);
            if (index == 9) {
                c187058r712.A00 = typedArray.getString(index);
            } else if (index == 2) {
                c187058r713.A00 = typedArray.getColorStateList(index);
            } else if (index == 0) {
                AbstractC22353AkE.A1M(c187058r716, typedArray.getDimensionPixelSize(index, 0));
            } else if (index == 5) {
                int integer = typedArray.getInteger(index, 0);
                if (integer > 0) {
                    c187058r7.A00 = A02[integer - 1];
                }
            } else if (index == 25) {
                i2 = typedArray.getInt(index, -1);
                c187058r717.A00 = A00(i2, i);
            } else if (index == 6) {
                i = typedArray.getInt(index, -1);
                c187058r717.A00 = A00(i2, i);
                int i4 = i & 112;
                c187058r726.A00 = i4 != 16 ? i4 != 48 ? i4 != 80 ? C2IL.A0r : EnumC49722Gy.A02 : EnumC49722Gy.A04 : EnumC49722Gy.A03;
            } else if (index == 15) {
                c187058r73.A00 = Boolean.valueOf(typedArray.getBoolean(index, false));
            } else if (index == 11) {
                AbstractC22353AkE.A1M(c187058r75, typedArray.getInteger(index, -1));
            } else if (index == 10) {
                AbstractC22353AkE.A1M(c187058r76, typedArray.getInteger(index, -1));
            } else if (index == 14) {
                c187058r711.A00 = Boolean.valueOf(typedArray.getBoolean(index, false));
            } else if (index == 4) {
                AbstractC22353AkE.A1M(c187058r714, typedArray.getColor(index, 0));
            } else if (index == 3) {
                AbstractC22353AkE.A1M(c187058r715, typedArray.getColor(index, 0));
            } else if (index == 1) {
                AbstractC22353AkE.A1M(c187058r721, typedArray.getInteger(index, 0));
            } else if (index == 20) {
                c187058r72.A00 = Float.valueOf(typedArray.getDimensionPixelOffset(index, 0));
            } else if (index == 21) {
                c187058r74.A00 = AbstractC36440HSv.A0Y(typedArray, index);
            } else if (index == 17) {
                c187058r723.A00 = AbstractC36440HSv.A0Y(typedArray, index);
            } else if (index == 18) {
                c187058r724.A00 = AbstractC36440HSv.A0Y(typedArray, index);
            } else if (index == 19) {
                c187058r722.A00 = AbstractC36440HSv.A0Y(typedArray, index);
            } else if (index == 16) {
                AbstractC22353AkE.A1M(c187058r725, typedArray.getColor(index, 0));
            } else if (index == 13) {
                AbstractC22353AkE.A1M(c187058r77, typedArray.getInteger(index, -1));
            } else if (index == 12) {
                AbstractC22353AkE.A1M(c187058r78, typedArray.getInteger(index, -1));
            } else if (index == 8) {
                AbstractC22353AkE.A1M(c187058r79, typedArray.getDimensionPixelSize(index, 0));
            } else if (index == 7) {
                AbstractC22353AkE.A1M(c187058r710, typedArray.getDimensionPixelSize(index, Integer.MAX_VALUE));
            } else if (index == 24) {
                string = typedArray.getString(index);
            } else if (index == 26) {
                AbstractC22353AkE.A1M(c187058r718, typedArray.getInt(index, 0));
            } else if (index == 27) {
                AbstractC22353AkE.A1M(c187058r719, typedArray.getInt(index, 0));
            } else if (index == 28) {
                AbstractC22353AkE.A1M(c187058r720, typedArray.getInt(index, 0));
            }
        }
        if (string != null) {
            c187058r727.A00 = Typeface.create(string, C18P.A03((Number) c187058r721.A00));
        }
    }

    public static final void A02(C41681s6 c41681s6, C187058r7 c187058r7, C187058r7 c187058r72, C187058r7 c187058r73, C187058r7 c187058r74, C187058r7 c187058r75, C187058r7 c187058r76, C187058r7 c187058r77, C187058r7 c187058r78, C187058r7 c187058r79, C187058r7 c187058r710, C187058r7 c187058r711, C187058r7 c187058r712, C187058r7 c187058r713, C187058r7 c187058r714, C187058r7 c187058r715, C187058r7 c187058r716, C187058r7 c187058r717, C187058r7 c187058r718, C187058r7 c187058r719, C187058r7 c187058r720, C187058r7 c187058r721, C187058r7 c187058r722, C187058r7 c187058r723, C187058r7 c187058r724, C187058r7 c187058r725, C187058r7 c187058r726, C187058r7 c187058r727) {
        Resources.Theme theme = c41681s6.A0C.getTheme();
        TypedArray typedArrayA03 = c41681s6.A03(0, AbstractC179338bs.A03);
        C24750yX.A0C(typedArrayA03);
        int resourceId = typedArrayA03.getResourceId(0, -1);
        typedArrayA03.recycle();
        if (resourceId != -1) {
            TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(resourceId, AbstractC179338bs.A02);
            C24750yX.A0C(typedArrayObtainStyledAttributes);
            A01.A01(typedArrayObtainStyledAttributes, c187058r7, c187058r72, c187058r73, c187058r74, c187058r75, c187058r76, c187058r77, c187058r78, c187058r79, c187058r710, c187058r711, c187058r712, c187058r713, c187058r714, c187058r715, c187058r716, c187058r717, c187058r718, c187058r719, c187058r720, c187058r721, c187058r722, c187058r723, c187058r724, c187058r725, c187058r726, c187058r727);
            typedArrayObtainStyledAttributes.recycle();
        }
        TypedArray typedArrayA032 = c41681s6.A03(0, AbstractC179338bs.A02);
        C24750yX.A0C(typedArrayA032);
        A01.A01(typedArrayA032, c187058r7, c187058r72, c187058r73, c187058r74, c187058r75, c187058r76, c187058r77, c187058r78, c187058r79, c187058r710, c187058r711, c187058r712, c187058r713, c187058r714, c187058r715, c187058r716, c187058r717, c187058r718, c187058r719, c187058r720, c187058r721, c187058r722, c187058r723, c187058r724, c187058r725, c187058r726, c187058r727);
        typedArrayA032.recycle();
    }
}
