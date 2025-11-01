package p000X;

import java.util.Collections;
import java.util.List;

/* loaded from: classes10.dex */
public final class QXX {
    public final float A00;
    public final float A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final String A0A;
    public final List A0B;
    public final List A0C;
    public final List A0D;
    public final List A0E;
    public final boolean A0F;
    public final boolean A0G;

    public QXX(String str, String str2, String str3, String str4, String str5, List list, List list2, List list3, List list4, float f, float f2, int i, int i2, int i3, int i4, boolean z, boolean z2) {
        this.A04 = i;
        this.A05 = i2;
        this.A0D = Collections.unmodifiableList(list);
        this.A0B = Collections.unmodifiableList(list2);
        this.A0C = Collections.unmodifiableList(list3);
        this.A0E = Collections.unmodifiableList(list4);
        this.A09 = str;
        this.A0A = str2;
        this.A08 = str3;
        this.A0F = z;
        this.A0G = z2;
        this.A03 = i3;
        this.A02 = i4;
        this.A01 = f;
        this.A00 = f2;
        this.A07 = str4;
        this.A06 = str5;
    }

    public static List A00(C6NL c6nl) {
        return ((QXX) ((QOF) c6nl.A0P.get(0)).A03.get(0)).A0D;
    }
}
