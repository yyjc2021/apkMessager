package p000X;

import java.util.Comparator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: X.51V, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C51V implements Comparator {
    public static final Pattern A00 = Pattern.compile("(\\d*)(\\D*)");

    /* JADX WARN: Code restructure failed: missing block: B:13:0x003d, code lost:
    
        r6 = r6 + 1;
     */
    @Override // java.util.Comparator
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int compare(String str, String str2) throws NumberFormatException {
        int i;
        int i2;
        String[] strArrSplit = str.trim().split("\\.");
        String[] strArrSplit2 = str2.trim().split("\\.");
        int length = strArrSplit.length;
        int length2 = strArrSplit2.length;
        int iMax = Math.max(length, length2);
        int iCompareTo = 0;
        int i3 = 0;
        loop0: while (i3 < iMax) {
            String str3 = i3 < length ? strArrSplit[i3] : "";
            String str4 = i3 < length2 ? strArrSplit2[i3] : "";
            Pattern pattern = A00;
            Matcher matcher = pattern.matcher(str3);
            Matcher matcher2 = pattern.matcher(str4);
            do {
                boolean zFind = matcher.find();
                boolean zFind2 = matcher2.find();
                if (zFind || zFind2) {
                    iCompareTo = 1;
                    if (zFind) {
                        try {
                            i = Integer.parseInt(matcher.group(1));
                        } catch (NumberFormatException unused) {
                            i = 0;
                        }
                    } else {
                        i = 0;
                    }
                    if (zFind2) {
                        try {
                            i2 = Integer.parseInt(matcher2.group(1));
                        } catch (NumberFormatException unused2) {
                            i2 = 0;
                        }
                    } else {
                        i2 = 0;
                    }
                    if (i < i2) {
                        return -1;
                    }
                    if (i <= i2) {
                        String strGroup = zFind ? matcher.group(2) : "";
                        String strGroup2 = zFind2 ? matcher2.group(2) : "";
                        int length3 = strGroup.length();
                        if (length3 == 0 && strGroup2.length() > 0) {
                            break loop0;
                        }
                        if (strGroup2.length() == 0 && length3 > 0) {
                            return -1;
                        }
                        iCompareTo = strGroup.compareTo(strGroup2);
                    } else {
                        break loop0;
                    }
                }
            } while (iCompareTo == 0);
            return iCompareTo;
        }
        return iCompareTo;
    }
}
