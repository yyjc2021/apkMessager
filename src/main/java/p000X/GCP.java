package p000X;

import android.webkit.MimeTypeMap;
import com.facebook.papaya.p085fb.messenger.MessengerPapayaFederatedAnalyticsWorker;
import com.google.common.collect.ImmutableBiMap;
import com.google.common.collect.RegularImmutableBiMap;

/* loaded from: classes7.dex */
public final class GCP {
    public final MimeTypeMap A00 = MimeTypeMap.getSingleton();
    public final ImmutableBiMap A01 = new RegularImmutableBiMap(new Object[]{"audio/mp4", MessengerPapayaFederatedAnalyticsWorker.POPULATION_NAME, "audio/mp3", "mp3", "image/webp", "webp"}, 3);

    public String A00(String str) {
        String strA1A = AbstractC165607oQ.A1A(this.A01, str);
        return strA1A == null ? this.A00.getExtensionFromMimeType(str) : strA1A;
    }

    public String A01(String str) {
        String strA1A = AbstractC165607oQ.A1A(((RegularImmutableBiMap) this.A01).A00, str);
        return strA1A == null ? this.A00.getMimeTypeFromExtension(str) : strA1A;
    }
}
