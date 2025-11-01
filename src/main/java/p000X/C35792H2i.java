package p000X;

import java.io.Serializable;

/* renamed from: X.H2i */
/* loaded from: classes7.dex */
public final class C35792H2i implements InterfaceC36431HSl, Serializable, Cloneable {
    public String appBuildNumber;
    public Long appId;
    public String appVersion;
    public String deviceId;
    public Long userId;
    public static final C58942lE A04 = ECF.A0z("userId", (byte) 10, 1);
    public static final C58942lE A03 = ECF.A0z("deviceId", (byte) 11, 2);
    public static final C58942lE A01 = ECK.A0w("appId", (byte) 10);
    public static final C58942lE A02 = ECH.A0X("appVersion", (byte) 11);
    public static final C58942lE A00 = ECH.A0Y("appBuildNumber", (byte) 11);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.userId != null) {
            abstractC30253EFc.A0y(A04);
            C18Q.A0T(abstractC30253EFc, this.userId);
        }
        if (this.deviceId != null) {
            abstractC30253EFc.A0y(A03);
            abstractC30253EFc.A12(this.deviceId);
        }
        if (this.appId != null) {
            abstractC30253EFc.A0y(A01);
            C18Q.A0T(abstractC30253EFc, this.appId);
        }
        if (this.appVersion != null) {
            abstractC30253EFc.A0y(A02);
            abstractC30253EFc.A12(this.appVersion);
        }
        if (this.appBuildNumber != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A12(this.appBuildNumber);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35792H2i) {
                    C35792H2i c35792H2i = (C35792H2i) obj;
                    Long l = this.userId;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = c35792H2i.userId;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        String str = this.deviceId;
                        boolean zA1S2 = AnonymousClass001.A1S(str);
                        String str2 = c35792H2i.deviceId;
                        if (GTE.A0D(str, str2, zA1S2, AnonymousClass001.A1S(str2))) {
                            Long l3 = this.appId;
                            boolean zA1S3 = AnonymousClass001.A1S(l3);
                            Long l4 = c35792H2i.appId;
                            if (GTE.A0B(l3, l4, zA1S3, AnonymousClass001.A1S(l4))) {
                                String str3 = this.appVersion;
                                boolean zA1S4 = AnonymousClass001.A1S(str3);
                                String str4 = c35792H2i.appVersion;
                                if (GTE.A0D(str3, str4, zA1S4, AnonymousClass001.A1S(str4))) {
                                    String str5 = this.appBuildNumber;
                                    boolean zA1S5 = AnonymousClass001.A1S(str5);
                                    String str6 = c35792H2i.appBuildNumber;
                                    if (!GTE.A0D(str5, str6, zA1S5, AnonymousClass001.A1S(str6))) {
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
        return ECK.A08(this.userId, this.deviceId, this.appId, this.appVersion, this.appBuildNumber);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
