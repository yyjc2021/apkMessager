package p000X;

import com.facebook.inject.FbInjector;
import com.facebook.prefs.shared.FbSharedPreferences;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class FEg extends GED {
    public final C02P A00;
    public final C5R3 A01;
    public final Integer A02;
    public final C5R5 A03;

    public FEg() {
        FbSharedPreferences fbSharedPreferencesA0W = C18P.A0W();
        HOL hol = (HOL) C28231Dh.A01(FbInjector.A00(), 16843);
        C30262EFp c30262EFp = new C30262EFp(9);
        C112895Qz c112895Qz = (C112895Qz) C272118f.A01(49655);
        C0NH c0nhA0O = C18P.A0O();
        C105114wV c105114wV = (C105114wV) C272118f.A01(49466);
        C35720Gzo c35720Gzo = new C35720Gzo();
        this.A07 = ECH.A16();
        super.A00 = Integer.MIN_VALUE;
        super.A03 = fbSharedPreferencesA0W;
        this.A04 = hol;
        this.A08 = c30262EFp;
        this.A06 = c112895Qz;
        super.A01 = c0nhA0O;
        super.A02 = c105114wV;
        this.A05 = c35720Gzo;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C02P c02p = (C02P) AbstractC93734aB.A11();
        C5R3 c5r3 = (C5R3) C272118f.A01(49657);
        C5R5 c5r5 = (C5R5) C272118f.A01(49659);
        Integer num = (Integer) AbstractC272018e.A05(68935);
        this.A00 = c02p;
        this.A01 = c5r3;
        this.A03 = c5r5;
        this.A02 = num;
    }
}
