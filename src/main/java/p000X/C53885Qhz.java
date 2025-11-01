package p000X;

import com.facebook.photos.base.analytics.upload.images.ImageUploadRecord;
import java.util.Map;

/* renamed from: X.Qhz, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53885Qhz {
    public static final Map A01 = AnonymousClass001.A0w();
    public final C273418w A00 = C273318u.A00(148498);

    public static final void A00(ImageUploadRecord imageUploadRecord, C53885Qhz c53885Qhz) {
        String str = imageUploadRecord.sourceUri;
        if (str != null) {
            C51809P3r c51809P3r = (C51809P3r) C273418w.A0D(c53885Qhz.A00);
            C28051Cd c28051Cd = new C28051Cd(((AbstractC52380PmI) c51809P3r).A00, str);
            try {
                String strA0T = C37991kY.A00().A0T(imageUploadRecord);
                if (strA0T != null) {
                    C48c c48cA0A = C273418w.A0A(c51809P3r.A00);
                    c48cA0A.CkF(c28051Cd, strA0T);
                    c48cA0A.commitImmediately();
                    return;
                }
            } catch (AbstractC79203mA unused) {
            }
            AbstractC17300kB.A0B("PersistenceUtil", "Failed to serialize: %s", str);
        }
    }

    public final void A01(ImageUploadRecord imageUploadRecord) {
        String str = imageUploadRecord.sourceUri;
        if (str != null) {
            A01.put(str, imageUploadRecord);
        }
        A00(imageUploadRecord, this);
    }
}
