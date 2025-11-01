package com.facebook.odin.model;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import kotlinx.serialization.Serializable;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165617oR;
import p000X.C05A;
import p000X.C08540Fu;
import p000X.C0JW;
import p000X.C111075It;
import p000X.C17700kr;
import p000X.C24750yX;
import p000X.C2WP;
import p000X.C2WV;
import p000X.C2WW;
import p000X.C47R;
import p000X.C55081RZu;
import p000X.C55084RZx;
import p000X.C5IV;
import p000X.C5IY;
import redex.C$StoreFenceHelper;

@Serializable
/* loaded from: classes9.dex */
public final class FeatureData extends C0JW {
    public static final C47R[] A0E;
    public static final Companion Companion = new Companion();
    public double A00;
    public long A01;
    public Type A02;
    public String A03;
    public String A04;
    public List A05;
    public List A06;
    public List A07;
    public List A08;
    public Map A09;
    public Map A0A;
    public Map A0B;
    public Map A0C;
    public boolean A0D;

    public final class Companion {
        public final C47R serializer() {
            return FeatureData$$serializer.INSTANCE;
        }
    }

    static {
        C2WW c2wwA00 = C2WV.A00("com.facebook.odin.model.Type", Type.values());
        C5IY c5iy = C5IY.A01;
        C2WP c2wp = new C2WP(c5iy);
        C55084RZx c55084RZx = C55084RZx.A00;
        C2WP c2wp2 = new C2WP(c55084RZx);
        C5IV c5iv = C5IV.A01;
        C2WP c2wp3 = new C2WP(c5iv);
        C55081RZu c55081RZu = C55081RZu.A01;
        A0E = new C47R[]{null, c2wwA00, null, null, null, null, c2wp, c2wp2, c2wp3, new C2WP(c55081RZu), new C111075It(c5iv, c5iy), new C111075It(c5iv, c55084RZx), new C111075It(c5iv, c5iv), new C111075It(c5iv, c55081RZu)};
    }

    public FeatureData() {
        Type type = Type.A06;
        C17700kr c17700kr = C17700kr.A00;
        C08540Fu c08540FuA0E = C05A.A0E();
        AbstractC165617oR.A1V(c17700kr, 7, c08540FuA0E);
        C24750yX.A0G(c08540FuA0E, 12);
        this.A03 = "";
        this.A02 = type;
        this.A01 = -1L;
        this.A00 = -1.0d;
        this.A04 = null;
        this.A0D = false;
        this.A07 = c17700kr;
        this.A06 = c17700kr;
        this.A08 = c17700kr;
        this.A05 = c17700kr;
        this.A0B = c08540FuA0E;
        this.A0A = c08540FuA0E;
        this.A0C = c08540FuA0E;
        this.A09 = c08540FuA0E;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    private final String A00() {
        String strValueOf;
        Object obj;
        switch (this.A02.ordinal()) {
            case 0:
                strValueOf = String.valueOf(this.A01);
                break;
            case 1:
                strValueOf = new BigDecimal(String.valueOf(this.A00)).toPlainString();
                break;
            case 2:
                strValueOf = this.A04;
                break;
            case 3:
                strValueOf = String.valueOf(this.A0D);
                break;
            case 4:
                obj = this.A08;
                strValueOf = obj.toString();
                break;
            case 5:
                obj = this.A07;
                strValueOf = obj.toString();
                break;
            case 6:
                obj = this.A06;
                strValueOf = obj.toString();
                break;
            case 7:
                obj = this.A05;
                strValueOf = obj.toString();
                break;
            case 8:
                obj = this.A0C;
                strValueOf = obj.toString();
                break;
            case 9:
                obj = this.A0B;
                strValueOf = obj.toString();
                break;
            case 10:
                obj = this.A0A;
                strValueOf = obj.toString();
                break;
            case 11:
                obj = this.A09;
                strValueOf = obj.toString();
                break;
            default:
                strValueOf = "Value type unsupported";
                break;
        }
        return String.valueOf(strValueOf);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (C24750yX.areEqual(obj != null ? obj.getClass() : null, getClass())) {
                C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.odin.model.FeatureData");
                FeatureData featureData = (FeatureData) obj;
                if (!C24750yX.areEqual(this.A03, featureData.A03) || this.A02 != featureData.A02 || !C24750yX.areEqual(A00(), featureData.A00())) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC10760Rg.A0b(this.A03, A00(), '=').hashCode();
    }

    public String toString() {
        return AbstractC10760Rg.A0y("(id:", this.A03, ", value:", A00(), ')');
    }
}
