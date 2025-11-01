package p000X;

import java.io.Serializable;
import java.util.Arrays;

/* renamed from: X.5GE, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5GE implements InterfaceC36431HSl, Serializable, Cloneable {
    public final Long allCapabilities;
    public final Long alohaProxyUserId;
    public final Short detailedClientPresence;
    public final Long lastActiveTimeSec;
    public final C5GD state;
    public final Long uid;
    public final Long voipCapabilities;
    public static final C58942lE A05 = new C58942lE("uid", (byte) 10, 1);
    public static final C58942lE A04 = new C58942lE("state", (byte) 8, 2);
    public static final C58942lE A03 = new C58942lE("lastActiveTimeSec", (byte) 10, 3);
    public static final C58942lE A02 = new C58942lE("detailedClientPresence", (byte) 6, 4);
    public static final C58942lE A06 = new C58942lE("voipCapabilities", (byte) 10, 5);
    public static final C58942lE A00 = new C58942lE("allCapabilities", (byte) 10, 6);
    public static final C58942lE A01 = new C58942lE("alohaProxyUserId", (byte) 10, 7);

    public C5GE(C5GD c5gd, Long l, Long l2, Long l3, Long l4, Long l5, Short sh) {
        this.uid = l;
        this.state = c5gd;
        this.lastActiveTimeSec = l2;
        this.detailedClientPresence = sh;
        this.voipCapabilities = l3;
        this.allCapabilities = l4;
        this.alohaProxyUserId = l5;
    }

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.uid != null) {
            abstractC30253EFc.A0y(A05);
            C18Q.A0T(abstractC30253EFc, this.uid);
        }
        if (this.state != null) {
            abstractC30253EFc.A0y(A04);
            C5GD c5gd = this.state;
            abstractC30253EFc.A0w(c5gd == null ? 0 : c5gd.value);
        }
        if (this.lastActiveTimeSec != null) {
            abstractC30253EFc.A0y(A03);
            C18Q.A0T(abstractC30253EFc, this.lastActiveTimeSec);
        }
        if (this.detailedClientPresence != null) {
            abstractC30253EFc.A0y(A02);
            abstractC30253EFc.A13(this.detailedClientPresence.shortValue());
        }
        if (this.voipCapabilities != null) {
            abstractC30253EFc.A0y(A06);
            C18Q.A0T(abstractC30253EFc, this.voipCapabilities);
        }
        if (this.allCapabilities != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.allCapabilities);
        }
        if (this.alohaProxyUserId != null) {
            abstractC30253EFc.A0y(A01);
            C18Q.A0T(abstractC30253EFc, this.alohaProxyUserId);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C5GE) {
                    C5GE c5ge = (C5GE) obj;
                    Long l = this.uid;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = c5ge.uid;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        C5GD c5gd = this.state;
                        boolean zA1S2 = AnonymousClass001.A1S(c5gd);
                        C5GD c5gd2 = c5ge.state;
                        if (GTE.A06(c5gd, c5gd2, zA1S2, AnonymousClass001.A1S(c5gd2))) {
                            Long l3 = this.lastActiveTimeSec;
                            boolean zA1S3 = AnonymousClass001.A1S(l3);
                            Long l4 = c5ge.lastActiveTimeSec;
                            if (GTE.A0B(l3, l4, zA1S3, AnonymousClass001.A1S(l4))) {
                                Short sh = this.detailedClientPresence;
                                boolean zA1S4 = AnonymousClass001.A1S(sh);
                                Short sh2 = c5ge.detailedClientPresence;
                                if (!(AnonymousClass001.A1S(sh2) ^ zA1S4)) {
                                    if (zA1S4) {
                                        if (sh == null) {
                                            if (sh2 == null) {
                                            }
                                        } else if (!sh.equals(sh2)) {
                                            return false;
                                        }
                                    }
                                    Long l5 = this.voipCapabilities;
                                    boolean zA1S5 = AnonymousClass001.A1S(l5);
                                    Long l6 = c5ge.voipCapabilities;
                                    if (GTE.A0B(l5, l6, zA1S5, AnonymousClass001.A1S(l6))) {
                                        Long l7 = this.allCapabilities;
                                        boolean zA1S6 = AnonymousClass001.A1S(l7);
                                        Long l8 = c5ge.allCapabilities;
                                        if (GTE.A0B(l7, l8, zA1S6, AnonymousClass001.A1S(l8))) {
                                            Long l9 = this.alohaProxyUserId;
                                            boolean zA1S7 = AnonymousClass001.A1S(l9);
                                            Long l10 = c5ge.alohaProxyUserId;
                                            if (!GTE.A0B(l9, l10, zA1S7, AnonymousClass001.A1S(l10))) {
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
        return Arrays.deepHashCode(new Object[]{this.uid, this.state, this.lastActiveTimeSec, this.detailedClientPresence, this.voipCapabilities, this.allCapabilities, this.alohaProxyUserId});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
