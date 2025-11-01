package p000X;

import com.google.common.base.Preconditions;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: X.OuD, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51492OuD extends AbstractC51439OtM {
    public static final Pattern A01 = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+),(\\d+))\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+),(\\d+))?\\s*");
    public final StringBuilder A00 = AnonymousClass001.A0k();

    public static long A00(Matcher matcher, int i) {
        String strGroup = matcher.group(i + 1);
        Preconditions.checkNotNull(strGroup);
        long j = Long.parseLong(strGroup) * 60 * 60 * 1000;
        String strGroup2 = matcher.group(i + 2);
        Preconditions.checkNotNull(strGroup2);
        long j2 = j + (Long.parseLong(strGroup2) * 60 * 1000);
        String strGroup3 = matcher.group(i + 3);
        Preconditions.checkNotNull(strGroup3);
        long j3 = j2 + (Long.parseLong(strGroup3) * 1000);
        String strGroup4 = matcher.group(i + 4);
        Preconditions.checkNotNull(strGroup4);
        return (j3 + Long.parseLong(strGroup4)) * 1000;
    }
}
