package com.facebook.messaging.business.search.model;

import com.facebook.user.model.Name;
import p000X.AbstractC56782gY;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C13850cW;
import p000X.C18N;
import p000X.C18P;
import p000X.C18Q;
import p000X.C24750yX;
import p000X.C3EZ;
import p000X.GJD;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class PlatformSearchUserData extends PlatformSearchData {
    public final GJD A00;
    public final Integer A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final boolean A07;
    public final boolean A08;

    public PlatformSearchUserData(GJD gjd) {
        Name name;
        String str = gjd.A08;
        if (str == null) {
            throw AnonymousClass001.A0P("User id can't be null");
        }
        String str2 = gjd.A09;
        Integer num = gjd.A03;
        String str3 = gjd.A06;
        String str4 = gjd.A05;
        boolean z = gjd.A0B;
        boolean z2 = gjd.A0A;
        String str5 = gjd.A07;
        try {
            name = gjd.A01;
        } catch (C13850cW unused) {
            String str6 = gjd.A08;
            gjd.A01 = new Name(str6 == null ? "" : str6);
        }
        if (name == null) {
            C24750yX.A0O("name");
            throw C0RU.createAndThrow();
        }
        C24750yX.A0F(name.toString());
        Name name2 = gjd.A01;
        if (name2 == null) {
            C24750yX.A0O("name");
            throw C0RU.createAndThrow();
        }
        super.A01 = name2;
        super.A02 = gjd.A02;
        super.A00 = gjd.A00;
        super.A03 = gjd.A04;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A05 = str;
        this.A06 = str2;
        this.A01 = num;
        this.A03 = str3;
        this.A02 = str4;
        this.A08 = z;
        this.A07 = z2;
        this.A04 = str5;
        this.A00 = gjd;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PlatformSearchUserData) {
                PlatformSearchUserData platformSearchUserData = (PlatformSearchUserData) obj;
                if (!C24750yX.areEqual(this.A05, platformSearchUserData.A05) || !C24750yX.areEqual(this.A06, platformSearchUserData.A06) || this.A01 != platformSearchUserData.A01 || !C24750yX.areEqual(this.A03, platformSearchUserData.A03) || !C24750yX.areEqual(this.A02, platformSearchUserData.A02) || this.A08 != platformSearchUserData.A08 || this.A07 != platformSearchUserData.A07 || !C24750yX.areEqual(this.A04, platformSearchUserData.A04) || !C24750yX.areEqual(this.A00, platformSearchUserData.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = (AbstractC93734aB.A03(this.A05) + C18P.A05(this.A06)) * 31;
        Integer num = this.A01;
        return C18N.A07(this.A00, (AbstractC56782gY.A01(AbstractC56782gY.A01((((((iA03 + (num == null ? 0 : C18Q.A03(num, C3EZ.A00(num)))) * 31) + C18P.A05(this.A03)) * 31) + C18P.A05(this.A02)) * 31, this.A08), this.A07) + AbstractC93734aB.A04(this.A04)) * 31);
    }
}
