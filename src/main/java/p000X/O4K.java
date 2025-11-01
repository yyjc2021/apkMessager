package p000X;

import com.facebook.common.locale.Country;
import com.facebookpay.form.cell.text.TextValidatorParams;
import com.facebookpay.form.model.AddressFormFieldsConfig;
import com.facebookpay.form.model.FormCountry;
import com.facebookpay.form.model.FormField;
import com.facebookpay.offsite.models.message.ServerW3CShippingAddressConstants;
import com.google.common.base.Function;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class O4K implements Function {
    public static final O4K A00 = new O4K();

    public static TextValidatorParams A00(Integer num, String str, String str2, int i) {
        C24750yX.A0G(num, 1);
        TextValidatorParams textValidatorParams = new TextValidatorParams();
        textValidatorParams.A02 = num;
        textValidatorParams.A04 = str;
        textValidatorParams.A03 = str2;
        textValidatorParams.A01 = i;
        return textValidatorParams;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0217  */
    @Override // com.google.common.base.Function
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        ImmutableList immutableListBuild;
        Integer num;
        EnumC46626MIi enumC46626MIiBLT;
        Integer num2;
        String str;
        int i;
        int i2;
        TextValidatorParams textValidatorParamsA00;
        InterfaceC50759Odp interfaceC50759OdpAo5;
        InterfaceC50797OeR interfaceC50797OeR = (InterfaceC50797OeR) obj;
        AddressFormFieldsConfig addressFormFieldsConfig = null;
        ImmutableList.m410of();
        ImmutableList.Builder builder = ImmutableList.builder();
        if (interfaceC50797OeR == null) {
            immutableListBuild = ImmutableList.m410of();
        } else {
            InterfaceC50760Odq interfaceC50760OdqAo8 = interfaceC50797OeR.Ao8();
            if (interfaceC50760OdqAo8 != null && (interfaceC50759OdpAo5 = interfaceC50760OdqAo8.Ao5()) != null) {
                Iterator<E> it = interfaceC50759OdpAo5.BDa().iterator();
                while (it.hasNext()) {
                    builder.add((Object) ((InterfaceC50758Odo) it.next()).A9w());
                }
            }
            InterfaceC50761Odr interfaceC50761OdrB4x = interfaceC50797OeR.B4x();
            if (interfaceC50761OdrB4x != null) {
                InterfaceC50796OeQ interfaceC50796OeQA9e = interfaceC50761OdrB4x.A9e();
                C24750yX.A0G(interfaceC50796OeQA9e, 0);
                Country countryA00 = Country.A00(Country.A00(null, "US"), interfaceC50796OeQA9e.AjA());
                C24750yX.A0C(countryA00);
                ImmutableList immutableListAgt = interfaceC50796OeQA9e.Agt();
                ArrayList<InterfaceC50795OeP> arrayListA0t = AnonymousClass001.A0t();
                Iterator<E> it2 = immutableListAgt.iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    InterfaceC50795OeP interfaceC50795OeP = (InterfaceC50795OeP) next;
                    String strAgr = interfaceC50795OeP.Agr();
                    if (strAgr != null && strAgr.length() != 0 && !AbstractC18140lj.A0a(interfaceC50795OeP.Agr(), "default")) {
                        arrayListA0t.add(next);
                    }
                }
                ArrayList arrayListA1R = AnonymousClass177.A1R(arrayListA0t);
                for (InterfaceC50795OeP interfaceC50795OeP2 : arrayListA0t) {
                    Country countryA002 = Country.A00(Country.A00(null, "US"), interfaceC50795OeP2.Agr());
                    C24750yX.A0C(countryA002);
                    ImmutableList immutableListApU = interfaceC50795OeP2.ApU();
                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                    Iterator<E> it3 = immutableListApU.iterator();
                    while (it3.hasNext()) {
                        InterfaceC50823Oer interfaceC50823OerA9r = ((InterfaceC50754Odk) it3.next()).A9r();
                        if (interfaceC50823OerA9r.Aoj() != null && interfaceC50823OerA9r.AvF() != null && interfaceC50823OerA9r.B5n() != null) {
                            String strAoj = interfaceC50823OerA9r.Aoj();
                            if (strAoj == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            String strAvF = interfaceC50823OerA9r.AvF();
                            if (strAvF == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            String strB5n = interfaceC50823OerA9r.B5n();
                            if (strB5n == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            String strAmf = interfaceC50823OerA9r.Amf();
                            boolean zBZj = interfaceC50823OerA9r.BZj();
                            ImmutableList immutableListBMZ = interfaceC50823OerA9r.BMZ();
                            boolean zBZj2 = interfaceC50823OerA9r.BZj();
                            String strAoj2 = interfaceC50823OerA9r.Aoj();
                            if (strAoj2 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            String strAmf2 = interfaceC50823OerA9r.Amf();
                            boolean zAreEqual = C24750yX.areEqual(interfaceC50795OeP2.Agr(), "US");
                            boolean zAreEqual2 = C24750yX.areEqual(interfaceC50823OerA9r.Aoj(), "state");
                            ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                            if (!zBZj2) {
                                int iHashCode = strAoj2.hashCode();
                                switch (iHashCode) {
                                    case -1881886578:
                                        i = 2132019818;
                                        if (!strAoj2.equals("street1")) {
                                            i = 0;
                                            break;
                                        }
                                        break;
                                    case -1677176261:
                                        str = "full_name";
                                        i = 2132019826;
                                        if (!strAoj2.equals(str)) {
                                        }
                                        break;
                                    case -612351174:
                                        i = 2132019827;
                                        if (!strAoj2.equals("phone_number")) {
                                        }
                                        break;
                                    case 120609:
                                        i = 2132019834;
                                        if (!strAoj2.equals(ServerW3CShippingAddressConstants.POSTAL_CODE)) {
                                        }
                                        break;
                                    case 3053931:
                                        i = 2132019821;
                                        if (!strAoj2.equals(ServerW3CShippingAddressConstants.CITY)) {
                                        }
                                        break;
                                    case 96619420:
                                        i = 2132019823;
                                        if (!strAoj2.equals("email")) {
                                        }
                                        break;
                                    case 109757585:
                                        i = 2132019829;
                                        if (!strAoj2.equals("state")) {
                                        }
                                        break;
                                    case 553963973:
                                        str = "care_of";
                                        i = 2132019826;
                                        if (!strAoj2.equals(str)) {
                                        }
                                        break;
                                }
                                if (strAmf2 == null || strAmf2.length() == 0) {
                                    Integer num3 = C0RG.A0Y;
                                    switch (iHashCode) {
                                        case -1881886578:
                                            boolean zEquals = strAoj2.equals("street1");
                                            i2 = 2132019832;
                                            if (!zEquals) {
                                                i2 = 0;
                                                break;
                                            }
                                            break;
                                        case -1881886577:
                                            boolean zEquals2 = strAoj2.equals("street2");
                                            i2 = 2132019833;
                                            if (!zEquals2) {
                                            }
                                            break;
                                        case -1677176261:
                                            boolean zEquals3 = strAoj2.equals("full_name");
                                            i2 = 2132019825;
                                            if (!zEquals3) {
                                            }
                                            break;
                                        case -612351174:
                                            boolean zEquals4 = strAoj2.equals("phone_number");
                                            i2 = 2132019828;
                                            if (!zEquals4) {
                                            }
                                            break;
                                        case 120609:
                                            boolean zEquals5 = strAoj2.equals(ServerW3CShippingAddressConstants.POSTAL_CODE);
                                            i2 = 2132019819;
                                            if (!zEquals5) {
                                            }
                                            break;
                                        case 3053931:
                                            boolean zEquals6 = strAoj2.equals(ServerW3CShippingAddressConstants.CITY);
                                            i2 = 2132019822;
                                            if (!zEquals6) {
                                            }
                                            break;
                                        case 96619420:
                                            boolean zEquals7 = strAoj2.equals("email");
                                            i2 = 2132019824;
                                            if (!zEquals7) {
                                            }
                                            break;
                                        case 109757585:
                                            boolean zEquals8 = strAoj2.equals("state");
                                            i2 = 2132019830;
                                            if (!zEquals8) {
                                            }
                                            break;
                                        case 553963973:
                                            boolean zEquals9 = strAoj2.equals("care_of");
                                            i2 = 2132019820;
                                            if (!zEquals9) {
                                            }
                                            break;
                                    }
                                    textValidatorParamsA00 = A00(num3, "", null, i2);
                                } else {
                                    textValidatorParamsA00 = A00(C0RG.A0Y, "", strAmf2, 0);
                                }
                                textValidatorParamsA00.A00 = i;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0t3.add(textValidatorParamsA00);
                            }
                            if (zAreEqual && zAreEqual2) {
                                TextValidatorParams textValidatorParamsA002 = A00(C0RG.A0j, "", null, 2132019831);
                                textValidatorParamsA002.A00 = 0;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0t3.add(textValidatorParamsA002);
                            }
                            ArrayList arrayListA0t4 = AnonymousClass001.A0t();
                            Iterator<E> it4 = immutableListBMZ.iterator();
                            while (it4.hasNext()) {
                                InterfaceC50807Oeb interfaceC50807OebA9s = ((InterfaceC50755Odl) it4.next()).A9s();
                                if (interfaceC50807OebA9s.BLT() != null && interfaceC50807OebA9s.getValue() != null && interfaceC50807OebA9s.Amf() != null && (enumC46626MIiBLT = interfaceC50807OebA9s.BLT()) != null) {
                                    int iOrdinal = enumC46626MIiBLT.ordinal();
                                    if (iOrdinal == 4) {
                                        num2 = C0RG.A00;
                                    } else if (iOrdinal == 3) {
                                        num2 = C0RG.A01;
                                    } else if (iOrdinal == 2) {
                                        num2 = C0RG.A0C;
                                    } else if (iOrdinal == 5) {
                                        num2 = C0RG.A0N;
                                    } else {
                                        continue;
                                    }
                                    String value = interfaceC50807OebA9s.getValue();
                                    if (value == null) {
                                        throw AnonymousClass001.A0P("Required value was null.");
                                    }
                                    TextValidatorParams textValidatorParamsA003 = A00(num2, value, interfaceC50807OebA9s.Amf(), 0);
                                    textValidatorParamsA003.A00 = 0;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA0t4.add(textValidatorParamsA003);
                                }
                            }
                            arrayListA0t3.addAll(arrayListA0t4);
                            EnumC46627MIj enumC46627MIjBMo = interfaceC50823OerA9r.BMo();
                            if (enumC46627MIjBMo != null) {
                                switch (enumC46627MIjBMo.ordinal()) {
                                    case 1:
                                        num = C0RG.A00;
                                        break;
                                    case 2:
                                        num = C0RG.A01;
                                        break;
                                    case 3:
                                        num = C0RG.A0C;
                                        break;
                                    case 4:
                                    default:
                                        num = C0RG.A0N;
                                        break;
                                    case 5:
                                        num = C0RG.A0Y;
                                        break;
                                }
                                C24750yX.A0G(num, 7);
                                FormField formField = new FormField();
                                formField.A02 = strAoj;
                                formField.A03 = strAvF;
                                formField.A04 = strB5n;
                                formField.A01 = strAmf;
                                formField.A06 = zBZj;
                                formField.A05 = arrayListA0t3;
                                formField.A00 = num;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0t2.add(formField);
                            }
                        }
                    }
                    C18P.A1I(countryA002, arrayListA0t2);
                    FormCountry formCountry = new FormCountry();
                    formCountry.A00 = countryA002;
                    formCountry.A01 = arrayListA0t2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA1R.add(formCountry);
                }
                addressFormFieldsConfig = new AddressFormFieldsConfig(countryA00, arrayListA1R);
            }
            immutableListBuild = builder.build();
        }
        C2N6.A07(immutableListBuild, "addresses");
        C46969MYo c46969MYo = new C46969MYo();
        C2N6.A07(immutableListBuild, "addresses");
        c46969MYo.A01 = immutableListBuild;
        c46969MYo.A00 = addressFormFieldsConfig;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c46969MYo;
    }
}
