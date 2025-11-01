package p000X;

import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.H4z, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35861H4z implements InterfaceC36431HSl, Serializable, Cloneable {
    public Long deletionWatermarkMs;
    public Long igUserThreadFbid;
    public Long irisSeqId;
    public List irisTags;
    public FEn localGenericMapMutation;
    public List metaTags;
    public Long offlineThreadingId;
    public Integer randomNonce;
    public Map requestContext;
    public H5D threadMetadata;
    public Long timestamp;
    public Long tqSeqId;
    public static final C58942lE A02 = ECF.A0z("irisSeqId", (byte) 10, 1000);
    public static final C58942lE A0B = ECF.A0z("tqSeqId", (byte) 10, 10017);
    public static final C58942lE A09 = ECF.A0z("threadMetadata", (byte) 12, 1001);
    public static final C58942lE A0A = ECF.A0z("timestamp", (byte) 10, 1002);
    public static final C58942lE A06 = ECF.A0z("offlineThreadingId", (byte) 10, 1003);
    public static final C58942lE A04 = ECF.A0z("localGenericMapMutation", (byte) 12, 1004);
    public static final C58942lE A01 = ECF.A0z("igUserThreadFbid", (byte) 10, 1005);
    public static final C58942lE A00 = ECF.A0z("deletionWatermarkMs", (byte) 10, 1006);
    public static final C58942lE A08 = ECK.A0r();
    public static final C58942lE A07 = ECK.A0n();
    public static final C58942lE A03 = ECF.A0z("irisTags", (byte) 15, 1015);
    public static final C58942lE A05 = ECK.A0p();

    /* JADX WARN: Code restructure failed: missing block: B:54:0x0101, code lost:
    
        p000X.AbstractC30253EFc.A0E();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C35861H4z A00(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0o();
        Long lA0C = null;
        Long lA0C2 = null;
        H5D h5d = null;
        Long lA0C3 = null;
        Long lA0C4 = null;
        FEn fEnA04 = null;
        Long lA0C5 = null;
        Long lA0C6 = null;
        HashMap mapA1H = null;
        Integer numA0B = null;
        ArrayList arrayListA1G = null;
        ArrayList arrayListA1G2 = null;
        while (true) {
            C58942lE c58942lEA0h = abstractC30253EFc.A0h();
            byte b = c58942lEA0h.A00;
            if (b == 0) {
                abstractC30253EFc.A0p();
                C35861H4z c35861H4z = new C35861H4z();
                c35861H4z.irisSeqId = lA0C;
                c35861H4z.tqSeqId = lA0C2;
                c35861H4z.threadMetadata = h5d;
                c35861H4z.timestamp = lA0C3;
                c35861H4z.offlineThreadingId = lA0C4;
                c35861H4z.localGenericMapMutation = fEnA04;
                c35861H4z.igUserThreadFbid = lA0C5;
                c35861H4z.deletionWatermarkMs = lA0C6;
                c35861H4z.requestContext = mapA1H;
                c35861H4z.randomNonce = numA0B;
                c35861H4z.irisTags = arrayListA1G;
                c35861H4z.metaTags = arrayListA1G2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c35861H4z;
            }
            short s = c58942lEA0h.A03;
            if (s != 1012) {
                if (s != 1013) {
                    if (s != 1015) {
                        if (s != 1016) {
                            if (s != 10017) {
                                switch (s) {
                                    case SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE /* 1000 */:
                                        if (b == 10) {
                                            lA0C = AbstractC30253EFc.A0C(abstractC30253EFc);
                                            break;
                                        } else {
                                            TIF.A00(abstractC30253EFc, b);
                                            break;
                                        }
                                    case 1001:
                                        if (b != 12) {
                                            TIF.A00(abstractC30253EFc, b);
                                            break;
                                        } else {
                                            abstractC30253EFc.A0o();
                                            C35827H3r c35827H3rA00 = null;
                                            Long lA0C7 = null;
                                            String strA0l = null;
                                            H5F h5fA00 = null;
                                            HashMap mapA1H2 = null;
                                            ArrayList arrayListA1G3 = null;
                                            EnumC182298hz enumC182298hz = null;
                                            Boolean boolA09 = null;
                                            C35823H3n c35823H3nA00 = null;
                                            C35829H3t c35829H3tA00 = null;
                                            Boolean boolA092 = null;
                                            Long lA0C8 = null;
                                            Long lA0C9 = null;
                                            Integer numA0B2 = null;
                                            Long lA0C10 = null;
                                            FPZ fpz = null;
                                            Long lA0C11 = null;
                                            while (true) {
                                                C58942lE c58942lEA0h2 = abstractC30253EFc.A0h();
                                                byte b2 = c58942lEA0h2.A00;
                                                if (b2 == 0) {
                                                    abstractC30253EFc.A0p();
                                                    h5d = new H5D();
                                                    h5d.threadKey = c35827H3rA00;
                                                    h5d.sequenceId = lA0C7;
                                                    h5d.name = strA0l;
                                                    h5d.image = h5fA00;
                                                    h5d.participants = mapA1H2;
                                                    h5d.previousParticipantFbIds = arrayListA1G3;
                                                    h5d.ttl = enumC182298hz;
                                                    h5d.requiresSync = boolA09;
                                                    h5d.genericMap = c35823H3nA00;
                                                    h5d.migrationCID = c35829H3tA00;
                                                    h5d.isDisabled = boolA092;
                                                    h5d.lastDisabledTimestamp = lA0C8;
                                                    h5d.searchRankTimestamp = lA0C9;
                                                    h5d.groupThreadSubType = numA0B2;
                                                    h5d.groupOriginatingOTID = lA0C10;
                                                    h5d.promoteState = fpz;
                                                    h5d.promoteStateTimestampMs = lA0C11;
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    H5D.A00(h5d);
                                                    break;
                                                } else {
                                                    switch (c58942lEA0h2.A03) {
                                                        case 1:
                                                            if (b2 == 12) {
                                                                c35827H3rA00 = C35827H3r.A00(abstractC30253EFc);
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b2);
                                                            }
                                                        case 2:
                                                            if (b2 == 10) {
                                                                lA0C7 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b2);
                                                            }
                                                        case 3:
                                                            if (b2 == 11) {
                                                                strA0l = abstractC30253EFc.A0l();
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b2);
                                                            }
                                                        case 4:
                                                            if (b2 == 12) {
                                                                h5fA00 = H5F.A00(abstractC30253EFc);
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b2);
                                                            }
                                                        case 5:
                                                            if (b2 == 13) {
                                                                int iA06 = AbstractC30253EFc.A06(abstractC30253EFc);
                                                                mapA1H2 = ECK.A1H(iA06 * 2);
                                                                if (iA06 < 0) {
                                                                    break;
                                                                } else {
                                                                    for (int i = 0; i < iA06; i++) {
                                                                        Long lA0C12 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                                        abstractC30253EFc.A0o();
                                                                        EnumC32573FPx enumC32573FPxA00 = null;
                                                                        FPF fpf = null;
                                                                        C56612SLn c56612SLnA05 = null;
                                                                        C56612SLn c56612SLnA052 = null;
                                                                        while (true) {
                                                                            C58942lE c58942lEA0h3 = abstractC30253EFc.A0h();
                                                                            byte b3 = c58942lEA0h3.A00;
                                                                            if (b3 == 0) {
                                                                                break;
                                                                            }
                                                                            short s2 = c58942lEA0h3.A03;
                                                                            if (s2 != 1) {
                                                                                if (s2 != 2) {
                                                                                    if (s2 != 3) {
                                                                                        if (s2 == 4 && b3 == 12) {
                                                                                            c56612SLnA052 = H08.A05(abstractC30253EFc);
                                                                                        } else {
                                                                                            TIF.A00(abstractC30253EFc, b3);
                                                                                        }
                                                                                    } else if (b3 == 12) {
                                                                                        c56612SLnA05 = H08.A05(abstractC30253EFc);
                                                                                    } else {
                                                                                        TIF.A00(abstractC30253EFc, b3);
                                                                                    }
                                                                                } else if (b3 == 8) {
                                                                                    int iA0f = abstractC30253EFc.A0f();
                                                                                    fpf = iA0f != 1 ? iA0f != 2 ? null : FPF.NO_FANOUT : FPF.IRIS_MESSAGE_QUEUE;
                                                                                } else {
                                                                                    TIF.A00(abstractC30253EFc, b3);
                                                                                }
                                                                            } else if (b3 == 8) {
                                                                                enumC32573FPxA00 = EnumC32573FPx.A00(abstractC30253EFc.A0f());
                                                                            } else {
                                                                                TIF.A00(abstractC30253EFc, b3);
                                                                            }
                                                                        }
                                                                        abstractC30253EFc.A0p();
                                                                        H2Y h2y = new H2Y();
                                                                        h2y.folder = enumC32573FPxA00;
                                                                        h2y.fanoutPolicy = fpf;
                                                                        h2y.folderId = c56612SLnA05;
                                                                        h2y.previousFolderId = c56612SLnA052;
                                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                        mapA1H2.put(lA0C12, h2y);
                                                                    }
                                                                }
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b2);
                                                            }
                                                            break;
                                                        case 6:
                                                            if (b2 == 15) {
                                                                int iA07 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                                arrayListA1G3 = ECK.A1G(iA07);
                                                                if (iA07 < 0) {
                                                                    break;
                                                                } else {
                                                                    for (int i2 = 0; i2 < iA07; i2++) {
                                                                        AbstractC30253EFc.A0K(abstractC30253EFc, arrayListA1G3);
                                                                    }
                                                                }
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b2);
                                                            }
                                                        case 7:
                                                            if (b2 == 8) {
                                                                enumC182298hz = (EnumC182298hz) AbstractC93744aC.A0h(EnumC182298hz.A00, abstractC30253EFc.A0f());
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b2);
                                                            }
                                                        case 8:
                                                            if (b2 == 2) {
                                                                boolA09 = AbstractC30253EFc.A09(abstractC30253EFc);
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b2);
                                                            }
                                                        case 9:
                                                            if (b2 == 12) {
                                                                c35823H3nA00 = C35823H3n.A00(abstractC30253EFc);
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b2);
                                                            }
                                                        case 10:
                                                            if (b2 == 12) {
                                                                c35829H3tA00 = C35829H3t.A00(abstractC30253EFc);
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b2);
                                                            }
                                                        case 11:
                                                            if (b2 == 2) {
                                                                boolA092 = AbstractC30253EFc.A09(abstractC30253EFc);
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b2);
                                                            }
                                                        case 12:
                                                            if (b2 == 10) {
                                                                lA0C8 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b2);
                                                            }
                                                        case 13:
                                                            if (b2 == 10) {
                                                                lA0C9 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b2);
                                                            }
                                                        case 14:
                                                            if (b2 == 8) {
                                                                numA0B2 = AbstractC30253EFc.A0B(abstractC30253EFc);
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b2);
                                                            }
                                                        case 15:
                                                            if (b2 == 10) {
                                                                lA0C10 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b2);
                                                            }
                                                        case 16:
                                                            if (b2 == 8) {
                                                                int iA0f2 = abstractC30253EFc.A0f();
                                                                fpz = iA0f2 != 1 ? iA0f2 != 2 ? iA0f2 != 3 ? null : FPZ.SHADOWED : FPZ.DEMOTED : FPZ.PROMOTED;
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b2);
                                                            }
                                                        case 17:
                                                            if (b2 == 10) {
                                                                lA0C11 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b2);
                                                            }
                                                        default:
                                                            TIF.A00(abstractC30253EFc, b2);
                                                    }
                                                }
                                            }
                                        }
                                        break;
                                    case 1002:
                                        if (b == 10) {
                                            lA0C3 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                            break;
                                        } else {
                                            TIF.A00(abstractC30253EFc, b);
                                            break;
                                        }
                                    case 1003:
                                        if (b == 10) {
                                            lA0C4 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                            break;
                                        } else {
                                            TIF.A00(abstractC30253EFc, b);
                                            break;
                                        }
                                    case 1004:
                                        if (b == 12) {
                                            fEnA04 = H08.A04(abstractC30253EFc);
                                            break;
                                        } else {
                                            TIF.A00(abstractC30253EFc, b);
                                            break;
                                        }
                                    case 1005:
                                        if (b == 10) {
                                            lA0C5 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                            break;
                                        } else {
                                            TIF.A00(abstractC30253EFc, b);
                                            break;
                                        }
                                    case 1006:
                                        if (b == 10) {
                                            lA0C6 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                            break;
                                        } else {
                                            TIF.A00(abstractC30253EFc, b);
                                            break;
                                        }
                                    default:
                                        TIF.A00(abstractC30253EFc, b);
                                        break;
                                }
                            } else if (b == 10) {
                                lA0C2 = AbstractC30253EFc.A0C(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b);
                            }
                        } else if (b == 15) {
                            int iA072 = AbstractC30253EFc.A07(abstractC30253EFc);
                            arrayListA1G2 = ECK.A1G(iA072);
                            if (iA072 >= 0) {
                                for (int i3 = 0; i3 < iA072; i3++) {
                                    AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1G2);
                                }
                            }
                        } else {
                            TIF.A00(abstractC30253EFc, b);
                        }
                    } else if (b == 15) {
                        int iA073 = AbstractC30253EFc.A07(abstractC30253EFc);
                        arrayListA1G = ECK.A1G(iA073);
                        if (iA073 >= 0) {
                            for (int i4 = 0; i4 < iA073; i4++) {
                                AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1G);
                            }
                        }
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                } else if (b == 8) {
                    numA0B = AbstractC30253EFc.A0B(abstractC30253EFc);
                } else {
                    TIF.A00(abstractC30253EFc, b);
                }
            } else if (b == 13) {
                int iA062 = AbstractC30253EFc.A06(abstractC30253EFc);
                mapA1H = ECK.A1H(iA062 * 2);
                if (iA062 >= 0) {
                    for (int i5 = 0; i5 < iA062; i5++) {
                        AbstractC30253EFc.A0O(abstractC30253EFc, mapA1H);
                    }
                }
            } else {
                TIF.A00(abstractC30253EFc, b);
            }
        }
        AbstractC30253EFc.A0D();
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.irisSeqId != null) {
            abstractC30253EFc.A0y(A02);
            C18Q.A0T(abstractC30253EFc, this.irisSeqId);
        }
        if (this.threadMetadata != null) {
            abstractC30253EFc.A0y(A09);
            this.threadMetadata.DM3(abstractC30253EFc);
        }
        if (this.timestamp != null) {
            abstractC30253EFc.A0y(A0A);
            C18Q.A0T(abstractC30253EFc, this.timestamp);
        }
        if (this.offlineThreadingId != null) {
            abstractC30253EFc.A0y(A06);
            C18Q.A0T(abstractC30253EFc, this.offlineThreadingId);
        }
        if (this.localGenericMapMutation != null) {
            abstractC30253EFc.A0y(A04);
            this.localGenericMapMutation.DM3(abstractC30253EFc);
        }
        if (this.igUserThreadFbid != null) {
            abstractC30253EFc.A0y(A01);
            C18Q.A0T(abstractC30253EFc, this.igUserThreadFbid);
        }
        if (this.deletionWatermarkMs != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.deletionWatermarkMs);
        }
        if (this.requestContext != null) {
            abstractC30253EFc.A0y(A08);
            AbstractC30253EFc.A0b(abstractC30253EFc, this.requestContext);
            Iterator itA12 = AnonymousClass001.A12(this.requestContext);
            while (itA12.hasNext()) {
                AbstractC30253EFc.A0R(abstractC30253EFc, itA12);
            }
        }
        if (this.randomNonce != null) {
            abstractC30253EFc.A0y(A07);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.randomNonce);
        }
        if (this.irisTags != null) {
            abstractC30253EFc.A0y(A03);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.irisTags, (byte) 11);
            Iterator it = this.irisTags.iterator();
            while (it.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it);
            }
        }
        if (this.metaTags != null) {
            abstractC30253EFc.A0y(A05);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.metaTags, (byte) 11);
            Iterator it2 = this.metaTags.iterator();
            while (it2.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it2);
            }
        }
        if (this.tqSeqId != null) {
            abstractC30253EFc.A0y(A0B);
            C18Q.A0T(abstractC30253EFc, this.tqSeqId);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35861H4z) {
                    C35861H4z c35861H4z = (C35861H4z) obj;
                    Long l = this.irisSeqId;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = c35861H4z.irisSeqId;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        Long l3 = this.tqSeqId;
                        boolean zA1S2 = AnonymousClass001.A1S(l3);
                        Long l4 = c35861H4z.tqSeqId;
                        if (GTE.A0B(l3, l4, zA1S2, AnonymousClass001.A1S(l4))) {
                            H5D h5d = this.threadMetadata;
                            boolean zA1S3 = AnonymousClass001.A1S(h5d);
                            H5D h5d2 = c35861H4z.threadMetadata;
                            if (GTE.A05(h5d, h5d2, zA1S3, AnonymousClass001.A1S(h5d2))) {
                                Long l5 = this.timestamp;
                                boolean zA1S4 = AnonymousClass001.A1S(l5);
                                Long l6 = c35861H4z.timestamp;
                                if (GTE.A0B(l5, l6, zA1S4, AnonymousClass001.A1S(l6))) {
                                    Long l7 = this.offlineThreadingId;
                                    boolean zA1S5 = AnonymousClass001.A1S(l7);
                                    Long l8 = c35861H4z.offlineThreadingId;
                                    if (GTE.A0B(l7, l8, zA1S5, AnonymousClass001.A1S(l8))) {
                                        FEn fEn = this.localGenericMapMutation;
                                        boolean zA1S6 = AnonymousClass001.A1S(fEn);
                                        FEn fEn2 = c35861H4z.localGenericMapMutation;
                                        if (GTE.A05(fEn, fEn2, zA1S6, AnonymousClass001.A1S(fEn2))) {
                                            Long l9 = this.igUserThreadFbid;
                                            boolean zA1S7 = AnonymousClass001.A1S(l9);
                                            Long l10 = c35861H4z.igUserThreadFbid;
                                            if (GTE.A0B(l9, l10, zA1S7, AnonymousClass001.A1S(l10))) {
                                                Long l11 = this.deletionWatermarkMs;
                                                boolean zA1S8 = AnonymousClass001.A1S(l11);
                                                Long l12 = c35861H4z.deletionWatermarkMs;
                                                if (GTE.A0B(l11, l12, zA1S8, AnonymousClass001.A1S(l12))) {
                                                    Map map = this.requestContext;
                                                    boolean zA1S9 = AnonymousClass001.A1S(map);
                                                    Map map2 = c35861H4z.requestContext;
                                                    if (GTE.A0G(map, map2, zA1S9, AnonymousClass001.A1S(map2))) {
                                                        Integer num = this.randomNonce;
                                                        boolean zA1S10 = AnonymousClass001.A1S(num);
                                                        Integer num2 = c35861H4z.randomNonce;
                                                        if (GTE.A0A(num, num2, zA1S10, AnonymousClass001.A1S(num2))) {
                                                            List list = this.irisTags;
                                                            boolean zA1S11 = AnonymousClass001.A1S(list);
                                                            List list2 = c35861H4z.irisTags;
                                                            if (GTE.A0E(list, list2, zA1S11, AnonymousClass001.A1S(list2))) {
                                                                List list3 = this.metaTags;
                                                                boolean zA1S12 = AnonymousClass001.A1S(list3);
                                                                List list4 = c35861H4z.metaTags;
                                                                if (!GTE.A0E(list3, list4, zA1S12, AnonymousClass001.A1S(list4))) {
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
        return Arrays.deepHashCode(new Object[]{this.irisSeqId, this.tqSeqId, this.threadMetadata, this.timestamp, this.offlineThreadingId, this.localGenericMapMutation, this.igUserThreadFbid, this.deletionWatermarkMs, this.requestContext, this.randomNonce, this.irisTags, this.metaTags});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
