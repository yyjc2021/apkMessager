package p000X;

import java.util.List;
import java.util.Locale;

/* renamed from: X.5NA */
/* loaded from: classes4.dex */
public final class C5NA {
    public final float A00;
    public final float A01;
    public final float A02;
    public final float A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final long A07;
    public final long A08;
    public final C111875Me A09;
    public final C5N0 A0A;
    public final C51572Ove A0B;
    public final C52582Ppp A0C;
    public final C5N9 A0D;
    public final C52361Plz A0E;
    public final QJw A0F;
    public final Integer A0G;
    public final Integer A0H;
    public final Integer A0I;
    public final String A0J;
    public final String A0K;
    public final List A0L;
    public final List A0M;
    public final List A0N;
    public final boolean A0O;

    public C5NA(C111875Me c111875Me, C5N0 c5n0, C51572Ove c51572Ove, C52582Ppp c52582Ppp, C5N9 c5n9, C52361Plz c52361Plz, QJw qJw, Integer num, Integer num2, Integer num3, String str, String str2, List list, List list2, List list3, float f, float f2, float f3, float f4, int i, int i2, int i3, long j, long j2, boolean z) {
        this.A0N = list;
        this.A09 = c111875Me;
        this.A0J = str;
        this.A07 = j;
        this.A0H = num;
        this.A08 = j2;
        this.A0K = str2;
        this.A0M = list2;
        this.A0D = c5n9;
        this.A06 = i;
        this.A05 = i2;
        this.A04 = i3;
        this.A03 = f;
        this.A02 = f2;
        this.A01 = f3;
        this.A00 = f4;
        this.A0B = c51572Ove;
        this.A0C = c52582Ppp;
        this.A0L = list3;
        this.A0I = num2;
        this.A0A = c5n0;
        this.A0O = z;
        this.A0E = c52361Plz;
        this.A0F = qJw;
        this.A0G = num3;
    }

    public String A00(String str) {
        int i;
        StringBuilder sbA0n = AnonymousClass001.A0n(str);
        sbA0n.append(this.A0J);
        sbA0n.append("\n");
        C111875Me c111875Me = this.A09;
        C5NA c5na = (C5NA) c111875Me.A06.A06(this.A08);
        if (c5na != null) {
            String str2 = "\t\tParents: ";
            while (true) {
                sbA0n.append(str2);
                sbA0n.append(c5na.A0J);
                c5na = (C5NA) c111875Me.A06.A06(c5na.A08);
                if (c5na == null) {
                    break;
                }
                str2 = "->";
            }
            sbA0n.append(str);
            sbA0n.append("\n");
        }
        List list = this.A0M;
        if (!list.isEmpty()) {
            sbA0n.append(str);
            sbA0n.append("\tMasks: ");
            sbA0n.append(list.size());
            sbA0n.append("\n");
        }
        int i2 = this.A06;
        if (i2 != 0 && (i = this.A05) != 0) {
            sbA0n.append(str);
            sbA0n.append("\tBackground: ");
            sbA0n.append(String.format(Locale.US, "%dx%d %X\n", C18O.A1a(Integer.valueOf(i2), Integer.valueOf(i), this.A04)));
        }
        List list2 = this.A0N;
        if (!list2.isEmpty()) {
            sbA0n.append(str);
            sbA0n.append("\tShapes:\n");
            for (Object obj : list2) {
                sbA0n.append(str);
                AbstractC93744aC.A1N(obj, "\t\t", "\n", sbA0n);
            }
        }
        return sbA0n.toString();
    }

    public String toString() {
        return A00("");
    }
}
