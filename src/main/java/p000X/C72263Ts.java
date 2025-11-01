package p000X;

import java.io.Serializable;
import java.util.Arrays;

/* renamed from: X.3Ts, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C72263Ts implements InterfaceC36431HSl, Serializable, Cloneable {
    public Long allCapabilities;
    public Long alohaProxyUserId;
    public Long correlationId;
    public Long lastActiveTimeSeconds;
    public C39Q presenceStatus;
    public Long userId;
    public Long voipCapability;
    public static final C58942lE A05 = new C58942lE("userId", (byte) 10, 1);
    public static final C58942lE A04 = new C58942lE("presenceStatus", (byte) 8, 2);
    public static final C58942lE A00 = new C58942lE("allCapabilities", (byte) 10, 3);
    public static final C58942lE A03 = new C58942lE("lastActiveTimeSeconds", (byte) 10, 4);
    public static final C58942lE A06 = new C58942lE("voipCapability", (byte) 10, 5);
    public static final C58942lE A01 = new C58942lE("alohaProxyUserId", (byte) 10, 6);
    public static final C58942lE A02 = new C58942lE("correlationId", (byte) 10, 7);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.userId != null) {
            abstractC30253EFc.A0y(A05);
            C18Q.A0T(abstractC30253EFc, this.userId);
        }
        if (this.presenceStatus != null) {
            abstractC30253EFc.A0y(A04);
            C39Q c39q = this.presenceStatus;
            abstractC30253EFc.A0w(c39q == null ? 0 : c39q.value);
        }
        if (this.allCapabilities != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.allCapabilities);
        }
        if (this.lastActiveTimeSeconds != null) {
            abstractC30253EFc.A0y(A03);
            C18Q.A0T(abstractC30253EFc, this.lastActiveTimeSeconds);
        }
        if (this.voipCapability != null) {
            abstractC30253EFc.A0y(A06);
            C18Q.A0T(abstractC30253EFc, this.voipCapability);
        }
        if (this.alohaProxyUserId != null) {
            abstractC30253EFc.A0y(A01);
            C18Q.A0T(abstractC30253EFc, this.alohaProxyUserId);
        }
        if (this.correlationId != null) {
            abstractC30253EFc.A0y(A02);
            C18Q.A0T(abstractC30253EFc, this.correlationId);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C72263Ts) {
                    C72263Ts c72263Ts = (C72263Ts) obj;
                    Long l = this.userId;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = c72263Ts.userId;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        C39Q c39q = this.presenceStatus;
                        boolean zA1S2 = AnonymousClass001.A1S(c39q);
                        C39Q c39q2 = c72263Ts.presenceStatus;
                        if (GTE.A06(c39q, c39q2, zA1S2, AnonymousClass001.A1S(c39q2))) {
                            Long l3 = this.allCapabilities;
                            boolean zA1S3 = AnonymousClass001.A1S(l3);
                            Long l4 = c72263Ts.allCapabilities;
                            if (GTE.A0B(l3, l4, zA1S3, AnonymousClass001.A1S(l4))) {
                                Long l5 = this.lastActiveTimeSeconds;
                                boolean zA1S4 = AnonymousClass001.A1S(l5);
                                Long l6 = c72263Ts.lastActiveTimeSeconds;
                                if (GTE.A0B(l5, l6, zA1S4, AnonymousClass001.A1S(l6))) {
                                    Long l7 = this.voipCapability;
                                    boolean zA1S5 = AnonymousClass001.A1S(l7);
                                    Long l8 = c72263Ts.voipCapability;
                                    if (GTE.A0B(l7, l8, zA1S5, AnonymousClass001.A1S(l8))) {
                                        Long l9 = this.alohaProxyUserId;
                                        boolean zA1S6 = AnonymousClass001.A1S(l9);
                                        Long l10 = c72263Ts.alohaProxyUserId;
                                        if (GTE.A0B(l9, l10, zA1S6, AnonymousClass001.A1S(l10))) {
                                            Long l11 = this.correlationId;
                                            boolean zA1S7 = AnonymousClass001.A1S(l11);
                                            Long l12 = c72263Ts.correlationId;
                                            if (!GTE.A0B(l11, l12, zA1S7, AnonymousClass001.A1S(l12))) {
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
        return Arrays.deepHashCode(new Object[]{this.userId, this.presenceStatus, this.allCapabilities, this.lastActiveTimeSeconds, this.voipCapability, this.alohaProxyUserId, this.correlationId});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
