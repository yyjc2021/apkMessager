package p000X;

import com.facebook.profilo.provider.qpl.QplEventsProvider;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class H5E implements InterfaceC36431HSl, Serializable, Cloneable {
    public Long actorFbId;
    public String adminText;
    public C35829H3t cid;
    public C35823H3n data;
    public C56612SLn folderId;
    public C35828H3s igItemIdBlob;
    public String messageId;
    public Integer microseconds;
    public C35823H3n nonPersistedData;
    public Long offlineThreadingId;
    public Boolean shouldBuzzDevice;
    public Boolean skipBumpThread;
    public Boolean skipSnippetUpdate;
    public String snippet;
    public List tags;
    public C35827H3r threadKey;
    public EnumC32552FPc threadReadStateEffect;
    public Long timestamp;
    public String unsendType;
    public static final C58942lE A0F = ECF.A0z("threadKey", (byte) 12, 1);
    public static final C58942lE A06 = ECF.A0z("messageId", (byte) 11, 2);
    public static final C58942lE A09 = ECF.A0z("offlineThreadingId", (byte) 10, 3);
    public static final C58942lE A00 = ECH.A0X("actorFbId", (byte) 10);
    public static final C58942lE A0H = ECH.A0Y("timestamp", (byte) 10);
    public static final C58942lE A0A = ECH.A0Z("shouldBuzzDevice", (byte) 2);
    public static final C58942lE A01 = ECH.A0a("adminText", (byte) 11);
    public static final C58942lE A0E = ECF.A0z(QplEventsProvider.TAG_IDENTIFIER, (byte) 15, 8);
    public static final C58942lE A0G = ECH.A0b("threadReadStateEffect", (byte) 8);
    public static final C58942lE A0B = ECF.A0z("skipBumpThread", (byte) 2, 10);
    public static final C58942lE A0C = ECF.A0z("skipSnippetUpdate", (byte) 2, 11);
    public static final C58942lE A0I = ECF.A0z("unsendType", (byte) 11, 12);
    public static final C58942lE A0D = ECH.A0c("snippet", (byte) 11);
    public static final C58942lE A07 = ECK.A0y("microseconds", (byte) 8);
    public static final C58942lE A05 = ECK.A0z("igItemIdBlob", (byte) 12);
    public static final C58942lE A02 = ECK.A10("cid", (byte) 12);
    public static final C58942lE A03 = ECF.A0z("data", (byte) 12, 1001);
    public static final C58942lE A04 = ECF.A0z("folderId", (byte) 12, 1002);
    public static final C58942lE A08 = ECF.A0z("nonPersistedData", (byte) 12, 1003);

    public static H5E A00(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0o();
        C35823H3n c35823H3nA00 = null;
        C35827H3r c35827H3rA00 = null;
        String strA0l = null;
        Long lA0C = null;
        Long lA0C2 = null;
        Long lA0C3 = null;
        Boolean boolA09 = null;
        String strA0l2 = null;
        ArrayList arrayList = null;
        EnumC32552FPc enumC32552FPc = null;
        Boolean boolA092 = null;
        Boolean boolA093 = null;
        String strA0l3 = null;
        String strA0l4 = null;
        Integer numA0B = null;
        C35828H3s c35828H3sA00 = null;
        C35829H3t c35829H3tA00 = null;
        C35823H3n c35823H3nA002 = null;
        C56612SLn c56612SLnA05 = null;
        while (true) {
            C58942lE c58942lEA0h = abstractC30253EFc.A0h();
            byte b = c58942lEA0h.A00;
            if (b == 0) {
                abstractC30253EFc.A0p();
                H5E h5e = new H5E();
                h5e.threadKey = c35827H3rA00;
                h5e.messageId = strA0l;
                h5e.offlineThreadingId = lA0C;
                h5e.actorFbId = lA0C2;
                h5e.timestamp = lA0C3;
                h5e.shouldBuzzDevice = boolA09;
                h5e.adminText = strA0l2;
                h5e.tags = arrayList;
                h5e.threadReadStateEffect = enumC32552FPc;
                h5e.skipBumpThread = boolA092;
                h5e.skipSnippetUpdate = boolA093;
                h5e.unsendType = strA0l3;
                h5e.snippet = strA0l4;
                h5e.microseconds = numA0B;
                h5e.igItemIdBlob = c35828H3sA00;
                h5e.cid = c35829H3tA00;
                h5e.data = c35823H3nA002;
                h5e.folderId = c56612SLnA05;
                h5e.nonPersistedData = c35823H3nA00;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return h5e;
            }
            short s = c58942lEA0h.A03;
            if (s != 16) {
                if (s != 17) {
                    switch (s) {
                        case 1:
                            if (b == 12) {
                                c35827H3rA00 = C35827H3r.A00(abstractC30253EFc);
                                break;
                            } else {
                                TIF.A00(abstractC30253EFc, b);
                                break;
                            }
                        case 2:
                            if (b == 11) {
                                strA0l = abstractC30253EFc.A0l();
                                break;
                            } else {
                                TIF.A00(abstractC30253EFc, b);
                                break;
                            }
                        case 3:
                            if (b == 10) {
                                lA0C = AbstractC30253EFc.A0C(abstractC30253EFc);
                                break;
                            } else {
                                TIF.A00(abstractC30253EFc, b);
                                break;
                            }
                        case 4:
                            if (b == 10) {
                                lA0C2 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                break;
                            } else {
                                TIF.A00(abstractC30253EFc, b);
                                break;
                            }
                        case 5:
                            if (b == 10) {
                                lA0C3 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                break;
                            } else {
                                TIF.A00(abstractC30253EFc, b);
                                break;
                            }
                        case 6:
                            if (b == 2) {
                                boolA09 = AbstractC30253EFc.A09(abstractC30253EFc);
                                break;
                            } else {
                                TIF.A00(abstractC30253EFc, b);
                                break;
                            }
                        case 7:
                            if (b == 11) {
                                strA0l2 = abstractC30253EFc.A0l();
                                break;
                            } else {
                                TIF.A00(abstractC30253EFc, b);
                                break;
                            }
                        case 8:
                            if (b != 15) {
                                TIF.A00(abstractC30253EFc, b);
                                break;
                            } else {
                                int i = abstractC30253EFc.A0i().A01;
                                arrayList = new ArrayList(Math.max(0, i));
                                if (i < 0) {
                                    AbstractC30253EFc.A0D();
                                    throw C0RU.createAndThrow();
                                }
                                for (int i2 = 0; i2 < i; i2++) {
                                    AbstractC30253EFc.A0L(abstractC30253EFc, arrayList);
                                }
                                break;
                            }
                        case 9:
                            if (b == 8) {
                                int iA0f = abstractC30253EFc.A0f();
                                if (iA0f != 1) {
                                    if (iA0f != 2) {
                                        if (iA0f != 3) {
                                            enumC32552FPc = null;
                                            break;
                                        } else {
                                            enumC32552FPc = EnumC32552FPc.KEEP_AS_IS;
                                            break;
                                        }
                                    } else {
                                        enumC32552FPc = EnumC32552FPc.MARK_UNREAD;
                                        break;
                                    }
                                } else {
                                    enumC32552FPc = EnumC32552FPc.MARK_READ;
                                    break;
                                }
                            } else {
                                TIF.A00(abstractC30253EFc, b);
                                break;
                            }
                        case 10:
                            if (b == 2) {
                                boolA092 = AbstractC30253EFc.A09(abstractC30253EFc);
                                break;
                            } else {
                                TIF.A00(abstractC30253EFc, b);
                                break;
                            }
                        case 11:
                            if (b == 2) {
                                boolA093 = AbstractC30253EFc.A09(abstractC30253EFc);
                                break;
                            } else {
                                TIF.A00(abstractC30253EFc, b);
                                break;
                            }
                        case 12:
                            if (b == 11) {
                                strA0l3 = abstractC30253EFc.A0l();
                                break;
                            } else {
                                TIF.A00(abstractC30253EFc, b);
                                break;
                            }
                        case 13:
                            if (b == 11) {
                                strA0l4 = abstractC30253EFc.A0l();
                                break;
                            } else {
                                TIF.A00(abstractC30253EFc, b);
                                break;
                            }
                        case 14:
                            if (b == 8) {
                                numA0B = AbstractC30253EFc.A0B(abstractC30253EFc);
                                break;
                            } else {
                                TIF.A00(abstractC30253EFc, b);
                                break;
                            }
                        default:
                            switch (s) {
                                case 1001:
                                    if (b == 12) {
                                        c35823H3nA002 = C35823H3n.A00(abstractC30253EFc);
                                        break;
                                    } else {
                                        TIF.A00(abstractC30253EFc, b);
                                        break;
                                    }
                                case 1002:
                                    if (b == 12) {
                                        c56612SLnA05 = H08.A05(abstractC30253EFc);
                                        break;
                                    } else {
                                        TIF.A00(abstractC30253EFc, b);
                                        break;
                                    }
                                case 1003:
                                    if (b == 12) {
                                        c35823H3nA00 = C35823H3n.A00(abstractC30253EFc);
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
                } else if (b == 12) {
                    c35829H3tA00 = C35829H3t.A00(abstractC30253EFc);
                } else {
                    TIF.A00(abstractC30253EFc, b);
                }
            } else if (b == 12) {
                c35828H3sA00 = C35828H3s.A00(abstractC30253EFc);
            } else {
                TIF.A00(abstractC30253EFc, b);
            }
        }
    }

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.threadKey != null) {
            abstractC30253EFc.A0y(A0F);
            this.threadKey.DM3(abstractC30253EFc);
        }
        if (this.messageId != null) {
            abstractC30253EFc.A0y(A06);
            abstractC30253EFc.A12(this.messageId);
        }
        if (this.offlineThreadingId != null) {
            abstractC30253EFc.A0y(A09);
            C18Q.A0T(abstractC30253EFc, this.offlineThreadingId);
        }
        if (this.actorFbId != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.actorFbId);
        }
        if (this.timestamp != null) {
            abstractC30253EFc.A0y(A0H);
            C18Q.A0T(abstractC30253EFc, this.timestamp);
        }
        if (this.shouldBuzzDevice != null) {
            abstractC30253EFc.A0y(A0A);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.shouldBuzzDevice);
        }
        if (this.adminText != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.adminText);
        }
        if (this.tags != null) {
            abstractC30253EFc.A0y(A0E);
            AbstractC30253EFc.A0W(abstractC30253EFc, this.tags);
            Iterator it = this.tags.iterator();
            while (it.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it);
            }
        }
        if (this.threadReadStateEffect != null) {
            abstractC30253EFc.A0y(A0G);
            EnumC32552FPc enumC32552FPc = this.threadReadStateEffect;
            abstractC30253EFc.A0w(enumC32552FPc == null ? 0 : enumC32552FPc.value);
        }
        if (this.skipBumpThread != null) {
            abstractC30253EFc.A0y(A0B);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.skipBumpThread);
        }
        if (this.skipSnippetUpdate != null) {
            abstractC30253EFc.A0y(A0C);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.skipSnippetUpdate);
        }
        if (this.unsendType != null) {
            abstractC30253EFc.A0y(A0I);
            abstractC30253EFc.A12(this.unsendType);
        }
        if (this.snippet != null) {
            abstractC30253EFc.A0y(A0D);
            abstractC30253EFc.A12(this.snippet);
        }
        if (this.microseconds != null) {
            abstractC30253EFc.A0y(A07);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.microseconds);
        }
        if (this.igItemIdBlob != null) {
            abstractC30253EFc.A0y(A05);
            this.igItemIdBlob.DM3(abstractC30253EFc);
        }
        if (this.cid != null) {
            abstractC30253EFc.A0y(A02);
            this.cid.DM3(abstractC30253EFc);
        }
        if (this.data != null) {
            abstractC30253EFc.A0y(A03);
            this.data.DM3(abstractC30253EFc);
        }
        if (this.folderId != null) {
            abstractC30253EFc.A0y(A04);
            this.folderId.DM3(abstractC30253EFc);
        }
        if (this.nonPersistedData != null) {
            abstractC30253EFc.A0y(A08);
            this.nonPersistedData.DM3(abstractC30253EFc);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof H5E) {
                    H5E h5e = (H5E) obj;
                    C35827H3r c35827H3r = this.threadKey;
                    boolean zA1S = AnonymousClass001.A1S(c35827H3r);
                    C35827H3r c35827H3r2 = h5e.threadKey;
                    if (GTE.A05(c35827H3r, c35827H3r2, zA1S, AnonymousClass001.A1S(c35827H3r2))) {
                        String str = this.messageId;
                        boolean zA1S2 = AnonymousClass001.A1S(str);
                        String str2 = h5e.messageId;
                        if (GTE.A0D(str, str2, zA1S2, AnonymousClass001.A1S(str2))) {
                            Long l = this.offlineThreadingId;
                            boolean zA1S3 = AnonymousClass001.A1S(l);
                            Long l2 = h5e.offlineThreadingId;
                            if (GTE.A0B(l, l2, zA1S3, AnonymousClass001.A1S(l2))) {
                                Long l3 = this.actorFbId;
                                boolean zA1S4 = AnonymousClass001.A1S(l3);
                                Long l4 = h5e.actorFbId;
                                if (GTE.A0B(l3, l4, zA1S4, AnonymousClass001.A1S(l4))) {
                                    Long l5 = this.timestamp;
                                    boolean zA1S5 = AnonymousClass001.A1S(l5);
                                    Long l6 = h5e.timestamp;
                                    if (GTE.A0B(l5, l6, zA1S5, AnonymousClass001.A1S(l6))) {
                                        Boolean bool = this.shouldBuzzDevice;
                                        boolean zA1S6 = AnonymousClass001.A1S(bool);
                                        Boolean bool2 = h5e.shouldBuzzDevice;
                                        if (GTE.A07(bool, bool2, zA1S6, AnonymousClass001.A1S(bool2))) {
                                            String str3 = this.adminText;
                                            boolean zA1S7 = AnonymousClass001.A1S(str3);
                                            String str4 = h5e.adminText;
                                            if (GTE.A0D(str3, str4, zA1S7, AnonymousClass001.A1S(str4))) {
                                                List list = this.tags;
                                                boolean zA1S8 = AnonymousClass001.A1S(list);
                                                List list2 = h5e.tags;
                                                if (GTE.A0E(list, list2, zA1S8, AnonymousClass001.A1S(list2))) {
                                                    EnumC32552FPc enumC32552FPc = this.threadReadStateEffect;
                                                    boolean zA1S9 = AnonymousClass001.A1S(enumC32552FPc);
                                                    EnumC32552FPc enumC32552FPc2 = h5e.threadReadStateEffect;
                                                    if (GTE.A06(enumC32552FPc, enumC32552FPc2, zA1S9, AnonymousClass001.A1S(enumC32552FPc2))) {
                                                        Boolean bool3 = this.skipBumpThread;
                                                        boolean zA1S10 = AnonymousClass001.A1S(bool3);
                                                        Boolean bool4 = h5e.skipBumpThread;
                                                        if (GTE.A07(bool3, bool4, zA1S10, AnonymousClass001.A1S(bool4))) {
                                                            Boolean bool5 = this.skipSnippetUpdate;
                                                            boolean zA1S11 = AnonymousClass001.A1S(bool5);
                                                            Boolean bool6 = h5e.skipSnippetUpdate;
                                                            if (GTE.A07(bool5, bool6, zA1S11, AnonymousClass001.A1S(bool6))) {
                                                                String str5 = this.unsendType;
                                                                boolean zA1S12 = AnonymousClass001.A1S(str5);
                                                                String str6 = h5e.unsendType;
                                                                if (GTE.A0D(str5, str6, zA1S12, AnonymousClass001.A1S(str6))) {
                                                                    String str7 = this.snippet;
                                                                    boolean zA1S13 = AnonymousClass001.A1S(str7);
                                                                    String str8 = h5e.snippet;
                                                                    if (GTE.A0D(str7, str8, zA1S13, AnonymousClass001.A1S(str8))) {
                                                                        Integer num = this.microseconds;
                                                                        boolean zA1S14 = AnonymousClass001.A1S(num);
                                                                        Integer num2 = h5e.microseconds;
                                                                        if (GTE.A0A(num, num2, zA1S14, AnonymousClass001.A1S(num2))) {
                                                                            C35828H3s c35828H3s = this.igItemIdBlob;
                                                                            boolean zA1S15 = AnonymousClass001.A1S(c35828H3s);
                                                                            C35828H3s c35828H3s2 = h5e.igItemIdBlob;
                                                                            if (GTE.A05(c35828H3s, c35828H3s2, zA1S15, AnonymousClass001.A1S(c35828H3s2))) {
                                                                                C35829H3t c35829H3t = this.cid;
                                                                                boolean zA1S16 = AnonymousClass001.A1S(c35829H3t);
                                                                                C35829H3t c35829H3t2 = h5e.cid;
                                                                                if (GTE.A05(c35829H3t, c35829H3t2, zA1S16, AnonymousClass001.A1S(c35829H3t2))) {
                                                                                    C35823H3n c35823H3n = this.data;
                                                                                    boolean zA1S17 = AnonymousClass001.A1S(c35823H3n);
                                                                                    C35823H3n c35823H3n2 = h5e.data;
                                                                                    if (GTE.A05(c35823H3n, c35823H3n2, zA1S17, AnonymousClass001.A1S(c35823H3n2))) {
                                                                                        C56612SLn c56612SLn = this.folderId;
                                                                                        boolean zA1S18 = AnonymousClass001.A1S(c56612SLn);
                                                                                        C56612SLn c56612SLn2 = h5e.folderId;
                                                                                        if (GTE.A05(c56612SLn, c56612SLn2, zA1S18, AnonymousClass001.A1S(c56612SLn2))) {
                                                                                            C35823H3n c35823H3n3 = this.nonPersistedData;
                                                                                            boolean zA1S19 = AnonymousClass001.A1S(c35823H3n3);
                                                                                            C35823H3n c35823H3n4 = h5e.nonPersistedData;
                                                                                            if (!GTE.A05(c35823H3n3, c35823H3n4, zA1S19, AnonymousClass001.A1S(c35823H3n4))) {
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
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.deepHashCode(new Object[]{this.threadKey, this.messageId, this.offlineThreadingId, this.actorFbId, this.timestamp, this.shouldBuzzDevice, this.adminText, this.tags, this.threadReadStateEffect, this.skipBumpThread, this.skipSnippetUpdate, this.unsendType, this.snippet, this.microseconds, this.igItemIdBlob, this.cid, this.data, this.folderId, this.nonPersistedData});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
