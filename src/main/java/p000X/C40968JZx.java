package p000X;

import android.net.Uri;
import com.facebook.payments.currency.CurrencyAmount;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.Set;

/* renamed from: X.JZx */
/* loaded from: classes8.dex */
public final class C40968JZx {
    public static volatile CurrencyAmount A0H;
    public final Uri A00;
    public final C58462jc A01;
    public final C40283J8d A02;
    public final I6E A03;
    public final C45908LmE A04;
    public final ImmutableList A05;
    public final ImmutableList A06;
    public final ImmutableList A07;
    public final Boolean A08;
    public final Integer A09;
    public final String A0A;
    public final String A0B;
    public final String A0C;
    public final String A0D;
    public final String A0E;
    public final CurrencyAmount A0F;
    public final Set A0G;

    public C40968JZx(Uri uri, C58462jc c58462jc, CurrencyAmount currencyAmount, C40283J8d c40283J8d, I6E i6e, C45908LmE c45908LmE, ImmutableList immutableList, ImmutableList immutableList2, ImmutableList immutableList3, Boolean bool, Integer num, String str, String str2, String str3, String str4, String str5, Set set) {
        C2N6.A07(immutableList, "actions");
        this.A05 = immutableList;
        this.A0F = currencyAmount;
        this.A03 = i6e;
        this.A02 = c40283J8d;
        this.A06 = immutableList2;
        C2N6.A07(num, "facepileTotal");
        this.A09 = num;
        C2N6.A07(immutableList3, "facepileUris");
        this.A07 = immutableList3;
        this.A00 = uri;
        C2N6.A07(str, "infoText");
        this.A0A = str;
        this.A01 = c58462jc;
        this.A0B = str2;
        this.A0C = str3;
        this.A0D = str4;
        C2N6.A07(bool, "shouldHideDetails");
        this.A08 = bool;
        C2N6.A07(str5, "statusText");
        this.A0E = str5;
        this.A04 = c45908LmE;
        this.A0G = Collections.unmodifiableSet(set);
    }

    public CurrencyAmount A00() {
        if (this.A0G.contains("amount")) {
            return this.A0F;
        }
        if (A0H == null) {
            synchronized (this) {
                if (A0H == null) {
                    A0H = new CurrencyAmount("USD", 0L);
                }
            }
        }
        return A0H;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40968JZx) {
                C40968JZx c40968JZx = (C40968JZx) obj;
                if (!C24750yX.areEqual(this.A05, c40968JZx.A05) || !C24750yX.areEqual(A00(), c40968JZx.A00()) || !C24750yX.areEqual(this.A03, c40968JZx.A03) || !C24750yX.areEqual(this.A02, c40968JZx.A02) || !C24750yX.areEqual(this.A06, c40968JZx.A06) || !C24750yX.areEqual(this.A09, c40968JZx.A09) || !C24750yX.areEqual(this.A07, c40968JZx.A07) || !C24750yX.areEqual(this.A00, c40968JZx.A00) || !C24750yX.areEqual(this.A0A, c40968JZx.A0A) || !C24750yX.areEqual(this.A01, c40968JZx.A01) || !C24750yX.areEqual(this.A0B, c40968JZx.A0B) || !C24750yX.areEqual(this.A0C, c40968JZx.A0C) || !C24750yX.areEqual(this.A0D, c40968JZx.A0D) || !C24750yX.areEqual(this.A08, c40968JZx.A08) || !C24750yX.areEqual(this.A0E, c40968JZx.A0E) || !C24750yX.areEqual(this.A04, c40968JZx.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A04, C2N6.A04(this.A0E, C2N6.A04(this.A08, C2N6.A04(this.A0D, C2N6.A04(this.A0C, C2N6.A04(this.A0B, C2N6.A04(this.A01, C2N6.A04(this.A0A, C2N6.A04(this.A00, C2N6.A04(this.A07, C2N6.A04(this.A09, C2N6.A04(this.A06, C2N6.A04(this.A02, C2N6.A04(this.A03, C2N6.A04(A00(), C2N6.A03(this.A05)))))))))))))) * 31 * 31));
    }
}
