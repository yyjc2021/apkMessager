package p000X;

import java.io.Serializable;
import java.util.Arrays;

/* renamed from: X.H2j, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35793H2j implements InterfaceC36431HSl, Serializable, Cloneable {
    public Boolean bannerEnabled;
    public String bannerSubtitle;
    public String bannerTitle;
    public Long groupID;
    public Long programID;
    public C35827H3r threadKey;
    public static final C58942lE A05 = ECK.A0l();
    public static final C58942lE A02 = ECF.A0z("bannerTitle", (byte) 11, 2);
    public static final C58942lE A01 = ECK.A0w("bannerSubtitle", (byte) 11);
    public static final C58942lE A00 = ECH.A0X("bannerEnabled", (byte) 2);
    public static final C58942lE A04 = ECF.A0z("programID", (byte) 10, 5);
    public static final C58942lE A03 = ECH.A0Z("groupID", (byte) 10);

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
        if (this.bannerTitle != null) {
            abstractC30253EFc.A0y(A02);
            abstractC30253EFc.A12(this.bannerTitle);
        }
        if (this.bannerSubtitle != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.bannerSubtitle);
        }
        if (this.bannerEnabled != null) {
            abstractC30253EFc.A0y(A00);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.bannerEnabled);
        }
        if (this.programID != null) {
            abstractC30253EFc.A0y(A04);
            C18Q.A0T(abstractC30253EFc, this.programID);
        }
        if (this.groupID != null) {
            abstractC30253EFc.A0y(A03);
            C18Q.A0T(abstractC30253EFc, this.groupID);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35793H2j) {
                    C35793H2j c35793H2j = (C35793H2j) obj;
                    C35827H3r c35827H3r = this.threadKey;
                    boolean zA1S = AnonymousClass001.A1S(c35827H3r);
                    C35827H3r c35827H3r2 = c35793H2j.threadKey;
                    if (GTE.A05(c35827H3r, c35827H3r2, zA1S, AnonymousClass001.A1S(c35827H3r2))) {
                        String str = this.bannerTitle;
                        boolean zA1S2 = AnonymousClass001.A1S(str);
                        String str2 = c35793H2j.bannerTitle;
                        if (GTE.A0D(str, str2, zA1S2, AnonymousClass001.A1S(str2))) {
                            String str3 = this.bannerSubtitle;
                            boolean zA1S3 = AnonymousClass001.A1S(str3);
                            String str4 = c35793H2j.bannerSubtitle;
                            if (GTE.A0D(str3, str4, zA1S3, AnonymousClass001.A1S(str4))) {
                                Boolean bool = this.bannerEnabled;
                                boolean zA1S4 = AnonymousClass001.A1S(bool);
                                Boolean bool2 = c35793H2j.bannerEnabled;
                                if (GTE.A07(bool, bool2, zA1S4, AnonymousClass001.A1S(bool2))) {
                                    Long l = this.programID;
                                    boolean zA1S5 = AnonymousClass001.A1S(l);
                                    Long l2 = c35793H2j.programID;
                                    if (GTE.A0B(l, l2, zA1S5, AnonymousClass001.A1S(l2))) {
                                        Long l3 = this.groupID;
                                        boolean zA1S6 = AnonymousClass001.A1S(l3);
                                        Long l4 = c35793H2j.groupID;
                                        if (!GTE.A0B(l3, l4, zA1S6, AnonymousClass001.A1S(l4))) {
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
        return Arrays.deepHashCode(new Object[]{this.threadKey, this.bannerTitle, this.bannerSubtitle, this.bannerEnabled, this.programID, this.groupID});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
