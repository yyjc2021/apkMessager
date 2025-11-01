package p000X;

import com.facebook.common.dextricks.DalvikInternals;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.io.Serializable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.H4t, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35855H4t implements InterfaceC36431HSl, Serializable, Cloneable {
    public FPF fanoutPolicy;
    public String firstName;
    public String fullName;
    public FP1 groupJoinStatus;
    public EnumC32573FPx initialFolder;
    public C56612SLn initialFolderId;
    public Boolean isMessengerUser;
    public Map profPicURIMap;
    public Long userFbId;
    public static final C58942lE A08 = ECF.A0z("userFbId", (byte) 10, 1);
    public static final C58942lE A01 = ECF.A0z("firstName", (byte) 11, 2);
    public static final C58942lE A02 = ECK.A0w("fullName", (byte) 11);
    public static final C58942lE A06 = ECH.A0X("isMessengerUser", (byte) 2);
    public static final C58942lE A07 = ECF.A0z("profPicURIMap", DalvikInternals.IOPRIO_CLASS_SHIFT, 5);
    public static final C58942lE A03 = ECF.A0z("groupJoinStatus", (byte) 8, 6);
    public static final C58942lE A04 = ECF.A0z("initialFolder", (byte) 8, 1000);
    public static final C58942lE A00 = ECF.A0z("fanoutPolicy", (byte) 8, 1001);
    public static final C58942lE A05 = ECF.A0z("initialFolderId", (byte) 12, 1002);

    public static C35855H4t A00(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0o();
        C56612SLn c56612SLnA05 = null;
        Long lA0C = null;
        String strA0l = null;
        String strA0l2 = null;
        Boolean boolA09 = null;
        HashMap mapA1H = null;
        FP1 fp1 = null;
        EnumC32573FPx enumC32573FPxA00 = null;
        FPF fpf = null;
        while (true) {
            C58942lE c58942lEA0h = abstractC30253EFc.A0h();
            byte b = c58942lEA0h.A00;
            if (b == 0) {
                abstractC30253EFc.A0p();
                C35855H4t c35855H4t = new C35855H4t();
                c35855H4t.userFbId = lA0C;
                c35855H4t.firstName = strA0l;
                c35855H4t.fullName = strA0l2;
                c35855H4t.isMessengerUser = boolA09;
                c35855H4t.profPicURIMap = mapA1H;
                c35855H4t.groupJoinStatus = fp1;
                c35855H4t.initialFolder = enumC32573FPxA00;
                c35855H4t.fanoutPolicy = fpf;
                c35855H4t.initialFolderId = c56612SLnA05;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c35855H4t;
            }
            short s = c58942lEA0h.A03;
            switch (s) {
                case 1:
                    if (b == 10) {
                        lA0C = AbstractC30253EFc.A0C(abstractC30253EFc);
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                case 2:
                    if (b == 11) {
                        strA0l = abstractC30253EFc.A0l();
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                case 3:
                    if (b == 11) {
                        strA0l2 = abstractC30253EFc.A0l();
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                case 4:
                    if (b == 2) {
                        boolA09 = AbstractC30253EFc.A09(abstractC30253EFc);
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                case 5:
                    if (b == 13) {
                        int iA06 = AbstractC30253EFc.A06(abstractC30253EFc);
                        mapA1H = ECK.A1H(iA06 * 2);
                        if (iA06 < 0) {
                            AbstractC30253EFc.A0E();
                            throw C0RU.createAndThrow();
                        }
                        for (int i = 0; i < iA06; i++) {
                            AbstractC30253EFc.A0N(abstractC30253EFc, mapA1H);
                        }
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                case 6:
                    if (b == 8) {
                        int iA0f = abstractC30253EFc.A0f();
                        fp1 = iA0f != 0 ? iA0f != 1 ? null : FP1.PENDING : FP1.MEMBER;
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                default:
                    switch (s) {
                        case SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE /* 1000 */:
                            if (b == 8) {
                                enumC32573FPxA00 = EnumC32573FPx.A00(abstractC30253EFc.A0f());
                                break;
                            } else {
                                TIF.A00(abstractC30253EFc, b);
                                break;
                            }
                        case 1001:
                            if (b == 8) {
                                int iA0f2 = abstractC30253EFc.A0f();
                                if (iA0f2 != 1) {
                                    if (iA0f2 != 2) {
                                        fpf = null;
                                        break;
                                    } else {
                                        fpf = FPF.NO_FANOUT;
                                        break;
                                    }
                                } else {
                                    fpf = FPF.IRIS_MESSAGE_QUEUE;
                                    break;
                                }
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
                        default:
                            TIF.A00(abstractC30253EFc, b);
                            break;
                    }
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
        if (this.userFbId != null) {
            abstractC30253EFc.A0y(A08);
            C18Q.A0T(abstractC30253EFc, this.userFbId);
        }
        if (this.firstName != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.firstName);
        }
        if (this.fullName != null) {
            abstractC30253EFc.A0y(A02);
            abstractC30253EFc.A12(this.fullName);
        }
        if (this.isMessengerUser != null) {
            abstractC30253EFc.A0y(A06);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.isMessengerUser);
        }
        if (this.profPicURIMap != null) {
            abstractC30253EFc.A0y(A07);
            AbstractC30253EFc.A0a(abstractC30253EFc, this.profPicURIMap);
            Iterator itA12 = AnonymousClass001.A12(this.profPicURIMap);
            while (itA12.hasNext()) {
                AbstractC30253EFc.A0T(abstractC30253EFc, itA12);
            }
        }
        if (this.groupJoinStatus != null) {
            abstractC30253EFc.A0y(A03);
            FP1 fp1 = this.groupJoinStatus;
            abstractC30253EFc.A0w(fp1 == null ? 0 : fp1.value);
        }
        if (this.initialFolder != null) {
            abstractC30253EFc.A0y(A04);
            EnumC32573FPx enumC32573FPx = this.initialFolder;
            abstractC30253EFc.A0w(enumC32573FPx == null ? 0 : enumC32573FPx.value);
        }
        if (this.fanoutPolicy != null) {
            abstractC30253EFc.A0y(A00);
            FPF fpf = this.fanoutPolicy;
            abstractC30253EFc.A0w(fpf != null ? fpf.value : 0);
        }
        if (this.initialFolderId != null) {
            abstractC30253EFc.A0y(A05);
            this.initialFolderId.DM3(abstractC30253EFc);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35855H4t) {
                    C35855H4t c35855H4t = (C35855H4t) obj;
                    Long l = this.userFbId;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = c35855H4t.userFbId;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        String str = this.firstName;
                        boolean zA1S2 = AnonymousClass001.A1S(str);
                        String str2 = c35855H4t.firstName;
                        if (GTE.A0D(str, str2, zA1S2, AnonymousClass001.A1S(str2))) {
                            String str3 = this.fullName;
                            boolean zA1S3 = AnonymousClass001.A1S(str3);
                            String str4 = c35855H4t.fullName;
                            if (GTE.A0D(str3, str4, zA1S3, AnonymousClass001.A1S(str4))) {
                                Boolean bool = this.isMessengerUser;
                                boolean zA1S4 = AnonymousClass001.A1S(bool);
                                Boolean bool2 = c35855H4t.isMessengerUser;
                                if (GTE.A07(bool, bool2, zA1S4, AnonymousClass001.A1S(bool2))) {
                                    Map map = this.profPicURIMap;
                                    boolean zA1S5 = AnonymousClass001.A1S(map);
                                    Map map2 = c35855H4t.profPicURIMap;
                                    if (GTE.A0F(map, map2, zA1S5, AnonymousClass001.A1S(map2))) {
                                        FP1 fp1 = this.groupJoinStatus;
                                        boolean zA1S6 = AnonymousClass001.A1S(fp1);
                                        FP1 fp12 = c35855H4t.groupJoinStatus;
                                        if (GTE.A06(fp1, fp12, zA1S6, AnonymousClass001.A1S(fp12))) {
                                            EnumC32573FPx enumC32573FPx = this.initialFolder;
                                            boolean zA1S7 = AnonymousClass001.A1S(enumC32573FPx);
                                            EnumC32573FPx enumC32573FPx2 = c35855H4t.initialFolder;
                                            if (GTE.A06(enumC32573FPx, enumC32573FPx2, zA1S7, AnonymousClass001.A1S(enumC32573FPx2))) {
                                                FPF fpf = this.fanoutPolicy;
                                                boolean zA1S8 = AnonymousClass001.A1S(fpf);
                                                FPF fpf2 = c35855H4t.fanoutPolicy;
                                                if (GTE.A06(fpf, fpf2, zA1S8, AnonymousClass001.A1S(fpf2))) {
                                                    C56612SLn c56612SLn = this.initialFolderId;
                                                    boolean zA1S9 = AnonymousClass001.A1S(c56612SLn);
                                                    C56612SLn c56612SLn2 = c35855H4t.initialFolderId;
                                                    if (!GTE.A05(c56612SLn, c56612SLn2, zA1S9, AnonymousClass001.A1S(c56612SLn2))) {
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
        return Arrays.deepHashCode(new Object[]{this.userFbId, this.firstName, this.fullName, this.isMessengerUser, this.profPicURIMap, this.groupJoinStatus, this.initialFolder, this.fanoutPolicy, this.initialFolderId});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
