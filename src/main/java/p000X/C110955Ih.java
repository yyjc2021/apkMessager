package p000X;

import android.content.Context;
import com.facebook.pushlite.model.PushInfraMetaData;

/* renamed from: X.5Ih, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C110955Ih extends C0JW {
    public Integer A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;
    public final int A04;
    public final int A05;
    public final Context A06;
    public final PushInfraMetaData A07;
    public final InterfaceC163817l6 A08;
    public final InterfaceC163817l6 A09;
    public final String A0A;
    public final String A0B;
    public final String A0C;
    public final String A0D;

    public C110955Ih(Context context, PushInfraMetaData pushInfraMetaData, InterfaceC163817l6 interfaceC163817l6, InterfaceC163817l6 interfaceC163817l62, Integer num, String str, String str2, String str3, String str4, int i, int i2, boolean z, boolean z2, boolean z3) {
        C24750yX.A0G(pushInfraMetaData, 4);
        this.A06 = context;
        this.A09 = interfaceC163817l6;
        this.A08 = interfaceC163817l62;
        this.A07 = pushInfraMetaData;
        this.A0D = str;
        this.A00 = num;
        this.A03 = z;
        this.A02 = z2;
        this.A0C = str2;
        this.A0B = str3;
        this.A0A = str4;
        this.A01 = z3;
        this.A05 = i;
        this.A04 = i2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C110955Ih) {
                C110955Ih c110955Ih = (C110955Ih) obj;
                if (!C24750yX.areEqual(this.A06, c110955Ih.A06) || !C24750yX.areEqual(this.A09, c110955Ih.A09) || !C24750yX.areEqual(this.A08, c110955Ih.A08) || !C24750yX.areEqual(this.A07, c110955Ih.A07) || !C24750yX.areEqual(this.A0D, c110955Ih.A0D) || !C24750yX.areEqual(this.A00, c110955Ih.A00) || this.A03 != c110955Ih.A03 || this.A02 != c110955Ih.A02 || !C24750yX.areEqual(this.A0C, c110955Ih.A0C) || !C24750yX.areEqual(this.A0B, c110955Ih.A0B) || !C24750yX.areEqual(this.A0A, c110955Ih.A0A) || this.A01 != c110955Ih.A01 || this.A05 != c110955Ih.A05 || this.A04 != c110955Ih.A04) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AbstractC56782gY.A01((((((AbstractC56782gY.A01(AbstractC56782gY.A01((AnonymousClass001.A04(this.A0D, AnonymousClass002.A03(this.A07, (((C18N.A06(this.A06) + AnonymousClass001.A00(this.A09)) * 31) + AnonymousClass001.A00(this.A08)) * 31)) + AnonymousClass001.A00(this.A00)) * 31, this.A03), this.A02) + C18P.A05(this.A0C)) * 31) + C18P.A05(this.A0B)) * 31) + AbstractC93734aB.A04(this.A0A)) * 31, this.A01) + this.A05) * 31) + this.A04;
    }
}
