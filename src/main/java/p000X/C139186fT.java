package p000X;

import android.net.Uri;
import java.util.List;

/* renamed from: X.6fT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C139186fT extends C0JW implements InterfaceC21909AcT {
    public final int A00;
    public final int A01;
    public final Uri A02;
    public final C186328po A03;
    public final C139816gW A04;
    public final InterfaceC22064Af0 A05;
    public final String A06;
    public final String A07;
    public final List A08;
    public final boolean A09;

    public C139186fT(Uri uri, C186328po c186328po, C139816gW c139816gW, InterfaceC22064Af0 interfaceC22064Af0, String str, String str2, List list, int i, int i2, boolean z) {
        C24750yX.A0G(str, 3);
        C24750yX.A0G(str2, 5);
        C24750yX.A0G(list, 10);
        this.A04 = c139816gW;
        this.A05 = interfaceC22064Af0;
        this.A07 = str;
        this.A01 = i;
        this.A06 = str2;
        this.A00 = i2;
        this.A03 = c186328po;
        this.A02 = uri;
        this.A09 = z;
        this.A08 = list;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C139186fT) {
                C139186fT c139186fT = (C139186fT) obj;
                if (!C24750yX.areEqual(this.A04, c139186fT.A04) || !C24750yX.areEqual(this.A05, c139186fT.A05) || !C24750yX.areEqual(this.A07, c139186fT.A07) || this.A01 != c139186fT.A01 || !C24750yX.areEqual(this.A06, c139186fT.A06) || this.A00 != c139186fT.A00 || !C24750yX.areEqual(this.A03, c139186fT.A03) || !C24750yX.areEqual(this.A02, c139186fT.A02) || this.A09 != c139186fT.A09 || !C24750yX.areEqual(this.A08, c139186fT.A08)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        C139816gW c139816gW = this.A04;
        int iHashCode = (c139816gW == null ? 0 : c139816gW.hashCode()) * 31;
        InterfaceC22064Af0 interfaceC22064Af0 = this.A05;
        int iHashCode2 = (((((((((iHashCode + (interfaceC22064Af0 == null ? 0 : interfaceC22064Af0.hashCode())) * 31) + this.A07.hashCode()) * 31) + this.A01) * 31) + this.A06.hashCode()) * 31) + this.A00) * 31;
        C186328po c186328po = this.A03;
        int iHashCode3 = (iHashCode2 + (c186328po == null ? 0 : c186328po.hashCode())) * 31;
        Uri uri = this.A02;
        return ((((iHashCode3 + (uri != null ? uri.hashCode() : 0)) * 31) + AbstractC56782gY.A02(this.A09)) * 31) + this.A08.hashCode();
    }

    public C139186fT() {
        this(null, null, null, null, "", "", C17700kr.A00, Integer.MAX_VALUE, Integer.MAX_VALUE, false);
    }
}
