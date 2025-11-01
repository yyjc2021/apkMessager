package p000X;

import java.io.Serializable;
import java.util.Arrays;

/* renamed from: X.TkJ, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59215TkJ implements InterfaceC36431HSl, Serializable, Cloneable {
    public C59197Tjz messengerThreadCopresenceMutation;
    public C59229TkX oculusMutation;
    public C59198Tk0 portalMutation;
    public C59199Tk1 sidebandMutation;
    public C59200Tk2 workroomsMutation;
    public static final C58942lE A02 = ECF.A0z("portalMutation", (byte) 12, 1);
    public static final C58942lE A03 = ECK.A0v("sidebandMutation", (byte) 12);
    public static final C58942lE A01 = ECK.A0w("oculusMutation", (byte) 12);
    public static final C58942lE A00 = ECH.A0X("messengerThreadCopresenceMutation", (byte) 12);
    public static final C58942lE A04 = ECH.A0Y("workroomsMutation", (byte) 12);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.portalMutation != null) {
            abstractC30253EFc.A0y(A02);
            this.portalMutation.DM3(abstractC30253EFc);
        }
        if (this.sidebandMutation != null) {
            abstractC30253EFc.A0y(A03);
            this.sidebandMutation.DM3(abstractC30253EFc);
        }
        if (this.oculusMutation != null) {
            abstractC30253EFc.A0y(A01);
            this.oculusMutation.DM3(abstractC30253EFc);
        }
        if (this.messengerThreadCopresenceMutation != null) {
            abstractC30253EFc.A0y(A00);
            this.messengerThreadCopresenceMutation.DM3(abstractC30253EFc);
        }
        if (this.workroomsMutation != null) {
            abstractC30253EFc.A0y(A04);
            this.workroomsMutation.DM3(abstractC30253EFc);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C59215TkJ) {
                    C59215TkJ c59215TkJ = (C59215TkJ) obj;
                    C59198Tk0 c59198Tk0 = this.portalMutation;
                    boolean zA1S = AnonymousClass001.A1S(c59198Tk0);
                    C59198Tk0 c59198Tk02 = c59215TkJ.portalMutation;
                    if (GTE.A05(c59198Tk0, c59198Tk02, zA1S, AnonymousClass001.A1S(c59198Tk02))) {
                        C59199Tk1 c59199Tk1 = this.sidebandMutation;
                        boolean zA1S2 = AnonymousClass001.A1S(c59199Tk1);
                        C59199Tk1 c59199Tk12 = c59215TkJ.sidebandMutation;
                        if (GTE.A05(c59199Tk1, c59199Tk12, zA1S2, AnonymousClass001.A1S(c59199Tk12))) {
                            C59229TkX c59229TkX = this.oculusMutation;
                            boolean zA1S3 = AnonymousClass001.A1S(c59229TkX);
                            C59229TkX c59229TkX2 = c59215TkJ.oculusMutation;
                            if (GTE.A05(c59229TkX, c59229TkX2, zA1S3, AnonymousClass001.A1S(c59229TkX2))) {
                                C59197Tjz c59197Tjz = this.messengerThreadCopresenceMutation;
                                boolean zA1S4 = AnonymousClass001.A1S(c59197Tjz);
                                C59197Tjz c59197Tjz2 = c59215TkJ.messengerThreadCopresenceMutation;
                                if (GTE.A05(c59197Tjz, c59197Tjz2, zA1S4, AnonymousClass001.A1S(c59197Tjz2))) {
                                    C59200Tk2 c59200Tk2 = this.workroomsMutation;
                                    boolean zA1S5 = AnonymousClass001.A1S(c59200Tk2);
                                    C59200Tk2 c59200Tk22 = c59215TkJ.workroomsMutation;
                                    if (!GTE.A05(c59200Tk2, c59200Tk22, zA1S5, AnonymousClass001.A1S(c59200Tk22))) {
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
        return Arrays.deepHashCode(new Object[]{this.portalMutation, this.sidebandMutation, this.oculusMutation, this.messengerThreadCopresenceMutation, this.workroomsMutation});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
