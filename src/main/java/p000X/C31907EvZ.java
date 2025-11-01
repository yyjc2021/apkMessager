package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.facebook.messaging.search.constants.FreeFormDataSourceIdentifier;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.secure.strictmodedi.StrictModeDI;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* renamed from: X.EvZ, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31907EvZ extends C1H4 {
    public FbUserSession A00;
    public C1GB A01;
    public C5E6 A02;
    public MigColorScheme A03;

    /* JADX WARN: Removed duplicated region for block: B:101:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0218  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        EnumC36231hP enumC36231hP;
        EL0 el0;
        String strA0e;
        String string;
        String strA0n;
        int iOrdinal;
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C2H4 c2h4A00 = C1GB.A00(c41681s6A0N);
        c2h4A00.A00(this.A01);
        MigColorScheme migColorScheme = this.A03;
        C5E6 c5e6 = this.A02;
        String str = c5e6.A06;
        InterfaceC36423HSd interfaceC36423HSd = c5e6.A02;
        if (str == null || !(interfaceC36423HSd instanceof EL0)) {
            str = null;
        } else {
            EL0 el02 = (EL0) interfaceC36423HSd;
            if (el02 != null) {
                AbstractC33289Fn5 abstractC33289Fn5 = AbstractC33289Fn5.$redex_init_class;
                switch (el02.ordinal()) {
                }
            }
        }
        String strA0Z = interfaceC36423HSd == EL0.A11 ? null : AbstractC10760Rg.A0Z("rank section: ", interfaceC36423HSd.AxF());
        DataSourceIdentifier dataSourceIdentifier = c5e6.A00;
        String strA0Z2 = (dataSourceIdentifier == ClientDataSourceIdentifier.A0l || dataSourceIdentifier == ClientDataSourceIdentifier.A10) ? null : AbstractC10760Rg.A0Z("data source: ", dataSourceIdentifier.AxF());
        C51b c51b = c5e6.A01;
        C2B8 c2b8 = c5e6.A03;
        C272118f.A01(66086);
        if (c2b8 == C2B8.A03 && (interfaceC36423HSd instanceof EL0)) {
            AbstractC33313FnT abstractC33313FnT = AbstractC33313FnT.$redex_init_class;
            int iOrdinal2 = ((EL0) interfaceC36423HSd).ordinal();
            if (iOrdinal2 == 44 || iOrdinal2 == 45 || iOrdinal2 == 43) {
                enumC36231hP = EnumC36231hP.A0H;
            } else if (iOrdinal2 == 47 || iOrdinal2 == 46) {
                enumC36231hP = EnumC36231hP.A03;
            }
        } else if (c51b != null) {
            AbstractC33313FnT abstractC33313FnT2 = AbstractC33313FnT.$redex_init_class;
            int iOrdinal3 = c51b.ordinal();
            if (iOrdinal3 != 0) {
                enumC36231hP = iOrdinal3 != 2 ? iOrdinal3 != 3 ? iOrdinal3 == 8 ? EnumC36231hP.A0P : EnumC36231hP.A0S : EnumC36231hP.A0A : EnumC36231hP.A0O;
            } else if (!(interfaceC36423HSd instanceof EL0) || (el0 = (EL0) interfaceC36423HSd) == null) {
                enumC36231hP = EnumC36231hP.A08;
            } else {
                AbstractC33289Fn5 abstractC33289Fn52 = AbstractC33289Fn5.$redex_init_class;
                int iOrdinal4 = el0.ordinal();
                if (iOrdinal4 == 1 || iOrdinal4 == 2 || iOrdinal4 == 3 || iOrdinal4 == 4 || iOrdinal4 == 5) {
                    enumC36231hP = EnumC36231hP.A09;
                }
            }
        }
        Double d = c5e6.A05;
        if (d == null || AbstractC34257GFb.A01(dataSourceIdentifier)) {
            strA0e = null;
        } else {
            NumberFormat numberFormat = NumberFormat.getInstance(Locale.US);
            numberFormat.setMaximumFractionDigits(4);
            numberFormat.setMinimumFractionDigits(4);
            numberFormat.setRoundingMode(RoundingMode.FLOOR);
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append(enumC36231hP);
            sbA0k.append(' ');
            strA0e = AnonymousClass001.A0e(numberFormat.format(d.doubleValue()), sbA0k);
        }
        boolean z = c5e6.A07;
        Boolean bool = c5e6.A04;
        if (bool == null || (string = bool.toString()) == null) {
            string = StrictModeDI.empty;
        }
        if (c51b == null || !((iOrdinal = c51b.ordinal()) == 9 || iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2)) {
            strA0n = null;
        } else {
            StringBuilder sbA0k2 = AnonymousClass001.A0k();
            sbA0k2.append("isCutover = ");
            sbA0k2.append(z);
            strA0n = C18P.A0n(", default e2ee = ", string, sbA0k2);
        }
        List listA1H = AbstractC16250gj.A1H(str, strA0Z, strA0Z2, strA0e, strA0n);
        C5E6 c5e62 = this.A02;
        DataSourceIdentifier dataSourceIdentifier2 = c5e62.A00;
        InterfaceC36423HSd interfaceC36423HSd2 = c5e62.A02;
        int iAqZ = migColorScheme.AqZ();
        int iAw7 = migColorScheme.Aw7();
        int iAc0 = migColorScheme.Ac0();
        int iB8D = migColorScheme.B8D();
        int iAcW = migColorScheme.AcW();
        int iBHB = migColorScheme.BHB();
        if (dataSourceIdentifier2 != ClientDataSourceIdentifier.A0q) {
            if (dataSourceIdentifier2 == ClientDataSourceIdentifier.A0h) {
                iB8D = iAw7;
            } else if (dataSourceIdentifier2 == ClientDataSourceIdentifier.A0s) {
                iB8D = iAc0;
            } else if (AbstractC34257GFb.A00(dataSourceIdentifier2) || interfaceC36423HSd2 == EL0.A0R) {
                iB8D = iAqZ;
            } else if (!AbstractC34257GFb.A01(dataSourceIdentifier2)) {
                iB8D = iBHB;
                if (dataSourceIdentifier2 instanceof FreeFormDataSourceIdentifier) {
                    iB8D = iAcW;
                }
            }
        }
        C29Y c29y = C29X.A02;
        C2GD c2gd = C2GD.ABSOLUTE;
        Integer num = C0RG.A0Y;
        C29X c29xA01 = C61692qy.A01(null, num, c2gd, 1);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(0.0d);
        Integer num2 = C0RG.A01;
        C29X c29xA00 = C61682qx.A00(c29xA01, num2, 1, jDoubleToRawLongBits);
        C41681s6 c41681s6 = c2h4A00.A00;
        C2H4 c2h4A002 = C1GB.A00(c41681s6);
        Integer num3 = C0RG.A00;
        C29X c29xA002 = C61672qw.A00(C61682qx.A00(AbstractC165637oT.A0Q(null, num3, iB8D, 2), num3, 0, AbstractC165627oS.A0B()), num2, 100.0f, 0);
        C41681s6 c41681s62 = c2h4A002.A00;
        c2h4A002.A00(C2H5.A0Q(c41681s62, c29xA002));
        C29X c29xA003 = C61682qx.A00(C61682qx.A00(C61692qy.A01(null, num, c2gd, 1), C0RG.A0N, 1, jDoubleToRawLongBits), num, 1, jDoubleToRawLongBits);
        C2H4 c2h4A003 = C1GB.A00(c41681s62);
        Iterator it = listA1H.iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            c2h4A003.A00(strA0h != null ? new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, null, C29W.A07, EnumC49722Gy.A04, C29V.A07, null, C29T.A0B, migColorScheme, null, strA0h, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false) : null);
        }
        AbstractC165627oS.A1I(C2H5.A0F(c41681s62, c2h4A003, c29xA003), c41681s6, c2h4A002, c2h4A00, c29xA00);
        return C2H5.A03(c41681s6A0N, c2h4A00);
    }
}
