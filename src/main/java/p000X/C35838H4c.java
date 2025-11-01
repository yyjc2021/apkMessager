package p000X;

import com.facebook.proxygen.TraceFieldType;
import java.io.Serializable;
import redex.C$StoreFenceHelper;

/* renamed from: X.H4c, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35838H4c implements InterfaceC36431HSl, Serializable, Cloneable {
    public EnumC32562FPm protocol;
    public Long receiverUserId;
    public Long senderUserId;
    public String topicName;
    public String transactionId;
    public static final C58942lE A00 = ECF.A0z(TraceFieldType.Protocol, (byte) 8, 1);
    public static final C58942lE A03 = ECF.A0z("topicName", (byte) 11, 2);
    public static final C58942lE A02 = ECF.A0z("senderUserId", (byte) 10, 3);
    public static final C58942lE A01 = ECH.A0X("receiverUserId", (byte) 10);
    public static final C58942lE A04 = ECH.A0Y("transactionId", (byte) 11);

    public static C35838H4c A00(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0o();
        String strA0l = null;
        EnumC32562FPm enumC32562FPm = null;
        String strA0l2 = null;
        Long lA0C = null;
        Long lA0C2 = null;
        while (true) {
            C58942lE c58942lEA0h = abstractC30253EFc.A0h();
            byte b = c58942lEA0h.A00;
            if (b == 0) {
                abstractC30253EFc.A0p();
                C35838H4c c35838H4c = new C35838H4c();
                c35838H4c.protocol = enumC32562FPm;
                c35838H4c.topicName = strA0l2;
                c35838H4c.senderUserId = lA0C;
                c35838H4c.receiverUserId = lA0C2;
                c35838H4c.transactionId = strA0l;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c35838H4c;
            }
            short s = c58942lEA0h.A03;
            if (s != 1) {
                if (s != 2) {
                    if (s != 3) {
                        if (s != 4) {
                            if (s == 5 && b == 11) {
                                strA0l = abstractC30253EFc.A0l();
                            } else {
                                TIF.A00(abstractC30253EFc, b);
                            }
                        } else if (b == 10) {
                            lA0C2 = AbstractC30253EFc.A0C(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b);
                        }
                    } else if (b == 10) {
                        lA0C = AbstractC30253EFc.A0C(abstractC30253EFc);
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                } else if (b == 11) {
                    strA0l2 = abstractC30253EFc.A0l();
                } else {
                    TIF.A00(abstractC30253EFc, b);
                }
            } else if (b == 8) {
                int iA0f = abstractC30253EFc.A0f();
                enumC32562FPm = iA0f != 0 ? iA0f != 1 ? iA0f != 2 ? iA0f != 3 ? null : EnumC32562FPm.PASSTHROUGH : EnumC32562FPm.CUSTOM : EnumC32562FPm.MULTIWAY : EnumC32562FPm.P2P;
            } else {
                TIF.A00(abstractC30253EFc, b);
            }
        }
    }

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.protocol != null) {
            abstractC30253EFc.A0y(A00);
            EnumC32562FPm enumC32562FPm = this.protocol;
            abstractC30253EFc.A0w(enumC32562FPm == null ? 0 : enumC32562FPm.value);
        }
        if (this.topicName != null) {
            abstractC30253EFc.A0y(A03);
            abstractC30253EFc.A12(this.topicName);
        }
        if (this.senderUserId != null) {
            abstractC30253EFc.A0y(A02);
            C18Q.A0T(abstractC30253EFc, this.senderUserId);
        }
        if (this.receiverUserId != null) {
            abstractC30253EFc.A0y(A01);
            C18Q.A0T(abstractC30253EFc, this.receiverUserId);
        }
        if (this.transactionId != null) {
            abstractC30253EFc.A0y(A04);
            abstractC30253EFc.A12(this.transactionId);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35838H4c) {
                    C35838H4c c35838H4c = (C35838H4c) obj;
                    EnumC32562FPm enumC32562FPm = this.protocol;
                    boolean zA1S = AnonymousClass001.A1S(enumC32562FPm);
                    EnumC32562FPm enumC32562FPm2 = c35838H4c.protocol;
                    if (GTE.A06(enumC32562FPm, enumC32562FPm2, zA1S, AnonymousClass001.A1S(enumC32562FPm2))) {
                        String str = this.topicName;
                        boolean zA1S2 = AnonymousClass001.A1S(str);
                        String str2 = c35838H4c.topicName;
                        if (GTE.A0D(str, str2, zA1S2, AnonymousClass001.A1S(str2))) {
                            Long l = this.senderUserId;
                            boolean zA1S3 = AnonymousClass001.A1S(l);
                            Long l2 = c35838H4c.senderUserId;
                            if (GTE.A0B(l, l2, zA1S3, AnonymousClass001.A1S(l2))) {
                                Long l3 = this.receiverUserId;
                                boolean zA1S4 = AnonymousClass001.A1S(l3);
                                Long l4 = c35838H4c.receiverUserId;
                                if (GTE.A0B(l3, l4, zA1S4, AnonymousClass001.A1S(l4))) {
                                    String str3 = this.transactionId;
                                    boolean zA1S5 = AnonymousClass001.A1S(str3);
                                    String str4 = c35838H4c.transactionId;
                                    if (!GTE.A0D(str3, str4, zA1S5, AnonymousClass001.A1S(str4))) {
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
        return ECK.A08(this.protocol, this.topicName, this.senderUserId, this.receiverUserId, this.transactionId);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
