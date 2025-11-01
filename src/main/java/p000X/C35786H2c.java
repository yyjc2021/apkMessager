package p000X;

import java.io.Serializable;

/* renamed from: X.H2c */
/* loaded from: classes7.dex */
public final class C35786H2c implements InterfaceC36431HSl, Serializable, Cloneable {
    public Boolean exclusiveMaxValue;
    public Boolean exclusiveMinValue;
    public String maxValue;
    public String minValue;
    public static final C58942lE A03 = ECF.A0z("minValue", (byte) 11, 3);
    public static final C58942lE A02 = ECH.A0X("maxValue", (byte) 11);
    public static final C58942lE A01 = ECF.A0z("exclusiveMinValue", (byte) 2, 5);
    public static final C58942lE A00 = ECH.A0Z("exclusiveMaxValue", (byte) 2);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.minValue != null) {
            abstractC30253EFc.A0y(A03);
            abstractC30253EFc.A12(this.minValue);
        }
        if (this.maxValue != null) {
            abstractC30253EFc.A0y(A02);
            abstractC30253EFc.A12(this.maxValue);
        }
        if (this.exclusiveMinValue != null) {
            abstractC30253EFc.A0y(A01);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.exclusiveMinValue);
        }
        if (this.exclusiveMaxValue != null) {
            abstractC30253EFc.A0y(A00);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.exclusiveMaxValue);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35786H2c) {
                    C35786H2c c35786H2c = (C35786H2c) obj;
                    String str = this.minValue;
                    boolean zA1S = AnonymousClass001.A1S(str);
                    String str2 = c35786H2c.minValue;
                    if (GTE.A0D(str, str2, zA1S, AnonymousClass001.A1S(str2))) {
                        String str3 = this.maxValue;
                        boolean zA1S2 = AnonymousClass001.A1S(str3);
                        String str4 = c35786H2c.maxValue;
                        if (GTE.A0D(str3, str4, zA1S2, AnonymousClass001.A1S(str4))) {
                            Boolean bool = this.exclusiveMinValue;
                            boolean zA1S3 = AnonymousClass001.A1S(bool);
                            Boolean bool2 = c35786H2c.exclusiveMinValue;
                            if (GTE.A07(bool, bool2, zA1S3, AnonymousClass001.A1S(bool2))) {
                                Boolean bool3 = this.exclusiveMaxValue;
                                boolean zA1S4 = AnonymousClass001.A1S(bool3);
                                Boolean bool4 = c35786H2c.exclusiveMaxValue;
                                if (!GTE.A07(bool3, bool4, zA1S4, AnonymousClass001.A1S(bool4))) {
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
        return ECK.A07(this.minValue, this.maxValue, this.exclusiveMinValue, this.exclusiveMaxValue);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
