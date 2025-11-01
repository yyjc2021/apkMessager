package p000X;

import java.io.Serializable;

/* renamed from: X.H2e, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35788H2e implements InterfaceC36431HSl, Serializable, Cloneable {
    public Boolean disableBroadcasting;
    public Boolean hideAppIcon;
    public Boolean hideAttribution;
    public Boolean hideInstallButton;
    public Boolean hideReplyButton;
    public static final C58942lE A02 = ECF.A0z("hideAttribution", (byte) 2, 1);
    public static final C58942lE A03 = new C58942lE("hideInstallButton", (byte) 2, 2);
    public static final C58942lE A04 = ECK.A0w("hideReplyButton", (byte) 2);
    public static final C58942lE A00 = ECH.A0X("disableBroadcasting", (byte) 2);
    public static final C58942lE A01 = ECH.A0Y("hideAppIcon", (byte) 2);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.hideAttribution != null) {
            abstractC30253EFc.A0y(A02);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.hideAttribution);
        }
        if (this.hideInstallButton != null) {
            abstractC30253EFc.A0y(A03);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.hideInstallButton);
        }
        if (this.hideReplyButton != null) {
            abstractC30253EFc.A0y(A04);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.hideReplyButton);
        }
        if (this.disableBroadcasting != null) {
            abstractC30253EFc.A0y(A00);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.disableBroadcasting);
        }
        if (this.hideAppIcon != null) {
            abstractC30253EFc.A0y(A01);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.hideAppIcon);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35788H2e) {
                    C35788H2e c35788H2e = (C35788H2e) obj;
                    Boolean bool = this.hideAttribution;
                    boolean zA1S = AnonymousClass001.A1S(bool);
                    Boolean bool2 = c35788H2e.hideAttribution;
                    if (GTE.A07(bool, bool2, zA1S, AnonymousClass001.A1S(bool2))) {
                        Boolean bool3 = this.hideInstallButton;
                        boolean zA1S2 = AnonymousClass001.A1S(bool3);
                        Boolean bool4 = c35788H2e.hideInstallButton;
                        if (GTE.A07(bool3, bool4, zA1S2, AnonymousClass001.A1S(bool4))) {
                            Boolean bool5 = this.hideReplyButton;
                            boolean zA1S3 = AnonymousClass001.A1S(bool5);
                            Boolean bool6 = c35788H2e.hideReplyButton;
                            if (GTE.A07(bool5, bool6, zA1S3, AnonymousClass001.A1S(bool6))) {
                                Boolean bool7 = this.disableBroadcasting;
                                boolean zA1S4 = AnonymousClass001.A1S(bool7);
                                Boolean bool8 = c35788H2e.disableBroadcasting;
                                if (GTE.A07(bool7, bool8, zA1S4, AnonymousClass001.A1S(bool8))) {
                                    Boolean bool9 = this.hideAppIcon;
                                    boolean zA1S5 = AnonymousClass001.A1S(bool9);
                                    Boolean bool10 = c35788H2e.hideAppIcon;
                                    if (!GTE.A07(bool9, bool10, zA1S5, AnonymousClass001.A1S(bool10))) {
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
        return ECK.A08(this.hideAttribution, this.hideInstallButton, this.hideReplyButton, this.disableBroadcasting, this.hideAppIcon);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
