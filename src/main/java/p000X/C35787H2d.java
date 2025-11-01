package p000X;

import java.io.Serializable;

/* renamed from: X.H2d, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35787H2d implements InterfaceC36431HSl, Serializable, Cloneable {
    public String message_sender_id;
    public String message_text;
    public Long message_timestamp;
    public Long timestamp;
    public String topic;
    public static final C58942lE A03 = ECF.A0z("timestamp", (byte) 10, 1);
    public static final C58942lE A04 = ECF.A0z("topic", (byte) 11, 2);
    public static final C58942lE A00 = ECK.A0w("message_sender_id", (byte) 11);
    public static final C58942lE A01 = ECH.A0X("message_text", (byte) 11);
    public static final C58942lE A02 = ECH.A0Y("message_timestamp", (byte) 10);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.timestamp != null) {
            abstractC30253EFc.A0y(A03);
            C18Q.A0T(abstractC30253EFc, this.timestamp);
        }
        if (this.topic != null) {
            abstractC30253EFc.A0y(A04);
            abstractC30253EFc.A12(this.topic);
        }
        if (this.message_sender_id != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A12(this.message_sender_id);
        }
        if (this.message_text != null) {
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A12(this.message_text);
        }
        if (this.message_timestamp != null) {
            abstractC30253EFc.A0y(A02);
            C18Q.A0T(abstractC30253EFc, this.message_timestamp);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35787H2d) {
                    C35787H2d c35787H2d = (C35787H2d) obj;
                    Long l = this.timestamp;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = c35787H2d.timestamp;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        String str = this.topic;
                        boolean zA1S2 = AnonymousClass001.A1S(str);
                        String str2 = c35787H2d.topic;
                        if (GTE.A0D(str, str2, zA1S2, AnonymousClass001.A1S(str2))) {
                            String str3 = this.message_sender_id;
                            boolean zA1S3 = AnonymousClass001.A1S(str3);
                            String str4 = c35787H2d.message_sender_id;
                            if (GTE.A0D(str3, str4, zA1S3, AnonymousClass001.A1S(str4))) {
                                String str5 = this.message_text;
                                boolean zA1S4 = AnonymousClass001.A1S(str5);
                                String str6 = c35787H2d.message_text;
                                if (GTE.A0D(str5, str6, zA1S4, AnonymousClass001.A1S(str6))) {
                                    Long l3 = this.message_timestamp;
                                    boolean zA1S5 = AnonymousClass001.A1S(l3);
                                    Long l4 = c35787H2d.message_timestamp;
                                    if (!GTE.A0B(l3, l4, zA1S5, AnonymousClass001.A1S(l4))) {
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
        return ECK.A08(this.timestamp, this.topic, this.message_sender_id, this.message_text, this.message_timestamp);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
