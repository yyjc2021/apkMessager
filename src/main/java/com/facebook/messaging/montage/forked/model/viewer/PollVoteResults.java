package com.facebook.messaging.montage.forked.model.viewer;

import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.EnumC39391nP;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class PollVoteResults {
    public final long A00;
    public final ImmutableList A01;
    public final String A02;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:58:0x0063 A[Catch: Exception -> 0x006d, TRY_LEAVE, TryCatch #0 {Exception -> 0x006d, blocks: (B:37:0x0008, B:39:0x0010, B:52:0x004e, B:54:0x0056, B:58:0x0063, B:46:0x0028, B:48:0x0030, B:49:0x003a, B:51:0x0042, B:55:0x005a), top: B:64:0x0008 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            long jA16 = 0;
            String strA04 = "";
            ImmutableList immutableListM410of = ImmutableList.m410of();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        int iHashCode = strA0q.hashCode();
                        if (iHashCode != -425767903) {
                            if (iHashCode != -397914725) {
                                if (iHashCode == 767170141 && strA0q.equals("expiration_time")) {
                                    jA16 = abstractC78133k5.A16();
                                } else {
                                    abstractC78133k5.A2B();
                                }
                            } else if (strA0q.equals("poll_id")) {
                                strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                C2N6.A07(strA04, "pollId");
                            }
                        } else if (strA0q.equals("poll_vote_results")) {
                            immutableListM410of = AbstractC39481nm.A01(abstractC78133k5, c4mv, ViewerPollVoteResult.class);
                            C2N6.A07(immutableListM410of, "pollVoteResults");
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, PollVoteResults.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new PollVoteResults(immutableListM410of, strA04, jA16);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            PollVoteResults pollVoteResults = (PollVoteResults) obj;
            c4mk.A0m();
            long j = pollVoteResults.A00;
            c4mk.A16("expiration_time");
            c4mk.A0u(j);
            AbstractC39481nm.A0E(c4mk, "poll_id", pollVoteResults.A02);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "poll_vote_results", pollVoteResults.A01);
            c4mk.A0j();
        }
    }

    public PollVoteResults(ImmutableList immutableList, String str, long j) {
        this.A00 = j;
        C2N6.A07(str, "pollId");
        this.A02 = str;
        C2N6.A07(immutableList, "pollVoteResults");
        this.A01 = immutableList;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PollVoteResults) {
                PollVoteResults pollVoteResults = (PollVoteResults) obj;
                if (this.A00 != pollVoteResults.A00 || !C24750yX.areEqual(this.A02, pollVoteResults.A02) || !C24750yX.areEqual(this.A01, pollVoteResults.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A04(this.A02, C18O.A00(this.A00) + 31));
    }
}
