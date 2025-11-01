package p000X;

import java.io.Serializable;
import java.util.Arrays;

/* renamed from: X.TkN, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59219TkN implements InterfaceC36431HSl, Serializable, Cloneable {
    public Long appIdOverride;
    public String groupPresenceOptions;
    public String hwmEntId;
    public Boolean isLivestreaming;
    public String pushToken;
    public Long secondsSinceUnlock;
    public static final C58942lE A00 = ECF.A0z("appIdOverride", (byte) 10, 1);
    public static final C58942lE A03 = new C58942lE("isLivestreaming", (byte) 2, 2);
    public static final C58942lE A05 = ECK.A0w("secondsSinceUnlock", (byte) 10);
    public static final C58942lE A01 = ECF.A0z("groupPresenceOptions", (byte) 11, 4);
    public static final C58942lE A04 = ECH.A0Y("pushToken", (byte) 11);
    public static final C58942lE A02 = ECH.A0Z("hwmEntId", (byte) 11);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.appIdOverride != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.appIdOverride);
        }
        if (this.isLivestreaming != null) {
            abstractC30253EFc.A0y(A03);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.isLivestreaming);
        }
        if (this.secondsSinceUnlock != null) {
            abstractC30253EFc.A0y(A05);
            C18Q.A0T(abstractC30253EFc, this.secondsSinceUnlock);
        }
        if (this.groupPresenceOptions != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.groupPresenceOptions);
        }
        if (this.pushToken != null) {
            abstractC30253EFc.A0y(A04);
            abstractC30253EFc.A12(this.pushToken);
        }
        if (this.hwmEntId != null) {
            abstractC30253EFc.A0y(A02);
            abstractC30253EFc.A12(this.hwmEntId);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C59219TkN) {
                    C59219TkN c59219TkN = (C59219TkN) obj;
                    Long l = this.appIdOverride;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = c59219TkN.appIdOverride;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        Boolean bool = this.isLivestreaming;
                        boolean zA1S2 = AnonymousClass001.A1S(bool);
                        Boolean bool2 = c59219TkN.isLivestreaming;
                        if (GTE.A07(bool, bool2, zA1S2, AnonymousClass001.A1S(bool2))) {
                            Long l3 = this.secondsSinceUnlock;
                            boolean zA1S3 = AnonymousClass001.A1S(l3);
                            Long l4 = c59219TkN.secondsSinceUnlock;
                            if (GTE.A0B(l3, l4, zA1S3, AnonymousClass001.A1S(l4))) {
                                String str = this.groupPresenceOptions;
                                boolean zA1S4 = AnonymousClass001.A1S(str);
                                String str2 = c59219TkN.groupPresenceOptions;
                                if (GTE.A0D(str, str2, zA1S4, AnonymousClass001.A1S(str2))) {
                                    String str3 = this.pushToken;
                                    boolean zA1S5 = AnonymousClass001.A1S(str3);
                                    String str4 = c59219TkN.pushToken;
                                    if (GTE.A0D(str3, str4, zA1S5, AnonymousClass001.A1S(str4))) {
                                        String str5 = this.hwmEntId;
                                        boolean zA1S6 = AnonymousClass001.A1S(str5);
                                        String str6 = c59219TkN.hwmEntId;
                                        if (!GTE.A0D(str5, str6, zA1S6, AnonymousClass001.A1S(str6))) {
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
        return Arrays.deepHashCode(new Object[]{this.appIdOverride, this.isLivestreaming, this.secondsSinceUnlock, this.groupPresenceOptions, this.pushToken, this.hwmEntId});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
