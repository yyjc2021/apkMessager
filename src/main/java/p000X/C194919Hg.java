package p000X;

import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.common.dextricks.Constants;
import com.facebook.common.dextricks.DalvikConstants;

/* renamed from: X.9Hg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C194919Hg extends C0JW {
    public final float A00;
    public final float A01;
    public final float A02;
    public final float A03;
    public final float A04;
    public final float A05;
    public final float A06;
    public final float A07;
    public final int A08;
    public final int A09;
    public final int A0A;
    public final int A0B;
    public final int A0C;
    public final int A0D;
    public final Float A0E;
    public final Integer A0F;
    public final Integer A0G;
    public final Integer A0H;
    public final Integer A0I;
    public final Integer A0J;
    public final String A0K;
    public final boolean A0L;
    public final boolean A0M;
    public final boolean A0N;
    public final boolean A0O;

    public /* synthetic */ C194919Hg(Float f, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, String str, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, int i, int i2, int i3, int i4, int i5, int i6, int i7, boolean z, boolean z2, boolean z3, boolean z4) {
        Integer num6 = num4;
        Integer num7 = num3;
        Integer num8 = num2;
        String str2 = str;
        Float f10 = f;
        Integer num9 = num;
        float f11 = f6;
        float f12 = f4;
        float f13 = f3;
        float f14 = f2;
        int i8 = i2;
        int i9 = i3;
        boolean z5 = z;
        boolean z6 = z2;
        int i10 = i4;
        int i11 = i5;
        int i12 = i6;
        boolean z7 = z3;
        float f15 = f7;
        boolean z8 = z4;
        float f16 = f8;
        float f17 = f9;
        int i13 = (i7 & 1) != 0 ? -16777216 : i;
        i8 = (i7 & 2) != 0 ? 0 : i8;
        i9 = (i7 & 4) != 0 ? 16 : i9;
        z5 = (i7 & 8) != 0 ? false : z5;
        z6 = (i7 & 16) != 0 ? false : z6;
        f14 = (i7 & 32) != 0 ? 40.0f : f14;
        i10 = (i7 & 64) != 0 ? 12 : i10;
        i11 = (i7 & 128) != 0 ? 6 : i11;
        f13 = (i7 & 256) != 0 ? 0.0f : f13;
        i12 = (i7 & 512) != 0 ? 1 : i12;
        f12 = (i7 & 1024) != 0 ? 14.0f : f12;
        float f18 = (i7 & EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH) == 0 ? f5 : 14.0f;
        z7 = (i7 & 4096) != 0 ? false : z7;
        f11 = (i7 & Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED) != 0 ? 30.0f : f11;
        num9 = (i7 & Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET) != 0 ? null : num9;
        f15 = (i7 & 65536) != 0 ? 3.0f : f15;
        f16 = (i7 & 131072) != 0 ? 16.0f : f16;
        f10 = (i7 & Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED) != 0 ? null : f10;
        z8 = (i7 & Constants.LOAD_RESULT_WITH_VDEX_ODEX) != 0 ? false : z8;
        str2 = (i7 & Constants.LOAD_RESULT_NEED_REOPTIMIZATION) != 0 ? null : str2;
        f17 = (i7 & 2097152) != 0 ? 0.0f : f17;
        num8 = (i7 & 4194304) != 0 ? null : num8;
        num7 = (i7 & DalvikConstants.FB4A_LINEAR_ALLOC_BUFFER_SIZE) != 0 ? null : num7;
        num6 = (i7 & EditorInfoCompat.IME_FLAG_NO_PERSONALIZED_LEARNING) != 0 ? null : num6;
        Integer num10 = (i7 & 33554432) == 0 ? num5 : null;
        this.A0B = i13;
        this.A0D = i8;
        this.A0C = i9;
        this.A0M = z5;
        this.A0O = z6;
        this.A01 = f14;
        this.A09 = i10;
        this.A0A = i11;
        this.A06 = f13;
        this.A08 = i12;
        this.A05 = f12;
        this.A04 = f18;
        this.A0L = z7;
        this.A07 = f11;
        this.A0J = num9;
        this.A00 = f15;
        this.A03 = f16;
        this.A0E = f10;
        this.A0N = z8;
        this.A0K = str2;
        this.A02 = f17;
        this.A0F = num8;
        this.A0I = num7;
        this.A0H = num6;
        this.A0G = num10;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C194919Hg) {
                C194919Hg c194919Hg = (C194919Hg) obj;
                if (this.A0B != c194919Hg.A0B || this.A0D != c194919Hg.A0D || this.A0C != c194919Hg.A0C || this.A0M != c194919Hg.A0M || this.A0O != c194919Hg.A0O || Float.compare(this.A01, c194919Hg.A01) != 0 || this.A09 != c194919Hg.A09 || this.A0A != c194919Hg.A0A || Float.compare(this.A06, c194919Hg.A06) != 0 || this.A08 != c194919Hg.A08 || Float.compare(this.A05, c194919Hg.A05) != 0 || Float.compare(this.A04, c194919Hg.A04) != 0 || this.A0L != c194919Hg.A0L || Float.compare(this.A07, c194919Hg.A07) != 0 || !C24750yX.areEqual(this.A0J, c194919Hg.A0J) || Float.compare(this.A00, c194919Hg.A00) != 0 || Float.compare(this.A03, c194919Hg.A03) != 0 || !C24750yX.areEqual(this.A0E, c194919Hg.A0E) || this.A0N != c194919Hg.A0N || !C24750yX.areEqual(this.A0K, c194919Hg.A0K) || Float.compare(this.A02, c194919Hg.A02) != 0 || !C24750yX.areEqual(this.A0F, c194919Hg.A0F) || !C24750yX.areEqual(this.A0I, c194919Hg.A0I) || !C24750yX.areEqual(this.A0H, c194919Hg.A0H) || !C24750yX.areEqual(this.A0G, c194919Hg.A0G)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((C18N.A01((AbstractC56782gY.A01((C18N.A01(C18N.A01((C18N.A01(AbstractC56782gY.A01(C18N.A01(C18N.A01((C18N.A01((((C18N.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(((((this.A0B * 31) + this.A0D) * 31) + this.A0C) * 31, this.A0M), this.A0O), this.A01) + this.A09) * 31) + this.A0A) * 31, this.A06) + this.A08) * 31, this.A05), this.A04), this.A0L), this.A07) + AnonymousClass001.A00(this.A0J)) * 31 * 31, this.A00), this.A03) + AnonymousClass001.A00(this.A0E)) * 31, this.A0N) + C18P.A05(this.A0K)) * 31, this.A02) + AnonymousClass001.A00(this.A0F)) * 31) + AnonymousClass001.A00(this.A0I)) * 31) + AnonymousClass001.A00(this.A0H)) * 31) + AbstractC93734aB.A02(this.A0G);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C194919Hg() {
        float f = 0.0f;
        byte b = 0 == true ? 1 : 0;
        byte b2 = 0 == true ? 1 : 0;
        byte b3 = 0 == true ? 1 : 0;
        byte b4 = 0 == true ? 1 : 0;
        byte b5 = 0 == true ? 1 : 0;
        byte b6 = 0 == true ? 1 : 0;
        this(null, b, b2, b3, b4, b5, b6, f, f, f, f, f, f, f, f, 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 67108863, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0);
    }
}
