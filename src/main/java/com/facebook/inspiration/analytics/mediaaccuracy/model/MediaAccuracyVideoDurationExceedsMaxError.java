package com.facebook.inspiration.analytics.mediaaccuracy.model;

import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44815L6u;
import p000X.AbstractC50865Og0;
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
public final class MediaAccuracyVideoDurationExceedsMaxError {
    public static volatile MediaAccuracyMediaTranscodeParams A05;
    public final long A00;
    public final ImmutableList A01;
    public final ImmutableList A02;
    public final MediaAccuracyMediaTranscodeParams A03;
    public final Set A04;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0022 A[Catch: Exception -> 0x0080, TryCatch #0 {Exception -> 0x0080, blocks: (B:3:0x000f, B:5:0x0017, B:6:0x001f, B:7:0x0022, B:11:0x002e, B:13:0x0036, B:14:0x003b, B:16:0x0043, B:17:0x004f, B:19:0x0058, B:20:0x0063, B:22:0x006b, B:8:0x0025), top: B:28:0x000f }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            long jA16 = 0;
            MediaAccuracyMediaTranscodeParams mediaAccuracyMediaTranscodeParams = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            ImmutableList immutableListM410of = ImmutableList.m410of();
            ImmutableList immutableListM410of2 = ImmutableList.m410of();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -2131257765:
                                if (!strA0q.equals("media_accuracy_transcode_params")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    mediaAccuracyMediaTranscodeParams = (MediaAccuracyMediaTranscodeParams) AbstractC39481nm.A03(abstractC78133k5, c4mv, MediaAccuracyMediaTranscodeParams.class);
                                    hashSetA0x = AbstractC44815L6u.A0p(mediaAccuracyMediaTranscodeParams, "mediaAccuracyTranscodeParams", hashSetA0x);
                                    break;
                                }
                            case -1487841137:
                                if (strA0q.equals("track_type_list")) {
                                    immutableListM410of2 = AbstractC50865Og0.A0X(abstractC78133k5, c4mv);
                                    C2N6.A07(immutableListM410of2, "trackTypeList");
                                    break;
                                }
                                break;
                            case -418025728:
                                if (strA0q.equals("actual_duration_ms")) {
                                    immutableListM410of = AbstractC39481nm.A01(abstractC78133k5, c4mv, Long.class);
                                    C2N6.A07(immutableListM410of, "actualDurationMs");
                                    break;
                                }
                                break;
                            case -203782577:
                                if (strA0q.equals("expected_max_duration_ms")) {
                                    jA16 = abstractC78133k5.A16();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, MediaAccuracyVideoDurationExceedsMaxError.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new MediaAccuracyVideoDurationExceedsMaxError(mediaAccuracyMediaTranscodeParams, immutableListM410of, immutableListM410of2, hashSetA0x, jA16);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            MediaAccuracyVideoDurationExceedsMaxError mediaAccuracyVideoDurationExceedsMaxError = (MediaAccuracyVideoDurationExceedsMaxError) obj;
            c4mk.A0m();
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "actual_duration_ms", mediaAccuracyVideoDurationExceedsMaxError.A01);
            long j = mediaAccuracyVideoDurationExceedsMaxError.A00;
            c4mk.A16("expected_max_duration_ms");
            c4mk.A0u(j);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, mediaAccuracyVideoDurationExceedsMaxError.A00(), "media_accuracy_transcode_params");
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "track_type_list", mediaAccuracyVideoDurationExceedsMaxError.A02);
            c4mk.A0j();
        }
    }

    public MediaAccuracyVideoDurationExceedsMaxError(MediaAccuracyMediaTranscodeParams mediaAccuracyMediaTranscodeParams, ImmutableList immutableList, ImmutableList immutableList2, Set set, long j) {
        C2N6.A07(immutableList, "actualDurationMs");
        this.A01 = immutableList;
        this.A00 = j;
        this.A03 = mediaAccuracyMediaTranscodeParams;
        C2N6.A07(immutableList2, "trackTypeList");
        this.A02 = immutableList2;
        this.A04 = Collections.unmodifiableSet(set);
    }

    public MediaAccuracyMediaTranscodeParams A00() {
        if (this.A04.contains("mediaAccuracyTranscodeParams")) {
            return this.A03;
        }
        if (A05 == null) {
            synchronized (this) {
                if (A05 == null) {
                    A05 = new MediaAccuracyMediaTranscodeParams(ImmutableList.m410of(), ImmutableList.m410of(), "DUMMY", -1, -1, -1, -1, 0, false, false, false);
                }
            }
        }
        return A05;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MediaAccuracyVideoDurationExceedsMaxError) {
                MediaAccuracyVideoDurationExceedsMaxError mediaAccuracyVideoDurationExceedsMaxError = (MediaAccuracyVideoDurationExceedsMaxError) obj;
                if (!C24750yX.areEqual(this.A01, mediaAccuracyVideoDurationExceedsMaxError.A01) || this.A00 != mediaAccuracyVideoDurationExceedsMaxError.A00 || !C24750yX.areEqual(A00(), mediaAccuracyVideoDurationExceedsMaxError.A00()) || !C24750yX.areEqual(this.A02, mediaAccuracyVideoDurationExceedsMaxError.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, C2N6.A04(A00(), C2N6.A01(C2N6.A03(this.A01), this.A00)));
    }
}
