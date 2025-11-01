package p000X;

import java.io.Serializable;
import java.util.Arrays;

/* renamed from: X.H2x, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35807H2x implements InterfaceC36431HSl, Serializable, Cloneable {
    public Integer errNo;
    public String errStr;
    public String fbTraceMeta;
    public Boolean isRetryable;
    public Boolean isSICheckInMqttFailed;
    public Long offlineThreadingId;
    public Boolean sendSucceeded;
    public static final C58942lE A05 = ECF.A0z("offlineThreadingId", (byte) 10, 1);
    public static final C58942lE A06 = new C58942lE("sendSucceeded", (byte) 2, 2);
    public static final C58942lE A00 = ECF.A0z("errNo", (byte) 8, 3);
    public static final C58942lE A01 = ECF.A0z("errStr", (byte) 11, 4);
    public static final C58942lE A03 = ECH.A0Y("isRetryable", (byte) 2);
    public static final C58942lE A02 = ECH.A0Z("fbTraceMeta", (byte) 11);
    public static final C58942lE A04 = ECH.A0a("isSICheckInMqttFailed", (byte) 2);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.offlineThreadingId != null) {
            abstractC30253EFc.A0y(A05);
            C18Q.A0T(abstractC30253EFc, this.offlineThreadingId);
        }
        if (this.sendSucceeded != null) {
            abstractC30253EFc.A0y(A06);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.sendSucceeded);
        }
        if (this.errNo != null) {
            abstractC30253EFc.A0y(A00);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.errNo);
        }
        if (this.errStr != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.errStr);
        }
        if (this.isRetryable != null) {
            abstractC30253EFc.A0y(A03);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.isRetryable);
        }
        if (this.fbTraceMeta != null) {
            abstractC30253EFc.A0y(A02);
            abstractC30253EFc.A12(this.fbTraceMeta);
        }
        if (this.isSICheckInMqttFailed != null) {
            abstractC30253EFc.A0y(A04);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.isSICheckInMqttFailed);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35807H2x) {
                    C35807H2x c35807H2x = (C35807H2x) obj;
                    Long l = this.offlineThreadingId;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = c35807H2x.offlineThreadingId;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        Boolean bool = this.sendSucceeded;
                        boolean zA1S2 = AnonymousClass001.A1S(bool);
                        Boolean bool2 = c35807H2x.sendSucceeded;
                        if (GTE.A07(bool, bool2, zA1S2, AnonymousClass001.A1S(bool2))) {
                            Integer num = this.errNo;
                            boolean zA1S3 = AnonymousClass001.A1S(num);
                            Integer num2 = c35807H2x.errNo;
                            if (GTE.A0A(num, num2, zA1S3, AnonymousClass001.A1S(num2))) {
                                String str = this.errStr;
                                boolean zA1S4 = AnonymousClass001.A1S(str);
                                String str2 = c35807H2x.errStr;
                                if (GTE.A0D(str, str2, zA1S4, AnonymousClass001.A1S(str2))) {
                                    Boolean bool3 = this.isRetryable;
                                    boolean zA1S5 = AnonymousClass001.A1S(bool3);
                                    Boolean bool4 = c35807H2x.isRetryable;
                                    if (GTE.A07(bool3, bool4, zA1S5, AnonymousClass001.A1S(bool4))) {
                                        String str3 = this.fbTraceMeta;
                                        boolean zA1S6 = AnonymousClass001.A1S(str3);
                                        String str4 = c35807H2x.fbTraceMeta;
                                        if (GTE.A0D(str3, str4, zA1S6, AnonymousClass001.A1S(str4))) {
                                            Boolean bool5 = this.isSICheckInMqttFailed;
                                            boolean zA1S7 = AnonymousClass001.A1S(bool5);
                                            Boolean bool6 = c35807H2x.isSICheckInMqttFailed;
                                            if (!GTE.A07(bool5, bool6, zA1S7, AnonymousClass001.A1S(bool6))) {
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
        return Arrays.deepHashCode(new Object[]{this.offlineThreadingId, this.sendSucceeded, this.errNo, this.errStr, this.isRetryable, this.fbTraceMeta, this.isSICheckInMqttFailed});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
