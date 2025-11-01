package com.facebook.inspiration.analytics.mediaaccuracy.model;

import com.facebook.photos.creativeediting.model.rect.PersistableRect;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44815L6u;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C53579QPg;
import p000X.EnumC39391nP;
import p000X.QKG;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class MediaAccuracySnapshotMismatchErrorDetail {
    public static volatile MediaAccuracyAspectRatioMismatchDetail A04;
    public final PersistableRect A00;
    public final String A01;
    public final MediaAccuracyAspectRatioMismatchDetail A02;
    public final Set A03;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:24:0x0066 A[Catch: Exception -> 0x0070, TRY_LEAVE, TryCatch #0 {Exception -> 0x0070, blocks: (B:3:0x0008, B:5:0x0010, B:18:0x004c, B:20:0x0054, B:24:0x0066, B:12:0x0028, B:14:0x0030, B:15:0x0035, B:17:0x003d, B:21:0x005d), top: B:30:0x0008 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            MediaAccuracyAspectRatioMismatchDetail mediaAccuracyAspectRatioMismatchDetail = null;
            PersistableRect persistableRectA0X = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            String strA04 = "";
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != 492090119) {
                            if (iHashCode != 1293906483) {
                                if (iHashCode == 2121245293 && strA0q.equals("processor_tag")) {
                                    strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    C2N6.A07(strA04, "processorTag");
                                } else {
                                    abstractC78133k5.A2B();
                                }
                            } else if (strA0q.equals("crop_rect")) {
                                persistableRectA0X = AbstractC50866Og1.A0X(abstractC78133k5, c4mv);
                            }
                        } else if (strA0q.equals("aspect_ratio_mismatch_detail")) {
                            mediaAccuracyAspectRatioMismatchDetail = (MediaAccuracyAspectRatioMismatchDetail) AbstractC39481nm.A03(abstractC78133k5, c4mv, MediaAccuracyAspectRatioMismatchDetail.class);
                            hashSetA0x = AbstractC44815L6u.A0p(mediaAccuracyAspectRatioMismatchDetail, "aspectRatioMismatchDetail", hashSetA0x);
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, MediaAccuracySnapshotMismatchErrorDetail.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new MediaAccuracySnapshotMismatchErrorDetail(mediaAccuracyAspectRatioMismatchDetail, persistableRectA0X, strA04, hashSetA0x);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            MediaAccuracySnapshotMismatchErrorDetail mediaAccuracySnapshotMismatchErrorDetail = (MediaAccuracySnapshotMismatchErrorDetail) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, mediaAccuracySnapshotMismatchErrorDetail.A00(), "aspect_ratio_mismatch_detail");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, mediaAccuracySnapshotMismatchErrorDetail.A00, "crop_rect");
            AbstractC39481nm.A0E(c4mk, "processor_tag", mediaAccuracySnapshotMismatchErrorDetail.A01);
            c4mk.A0j();
        }
    }

    public MediaAccuracySnapshotMismatchErrorDetail(MediaAccuracyAspectRatioMismatchDetail mediaAccuracyAspectRatioMismatchDetail, PersistableRect persistableRect, String str, Set set) {
        this.A02 = mediaAccuracyAspectRatioMismatchDetail;
        this.A00 = persistableRect;
        C2N6.A07(str, "processorTag");
        this.A01 = str;
        this.A03 = Collections.unmodifiableSet(set);
    }

    public MediaAccuracyAspectRatioMismatchDetail A00() {
        if (this.A03.contains("aspectRatioMismatchDetail")) {
            return this.A02;
        }
        if (A04 == null) {
            synchronized (this) {
                if (A04 == null) {
                    C53579QPg c53579QPg = new C53579QPg();
                    QKG qkg = new QKG();
                    qkg.A00 = -1.0f;
                    qkg.A05 = "DUMMY";
                    c53579QPg.A01(new MediaAccuracyAspectRatioDetail(qkg));
                    QKG qkg2 = new QKG();
                    qkg2.A00 = -1.0f;
                    qkg2.A05 = "DUMMY";
                    A04 = new MediaAccuracyAspectRatioMismatchDetail(c53579QPg.A00(new MediaAccuracyAspectRatioDetail(qkg2)));
                }
            }
        }
        return A04;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MediaAccuracySnapshotMismatchErrorDetail) {
                MediaAccuracySnapshotMismatchErrorDetail mediaAccuracySnapshotMismatchErrorDetail = (MediaAccuracySnapshotMismatchErrorDetail) obj;
                if (!C24750yX.areEqual(A00(), mediaAccuracySnapshotMismatchErrorDetail.A00()) || !C24750yX.areEqual(this.A00, mediaAccuracySnapshotMismatchErrorDetail.A00) || !C24750yX.areEqual(this.A01, mediaAccuracySnapshotMismatchErrorDetail.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A04(this.A00, C2N6.A03(A00())));
    }
}
