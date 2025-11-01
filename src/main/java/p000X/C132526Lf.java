package p000X;

import android.net.Uri;
import android.os.Bundle;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import java.util.Arrays;

/* renamed from: X.6Lf */
/* loaded from: classes4.dex */
public final class C132526Lf {
    public static final C132526Lf A0Y = new C132526Lf(new C132536Lg());
    public final Uri A00;
    public final Bundle A01;
    public final ImmutableList A02;
    public final Boolean A03;
    public final Boolean A04;
    public final CharSequence A05;
    public final CharSequence A06;
    public final CharSequence A07;
    public final CharSequence A08;
    public final CharSequence A09;
    public final CharSequence A0A;
    public final CharSequence A0B;
    public final CharSequence A0C;
    public final CharSequence A0D;
    public final CharSequence A0E;
    public final CharSequence A0F;
    public final CharSequence A0G;
    public final CharSequence A0H;
    public final Integer A0I;
    public final Integer A0J;

    @Deprecated
    public final Integer A0K;
    public final Integer A0L;
    public final Integer A0M;
    public final Integer A0N;
    public final Integer A0O;
    public final Integer A0P;
    public final Integer A0Q;
    public final Integer A0R;
    public final Integer A0S;
    public final Integer A0T;
    public final Integer A0U;

    @Deprecated
    public final Integer A0V;
    public final Long A0W;
    public final byte[] A0X;

    public C132526Lf(C132536Lg c132536Lg) {
        int i;
        Boolean boolValueOf = c132536Lg.A03;
        Integer numValueOf = c132536Lg.A0K;
        Integer numValueOf2 = c132536Lg.A0L;
        i = 0;
        int i2 = 0;
        if (boolValueOf != null) {
            if (!boolValueOf.booleanValue()) {
                numValueOf = -1;
            } else if (numValueOf == null || numValueOf.intValue() == -1) {
                if (numValueOf2 != null) {
                    switch (numValueOf2.intValue()) {
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case 13:
                        case 14:
                        case 15:
                        case 16:
                        case 17:
                        case 18:
                        case 19:
                        case 31:
                        case 32:
                        case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                        case 34:
                        case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                            i2 = 1;
                            break;
                        case 21:
                            i2 = 2;
                            break;
                        case 22:
                            i2 = 3;
                            break;
                        case 23:
                            i2 = 4;
                            break;
                        case 24:
                            i2 = 5;
                            break;
                        case 25:
                            i2 = 6;
                            break;
                    }
                }
                numValueOf = Integer.valueOf(i2);
            }
        } else if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            boolean z = iIntValue != -1;
            boolValueOf = Boolean.valueOf(z);
            if (z && numValueOf2 == null) {
                switch (iIntValue) {
                    case 1:
                        i = 0;
                        break;
                    case 2:
                        i = 21;
                        break;
                    case 3:
                        i = 22;
                        break;
                    case 4:
                        i = 23;
                        break;
                    case 5:
                        i = 24;
                        break;
                    case 6:
                        i = 25;
                        break;
                    default:
                        i = 20;
                        break;
                }
                numValueOf2 = Integer.valueOf(i);
            }
        }
        this.A0G = c132536Lg.A0G;
        this.A07 = c132536Lg.A07;
        this.A06 = c132536Lg.A06;
        this.A05 = c132536Lg.A05;
        this.A0C = c132536Lg.A0C;
        this.A0F = c132536Lg.A0F;
        this.A0B = c132536Lg.A0B;
        this.A0W = c132536Lg.A0V;
        this.A0X = c132536Lg.A0W;
        this.A0I = c132536Lg.A0I;
        this.A00 = c132536Lg.A00;
        this.A0U = c132536Lg.A0U;
        this.A0T = c132536Lg.A0T;
        this.A0K = numValueOf;
        this.A03 = boolValueOf;
        this.A04 = c132536Lg.A04;
        Integer num = c132536Lg.A0O;
        this.A0V = num;
        this.A0O = num;
        this.A0N = c132536Lg.A0N;
        this.A0M = c132536Lg.A0M;
        this.A0R = c132536Lg.A0R;
        this.A0Q = c132536Lg.A0Q;
        this.A0P = c132536Lg.A0P;
        this.A0H = c132536Lg.A0H;
        this.A09 = c132536Lg.A09;
        this.A0A = c132536Lg.A0A;
        this.A0J = c132536Lg.A0J;
        this.A0S = c132536Lg.A0S;
        this.A0D = c132536Lg.A0D;
        this.A08 = c132536Lg.A08;
        this.A0E = c132536Lg.A0E;
        this.A0L = numValueOf2;
        this.A02 = c132536Lg.A02;
        this.A01 = c132536Lg.A01;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C132526Lf c132526Lf = (C132526Lf) obj;
                if (AbstractC57752iI.A00(this.A0G, c132526Lf.A0G) && AbstractC57752iI.A00(this.A07, c132526Lf.A07) && AbstractC57752iI.A00(this.A06, c132526Lf.A06) && AbstractC57752iI.A00(this.A05, c132526Lf.A05) && AbstractC57752iI.A00(this.A0C, c132526Lf.A0C) && AbstractC57752iI.A00(this.A0F, c132526Lf.A0F) && AbstractC57752iI.A00(this.A0B, c132526Lf.A0B) && AbstractC57752iI.A00(this.A0W, c132526Lf.A0W) && Arrays.equals(this.A0X, c132526Lf.A0X) && AbstractC57752iI.A00(this.A0I, c132526Lf.A0I) && AbstractC57752iI.A00(this.A00, c132526Lf.A00) && AbstractC57752iI.A00(this.A0U, c132526Lf.A0U) && AbstractC57752iI.A00(this.A0T, c132526Lf.A0T) && AbstractC57752iI.A00(this.A0K, c132526Lf.A0K) && AbstractC57752iI.A00(this.A03, c132526Lf.A03) && AbstractC57752iI.A00(this.A04, c132526Lf.A04) && AbstractC57752iI.A00(this.A0O, c132526Lf.A0O) && AbstractC57752iI.A00(this.A0N, c132526Lf.A0N) && AbstractC57752iI.A00(this.A0M, c132526Lf.A0M) && AbstractC57752iI.A00(this.A0R, c132526Lf.A0R) && AbstractC57752iI.A00(this.A0Q, c132526Lf.A0Q) && AbstractC57752iI.A00(this.A0P, c132526Lf.A0P) && AbstractC57752iI.A00(this.A0H, c132526Lf.A0H) && AbstractC57752iI.A00(this.A09, c132526Lf.A09) && AbstractC57752iI.A00(this.A0A, c132526Lf.A0A) && AbstractC57752iI.A00(this.A0J, c132526Lf.A0J) && AbstractC57752iI.A00(this.A0S, c132526Lf.A0S) && AbstractC57752iI.A00(this.A0D, c132526Lf.A0D) && AbstractC57752iI.A00(this.A08, c132526Lf.A08) && AbstractC57752iI.A00(this.A0E, c132526Lf.A0E) && AbstractC57752iI.A00(this.A0L, c132526Lf.A0L) && AbstractC57752iI.A00(this.A02, c132526Lf.A02)) {
                    if ((this.A01 == null) == (c132526Lf.A01 == null)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        Object[] objArr = new Object[35];
        System.arraycopy(new Object[]{this.A0G, this.A07, this.A06, this.A05, this.A0C, this.A0F, this.A0B, this.A0W, null, null, Integer.valueOf(Arrays.hashCode(this.A0X)), this.A0I, this.A00, this.A0U, this.A0T, this.A0K, this.A03, this.A04, this.A0O, this.A0N, this.A0M, this.A0R, this.A0Q, this.A0P, this.A0H, this.A09, this.A0A}, 0, objArr, 0, 27);
        System.arraycopy(new Object[]{this.A0J, this.A0S, this.A0D, this.A08, this.A0E, this.A0L, Boolean.valueOf(this.A01 == null), this.A02}, 0, objArr, 27, 8);
        return Arrays.hashCode(objArr);
    }
}
