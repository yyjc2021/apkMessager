package p000X;

import java.io.Serializable;
import redex.C$StoreFenceHelper;

/* renamed from: X.TkY, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59230TkY implements InterfaceC36431HSl, Serializable, Cloneable {
    public EnumC110355Fb availability;
    public Long capabilities;
    public Boolean foregrounded;
    public String mutationId = null;
    public static final C58942lE A02 = ECF.A0z("foregrounded", (byte) 2, 1);
    public static final C58942lE A00 = ECF.A0z("availability", (byte) 8, 2);
    public static final C58942lE A01 = ECF.A0z("capabilities", (byte) 10, 3);
    public static final C58942lE A03 = ECF.A0z("mutationId", (byte) 11, 4);

    public C59230TkY(EnumC110355Fb enumC110355Fb, Boolean bool, Long l) {
        this.foregrounded = bool;
        this.availability = enumC110355Fb;
        this.capabilities = l;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.foregrounded != null) {
            abstractC30253EFc.A0y(A02);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.foregrounded);
        }
        if (this.availability != null) {
            abstractC30253EFc.A0y(A00);
            EnumC110355Fb enumC110355Fb = this.availability;
            abstractC30253EFc.A0w(enumC110355Fb == null ? 0 : enumC110355Fb.value);
        }
        if (this.capabilities != null) {
            abstractC30253EFc.A0y(A01);
            C18Q.A0T(abstractC30253EFc, this.capabilities);
        }
        if (this.mutationId != null) {
            abstractC30253EFc.A0y(A03);
            abstractC30253EFc.A12(this.mutationId);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C59230TkY) {
                    C59230TkY c59230TkY = (C59230TkY) obj;
                    Boolean bool = this.foregrounded;
                    boolean zA1S = AnonymousClass001.A1S(bool);
                    Boolean bool2 = c59230TkY.foregrounded;
                    if (GTE.A07(bool, bool2, zA1S, AnonymousClass001.A1S(bool2))) {
                        EnumC110355Fb enumC110355Fb = this.availability;
                        boolean zA1S2 = AnonymousClass001.A1S(enumC110355Fb);
                        EnumC110355Fb enumC110355Fb2 = c59230TkY.availability;
                        if (GTE.A06(enumC110355Fb, enumC110355Fb2, zA1S2, AnonymousClass001.A1S(enumC110355Fb2))) {
                            Long l = this.capabilities;
                            boolean zA1S3 = AnonymousClass001.A1S(l);
                            Long l2 = c59230TkY.capabilities;
                            if (GTE.A0B(l, l2, zA1S3, AnonymousClass001.A1S(l2))) {
                                String str = this.mutationId;
                                boolean zA1S4 = AnonymousClass001.A1S(str);
                                String str2 = c59230TkY.mutationId;
                                if (!GTE.A0D(str, str2, zA1S4, AnonymousClass001.A1S(str2))) {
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
        return ECK.A07(this.foregrounded, this.availability, this.capabilities, this.mutationId);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
