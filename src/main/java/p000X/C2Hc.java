package p000X;

import android.animation.StateListAnimator;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.ViewOutlineProvider;
import java.util.List;

/* renamed from: X.2Hc, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2Hc {
    public static final C49762Hd A0i = new C49762Hd();
    public float A01;
    public float A02;
    public float A03;
    public float A05;
    public int A07;
    public int A08;
    public int A0C;
    public StateListAnimator A0E;
    public Paint A0F;
    public Drawable A0G;
    public Drawable A0H;
    public SparseArray A0I;
    public ViewOutlineProvider A0J;
    public C89744Gn A0K;
    public C89744Gn A0L;
    public C89744Gn A0M;
    public C89744Gn A0N;
    public C89744Gn A0O;
    public C3CO A0P;
    public C70173Jq A0Q;
    public CharSequence A0R;
    public CharSequence A0S;
    public Integer A0T;
    public Object A0U;
    public String A0W;
    public String A0X;
    public List A0Y;
    public boolean A0a;
    public boolean A0b;
    public boolean A0c;
    public boolean A0d;
    public boolean A0e;
    public boolean A0f;
    public boolean A0g;
    public boolean A0h;
    public String A0V = "";
    public int A0D = -1;
    public int A0A = 2;
    public int A09 = -1;
    public float A04 = 1.0f;
    public float A00 = 1.0f;
    public boolean A0Z = true;
    public int A06 = -16777216;
    public int A0B = -16777216;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2Hc) {
                C2Hc c2Hc = (C2Hc) obj;
                if (this.A0f != c2Hc.A0f || !C24750yX.areEqual(this.A0V, c2Hc.A0V) || this.A08 != c2Hc.A08 || this.A0b != c2Hc.A0b || this.A07 != c2Hc.A07 || this.A00 != c2Hc.A00 || !C2HV.A01(this.A0K, c2Hc.A0K) || this.A0a != c2Hc.A0a || this.A0Z != c2Hc.A0Z || !C24750yX.areEqual(this.A0S, c2Hc.A0S) || !C24750yX.areEqual(this.A0R, c2Hc.A0R) || !C24750yX.areEqual(this.A0T, c2Hc.A0T) || !C24750yX.areEqual(this.A0W, c2Hc.A0W) || this.A0d != c2Hc.A0d || !C2HV.A01(this.A0L, c2Hc.A0L) || this.A0e != c2Hc.A0e || !C2HV.A01(this.A0M, c2Hc.A0M) || !C2HV.A01(this.A0N, c2Hc.A0N) || !C24750yX.areEqual(this.A0J, c2Hc.A0J) || !C24750yX.areEqual(this.A0P, c2Hc.A0P) || this.A01 != c2Hc.A01 || this.A02 != c2Hc.A02 || this.A03 != c2Hc.A03 || this.A04 != c2Hc.A04 || this.A0h != c2Hc.A0h || this.A0g != c2Hc.A0g || this.A0c != c2Hc.A0c || this.A05 != c2Hc.A05 || this.A06 != c2Hc.A06 || this.A0B != c2Hc.A0B || !C2HV.A01(this.A0O, c2Hc.A0O) || this.A0D != c2Hc.A0D || !C24750yX.areEqual(this.A0U, c2Hc.A0U) || !C2HV.A00(this.A0I, c2Hc.A0I) || !AbstractC77023hq.A00(this.A0G, c2Hc.A0G) || !AbstractC77023hq.A00(this.A0H, c2Hc.A0H) || !new C2GQ(this.A0A).equals(new C2GQ(c2Hc.A0A)) || this.A0C != c2Hc.A0C || !C24750yX.areEqual(this.A0E, c2Hc.A0E) || !C24750yX.areEqual(this.A0X, c2Hc.A0X) || this.A09 != c2Hc.A09 || !C24750yX.areEqual(this.A0F, c2Hc.A0F)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA01 = (((C18N.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(C18N.A01(C18N.A01(C18N.A01(C18N.A01(C18N.A01((((((((((((((((((((((((((((((((((((((((((((AbstractC56782gY.A01((AnonymousClass001.A04(this.A0V, AbstractC56782gY.A02(this.A0f) * 31) + this.A08) * 31, this.A0b) + AnonymousClass001.A03(this.A0S)) * 31) + AnonymousClass001.A03(this.A0R)) * 31) + AnonymousClass001.A03(this.A0T)) * 31) + this.A0D) * 31) + AnonymousClass001.A03(this.A0U)) * 31) + C18P.A06(this.A0X)) * 31) + AnonymousClass001.A03(this.A0I)) * 31) + AnonymousClass001.A03(this.A0J)) * 31) + AnonymousClass001.A03(this.A0P)) * 31) + AnonymousClass001.A03(this.A0K)) * 31) + AnonymousClass001.A03(this.A0N)) * 31) + AnonymousClass001.A03(this.A0L)) * 31) + AnonymousClass001.A03(this.A0O)) * 31) + AnonymousClass001.A03(this.A0M)) * 31) + AnonymousClass001.A03(this.A0G)) * 31) + AnonymousClass001.A03(this.A0H)) * 31) + this.A0A) * 31) + AnonymousClass001.A03(this.A0E)) * 31) + this.A0C) * 31) + this.A09) * 31) + AnonymousClass001.A03(this.A0F)) * 31) + this.A07) * 31, this.A04), this.A00), this.A01), this.A02), this.A03), this.A0Z), this.A0a), this.A0e), this.A0c), this.A0d), this.A0h), this.A0g), this.A05) + this.A06) * 31) + this.A0B) * 31;
        String str = this.A0W;
        return iA01 + (str != null ? str.hashCode() : 0);
    }
}
