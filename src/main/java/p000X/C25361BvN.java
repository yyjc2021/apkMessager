package p000X;

import android.content.Context;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.input.phonenumber.countrypicker.CountryIsoList;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.phonenumbers.PhoneNumberUtil;
import com.google.common.collect.ImmutableList;
import java.util.AbstractCollection;

@Deprecated
/* renamed from: X.BvN, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25361BvN extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;
    public C89744Gn A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public CountryIsoList A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC36401HRb A04;

    public C25361BvN() {
        super("MigCountryCodeSelectionList");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1535764451) {
            C41681s6 c41681s6 = c89744Gn.A00.A00;
            String strTrim = ((C27484Cvt) obj).A01.trim();
            if (c41681s6.A02 != null) {
                c41681s6.A0S(AbstractC22360AkL.A0S(strTrim), "updateState:MigCountryCodeSelectionList.updateSearch");
                return null;
            }
        } else if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C25570Byk c25570Byk = (C25570Byk) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A03;
        InterfaceC36401HRb interfaceC36401HRb = this.A04;
        String str = c25570Byk.A02;
        AbstractCollection abstractCollectionA00 = c25570Byk.A01;
        C57162hE c57162hE = c25570Byk.A00;
        C272118f.A01(16469);
        C93994ad c93994adA05 = C93974ab.A05(c41681s6);
        c93994adA05.A2P(fbUserSession);
        C93974ab c93974ab = c93994adA05.A01;
        c93974ab.A0G = false;
        c93994adA05.A2R(migColorScheme);
        C169057vI c169057vIA05 = C169037vG.A05(c41681s6, 0);
        c169057vIA05.A1m(c57162hE);
        Context context = c41681s6.A0C;
        c169057vIA05.A2X(context.getString(2132032661));
        c169057vIA05.A2P(C2IH.A09.textSizeSp);
        c169057vIA05.A01.A0C = AbstractC49822Hj.A04(C29T.A08).A00(context);
        c169057vIA05.A2W(c41681s6.A0E(C25361BvN.class, "MigCountryCodeSelectionList", -1535764451));
        c169057vIA05.A15(0);
        c169057vIA05.A01.A0D = null;
        c169057vIA05.A2T(D14.A01(migColorScheme));
        c169057vIA05.A2S(D14.A00(migColorScheme));
        c169057vIA05.A0K();
        c93974ab.A04 = c169057vIA05.A2N();
        c93994adA05.A2T(interfaceC36401HRb);
        ImmutableList.Builder builder = ImmutableList.builder();
        if (!TextUtils.isEmpty(str)) {
            abstractCollectionA00 = AbstractC1072852c.A00(new C28511Dc1(str, 2), abstractCollectionA00);
        }
        C4GG it = ImmutableList.sortedCopyOf(new C22559Ane(14), abstractCollectionA00).iterator();
        while (it.hasNext()) {
            CYM cym = (CYM) it.next();
            DAl dAlA01 = DAl.A01();
            dAlA01.A07 = migColorScheme;
            dAlA01.A08(cym.A02);
            dAlA01.A07(AbstractC10760Rg.A0Z("+", cym.A00));
            dAlA01.A04 = new DRR(c41681s6, cym, 36);
            builder.add((Object) dAlA01.A05());
        }
        C22957AuU c22957AuUA05 = C22945AuI.A05(c41681s6);
        c22957AuUA05.A2P(ImmutableList.m411of((Object) builder.build()));
        c22957AuUA05.A0K();
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A0K();
        c26uA01.A2O(c93994adA05);
        c26uA01.A2O(c22957AuUA05);
        return c26uA01.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C25570Byk();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C25570Byk c25570Byk = (C25570Byk) abstractC64162vT;
        CountryIsoList countryIsoList = this.A02;
        PhoneNumberUtil phoneNumberUtil = (PhoneNumberUtil) C272118f.A01(131168);
        C1D3 c1d3 = (C1D3) C272118f.A01(16469);
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG it = countryIsoList.A00.iterator();
        while (it.hasNext()) {
            try {
                builder.add((Object) AbstractC26534CfI.A00(c1d3, phoneNumberUtil, AnonymousClass001.A0h(it)));
            } catch (IllegalStateException unused) {
            }
        }
        ImmutableList immutableListBuild = builder.build();
        C57162hE c57162hEA0Q = AbstractC22352AkD.A0Q();
        c25570Byk.A01 = immutableListBuild;
        c25570Byk.A02 = "";
        c25570Byk.A00 = c57162hEA0Q;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A03, this.A00, this.A04};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
