package p000X;

import android.icu.text.AlphabeticIndex;
import com.google.common.collect.ImmutableList;
import java.util.Locale;

/* renamed from: X.2Jh */
/* loaded from: classes2.dex */
public final class C50272Jh {
    public static ImmutableList A02;
    public C50322Jn A00;
    public final C0M4 A01 = new C271818c(16469);

    public String A00(String str) {
        C50322Jn c50322Jn = this.A00;
        if (c50322Jn == null) {
            c50322Jn = new Object(((C1D3) this.A01.get()).A04()) { // from class: X.2Jn
                public AlphabeticIndex.ImmutableIndex A00;

                public C50322Jn(Locale locale) {
                    this.A00 = new AlphabeticIndex(locale).addLabels(Locale.ENGLISH).buildImmutableIndex();
                }

                public static boolean A00(AlphabeticIndex.Bucket.LabelType labelType) {
                    return labelType.equals(AlphabeticIndex.Bucket.LabelType.INFLOW) || labelType.equals(AlphabeticIndex.Bucket.LabelType.UNDERFLOW) || labelType.equals(AlphabeticIndex.Bucket.LabelType.OVERFLOW);
                }

                public String A01(String str2) {
                    AlphabeticIndex.ImmutableIndex immutableIndex = this.A00;
                    AlphabeticIndex.Bucket bucket = immutableIndex.getBucket(immutableIndex.getBucketIndex(str2));
                    if (A00(bucket.getLabelType())) {
                        return null;
                    }
                    return bucket.getLabel();
                }
            };
            this.A00 = c50322Jn;
        }
        return c50322Jn.A01(str);
    }
}
