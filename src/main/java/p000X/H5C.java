package p000X;

import com.facebook.common.dextricks.DalvikInternals;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class H5C implements InterfaceC36431HSl, Serializable, Cloneable {
    public List attachments;
    public String body;
    public Map data;
    public C35823H3n genericDataMap;
    public Long irisSeqId;
    public List irisTags;
    public H5E messageMetadata;
    public H2L messageReply;
    public List metaTags;
    public List participants;
    public Integer randomNonce;
    public String replyToMessageId;
    public Map requestContext;
    public Long stickerId;
    public Long tqSeqId;
    public EnumC182298hz ttl;
    public static final C58942lE A06 = ECF.A0z("messageMetadata", (byte) 12, 1);
    public static final C58942lE A01 = ECK.A11("body", HIL.A00(4), (byte) 11);
    public static final C58942lE A0D = ECF.A0z("stickerId", (byte) 10, 4);
    public static final C58942lE A00 = ECF.A0z("attachments", (byte) 15, 5);
    public static final C58942lE A0F = ECF.A0z("ttl", (byte) 8, 6);
    public static final C58942lE A02 = ECF.A0z("data", DalvikInternals.IOPRIO_CLASS_SHIFT, 7);
    public static final C58942lE A04 = ECK.A0q();
    public static final C58942lE A0E = ECK.A0m();
    public static final C58942lE A03 = ECF.A0z("genericDataMap", (byte) 12, 1001);
    public static final C58942lE A0B = ECF.A0z("replyToMessageId", (byte) 11, 1002);
    public static final C58942lE A07 = ECF.A0z("messageReply", (byte) 12, 1003);
    public static final C58942lE A0C = ECF.A0z("requestContext", DalvikInternals.IOPRIO_CLASS_SHIFT, 1012);
    public static final C58942lE A0A = ECK.A0s();
    public static final C58942lE A09 = ECK.A0i();
    public static final C58942lE A05 = ECK.A0o();
    public static final C58942lE A08 = ECK.A0p();

    /* JADX WARN: Code restructure failed: missing block: B:412:0x0201, code lost:
    
        p000X.AbstractC30253EFc.A0E();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static H5C A00(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0o();
        ArrayList arrayList = null;
        H5E h5eA00 = null;
        String strA0l = null;
        Long lA0C = null;
        ArrayList arrayList2 = null;
        EnumC182298hz enumC182298hz = null;
        HashMap map = null;
        Long lA0C2 = null;
        Long lA0C3 = null;
        C35823H3n c35823H3nA00 = null;
        String strA0l2 = null;
        H2L h2l = null;
        HashMap map2 = null;
        Integer numA0B = null;
        ArrayList arrayList3 = null;
        ArrayList arrayList4 = null;
        while (true) {
            C58942lE c58942lEA0h = abstractC30253EFc.A0h();
            byte b = c58942lEA0h.A00;
            if (b == 0) {
                abstractC30253EFc.A0p();
                H5C h5c = new H5C();
                h5c.messageMetadata = h5eA00;
                h5c.body = strA0l;
                h5c.stickerId = lA0C;
                h5c.attachments = arrayList2;
                h5c.ttl = enumC182298hz;
                h5c.data = map;
                h5c.irisSeqId = lA0C2;
                h5c.tqSeqId = lA0C3;
                h5c.genericDataMap = c35823H3nA00;
                h5c.replyToMessageId = strA0l2;
                h5c.messageReply = h2l;
                h5c.requestContext = map2;
                h5c.randomNonce = numA0B;
                h5c.participants = arrayList3;
                h5c.irisTags = arrayList4;
                h5c.metaTags = arrayList;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                if (h5eA00 != null) {
                    return h5c;
                }
                throw FEj.A01(h5c, "Required field 'messageMetadata' was not present! Struct: ");
            }
            short s = c58942lEA0h.A03;
            if (s != 1) {
                if (s != 2) {
                    if (s != 4) {
                        if (s != 5) {
                            if (s != 6) {
                                if (s != 7) {
                                    switch (s) {
                                        case SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE /* 1000 */:
                                            if (b == 10) {
                                                lA0C2 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                break;
                                            } else {
                                                TIF.A00(abstractC30253EFc, b);
                                                break;
                                            }
                                        case 1001:
                                            if (b == 12) {
                                                c35823H3nA00 = C35823H3n.A00(abstractC30253EFc);
                                                break;
                                            } else {
                                                TIF.A00(abstractC30253EFc, b);
                                                break;
                                            }
                                        case 1002:
                                            if (b == 11) {
                                                strA0l2 = abstractC30253EFc.A0l();
                                                break;
                                            } else {
                                                TIF.A00(abstractC30253EFc, b);
                                                break;
                                            }
                                        case 1003:
                                            if (b != 12) {
                                                TIF.A00(abstractC30253EFc, b);
                                                break;
                                            } else {
                                                abstractC30253EFc.A0o();
                                                C35736H0e c35736H0e = null;
                                                EnumC32555FPf enumC32555FPf = null;
                                                H2K h2k = null;
                                                while (true) {
                                                    C58942lE c58942lEA0h2 = abstractC30253EFc.A0h();
                                                    byte b2 = c58942lEA0h2.A00;
                                                    if (b2 == 0) {
                                                        abstractC30253EFc.A0p();
                                                        h2l = new H2L();
                                                        h2l.replyToMessageId = c35736H0e;
                                                        h2l.status = enumC32555FPf;
                                                        h2l.replyToItemId = h2k;
                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                        if (c35736H0e == null) {
                                                            throw FEj.A02(h2l, "Required field 'replyToMessageId' was not present! Struct: ");
                                                        }
                                                        if (enumC32555FPf == null) {
                                                            throw FEj.A02(h2l, "Required field 'status' was not present! Struct: ");
                                                        }
                                                        break;
                                                    } else {
                                                        short s2 = c58942lEA0h2.A03;
                                                        if (s2 != 1) {
                                                            if (s2 != 2) {
                                                                if (s2 == 3 && b2 == 12) {
                                                                    abstractC30253EFc.A0o();
                                                                    C35828H3s c35828H3sA00 = null;
                                                                    Long lA0C4 = null;
                                                                    String strA0l3 = null;
                                                                    while (true) {
                                                                        C58942lE c58942lEA0h3 = abstractC30253EFc.A0h();
                                                                        byte b3 = c58942lEA0h3.A00;
                                                                        if (b3 == 0) {
                                                                            abstractC30253EFc.A0p();
                                                                            h2k = new H2K();
                                                                            h2k.itemId = c35828H3sA00;
                                                                            h2k.offlineThreadingId = lA0C4;
                                                                            h2k.client_context = strA0l3;
                                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                            if (c35828H3sA00 == null) {
                                                                                throw FEj.A01(h2k, "Required field 'itemId' was not present! Struct: ");
                                                                            }
                                                                        } else {
                                                                            short s3 = c58942lEA0h3.A03;
                                                                            if (s3 != 1) {
                                                                                if (s3 != 2) {
                                                                                    if (s3 == 3 && b3 == 11) {
                                                                                        strA0l3 = abstractC30253EFc.A0l();
                                                                                    } else {
                                                                                        TIF.A00(abstractC30253EFc, b3);
                                                                                    }
                                                                                } else if (b3 == 10) {
                                                                                    lA0C4 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                                                } else {
                                                                                    TIF.A00(abstractC30253EFc, b3);
                                                                                }
                                                                            } else if (b3 == 12) {
                                                                                c35828H3sA00 = C35828H3s.A00(abstractC30253EFc);
                                                                            } else {
                                                                                TIF.A00(abstractC30253EFc, b3);
                                                                            }
                                                                        }
                                                                    }
                                                                } else {
                                                                    TIF.A00(abstractC30253EFc, b2);
                                                                }
                                                            } else if (b2 == 8) {
                                                                int iA0f = abstractC30253EFc.A0f();
                                                                enumC32555FPf = iA0f != 0 ? iA0f != 1 ? iA0f != 2 ? null : EnumC32555FPf.TEMPORARILY_UNAVAILABLE : EnumC32555FPf.DELETED : EnumC32555FPf.VALID;
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b2);
                                                            }
                                                        } else if (b2 == 12) {
                                                            abstractC30253EFc.A0o();
                                                            String strA0l4 = null;
                                                            while (true) {
                                                                C58942lE c58942lEA0h4 = abstractC30253EFc.A0h();
                                                                byte b4 = c58942lEA0h4.A00;
                                                                if (b4 == 0) {
                                                                    abstractC30253EFc.A0p();
                                                                    c35736H0e = new C35736H0e();
                                                                    c35736H0e.f2002id = strA0l4;
                                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                    if (strA0l4 == null) {
                                                                        throw FEj.A01(c35736H0e, "Required field 'id' was not present! Struct: ");
                                                                    }
                                                                } else if (c58942lEA0h4.A03 == 1 && b4 == 11) {
                                                                    strA0l4 = abstractC30253EFc.A0l();
                                                                } else {
                                                                    TIF.A00(abstractC30253EFc, b4);
                                                                }
                                                            }
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b2);
                                                        }
                                                    }
                                                }
                                            }
                                            break;
                                        default:
                                            switch (s) {
                                                case 1012:
                                                    if (b == 13) {
                                                        int i = abstractC30253EFc.A0j().A02;
                                                        map2 = new HashMap(Math.max(0, i * 2));
                                                        if (i < 0) {
                                                            break;
                                                        } else {
                                                            for (int i2 = 0; i2 < i; i2++) {
                                                                AbstractC30253EFc.A0O(abstractC30253EFc, map2);
                                                            }
                                                            break;
                                                        }
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b);
                                                        break;
                                                    }
                                                case 1013:
                                                    if (b == 8) {
                                                        numA0B = AbstractC30253EFc.A0B(abstractC30253EFc);
                                                        break;
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b);
                                                        break;
                                                    }
                                                case 1014:
                                                    if (b == 15) {
                                                        int i3 = abstractC30253EFc.A0i().A01;
                                                        arrayList3 = new ArrayList(Math.max(0, i3));
                                                        if (i3 < 0) {
                                                            break;
                                                        } else {
                                                            for (int i4 = 0; i4 < i3; i4++) {
                                                                AbstractC30253EFc.A0K(abstractC30253EFc, arrayList3);
                                                            }
                                                            break;
                                                        }
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b);
                                                        break;
                                                    }
                                                case 1015:
                                                    if (b == 15) {
                                                        int i5 = abstractC30253EFc.A0i().A01;
                                                        arrayList4 = new ArrayList(Math.max(0, i5));
                                                        if (i5 < 0) {
                                                            break;
                                                        } else {
                                                            for (int i6 = 0; i6 < i5; i6++) {
                                                                AbstractC30253EFc.A0L(abstractC30253EFc, arrayList4);
                                                            }
                                                            break;
                                                        }
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b);
                                                        break;
                                                    }
                                                case 1016:
                                                    if (b == 15) {
                                                        int i7 = abstractC30253EFc.A0i().A01;
                                                        arrayList = new ArrayList(Math.max(0, i7));
                                                        if (i7 < 0) {
                                                            break;
                                                        } else {
                                                            for (int i8 = 0; i8 < i7; i8++) {
                                                                AbstractC30253EFc.A0L(abstractC30253EFc, arrayList);
                                                            }
                                                            break;
                                                        }
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b);
                                                        break;
                                                    }
                                                case 1017:
                                                    if (b == 10) {
                                                        lA0C3 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                        break;
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b);
                                                        break;
                                                    }
                                                default:
                                                    TIF.A00(abstractC30253EFc, b);
                                                    break;
                                            }
                                    }
                                } else if (b == 13) {
                                    int i9 = abstractC30253EFc.A0j().A02;
                                    map = new HashMap(Math.max(0, i9 * 2));
                                    if (i9 >= 0) {
                                        for (int i10 = 0; i10 < i9; i10++) {
                                            AbstractC30253EFc.A0M(abstractC30253EFc, map);
                                        }
                                    }
                                } else {
                                    TIF.A00(abstractC30253EFc, b);
                                }
                            } else if (b == 8) {
                                enumC182298hz = (EnumC182298hz) AbstractC93744aC.A0h(EnumC182298hz.A00, abstractC30253EFc.A0f());
                            } else {
                                TIF.A00(abstractC30253EFc, b);
                            }
                        } else if (b == 15) {
                            int i11 = abstractC30253EFc.A0i().A01;
                            arrayList2 = new ArrayList(Math.max(0, i11));
                            if (i11 >= 0) {
                                for (int i12 = 0; i12 < i11; i12++) {
                                    arrayList2.add(H5F.A00(abstractC30253EFc));
                                }
                            }
                        } else {
                            TIF.A00(abstractC30253EFc, b);
                        }
                    } else if (b == 10) {
                        lA0C = AbstractC30253EFc.A0C(abstractC30253EFc);
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                } else if (b == 11) {
                    strA0l = abstractC30253EFc.A0l();
                } else {
                    TIF.A00(abstractC30253EFc, b);
                }
            } else if (b == 12) {
                h5eA00 = H5E.A00(abstractC30253EFc);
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
        if (this.messageMetadata == null) {
            throw FEj.A01(this, "Required field 'messageMetadata' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.messageMetadata != null) {
            abstractC30253EFc.A0y(A06);
            this.messageMetadata.DM3(abstractC30253EFc);
        }
        if (this.body != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.body);
        }
        if (this.stickerId != null) {
            abstractC30253EFc.A0y(A0D);
            C18Q.A0T(abstractC30253EFc, this.stickerId);
        }
        if (this.attachments != null) {
            abstractC30253EFc.A0y(A00);
            AbstractC30253EFc.A0X(abstractC30253EFc, this.attachments);
            Iterator it = this.attachments.iterator();
            while (it.hasNext()) {
                ECK.A1V(abstractC30253EFc, it);
            }
        }
        if (this.ttl != null) {
            abstractC30253EFc.A0y(A0F);
            EnumC182298hz enumC182298hz = this.ttl;
            abstractC30253EFc.A0w(enumC182298hz == null ? 0 : enumC182298hz.value);
        }
        if (this.data != null) {
            abstractC30253EFc.A0y(A02);
            AbstractC30253EFc.A0b(abstractC30253EFc, this.data);
            Iterator itA12 = AnonymousClass001.A12(this.data);
            while (itA12.hasNext()) {
                AbstractC30253EFc.A0P(abstractC30253EFc, itA12);
            }
        }
        if (this.irisSeqId != null) {
            abstractC30253EFc.A0y(A04);
            C18Q.A0T(abstractC30253EFc, this.irisSeqId);
        }
        if (this.genericDataMap != null) {
            abstractC30253EFc.A0y(A03);
            this.genericDataMap.DM3(abstractC30253EFc);
        }
        if (this.replyToMessageId != null) {
            abstractC30253EFc.A0y(A0B);
            abstractC30253EFc.A12(this.replyToMessageId);
        }
        if (this.messageReply != null) {
            abstractC30253EFc.A0y(A07);
            this.messageReply.DM3(abstractC30253EFc);
        }
        if (this.requestContext != null) {
            abstractC30253EFc.A0y(A0C);
            AbstractC30253EFc.A0b(abstractC30253EFc, this.requestContext);
            Iterator itA122 = AnonymousClass001.A12(this.requestContext);
            while (itA122.hasNext()) {
                AbstractC30253EFc.A0R(abstractC30253EFc, itA122);
            }
        }
        if (this.randomNonce != null) {
            abstractC30253EFc.A0y(A0A);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.randomNonce);
        }
        if (this.participants != null) {
            abstractC30253EFc.A0y(A09);
            AbstractC30253EFc.A0V(abstractC30253EFc, this.participants);
            Iterator it2 = this.participants.iterator();
            while (it2.hasNext()) {
                AbstractC30253EFc.A0Q(abstractC30253EFc, it2);
            }
        }
        if (this.irisTags != null) {
            abstractC30253EFc.A0y(A05);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.irisTags, (byte) 11);
            Iterator it3 = this.irisTags.iterator();
            while (it3.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it3);
            }
        }
        if (this.metaTags != null) {
            abstractC30253EFc.A0y(A08);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.metaTags, (byte) 11);
            Iterator it4 = this.metaTags.iterator();
            while (it4.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it4);
            }
        }
        if (this.tqSeqId != null) {
            abstractC30253EFc.A0y(A0E);
            C18Q.A0T(abstractC30253EFc, this.tqSeqId);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H5C) {
                    H5C h5c = (H5C) obj;
                    H5E h5e = this.messageMetadata;
                    boolean zA1S = AnonymousClass001.A1S(h5e);
                    H5E h5e2 = h5c.messageMetadata;
                    if (GTE.A05(h5e, h5e2, zA1S, AnonymousClass001.A1S(h5e2))) {
                        String str = this.body;
                        boolean zA1S2 = AnonymousClass001.A1S(str);
                        String str2 = h5c.body;
                        if (GTE.A0D(str, str2, zA1S2, AnonymousClass001.A1S(str2))) {
                            Long l = this.stickerId;
                            boolean zA1S3 = AnonymousClass001.A1S(l);
                            Long l2 = h5c.stickerId;
                            if (GTE.A0B(l, l2, zA1S3, AnonymousClass001.A1S(l2))) {
                                List list = this.attachments;
                                boolean zA1S4 = AnonymousClass001.A1S(list);
                                List list2 = h5c.attachments;
                                if (GTE.A0E(list, list2, zA1S4, AnonymousClass001.A1S(list2))) {
                                    EnumC182298hz enumC182298hz = this.ttl;
                                    boolean zA1S5 = AnonymousClass001.A1S(enumC182298hz);
                                    EnumC182298hz enumC182298hz2 = h5c.ttl;
                                    if (GTE.A06(enumC182298hz, enumC182298hz2, zA1S5, AnonymousClass001.A1S(enumC182298hz2))) {
                                        Map map = this.data;
                                        boolean zA1S6 = AnonymousClass001.A1S(map);
                                        Map map2 = h5c.data;
                                        if (GTE.A0F(map, map2, zA1S6, AnonymousClass001.A1S(map2))) {
                                            Long l3 = this.irisSeqId;
                                            boolean zA1S7 = AnonymousClass001.A1S(l3);
                                            Long l4 = h5c.irisSeqId;
                                            if (GTE.A0B(l3, l4, zA1S7, AnonymousClass001.A1S(l4))) {
                                                Long l5 = this.tqSeqId;
                                                boolean zA1S8 = AnonymousClass001.A1S(l5);
                                                Long l6 = h5c.tqSeqId;
                                                if (GTE.A0B(l5, l6, zA1S8, AnonymousClass001.A1S(l6))) {
                                                    C35823H3n c35823H3n = this.genericDataMap;
                                                    boolean zA1S9 = AnonymousClass001.A1S(c35823H3n);
                                                    C35823H3n c35823H3n2 = h5c.genericDataMap;
                                                    if (GTE.A05(c35823H3n, c35823H3n2, zA1S9, AnonymousClass001.A1S(c35823H3n2))) {
                                                        String str3 = this.replyToMessageId;
                                                        boolean zA1S10 = AnonymousClass001.A1S(str3);
                                                        String str4 = h5c.replyToMessageId;
                                                        if (GTE.A0D(str3, str4, zA1S10, AnonymousClass001.A1S(str4))) {
                                                            H2L h2l = this.messageReply;
                                                            boolean zA1S11 = AnonymousClass001.A1S(h2l);
                                                            H2L h2l2 = h5c.messageReply;
                                                            if (GTE.A05(h2l, h2l2, zA1S11, AnonymousClass001.A1S(h2l2))) {
                                                                Map map3 = this.requestContext;
                                                                boolean zA1S12 = AnonymousClass001.A1S(map3);
                                                                Map map4 = h5c.requestContext;
                                                                if (GTE.A0G(map3, map4, zA1S12, AnonymousClass001.A1S(map4))) {
                                                                    Integer num = this.randomNonce;
                                                                    boolean zA1S13 = AnonymousClass001.A1S(num);
                                                                    Integer num2 = h5c.randomNonce;
                                                                    if (GTE.A0A(num, num2, zA1S13, AnonymousClass001.A1S(num2))) {
                                                                        List list3 = this.participants;
                                                                        boolean zA1S14 = AnonymousClass001.A1S(list3);
                                                                        List list4 = h5c.participants;
                                                                        if (GTE.A0E(list3, list4, zA1S14, AnonymousClass001.A1S(list4))) {
                                                                            List list5 = this.irisTags;
                                                                            boolean zA1S15 = AnonymousClass001.A1S(list5);
                                                                            List list6 = h5c.irisTags;
                                                                            if (GTE.A0E(list5, list6, zA1S15, AnonymousClass001.A1S(list6))) {
                                                                                List list7 = this.metaTags;
                                                                                boolean zA1S16 = AnonymousClass001.A1S(list7);
                                                                                List list8 = h5c.metaTags;
                                                                                if (!GTE.A0E(list7, list8, zA1S16, AnonymousClass001.A1S(list8))) {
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
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.deepHashCode(new Object[]{this.messageMetadata, this.body, this.stickerId, this.attachments, this.ttl, this.data, this.irisSeqId, this.tqSeqId, this.genericDataMap, this.replyToMessageId, this.messageReply, this.requestContext, this.randomNonce, this.participants, this.irisTags, this.metaTags});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
