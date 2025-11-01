package p000X;

import java.io.Serializable;
import java.util.Arrays;

/* renamed from: X.H2p, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35799H2p implements InterfaceC36431HSl, Serializable, Cloneable {
    public Long amount;
    public String currency;
    public Boolean incentive_enabled;
    public Long recipient_id;
    public String recipient_name;
    public Boolean show_mfs_dialog;
    public String type;
    public static final C58942lE A00 = ECF.A0z("amount", (byte) 10, 1);
    public static final C58942lE A01 = ECF.A0z("currency", (byte) 11, 2);
    public static final C58942lE A06 = ECK.A0w("type", (byte) 11);
    public static final C58942lE A03 = ECH.A0X("recipient_id", (byte) 10);
    public static final C58942lE A04 = ECH.A0Y("recipient_name", (byte) 11);
    public static final C58942lE A05 = ECH.A0Z("show_mfs_dialog", (byte) 2);
    public static final C58942lE A02 = ECH.A0a("incentive_enabled", (byte) 2);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.type == null) {
            throw FEj.A01(this, "Required field 'type' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.amount != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.amount);
        }
        if (this.currency != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.currency);
        }
        if (this.type != null) {
            abstractC30253EFc.A0y(A06);
            abstractC30253EFc.A12(this.type);
        }
        if (this.recipient_id != null) {
            abstractC30253EFc.A0y(A03);
            C18Q.A0T(abstractC30253EFc, this.recipient_id);
        }
        if (this.recipient_name != null) {
            abstractC30253EFc.A0y(A04);
            abstractC30253EFc.A12(this.recipient_name);
        }
        if (this.show_mfs_dialog != null) {
            abstractC30253EFc.A0y(A05);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.show_mfs_dialog);
        }
        if (this.incentive_enabled != null) {
            abstractC30253EFc.A0y(A02);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.incentive_enabled);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35799H2p) {
                    C35799H2p c35799H2p = (C35799H2p) obj;
                    Long l = this.amount;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = c35799H2p.amount;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        String str = this.currency;
                        boolean zA1S2 = AnonymousClass001.A1S(str);
                        String str2 = c35799H2p.currency;
                        if (GTE.A0D(str, str2, zA1S2, AnonymousClass001.A1S(str2))) {
                            String str3 = this.type;
                            boolean zA1S3 = AnonymousClass001.A1S(str3);
                            String str4 = c35799H2p.type;
                            if (GTE.A0D(str3, str4, zA1S3, AnonymousClass001.A1S(str4))) {
                                Long l3 = this.recipient_id;
                                boolean zA1S4 = AnonymousClass001.A1S(l3);
                                Long l4 = c35799H2p.recipient_id;
                                if (GTE.A0B(l3, l4, zA1S4, AnonymousClass001.A1S(l4))) {
                                    String str5 = this.recipient_name;
                                    boolean zA1S5 = AnonymousClass001.A1S(str5);
                                    String str6 = c35799H2p.recipient_name;
                                    if (GTE.A0D(str5, str6, zA1S5, AnonymousClass001.A1S(str6))) {
                                        Boolean bool = this.show_mfs_dialog;
                                        boolean zA1S6 = AnonymousClass001.A1S(bool);
                                        Boolean bool2 = c35799H2p.show_mfs_dialog;
                                        if (GTE.A07(bool, bool2, zA1S6, AnonymousClass001.A1S(bool2))) {
                                            Boolean bool3 = this.incentive_enabled;
                                            boolean zA1S7 = AnonymousClass001.A1S(bool3);
                                            Boolean bool4 = c35799H2p.incentive_enabled;
                                            if (!GTE.A07(bool3, bool4, zA1S7, AnonymousClass001.A1S(bool4))) {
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
        return Arrays.deepHashCode(new Object[]{this.amount, this.currency, this.type, this.recipient_id, this.recipient_name, this.show_mfs_dialog, this.incentive_enabled});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
