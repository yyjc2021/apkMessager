package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.TextUtils;
import java.util.WeakHashMap;

/* renamed from: X.HbC, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC36663HbC {
    public static final TextUtils.TruncateAt[] A02 = TextUtils.TruncateAt.values();
    public static final EnumC65342xb A00 = EnumC65342xb.TEXT_START;
    public static final WeakHashMap A01 = new WeakHashMap();

    /* JADX WARN: Code restructure failed: missing block: B:14:0x001b, code lost:
    
        if (r1 != 8388613) goto L3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static EnumC65342xb A00(int i, int i2) {
        switch (i) {
            case 0:
            case 1:
                int i3 = i2 & 8388615;
                if (i3 != 1) {
                    if (i3 == 3) {
                        return EnumC65342xb.LEFT;
                    }
                    if (i3 == 5) {
                        return EnumC65342xb.RIGHT;
                    }
                    if (i3 != 8388611) {
                        break;
                    }
                    return EnumC65342xb.LAYOUT_START;
                }
                return EnumC65342xb.CENTER;
            case 2:
                return EnumC65342xb.TEXT_START;
            case 3:
                return EnumC65342xb.TEXT_END;
            case 4:
                return EnumC65342xb.CENTER;
            case 5:
                return EnumC65342xb.LAYOUT_START;
            case 6:
                return EnumC65342xb.LAYOUT_END;
            default:
                return A00;
        }
    }

    public static C36662HbB A01(Context context) throws Resources.NotFoundException {
        C36662HbB c36662HbB;
        Resources.Theme theme = context.getTheme();
        WeakHashMap weakHashMap = A01;
        synchronized (weakHashMap) {
            c36662HbB = (C36662HbB) weakHashMap.get(theme);
        }
        if (c36662HbB != null) {
            return c36662HbB;
        }
        C36662HbB c36662HbB2 = new C36662HbB();
        AbstractC40851qU.A01("LoadTextStyle");
        Resources.Theme theme2 = context.getTheme();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, AbstractC36707Hbv.A01, 0, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        if (resourceId != -1) {
            TypedArray typedArrayObtainStyledAttributes2 = theme2.obtainStyledAttributes(resourceId, AbstractC36707Hbv.A00);
            A02(typedArrayObtainStyledAttributes2, c36662HbB2);
            typedArrayObtainStyledAttributes2.recycle();
        }
        TypedArray typedArrayObtainStyledAttributes3 = context.obtainStyledAttributes(null, AbstractC36707Hbv.A02, 0, 0);
        int resourceId2 = typedArrayObtainStyledAttributes3.getResourceId(0, -1);
        typedArrayObtainStyledAttributes3.recycle();
        if (resourceId2 != -1) {
            TypedArray typedArrayObtainStyledAttributes4 = theme2.obtainStyledAttributes(resourceId2, AbstractC36707Hbv.A00);
            A02(typedArrayObtainStyledAttributes4, c36662HbB2);
            typedArrayObtainStyledAttributes4.recycle();
        }
        AbstractC40851qU.A00();
        synchronized (weakHashMap) {
            weakHashMap.put(theme, c36662HbB2);
        }
        return c36662HbB2;
    }

    public static void A02(TypedArray typedArray, C36662HbB c36662HbB) {
        int indexCount = typedArray.getIndexCount();
        int i = 1;
        int i2 = 0;
        for (int i3 = 0; i3 < indexCount; i3++) {
            int index = typedArray.getIndex(i3);
            if (index == 2) {
                c36662HbB.A0Y = typedArray.getColorStateList(index);
                c36662HbB.A0B = 0;
            } else if (index == 0) {
                c36662HbB.A0W = typedArray.getDimensionPixelSize(index, 0);
            } else if (index == 5) {
                int integer = typedArray.getInteger(index, 0);
                if (integer > 0) {
                    c36662HbB.A0a = A02[integer - 1];
                }
            } else if (index == 25) {
                i = typedArray.getInt(index, -1);
                c36662HbB.A0c = A00(i, i2);
            } else if (index == 6) {
                i2 = typedArray.getInt(index, -1);
                c36662HbB.A0c = A00(i, i2);
                int i4 = i2 & 112;
                c36662HbB.A0e = i4 != 16 ? (i4 == 48 || i4 != 80) ? EnumC36706Hbu.TOP : EnumC36706Hbu.BOTTOM : EnumC36706Hbu.CENTER;
            } else if (index == 15) {
                c36662HbB.A0j = typedArray.getBoolean(index, false);
            } else if (index == 11) {
                c36662HbB.A0R = typedArray.getInteger(index, -1);
            } else if (index == 10) {
                c36662HbB.A0O = typedArray.getInteger(index, -1);
            } else if (index == 14) {
                c36662HbB.A0k = typedArray.getBoolean(index, false);
            } else if (index == 4) {
                c36662HbB.A0K = typedArray.getColor(index, 0);
            } else if (index == 3) {
                c36662HbB.A0D = typedArray.getColor(index, 0);
            } else if (index == 1) {
                c36662HbB.A0X = typedArray.getInteger(index, 0);
            } else if (index == 20) {
                c36662HbB.A06 = typedArray.getDimensionPixelOffset(index, 0);
            } else if (index == 21) {
                c36662HbB.A05 = typedArray.getFloat(index, 0.0f);
            } else if (index == 17) {
                c36662HbB.A08 = typedArray.getFloat(index, 0.0f);
            } else if (index == 18) {
                c36662HbB.A09 = typedArray.getFloat(index, 0.0f);
            } else if (index == 19) {
                c36662HbB.A0A = typedArray.getFloat(index, 0.0f);
            } else if (index == 16) {
                c36662HbB.A0V = typedArray.getColor(index, 0);
            } else if (index == 13) {
                c36662HbB.A0Q = typedArray.getInteger(index, -1);
            } else if (index == 12) {
                c36662HbB.A0N = typedArray.getInteger(index, -1);
            } else if (index == 8) {
                c36662HbB.A0S = typedArray.getDimensionPixelSize(index, 0);
            } else if (index == 7) {
                c36662HbB.A0P = typedArray.getDimensionPixelSize(index, Integer.MAX_VALUE);
            } else if (index == 24) {
                String string = typedArray.getString(index);
                if (string != null) {
                    c36662HbB.A0Z = Typeface.create(string, 0);
                }
            } else if (index == 26) {
                c36662HbB.A0C = typedArray.getInt(index, 0);
            } else if (index == 27) {
                c36662HbB.A0H = typedArray.getInt(index, 0);
            } else if (index == 28) {
                c36662HbB.A0I = typedArray.getInt(index, 0);
            }
        }
    }
}
