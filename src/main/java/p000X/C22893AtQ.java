package p000X;

import android.graphics.Rect;
import android.graphics.Typeface;
import android.widget.TextView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* renamed from: X.AtQ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22893AtQ extends C0JW {
    public final Rect A00;
    public final Typeface A01;
    public final TextView.OnEditorActionListener A02;
    public final C22891AtO A03;
    public final C22901AtZ A04;
    public final EnumC22923Atv A05;
    public final EnumC22924Atw A06;
    public final EnumC36892Hf1 A07;
    public final CharSequence A08;
    public final CharSequence A09;
    public final Float A0A;
    public final Float A0B;
    public final Float A0C;
    public final Integer A0D;
    public final Integer A0E;
    public final Integer A0F;
    public final Integer A0G;
    public final Integer A0H;
    public final Integer A0I;
    public final Integer A0J;
    public final Integer A0K;
    public final String A0L;
    public final String A0M;
    public final String A0N;
    public final Function0 A0O;
    public final Function0 A0P;
    public final Function0 A0Q;
    public final Function2 A0R;
    public final boolean A0S;
    public final boolean A0T;
    public final boolean A0U;
    public final boolean A0V;

    public C22893AtQ(Rect rect, Typeface typeface, TextView.OnEditorActionListener onEditorActionListener, C22891AtO c22891AtO, C22901AtZ c22901AtZ, EnumC22923Atv enumC22923Atv, EnumC22924Atw enumC22924Atw, EnumC36892Hf1 enumC36892Hf1, CharSequence charSequence, CharSequence charSequence2, Float f, Float f2, Float f3, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, Integer num8, String str, String str2, String str3, Function0 function0, Function0 function02, Function0 function03, Function2 function2, boolean z, boolean z2, boolean z3, boolean z4) {
        C24750yX.A0G(charSequence, 1);
        this.A09 = charSequence;
        this.A03 = c22891AtO;
        this.A0J = num;
        this.A0K = num2;
        this.A0C = f;
        this.A08 = charSequence2;
        this.A0H = num3;
        this.A0G = num4;
        this.A0F = num5;
        this.A00 = rect;
        this.A04 = c22901AtZ;
        this.A0B = f2;
        this.A0A = f3;
        this.A0D = num6;
        this.A0E = num7;
        this.A06 = enumC22924Atw;
        this.A07 = enumC36892Hf1;
        this.A05 = enumC22923Atv;
        this.A0T = z;
        this.A0I = num8;
        this.A0L = str;
        this.A0S = z2;
        this.A0V = z3;
        this.A01 = typeface;
        this.A0O = function0;
        this.A0P = function02;
        this.A02 = onEditorActionListener;
        this.A0R = function2;
        this.A0U = z4;
        this.A0N = str2;
        this.A0Q = function03;
        this.A0M = str3;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C22893AtQ) {
                C22893AtQ c22893AtQ = (C22893AtQ) obj;
                if (!C24750yX.areEqual(this.A09, c22893AtQ.A09) || !C24750yX.areEqual(this.A03, c22893AtQ.A03) || !C24750yX.areEqual(this.A0J, c22893AtQ.A0J) || !C24750yX.areEqual(this.A0K, c22893AtQ.A0K) || !C24750yX.areEqual(this.A0C, c22893AtQ.A0C) || !C24750yX.areEqual(this.A08, c22893AtQ.A08) || !C24750yX.areEqual(this.A0H, c22893AtQ.A0H) || !C24750yX.areEqual(this.A0G, c22893AtQ.A0G) || !C24750yX.areEqual(this.A0F, c22893AtQ.A0F) || !C24750yX.areEqual(this.A00, c22893AtQ.A00) || !C24750yX.areEqual(this.A04, c22893AtQ.A04) || !C24750yX.areEqual(this.A0B, c22893AtQ.A0B) || !C24750yX.areEqual(this.A0A, c22893AtQ.A0A) || !C24750yX.areEqual(this.A0D, c22893AtQ.A0D) || !C24750yX.areEqual(this.A0E, c22893AtQ.A0E) || this.A06 != c22893AtQ.A06 || this.A07 != c22893AtQ.A07 || this.A05 != c22893AtQ.A05 || this.A0T != c22893AtQ.A0T || !C24750yX.areEqual(this.A0I, c22893AtQ.A0I) || !C24750yX.areEqual(this.A0L, c22893AtQ.A0L) || this.A0S != c22893AtQ.A0S || this.A0V != c22893AtQ.A0V || !C24750yX.areEqual(this.A01, c22893AtQ.A01) || !C24750yX.areEqual(this.A0O, c22893AtQ.A0O) || !C24750yX.areEqual(this.A0P, c22893AtQ.A0P) || !C24750yX.areEqual(this.A02, c22893AtQ.A02) || !C24750yX.areEqual(this.A0R, c22893AtQ.A0R) || this.A0U != c22893AtQ.A0U || !C24750yX.areEqual(this.A0N, c22893AtQ.A0N) || !C24750yX.areEqual(this.A0Q, c22893AtQ.A0Q) || !C24750yX.areEqual(this.A0M, c22893AtQ.A0M)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((AbstractC56782gY.A01((((((((((AbstractC56782gY.A01(AbstractC56782gY.A01((((AbstractC56782gY.A01(AnonymousClass002.A03(this.A05, (((((((((((((((((((((((((((((((C18N.A06(this.A09) + AnonymousClass001.A00(this.A03)) * 31) + AnonymousClass001.A00(this.A0J)) * 31) + AnonymousClass001.A00(this.A0K)) * 31) + AnonymousClass001.A00(this.A0C)) * 31) + AnonymousClass001.A00(this.A08)) * 31) + AnonymousClass001.A00(this.A0H)) * 31) + AnonymousClass001.A00(this.A0G)) * 31) + AnonymousClass001.A00(this.A0F)) * 31) + AnonymousClass001.A00(this.A00)) * 31) + AnonymousClass001.A00(this.A04)) * 31) + AnonymousClass001.A00(this.A0B)) * 31) + AnonymousClass001.A00(this.A0A)) * 31) + AnonymousClass001.A00(this.A0D)) * 31) + AnonymousClass001.A00(this.A0E)) * 31) + AnonymousClass001.A00(this.A06)) * 31) + AnonymousClass001.A00(this.A07)) * 31), this.A0T) + AnonymousClass001.A00(this.A0I)) * 31) + C18P.A05(this.A0L)) * 31, this.A0S), this.A0V) + AnonymousClass001.A00(this.A01)) * 31) + AnonymousClass001.A00(this.A0O)) * 31) + AnonymousClass001.A00(this.A0P)) * 31) + AnonymousClass001.A00(this.A02)) * 31) + AnonymousClass001.A00(this.A0R)) * 31, this.A0U) + C18P.A05(this.A0N)) * 31) + AnonymousClass001.A00(this.A0Q)) * 31 * 31) + AbstractC93734aB.A04(this.A0M);
    }
}
