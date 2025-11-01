package com.facebook.rtc.launch.model;

import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44809L6o;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C185138nF;
import p000X.C18M;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECG;
import p000X.EnumC39391nP;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes5.dex */
public final class CollisionContext {
    public final String A00;
    public final String A01;
    public final String A02;

    /* loaded from: classes9.dex */
    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Removed duplicated region for block: B:24:0x005e A[Catch: Exception -> 0x0068, TRY_LEAVE, TryCatch #0 {Exception -> 0x0068, blocks: (B:3:0x0005, B:5:0x000d, B:18:0x0047, B:20:0x004f, B:24:0x005e, B:12:0x0025, B:14:0x002d, B:15:0x0034, B:17:0x0040, B:21:0x0055), top: B:30:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            C185138nF c185138nF = new C185138nF();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA1q = abstractC78133k5.A1q();
                        int iA03 = ECG.A03(abstractC78133k5, strA1q);
                        if (iA03 != -690492136) {
                            if (iA03 != 423447984) {
                                if (iA03 == 1194530730 && strA1q.equals("link_url")) {
                                    c185138nF.A01 = AbstractC39481nm.A04(abstractC78133k5);
                                } else {
                                    abstractC78133k5.A2B();
                                }
                            } else if (strA1q.equals("group_thread_id")) {
                                c185138nF.A00 = AbstractC39481nm.A04(abstractC78133k5);
                            }
                        } else if (strA1q.equals(C18M.A00(107))) {
                            c185138nF.A02 = AbstractC39481nm.A04(abstractC78133k5);
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, CollisionContext.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new CollisionContext(c185138nF);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            CollisionContext collisionContext = (CollisionContext) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, AbstractC44809L6o.A00(123), collisionContext.A00);
            AbstractC39481nm.A0E(c4mk, "link_url", collisionContext.A01);
            AbstractC39481nm.A0E(c4mk, "peer_id", collisionContext.A02);
            c4mk.A0j();
        }
    }

    public CollisionContext(C185138nF c185138nF) {
        this.A00 = c185138nF.A00;
        this.A01 = c185138nF.A01;
        this.A02 = c185138nF.A02;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CollisionContext) {
                CollisionContext collisionContext = (CollisionContext) obj;
                if (!C24750yX.areEqual(this.A00, collisionContext.A00) || !C24750yX.areEqual(this.A01, collisionContext.A01) || !C24750yX.areEqual(this.A02, collisionContext.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00)));
    }
}
