package com.facebook.photos.creativeediting.utilities.rendermodel;

import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C38151ky;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C83603uR;
import p000X.ECG;
import p000X.ECK;
import p000X.EnumC39391nP;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes7.dex */
public final class SnapshotCaptureAttributes {
    public final long A00;
    public final ImmutableMap A01;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:19:0x0056 A[Catch: Exception -> 0x0060, TRY_LEAVE, TryCatch #0 {Exception -> 0x0060, blocks: (B:3:0x0004, B:5:0x000c, B:13:0x002c, B:15:0x0034, B:19:0x0056, B:10:0x001f, B:12:0x0027, B:16:0x004d), top: B:25:0x0004 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            long jA16 = 0;
            ImmutableMap immutableMap = RegularImmutableMap.A03;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        int iA03 = ECG.A03(abstractC78133k5, strA1q);
                        if (iA03 != 55126294) {
                            if (iA03 == 747380345 && strA1q.equals("extra_data")) {
                                immutableMap = (ImmutableMap) AbstractC39481nm.A02(abstractC78133k5, c4mv, C83603uR.A03(C38151ky.A03(String.class), C38151ky.A03(String.class)));
                                C2N6.A07(immutableMap, "extraData");
                            } else {
                                abstractC78133k5.A2B();
                            }
                        } else if (strA1q.equals("timestamp")) {
                            jA16 = abstractC78133k5.A16();
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, SnapshotCaptureAttributes.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new SnapshotCaptureAttributes(jA16, immutableMap);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            SnapshotCaptureAttributes snapshotCaptureAttributes = (SnapshotCaptureAttributes) obj;
            c4mk.A0m();
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, snapshotCaptureAttributes.A01, "extra_data");
            ECK.A1X(c4mk, "timestamp", snapshotCaptureAttributes.A00);
        }
    }

    public SnapshotCaptureAttributes(long j, ImmutableMap immutableMap) {
        C2N6.A07(immutableMap, "extraData");
        this.A01 = immutableMap;
        this.A00 = j;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SnapshotCaptureAttributes) {
                SnapshotCaptureAttributes snapshotCaptureAttributes = (SnapshotCaptureAttributes) obj;
                if (!C24750yX.areEqual(this.A01, snapshotCaptureAttributes.A01) || this.A00 != snapshotCaptureAttributes.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A01(C2N6.A03(this.A01), this.A00);
    }
}
