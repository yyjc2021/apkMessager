package p000X;

import java.io.Serializable;
import java.util.Arrays;

/* renamed from: X.H4h, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35843H4h implements InterfaceC36431HSl, Serializable, Cloneable {
    public String adminTextType;
    public Boolean isAdminText;
    public String snippetText;
    public C35827H3r threadKey;
    public Long timestamp;
    public String timestampMS;
    public static final C58942lE A03 = ECK.A0l();
    public static final C58942lE A02 = ECF.A0z("snippetText", (byte) 11, 2);
    public static final C58942lE A04 = ECF.A0z("timestamp", (byte) 10, 3);
    public static final C58942lE A00 = ECH.A0X("adminTextType", (byte) 11);
    public static final C58942lE A05 = ECH.A0Y("timestampMS", (byte) 11);
    public static final C58942lE A01 = ECH.A0Z("isAdminText", (byte) 2);

    public static void A00(C35843H4h c35843H4h) {
        if (c35843H4h.threadKey == null) {
            throw FEj.A00(c35843H4h);
        }
        if (c35843H4h.snippetText == null) {
            throw FEj.A02(c35843H4h, "Required field 'snippetText' was not present! Struct: ");
        }
        if (c35843H4h.timestamp == null) {
            throw FEj.A02(c35843H4h, "Required field 'timestamp' was not present! Struct: ");
        }
    }

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        A00(this);
        abstractC30253EFc.A0r();
        if (this.threadKey != null) {
            abstractC30253EFc.A0y(A03);
            this.threadKey.DM3(abstractC30253EFc);
        }
        if (this.snippetText != null) {
            abstractC30253EFc.A0y(A02);
            abstractC30253EFc.A12(this.snippetText);
        }
        if (this.timestamp != null) {
            abstractC30253EFc.A0y(A04);
            C18Q.A0T(abstractC30253EFc, this.timestamp);
        }
        if (this.adminTextType != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A12(this.adminTextType);
        }
        if (this.timestampMS != null) {
            abstractC30253EFc.A0y(A05);
            abstractC30253EFc.A12(this.timestampMS);
        }
        if (this.isAdminText != null) {
            abstractC30253EFc.A0y(A01);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.isAdminText);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35843H4h) {
                    C35843H4h c35843H4h = (C35843H4h) obj;
                    C35827H3r c35827H3r = this.threadKey;
                    boolean zA1S = AnonymousClass001.A1S(c35827H3r);
                    C35827H3r c35827H3r2 = c35843H4h.threadKey;
                    if (GTE.A05(c35827H3r, c35827H3r2, zA1S, AnonymousClass001.A1S(c35827H3r2))) {
                        String str = this.snippetText;
                        boolean zA1S2 = AnonymousClass001.A1S(str);
                        String str2 = c35843H4h.snippetText;
                        if (GTE.A0D(str, str2, zA1S2, AnonymousClass001.A1S(str2))) {
                            Long l = this.timestamp;
                            boolean zA1S3 = AnonymousClass001.A1S(l);
                            Long l2 = c35843H4h.timestamp;
                            if (GTE.A0B(l, l2, zA1S3, AnonymousClass001.A1S(l2))) {
                                String str3 = this.adminTextType;
                                boolean zA1S4 = AnonymousClass001.A1S(str3);
                                String str4 = c35843H4h.adminTextType;
                                if (GTE.A0D(str3, str4, zA1S4, AnonymousClass001.A1S(str4))) {
                                    String str5 = this.timestampMS;
                                    boolean zA1S5 = AnonymousClass001.A1S(str5);
                                    String str6 = c35843H4h.timestampMS;
                                    if (GTE.A0D(str5, str6, zA1S5, AnonymousClass001.A1S(str6))) {
                                        Boolean bool = this.isAdminText;
                                        boolean zA1S6 = AnonymousClass001.A1S(bool);
                                        Boolean bool2 = c35843H4h.isAdminText;
                                        if (!GTE.A07(bool, bool2, zA1S6, AnonymousClass001.A1S(bool2))) {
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
        return Arrays.deepHashCode(new Object[]{this.threadKey, this.snippetText, this.timestamp, this.adminTextType, this.timestampMS, this.isAdminText});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
