package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collections;
import java.util.Set;

/* renamed from: X.6lf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C142566lf implements InterfaceC187508ru {
    public static volatile HeterogeneousMap A0a;
    public static volatile CharSequence A0b;
    public static volatile Integer A0c;
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final InterfaceC22035AeX A07;
    public final InterfaceC162937jd A08;
    public final InterfaceC1519178w A09;
    public final HeterogeneousMap A0A;
    public final CharSequence A0B;
    public final CharSequence A0C;
    public final Integer A0D;
    public final Long A0E;
    public final Long A0F;
    public final Long A0G;
    public final Long A0H;
    public final String A0I;
    public final String A0J;
    public final String A0K;
    public final String A0L;
    public final String A0M;
    public final String A0N;
    public final String A0O;
    public final String A0P;
    public final String A0Q;
    public final String A0R;
    public final String A0S;
    public final String A0T;
    public final String A0U;
    public final String A0V;
    public final Set A0W;
    public final boolean A0X;
    public final boolean A0Y;
    public final boolean A0Z;

    public C142566lf(C74D c74d) {
        CharSequence charSequenceA01;
        C6FS c6fsAX7;
        String str;
        this.A00 = c74d.A00;
        this.A01 = c74d.A01;
        this.A0D = c74d.A0D;
        this.A07 = c74d.A07;
        this.A0E = c74d.A0E;
        this.A02 = c74d.A02;
        String str2 = c74d.A0I;
        String str3 = "cta1Title";
        if (str2 != null) {
            this.A0I = str2;
            str2 = c74d.A0J;
            str3 = "cta1Type";
            if (str2 != null) {
                this.A0J = str2;
                this.A0F = c74d.A0F;
                this.A03 = c74d.A03;
                str2 = c74d.A0K;
                str3 = "cta2Title";
                if (str2 != null) {
                    this.A0K = str2;
                    str2 = c74d.A0L;
                    str3 = "cta2Type";
                    if (str2 != null) {
                        this.A0L = str2;
                        this.A0G = c74d.A0G;
                        this.A04 = c74d.A04;
                        str2 = c74d.A0M;
                        str3 = "cta3Title";
                        if (str2 != null) {
                            this.A0M = str2;
                            str2 = c74d.A0N;
                            str3 = "cta3Type";
                            if (str2 != null) {
                                this.A0N = str2;
                                this.A0B = c74d.A0B;
                                this.A09 = c74d.A09;
                                this.A0O = c74d.A0O;
                                this.A0P = c74d.A0P;
                                this.A0Q = c74d.A0Q;
                                this.A0R = c74d.A0R;
                                this.A05 = c74d.A05;
                                this.A0S = c74d.A0S;
                                this.A0T = c74d.A0T;
                                this.A0X = c74d.A0X;
                                this.A0Y = c74d.A0Y;
                                this.A0A = c74d.A0A;
                                this.A0H = c74d.A0H;
                                this.A06 = c74d.A06;
                                this.A0U = c74d.A0U;
                                this.A0Z = c74d.A0Z;
                                this.A0V = c74d.A0V;
                                this.A08 = c74d.A08;
                                this.A0C = c74d.A0C;
                                this.A0W = Collections.unmodifiableSet(c74d.A0W);
                                CharSequence charSequence = this.A0B;
                                if ((charSequence == null || charSequence.length() == 0) && (((charSequenceA01 = A01()) == null || charSequenceA01.length() == 0) && this.A0E == null)) {
                                    throw AnonymousClass001.A0L("Failed requirement.");
                                }
                                InterfaceC1519178w interfaceC1519178w = this.A09;
                                if (interfaceC1519178w != null && ((c6fsAX7 = interfaceC1519178w.AX7()) == null || (str = c6fsAX7.actionName) == null || str.length() <= 0)) {
                                    throw AnonymousClass001.A0L("Failed requirement.");
                                }
                                if (this.A0E != null && (this.A0I.length() <= 0 || this.A0J.length() <= 0)) {
                                    throw AnonymousClass001.A0L("Failed requirement.");
                                }
                                if (this.A0F != null && (this.A0K.length() <= 0 || this.A0L.length() <= 0)) {
                                    throw AnonymousClass001.A0L("Failed requirement.");
                                }
                                if (this.A0G != null) {
                                    if (this.A0M.length() <= 0 || this.A0N.length() <= 0) {
                                        throw AnonymousClass001.A0L("Failed requirement.");
                                    }
                                    return;
                                }
                                return;
                            }
                        }
                    }
                }
            }
        }
        C2N6.A07(str2, str3);
        throw C0RU.createAndThrow();
    }

    @NeverInline
    public HeterogeneousMap A00() {
        if (this.A0W.contains("metadata")) {
            return this.A0A;
        }
        if (A0a == null) {
            synchronized (this) {
                if (A0a == null) {
                    Parcelable.Creator creator = HeterogeneousMap.CREATOR;
                    A0a = C35811gf.A02();
                }
            }
        }
        return A0a;
    }

    @NeverInline
    public CharSequence A01() {
        if (this.A0W.contains("title")) {
            return this.A0C;
        }
        if (A0b == null) {
            synchronized (this) {
                if (A0b == null) {
                    A0b = "";
                }
            }
        }
        return A0b;
    }

    @NeverInline
    public Integer A02() {
        if (this.A0W.contains("clientBannerButtonLayout")) {
            return this.A0D;
        }
        if (A0c == null) {
            synchronized (this) {
                if (A0c == null) {
                    A0c = C0RG.A00;
                }
            }
        }
        return A0c;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C142566lf) {
                C142566lf c142566lf = (C142566lf) obj;
                if (this.A00 != c142566lf.A00 || this.A01 != c142566lf.A01 || A02() != c142566lf.A02() || !C24750yX.areEqual(this.A07, c142566lf.A07) || !C24750yX.areEqual(this.A0E, c142566lf.A0E) || this.A02 != c142566lf.A02 || !C24750yX.areEqual(this.A0I, c142566lf.A0I) || !C24750yX.areEqual(this.A0J, c142566lf.A0J) || !C24750yX.areEqual(this.A0F, c142566lf.A0F) || this.A03 != c142566lf.A03 || !C24750yX.areEqual(this.A0K, c142566lf.A0K) || !C24750yX.areEqual(this.A0L, c142566lf.A0L) || !C24750yX.areEqual(this.A0G, c142566lf.A0G) || this.A04 != c142566lf.A04 || !C24750yX.areEqual(this.A0M, c142566lf.A0M) || !C24750yX.areEqual(this.A0N, c142566lf.A0N) || !C24750yX.areEqual(this.A0B, c142566lf.A0B) || !C24750yX.areEqual(this.A09, c142566lf.A09) || !C24750yX.areEqual(this.A0O, c142566lf.A0O) || !C24750yX.areEqual(this.A0P, c142566lf.A0P) || !C24750yX.areEqual(this.A0Q, c142566lf.A0Q) || !C24750yX.areEqual(this.A0R, c142566lf.A0R) || this.A05 != c142566lf.A05 || !C24750yX.areEqual(this.A0S, c142566lf.A0S) || !C24750yX.areEqual(this.A0T, c142566lf.A0T) || this.A0X != c142566lf.A0X || this.A0Y != c142566lf.A0Y || !C24750yX.areEqual(A00(), c142566lf.A00()) || !C24750yX.areEqual(this.A0H, c142566lf.A0H) || this.A06 != c142566lf.A06 || !C24750yX.areEqual(this.A0U, c142566lf.A0U) || this.A0Z != c142566lf.A0Z || !C24750yX.areEqual(this.A0V, c142566lf.A0V) || !C24750yX.areEqual(this.A08, c142566lf.A08) || !C24750yX.areEqual(A01(), c142566lf.A01())) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int i = ((this.A00 + 31) * 31) + this.A01;
        Integer numA02 = A02();
        return C2N6.A04(A01(), C2N6.A04(this.A08, C2N6.A04(this.A0V, C2N6.A02(C2N6.A04(this.A0U, (C2N6.A04(this.A0H, C2N6.A04(A00(), C2N6.A02(C2N6.A02(C2N6.A04(this.A0T, C2N6.A04(this.A0S, (C2N6.A04(this.A0R, C2N6.A04(this.A0Q, C2N6.A04(this.A0P, C2N6.A04(this.A0O, C2N6.A04(this.A09, C2N6.A04(this.A0B, C2N6.A04(this.A0N, C2N6.A04(this.A0M, (C2N6.A04(this.A0G, C2N6.A04(this.A0L, C2N6.A04(this.A0K, (C2N6.A04(this.A0F, C2N6.A04(this.A0J, C2N6.A04(this.A0I, (C2N6.A04(this.A0E, C2N6.A04(this.A07, (i * 31) + (numA02 == null ? -1 : numA02.intValue()))) * 31) + this.A02))) * 31) + this.A03))) * 31) + this.A04)))))))) * 31) + this.A05)), this.A0X), this.A0Y))) * 31) + this.A06), this.A0Z))));
    }
}
