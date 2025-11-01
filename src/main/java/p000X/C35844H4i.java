package p000X;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.H4i, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35844H4i implements InterfaceC36431HSl, Serializable, Cloneable {
    public Long pollId;
    public List pollOptions;
    public String questionText;
    public H5I stringVotingControlBounds;
    public String style;
    public H4Z votingControlBounds;
    public static final C58942lE A00 = ECF.A0z("pollId", (byte) 10, 1);
    public static final C58942lE A01 = ECF.A0z("pollOptions", (byte) 15, 2);
    public static final C58942lE A04 = ECF.A0z("style", (byte) 11, 3);
    public static final C58942lE A02 = new C58942lE("questionText", HIL.A00(40), (byte) 11, 4);
    public static final C58942lE A05 = ECF.A0z("votingControlBounds", (byte) 12, 5);
    public static final C58942lE A03 = ECH.A0Z("stringVotingControlBounds", (byte) 12);

    public static void A00(C35844H4i c35844H4i) {
        if (c35844H4i.pollId == null) {
            throw FEj.A02(c35844H4i, "Required field 'pollId' was not present! Struct: ");
        }
        if (c35844H4i.pollOptions == null) {
            throw FEj.A02(c35844H4i, "Required field 'pollOptions' was not present! Struct: ");
        }
        if (c35844H4i.style == null) {
            throw FEj.A02(c35844H4i, "Required field 'style' was not present! Struct: ");
        }
        if (c35844H4i.questionText == null) {
            throw FEj.A02(c35844H4i, "Required field 'questionText' was not present! Struct: ");
        }
        if (c35844H4i.votingControlBounds == null) {
            throw FEj.A02(c35844H4i, "Required field 'votingControlBounds' was not present! Struct: ");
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
        if (this.pollId != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.pollId);
        }
        if (this.pollOptions != null) {
            abstractC30253EFc.A0y(A01);
            AbstractC30253EFc.A0W(abstractC30253EFc, this.pollOptions);
            Iterator it = this.pollOptions.iterator();
            while (it.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it);
            }
        }
        if (this.style != null) {
            abstractC30253EFc.A0y(A04);
            abstractC30253EFc.A12(this.style);
        }
        if (this.questionText != null) {
            abstractC30253EFc.A0y(A02);
            abstractC30253EFc.A12(this.questionText);
        }
        if (this.votingControlBounds != null) {
            abstractC30253EFc.A0y(A05);
            this.votingControlBounds.DM3(abstractC30253EFc);
        }
        if (this.stringVotingControlBounds != null) {
            abstractC30253EFc.A0y(A03);
            this.stringVotingControlBounds.DM3(abstractC30253EFc);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35844H4i) {
                    C35844H4i c35844H4i = (C35844H4i) obj;
                    Long l = this.pollId;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = c35844H4i.pollId;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        List list = this.pollOptions;
                        boolean zA1S2 = AnonymousClass001.A1S(list);
                        List list2 = c35844H4i.pollOptions;
                        if (GTE.A0E(list, list2, zA1S2, AnonymousClass001.A1S(list2))) {
                            String str = this.style;
                            boolean zA1S3 = AnonymousClass001.A1S(str);
                            String str2 = c35844H4i.style;
                            if (GTE.A0D(str, str2, zA1S3, AnonymousClass001.A1S(str2))) {
                                String str3 = this.questionText;
                                boolean zA1S4 = AnonymousClass001.A1S(str3);
                                String str4 = c35844H4i.questionText;
                                if (GTE.A0D(str3, str4, zA1S4, AnonymousClass001.A1S(str4))) {
                                    H4Z h4z = this.votingControlBounds;
                                    boolean zA1S5 = AnonymousClass001.A1S(h4z);
                                    H4Z h4z2 = c35844H4i.votingControlBounds;
                                    if (GTE.A05(h4z, h4z2, zA1S5, AnonymousClass001.A1S(h4z2))) {
                                        H5I h5i = this.stringVotingControlBounds;
                                        boolean zA1S6 = AnonymousClass001.A1S(h5i);
                                        H5I h5i2 = c35844H4i.stringVotingControlBounds;
                                        if (!GTE.A05(h5i, h5i2, zA1S6, AnonymousClass001.A1S(h5i2))) {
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
        return Arrays.deepHashCode(new Object[]{this.pollId, this.pollOptions, this.style, this.questionText, this.votingControlBounds, this.stringVotingControlBounds});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
