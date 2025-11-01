package p000X;

import com.facebook.common.dextricks.DalvikInternals;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.H2w, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35806H2w implements InterfaceC36431HSl, Serializable, Cloneable {
    public List blockedParticiants;
    public Integer errorCode;
    public String errorMessage;
    public Map extra;
    public Boolean isRetryable;
    public Long threadId;
    public String threadInfo;
    public static final C58942lE A05 = ECF.A0z("threadId", (byte) 10, 1);
    public static final C58942lE A00 = ECF.A0z("blockedParticiants", (byte) 15, 2);
    public static final C58942lE A06 = ECF.A0z("threadInfo", (byte) 11, 3);
    public static final C58942lE A04 = ECH.A0X("isRetryable", (byte) 2);
    public static final C58942lE A01 = ECF.A0z("errorCode", (byte) 8, 5);
    public static final C58942lE A02 = ECH.A0Z("errorMessage", (byte) 11);
    public static final C58942lE A03 = ECF.A0z("extra", DalvikInternals.IOPRIO_CLASS_SHIFT, 99);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.threadId != null) {
            abstractC30253EFc.A0y(A05);
            C18Q.A0T(abstractC30253EFc, this.threadId);
        }
        if (this.blockedParticiants != null) {
            abstractC30253EFc.A0y(A00);
            AbstractC30253EFc.A0X(abstractC30253EFc, this.blockedParticiants);
            Iterator it = this.blockedParticiants.iterator();
            while (it.hasNext()) {
                ((H5H) it.next()).DM3(abstractC30253EFc);
            }
        }
        if (this.threadInfo != null) {
            abstractC30253EFc.A0y(A06);
            abstractC30253EFc.A12(this.threadInfo);
        }
        if (this.isRetryable != null) {
            abstractC30253EFc.A0y(A04);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.isRetryable);
        }
        if (this.errorCode != null) {
            abstractC30253EFc.A0y(A01);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.errorCode);
        }
        if (this.errorMessage != null) {
            abstractC30253EFc.A0y(A02);
            abstractC30253EFc.A12(this.errorMessage);
        }
        if (this.extra != null) {
            abstractC30253EFc.A0y(A03);
            AbstractC30253EFc.A0Z(abstractC30253EFc, this.extra);
            Iterator itA12 = AnonymousClass001.A12(this.extra);
            while (itA12.hasNext()) {
                AbstractC30253EFc.A0P(abstractC30253EFc, itA12);
            }
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35806H2w) {
                    C35806H2w c35806H2w = (C35806H2w) obj;
                    Long l = this.threadId;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = c35806H2w.threadId;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        List list = this.blockedParticiants;
                        boolean zA1S2 = AnonymousClass001.A1S(list);
                        List list2 = c35806H2w.blockedParticiants;
                        if (GTE.A0E(list, list2, zA1S2, AnonymousClass001.A1S(list2))) {
                            String str = this.threadInfo;
                            boolean zA1S3 = AnonymousClass001.A1S(str);
                            String str2 = c35806H2w.threadInfo;
                            if (GTE.A0D(str, str2, zA1S3, AnonymousClass001.A1S(str2))) {
                                Boolean bool = this.isRetryable;
                                boolean zA1S4 = AnonymousClass001.A1S(bool);
                                Boolean bool2 = c35806H2w.isRetryable;
                                if (GTE.A07(bool, bool2, zA1S4, AnonymousClass001.A1S(bool2))) {
                                    Integer num = this.errorCode;
                                    boolean zA1S5 = AnonymousClass001.A1S(num);
                                    Integer num2 = c35806H2w.errorCode;
                                    if (GTE.A0A(num, num2, zA1S5, AnonymousClass001.A1S(num2))) {
                                        String str3 = this.errorMessage;
                                        boolean zA1S6 = AnonymousClass001.A1S(str3);
                                        String str4 = c35806H2w.errorMessage;
                                        if (GTE.A0D(str3, str4, zA1S6, AnonymousClass001.A1S(str4))) {
                                            Map map = this.extra;
                                            boolean zA1S7 = AnonymousClass001.A1S(map);
                                            Map map2 = c35806H2w.extra;
                                            if (!GTE.A0F(map, map2, zA1S7, AnonymousClass001.A1S(map2))) {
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
        return Arrays.deepHashCode(new Object[]{this.threadId, this.blockedParticiants, this.threadInfo, this.isRetryable, this.errorCode, this.errorMessage, this.extra});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
