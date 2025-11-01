package p000X;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.H3d, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35813H3d implements InterfaceC36431HSl, Serializable, Cloneable {
    public Long actorFbId;
    public List attachments;
    public EnumC32573FPx folder;
    public Long irisSeqId;
    public List irisTags;
    public List messageIds;
    public List metaTags;
    public C35823H3n nonPersistedData;
    public String offlineThreadingId;
    public Integer randomNonce;
    public Map requestContext;
    public Boolean shouldRetainThreadIfEmpty;
    public C35827H3r threadKey;
    public Long tqSeqId;
    public static final C58942lE A0C = ECF.A0z("threadKey", (byte) 12, 1);
    public static final C58942lE A05 = ECF.A0z("messageIds", (byte) 15, 2);
    public static final C58942lE A0B = ECK.A0w("shouldRetainThreadIfEmpty", (byte) 2);
    public static final C58942lE A02 = ECF.A0z("folder", (byte) 8, 4);
    public static final C58942lE A00 = ECF.A0z("actorFbId", (byte) 10, 5);
    public static final C58942lE A07 = ECH.A0Z("nonPersistedData", (byte) 12);
    public static final C58942lE A08 = ECF.A0z("offlineThreadingId", (byte) 11, 7);
    public static final C58942lE A03 = ECK.A0q();
    public static final C58942lE A0D = ECK.A0m();
    public static final C58942lE A0A = ECK.A0r();
    public static final C58942lE A09 = ECK.A0s();
    public static final C58942lE A04 = ECK.A0o();
    public static final C58942lE A06 = ECK.A0p();
    public static final C58942lE A01 = ECF.A0z("attachments", (byte) 15, 1018);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.threadKey != null) {
            abstractC30253EFc.A0y(A0C);
            this.threadKey.DM3(abstractC30253EFc);
        }
        if (this.messageIds != null) {
            abstractC30253EFc.A0y(A05);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.messageIds, (byte) 11);
            Iterator it = this.messageIds.iterator();
            while (it.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it);
            }
        }
        if (this.shouldRetainThreadIfEmpty != null) {
            abstractC30253EFc.A0y(A0B);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.shouldRetainThreadIfEmpty);
        }
        if (this.folder != null) {
            abstractC30253EFc.A0y(A02);
            EnumC32573FPx enumC32573FPx = this.folder;
            abstractC30253EFc.A0w(enumC32573FPx == null ? 0 : enumC32573FPx.value);
        }
        if (this.actorFbId != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.actorFbId);
        }
        if (this.nonPersistedData != null) {
            abstractC30253EFc.A0y(A07);
            this.nonPersistedData.DM3(abstractC30253EFc);
        }
        if (this.offlineThreadingId != null) {
            abstractC30253EFc.A0y(A08);
            abstractC30253EFc.A12(this.offlineThreadingId);
        }
        if (this.irisSeqId != null) {
            abstractC30253EFc.A0y(A03);
            C18Q.A0T(abstractC30253EFc, this.irisSeqId);
        }
        if (this.requestContext != null) {
            abstractC30253EFc.A0y(A0A);
            AbstractC30253EFc.A0b(abstractC30253EFc, this.requestContext);
            Iterator itA12 = AnonymousClass001.A12(this.requestContext);
            while (itA12.hasNext()) {
                AbstractC30253EFc.A0R(abstractC30253EFc, itA12);
            }
        }
        if (this.randomNonce != null) {
            abstractC30253EFc.A0y(A09);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.randomNonce);
        }
        if (this.irisTags != null) {
            abstractC30253EFc.A0y(A04);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.irisTags, (byte) 11);
            Iterator it2 = this.irisTags.iterator();
            while (it2.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it2);
            }
        }
        if (this.metaTags != null) {
            abstractC30253EFc.A0y(A06);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.metaTags, (byte) 11);
            Iterator it3 = this.metaTags.iterator();
            while (it3.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it3);
            }
        }
        if (this.tqSeqId != null) {
            abstractC30253EFc.A0y(A0D);
            C18Q.A0T(abstractC30253EFc, this.tqSeqId);
        }
        if (this.attachments != null) {
            abstractC30253EFc.A0y(A01);
            AbstractC30253EFc.A0X(abstractC30253EFc, this.attachments);
            Iterator it4 = this.attachments.iterator();
            while (it4.hasNext()) {
                ECK.A1V(abstractC30253EFc, it4);
            }
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35813H3d) {
                    C35813H3d c35813H3d = (C35813H3d) obj;
                    C35827H3r c35827H3r = this.threadKey;
                    boolean zA1S = AnonymousClass001.A1S(c35827H3r);
                    C35827H3r c35827H3r2 = c35813H3d.threadKey;
                    if (GTE.A05(c35827H3r, c35827H3r2, zA1S, AnonymousClass001.A1S(c35827H3r2))) {
                        List list = this.messageIds;
                        boolean zA1S2 = AnonymousClass001.A1S(list);
                        List list2 = c35813H3d.messageIds;
                        if (GTE.A0E(list, list2, zA1S2, AnonymousClass001.A1S(list2))) {
                            Boolean bool = this.shouldRetainThreadIfEmpty;
                            boolean zA1S3 = AnonymousClass001.A1S(bool);
                            Boolean bool2 = c35813H3d.shouldRetainThreadIfEmpty;
                            if (GTE.A07(bool, bool2, zA1S3, AnonymousClass001.A1S(bool2))) {
                                EnumC32573FPx enumC32573FPx = this.folder;
                                boolean zA1S4 = AnonymousClass001.A1S(enumC32573FPx);
                                EnumC32573FPx enumC32573FPx2 = c35813H3d.folder;
                                if (GTE.A06(enumC32573FPx, enumC32573FPx2, zA1S4, AnonymousClass001.A1S(enumC32573FPx2))) {
                                    Long l = this.actorFbId;
                                    boolean zA1S5 = AnonymousClass001.A1S(l);
                                    Long l2 = c35813H3d.actorFbId;
                                    if (GTE.A0B(l, l2, zA1S5, AnonymousClass001.A1S(l2))) {
                                        C35823H3n c35823H3n = this.nonPersistedData;
                                        boolean zA1S6 = AnonymousClass001.A1S(c35823H3n);
                                        C35823H3n c35823H3n2 = c35813H3d.nonPersistedData;
                                        if (GTE.A05(c35823H3n, c35823H3n2, zA1S6, AnonymousClass001.A1S(c35823H3n2))) {
                                            String str = this.offlineThreadingId;
                                            boolean zA1S7 = AnonymousClass001.A1S(str);
                                            String str2 = c35813H3d.offlineThreadingId;
                                            if (GTE.A0D(str, str2, zA1S7, AnonymousClass001.A1S(str2))) {
                                                Long l3 = this.irisSeqId;
                                                boolean zA1S8 = AnonymousClass001.A1S(l3);
                                                Long l4 = c35813H3d.irisSeqId;
                                                if (GTE.A0B(l3, l4, zA1S8, AnonymousClass001.A1S(l4))) {
                                                    Long l5 = this.tqSeqId;
                                                    boolean zA1S9 = AnonymousClass001.A1S(l5);
                                                    Long l6 = c35813H3d.tqSeqId;
                                                    if (GTE.A0B(l5, l6, zA1S9, AnonymousClass001.A1S(l6))) {
                                                        Map map = this.requestContext;
                                                        boolean zA1S10 = AnonymousClass001.A1S(map);
                                                        Map map2 = c35813H3d.requestContext;
                                                        if (GTE.A0G(map, map2, zA1S10, AnonymousClass001.A1S(map2))) {
                                                            Integer num = this.randomNonce;
                                                            boolean zA1S11 = AnonymousClass001.A1S(num);
                                                            Integer num2 = c35813H3d.randomNonce;
                                                            if (GTE.A0A(num, num2, zA1S11, AnonymousClass001.A1S(num2))) {
                                                                List list3 = this.irisTags;
                                                                boolean zA1S12 = AnonymousClass001.A1S(list3);
                                                                List list4 = c35813H3d.irisTags;
                                                                if (GTE.A0E(list3, list4, zA1S12, AnonymousClass001.A1S(list4))) {
                                                                    List list5 = this.metaTags;
                                                                    boolean zA1S13 = AnonymousClass001.A1S(list5);
                                                                    List list6 = c35813H3d.metaTags;
                                                                    if (GTE.A0E(list5, list6, zA1S13, AnonymousClass001.A1S(list6))) {
                                                                        List list7 = this.attachments;
                                                                        boolean zA1S14 = AnonymousClass001.A1S(list7);
                                                                        List list8 = c35813H3d.attachments;
                                                                        if (!GTE.A0E(list7, list8, zA1S14, AnonymousClass001.A1S(list8))) {
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.deepHashCode(new Object[]{this.threadKey, this.messageIds, this.shouldRetainThreadIfEmpty, this.folder, this.actorFbId, this.nonPersistedData, this.offlineThreadingId, this.irisSeqId, this.tqSeqId, this.requestContext, this.randomNonce, this.irisTags, this.metaTags, this.attachments});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
