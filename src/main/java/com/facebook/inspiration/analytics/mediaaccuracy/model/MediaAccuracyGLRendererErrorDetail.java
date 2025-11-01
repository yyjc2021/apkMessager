package com.facebook.inspiration.analytics.mediaaccuracy.model;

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
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.EnumC39391nP;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class MediaAccuracyGLRendererErrorDetail {
    public static volatile MediaAccuracyGLRenderer A03;
    public final MediaAccuracyAspectRatioMismatchDetail A00;
    public final MediaAccuracyGLRenderer A01;
    public final Set A02;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:19:0x0051 A[Catch: Exception -> 0x005b, TRY_LEAVE, TryCatch #0 {Exception -> 0x005b, blocks: (B:3:0x0006, B:5:0x000e, B:13:0x0032, B:15:0x003a, B:19:0x0051, B:10:0x0021, B:12:0x0029, B:16:0x0048), top: B:25:0x0006 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            MediaAccuracyAspectRatioMismatchDetail mediaAccuracyAspectRatioMismatchDetail = null;
            MediaAccuracyGLRenderer mediaAccuracyGLRenderer = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != 492090119) {
                            if (iHashCode == 1345980942 && strA0q.equals("g_l_renderer")) {
                                mediaAccuracyGLRenderer = (MediaAccuracyGLRenderer) AbstractC39481nm.A03(abstractC78133k5, c4mv, MediaAccuracyGLRenderer.class);
                                hashSetA0x = AbstractC44815L6u.A0p(mediaAccuracyGLRenderer, "gLRenderer", hashSetA0x);
                            } else {
                                abstractC78133k5.A2B();
                            }
                        } else if (strA0q.equals("aspect_ratio_mismatch_detail")) {
                            mediaAccuracyAspectRatioMismatchDetail = (MediaAccuracyAspectRatioMismatchDetail) AbstractC39481nm.A03(abstractC78133k5, c4mv, MediaAccuracyAspectRatioMismatchDetail.class);
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, MediaAccuracyGLRendererErrorDetail.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new MediaAccuracyGLRendererErrorDetail(mediaAccuracyAspectRatioMismatchDetail, mediaAccuracyGLRenderer, hashSetA0x);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            MediaAccuracyGLRendererErrorDetail mediaAccuracyGLRendererErrorDetail = (MediaAccuracyGLRendererErrorDetail) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, mediaAccuracyGLRendererErrorDetail.A00, "aspect_ratio_mismatch_detail");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, mediaAccuracyGLRendererErrorDetail.A00(), "g_l_renderer");
            c4mk.A0j();
        }
    }

    public MediaAccuracyGLRendererErrorDetail(MediaAccuracyAspectRatioMismatchDetail mediaAccuracyAspectRatioMismatchDetail, MediaAccuracyGLRenderer mediaAccuracyGLRenderer, Set set) {
        this.A00 = mediaAccuracyAspectRatioMismatchDetail;
        this.A01 = mediaAccuracyGLRenderer;
        this.A02 = Collections.unmodifiableSet(set);
    }

    public MediaAccuracyGLRenderer A00() {
        if (this.A02.contains("gLRenderer")) {
            return this.A01;
        }
        if (A03 == null) {
            synchronized (this) {
                if (A03 == null) {
                    A03 = new MediaAccuracyGLRenderer(null, "");
                }
            }
        }
        return A03;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MediaAccuracyGLRendererErrorDetail) {
                MediaAccuracyGLRendererErrorDetail mediaAccuracyGLRendererErrorDetail = (MediaAccuracyGLRendererErrorDetail) obj;
                if (!C24750yX.areEqual(this.A00, mediaAccuracyGLRendererErrorDetail.A00) || !C24750yX.areEqual(A00(), mediaAccuracyGLRendererErrorDetail.A00())) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(A00(), C2N6.A03(this.A00));
    }
}
