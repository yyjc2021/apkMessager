package p000X;

import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.view.View;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import java.util.Collections;
import java.util.Set;

/* renamed from: X.8Ay */
/* loaded from: classes5.dex */
public final class C174088Ay {
    public static volatile HeterogeneousMap A0Q;
    public final int A00;
    public final Drawable A01;
    public final View.OnClickListener A02;
    public final View.OnClickListener A03;
    public final EnumC34131dQ A04;
    public final C29V A05;
    public final C29T A06;
    public final MigColorScheme A07;
    public final HeterogeneousMap A08;
    public final Boolean A09;
    public final Boolean A0A;
    public final Boolean A0B;
    public final Float A0C;
    public final Integer A0D;
    public final Integer A0E;
    public final Integer A0F;
    public final Long A0G;
    public final Long A0H;
    public final String A0I;
    public final String A0J;
    public final String A0K;
    public final String A0L;
    public final String A0M;
    public final String A0N;
    public final Set A0O;
    public final boolean A0P;

    public C174088Ay(Drawable drawable, View.OnClickListener onClickListener, View.OnClickListener onClickListener2, EnumC34131dQ enumC34131dQ, C29V c29v, C29T c29t, MigColorScheme migColorScheme, HeterogeneousMap heterogeneousMap, Boolean bool, Boolean bool2, Boolean bool3, Float f, Integer num, Integer num2, Integer num3, Long l, Long l2, String str, String str2, String str3, String str4, String str5, String str6, Set set, int i, boolean z) {
        C2N6.A07(drawable, "background");
        this.A01 = drawable;
        this.A0D = num;
        this.A00 = i;
        this.A02 = onClickListener;
        C2N6.A07(str, "buttonText");
        this.A0I = str;
        C2N6.A07(migColorScheme, "colorScheme");
        this.A07 = migColorScheme;
        this.A0C = f;
        this.A0P = z;
        this.A0G = l;
        C2N6.A07(str2, "cta1Title");
        this.A0J = str2;
        C2N6.A07(str3, "cta1Type");
        this.A0K = str3;
        this.A0H = l2;
        C2N6.A07(str4, "cta2Title");
        this.A0L = str4;
        C2N6.A07(str5, "cta2Type");
        this.A0M = str5;
        this.A03 = onClickListener2;
        this.A0E = num2;
        this.A08 = heterogeneousMap;
        this.A04 = enumC34131dQ;
        this.A09 = bool;
        this.A0A = bool2;
        this.A0B = bool3;
        C2N6.A07(str6, "text");
        this.A0N = str6;
        C2N6.A07(c29v, "textColor");
        this.A05 = c29v;
        this.A0F = num3;
        C2N6.A07(c29t, "textStyle");
        this.A06 = c29t;
        this.A0O = Collections.unmodifiableSet(set);
        String str7 = this.A0I;
        if (str7 != null && str7.length() != 0 && this.A02 == null) {
            throw AnonymousClass001.A0P("Check failed.");
        }
        if (this.A0G != null && (this.A0J.length() <= 0 || this.A0K.length() <= 0)) {
            throw AnonymousClass001.A0P("Check failed.");
        }
        if (this.A0H != null) {
            if (this.A0L.length() <= 0 || this.A0M.length() <= 0) {
                throw AnonymousClass001.A0P("Check failed.");
            }
        }
    }

    public HeterogeneousMap A00() {
        if (this.A0O.contains("metadata")) {
            return this.A08;
        }
        if (A0Q == null) {
            synchronized (this) {
                if (A0Q == null) {
                    Parcelable.Creator creator = HeterogeneousMap.CREATOR;
                    A0Q = C35811gf.A02();
                }
            }
        }
        return A0Q;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C174088Ay) {
                C174088Ay c174088Ay = (C174088Ay) obj;
                if (!C24750yX.areEqual(this.A01, c174088Ay.A01) || !C24750yX.areEqual(this.A0D, c174088Ay.A0D) || this.A00 != c174088Ay.A00 || !C24750yX.areEqual(this.A02, c174088Ay.A02) || !C24750yX.areEqual(this.A0I, c174088Ay.A0I) || !C24750yX.areEqual(this.A07, c174088Ay.A07) || !C24750yX.areEqual(this.A0C, c174088Ay.A0C) || this.A0P != c174088Ay.A0P || !C24750yX.areEqual(this.A0G, c174088Ay.A0G) || !C24750yX.areEqual(this.A0J, c174088Ay.A0J) || !C24750yX.areEqual(this.A0K, c174088Ay.A0K) || !C24750yX.areEqual(this.A0H, c174088Ay.A0H) || !C24750yX.areEqual(this.A0L, c174088Ay.A0L) || !C24750yX.areEqual(this.A0M, c174088Ay.A0M) || !C24750yX.areEqual(this.A03, c174088Ay.A03) || !C24750yX.areEqual(this.A0E, c174088Ay.A0E) || !C24750yX.areEqual(A00(), c174088Ay.A00()) || this.A04 != c174088Ay.A04 || !C24750yX.areEqual(this.A09, c174088Ay.A09) || !C24750yX.areEqual(this.A0A, c174088Ay.A0A) || !C24750yX.areEqual(this.A0B, c174088Ay.A0B) || !C24750yX.areEqual(this.A0N, c174088Ay.A0N) || this.A05 != c174088Ay.A05 || !C24750yX.areEqual(this.A0F, c174088Ay.A0F) || this.A06 != c174088Ay.A06) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = C2N6.A04(this.A0F, (C2N6.A04(this.A0N, C2N6.A04(this.A0B, C2N6.A04(this.A0A, C2N6.A04(this.A09, (C2N6.A04(A00(), C2N6.A04(this.A0E, C2N6.A04(this.A03, C2N6.A04(this.A0M, C2N6.A04(this.A0L, C2N6.A04(this.A0H, C2N6.A04(this.A0K, C2N6.A04(this.A0J, C2N6.A04(this.A0G, C2N6.A02(C2N6.A04(this.A0C, C2N6.A04(this.A07, C2N6.A04(this.A0I, C2N6.A04(this.A02, (C2N6.A04(this.A0D, C2N6.A03(this.A01)) * 31) + this.A00)))), this.A0P)))))))))) * 31) + AbstractC165647oU.A08(this.A04))))) * 31) + AbstractC165647oU.A08(this.A05));
        C29T c29t = this.A06;
        return (iA04 * 31) + (c29t != null ? c29t.ordinal() : -1);
    }
}
