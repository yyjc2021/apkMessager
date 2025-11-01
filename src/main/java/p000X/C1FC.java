package p000X;

import com.google.common.collect.ImmutableSet;
import com.google.common.collect.RegularImmutableSet;

/* renamed from: X.1FC */
/* loaded from: classes2.dex */
public final class C1FC {
    public static final ImmutableSet A02;
    public static final ImmutableSet A03;
    public static final ImmutableSet A04;
    public final C0M4 A00 = C273518x.A00(131091);
    public final C0M4 A01 = C273518x.A00(131090);

    static {
        String[] strArr = new String[39];
        System.arraycopy(new String[]{"el", "en_GB", "es", "es_ES", "fi", "fil", "fr", "gu", "hi", "hr", "hu", "id", "in", "it", "ja", "kn", "ko", "ml", "mr", "ms", "nb", "nl", "pa", "pl", "pt", "pt_PT", "ru"}, 0, strArr, 0, 27);
        System.arraycopy(new String[]{"sk", "sv", "ta", "te", "th", "tl", "tr", "uk", "vi", "zh_CN", "zh_HK", "zh_TW"}, 0, strArr, 27, 12);
        A03 = ImmutableSet.A07("af", "ar", "bn", "cs", "da", "de", strArr);
        A02 = ImmutableSet.A07("bg", "fa", "fb", "he", "iw", "km", "my", "ro", "sr");
        A04 = RegularImmutableSet.A05;
    }
}
