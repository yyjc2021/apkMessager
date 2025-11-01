package p000X;

import com.facebook.common.dextricks.DalvikInternals;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.H2m, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35796H2m implements InterfaceC36431HSl, Serializable, Cloneable {
    public Long firstSenderID;
    public Map subtitleParams;
    public String subtitleParamsPayload;
    public String subtitleType;
    public Long threadConnectivityStatus;
    public C35827H3r threadKey;
    public static final C58942lE A05 = ECK.A0l();
    public static final C58942lE A04 = ECF.A0z("threadConnectivityStatus", (byte) 10, 2);
    public static final C58942lE A00 = ECK.A0w("firstSenderID", (byte) 10);
    public static final C58942lE A03 = ECF.A0z("subtitleType", (byte) 11, 4);
    public static final C58942lE A02 = ECH.A0Y("subtitleParamsPayload", (byte) 11);
    public static final C58942lE A01 = ECF.A0z("subtitleParams", DalvikInternals.IOPRIO_CLASS_SHIFT, 6);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.threadKey == null) {
            throw FEj.A01(this, "Required field 'threadKey' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.threadKey != null) {
            abstractC30253EFc.A0y(A05);
            this.threadKey.DM3(abstractC30253EFc);
        }
        if (this.threadConnectivityStatus != null) {
            abstractC30253EFc.A0y(A04);
            C18Q.A0T(abstractC30253EFc, this.threadConnectivityStatus);
        }
        if (this.firstSenderID != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.firstSenderID);
        }
        if (this.subtitleType != null) {
            abstractC30253EFc.A0y(A03);
            abstractC30253EFc.A12(this.subtitleType);
        }
        if (this.subtitleParamsPayload != null) {
            abstractC30253EFc.A0y(A02);
            abstractC30253EFc.A12(this.subtitleParamsPayload);
        }
        if (this.subtitleParams != null) {
            abstractC30253EFc.A0y(A01);
            AbstractC30253EFc.A0Z(abstractC30253EFc, this.subtitleParams);
            Iterator itA12 = AnonymousClass001.A12(this.subtitleParams);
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
                if (obj instanceof C35796H2m) {
                    C35796H2m c35796H2m = (C35796H2m) obj;
                    C35827H3r c35827H3r = this.threadKey;
                    boolean zA1S = AnonymousClass001.A1S(c35827H3r);
                    C35827H3r c35827H3r2 = c35796H2m.threadKey;
                    if (GTE.A05(c35827H3r, c35827H3r2, zA1S, AnonymousClass001.A1S(c35827H3r2))) {
                        Long l = this.threadConnectivityStatus;
                        boolean zA1S2 = AnonymousClass001.A1S(l);
                        Long l2 = c35796H2m.threadConnectivityStatus;
                        if (GTE.A0B(l, l2, zA1S2, AnonymousClass001.A1S(l2))) {
                            Long l3 = this.firstSenderID;
                            boolean zA1S3 = AnonymousClass001.A1S(l3);
                            Long l4 = c35796H2m.firstSenderID;
                            if (GTE.A0B(l3, l4, zA1S3, AnonymousClass001.A1S(l4))) {
                                String str = this.subtitleType;
                                boolean zA1S4 = AnonymousClass001.A1S(str);
                                String str2 = c35796H2m.subtitleType;
                                if (GTE.A0D(str, str2, zA1S4, AnonymousClass001.A1S(str2))) {
                                    String str3 = this.subtitleParamsPayload;
                                    boolean zA1S5 = AnonymousClass001.A1S(str3);
                                    String str4 = c35796H2m.subtitleParamsPayload;
                                    if (GTE.A0D(str3, str4, zA1S5, AnonymousClass001.A1S(str4))) {
                                        Map map = this.subtitleParams;
                                        boolean zA1S6 = AnonymousClass001.A1S(map);
                                        Map map2 = c35796H2m.subtitleParams;
                                        if (!GTE.A0F(map, map2, zA1S6, AnonymousClass001.A1S(map2))) {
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
        return Arrays.deepHashCode(new Object[]{this.threadKey, this.threadConnectivityStatus, this.firstSenderID, this.subtitleType, this.subtitleParamsPayload, this.subtitleParams});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
