package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.auth.dynamicdescriptor.params.DynamicDescriptorParams;

/* loaded from: classes9.dex */
public abstract class LSh extends C62082rd {
    public static final String __redex_internal_original_name = "DynamicDescriptorBaseFragment";
    public DynamicDescriptorParams A00;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:145:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x014d  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        DynamicDescriptorParams dynamicDescriptorParams;
        int i;
        Object[] objArr;
        String strA0q;
        int i2;
        String str;
        String str2;
        int i3;
        DynamicDescriptorParams dynamicDescriptorParams2;
        String strA0x;
        String str3;
        int i4;
        int iA02 = C0DX.A02(-807036870);
        boolean z = this instanceof C46314Lwa;
        View viewA0C = ECF.A0C(layoutInflater, viewGroup, z ? C01932._name_removed__res_0x7f1e017c : this instanceof C46311LwX ? C01932._name_removed__res_0x7f1e017e : this instanceof C46313LwZ ? C01932._name_removed__res_0x7f1e017d : C01932._name_removed__res_0x7f1e017b);
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null) {
            this.A00 = (DynamicDescriptorParams) bundle2.getParcelable("Params_Key");
            TextView textViewA0D = ECF.A0D(viewA0C, R.id._name_removed__res_0x7f0b065c);
            if (textViewA0D != null && (dynamicDescriptorParams2 = this.A00) != null) {
                if (z) {
                    strA0x = AbstractC22354AkF.A0x(this, 2132021351);
                } else {
                    if (this instanceof C46311LwX) {
                        String str4 = dynamicDescriptorParams2.A0B;
                        if (AbstractC44810L6p.A01(str4) == 0) {
                            throw AnonymousClass001.A0P("Entry point cannot be empty string!");
                        }
                        switch (str4.hashCode()) {
                            case -1945468359:
                                if (str4.equals("p2p_send")) {
                                    i4 = 2132029948;
                                    strA0x = AbstractC22354AkF.A0x(this, i4);
                                    break;
                                }
                                throw AbstractC10760Rg.A04("Unknown entryPoint ", str4);
                            case 3009503:
                                str3 = "aymt";
                                if (str4.equals(str3)) {
                                    i4 = 2132021349;
                                    strA0x = AbstractC22354AkF.A0x(this, i4);
                                    break;
                                }
                                throw AbstractC10760Rg.A04("Unknown entryPoint ", str4);
                            case 130106941:
                                str3 = "boost_screen_load";
                                if (str4.equals(str3)) {
                                }
                                throw AbstractC10760Rg.A04("Unknown entryPoint ", str4);
                            case 1731733506:
                                str3 = "boost_load";
                                if (str4.equals(str3)) {
                                }
                                throw AbstractC10760Rg.A04("Unknown entryPoint ", str4);
                            case 1788783896:
                                str3 = "boost_create";
                                if (str4.equals(str3)) {
                                }
                                throw AbstractC10760Rg.A04("Unknown entryPoint ", str4);
                            default:
                                throw AbstractC10760Rg.A04("Unknown entryPoint ", str4);
                        }
                    }
                    if (this instanceof C46313LwZ) {
                        C46313LwZ c46313LwZ = (C46313LwZ) this;
                        strA0x = AbstractC22354AkF.A0x(c46313LwZ, c46313LwZ.A00 ? 2132022776 : 2132021346);
                    } else {
                        strA0x = AbstractC22354AkF.A0x(this, 2132021340);
                    }
                }
                textViewA0D.setText(strA0x);
            }
            TextView textViewA0D2 = ECF.A0D(viewA0C, R.id._name_removed__res_0x7f0b065b);
            if (textViewA0D2 != null && (dynamicDescriptorParams = this.A00) != null) {
                if (z) {
                    i = 2132021350;
                    objArr = new Object[]{dynamicDescriptorParams.A04, dynamicDescriptorParams.A0C, dynamicDescriptorParams.A09, dynamicDescriptorParams.A03};
                } else {
                    if (this instanceof C46311LwX) {
                        String str5 = dynamicDescriptorParams.A0B;
                        if (AbstractC44810L6p.A01(str5) == 0) {
                            throw AnonymousClass001.A0P("Entry point cannot be empty string!");
                        }
                        switch (str5.hashCode()) {
                            case -1945468359:
                                if (str5.equals("p2p_send")) {
                                    i3 = 2132029947;
                                    strA0q = AbstractC22354AkF.A0x(this, i3);
                                    break;
                                }
                                throw AbstractC10760Rg.A04("Unknown entryPoint ", str5);
                            case 3009503:
                                str2 = "aymt";
                                if (str5.equals(str2)) {
                                    i3 = 2132021348;
                                    strA0q = AbstractC22354AkF.A0x(this, i3);
                                    break;
                                }
                                throw AbstractC10760Rg.A04("Unknown entryPoint ", str5);
                            case 130106941:
                                str2 = "boost_screen_load";
                                if (str5.equals(str2)) {
                                }
                                throw AbstractC10760Rg.A04("Unknown entryPoint ", str5);
                            case 1731733506:
                                str2 = "boost_load";
                                if (str5.equals(str2)) {
                                }
                                throw AbstractC10760Rg.A04("Unknown entryPoint ", str5);
                            case 1788783896:
                                str2 = "boost_create";
                                if (str5.equals(str2)) {
                                }
                                throw AbstractC10760Rg.A04("Unknown entryPoint ", str5);
                            default:
                                throw AbstractC10760Rg.A04("Unknown entryPoint ", str5);
                        }
                    }
                    if (this instanceof C46313LwZ) {
                        C46313LwZ c46313LwZ2 = (C46313LwZ) this;
                        String str6 = ((LSh) c46313LwZ2).A00.A0B;
                        if (AbstractC44810L6p.A01(str6) == 0) {
                            throw AnonymousClass001.A0P("Entry point cannot be empty string!");
                        }
                        switch (str6.hashCode()) {
                            case -1945468359:
                                if (str6.equals("p2p_send")) {
                                    strA0q = AbstractC22356AkH.A0q(c46313LwZ2, ((LSh) c46313LwZ2).A00.A03, 2132029946);
                                    i2 = 2132029951;
                                    String string = c46313LwZ2.getString(i2);
                                    if (c46313LwZ2.A00) {
                                        strA0q = string;
                                        break;
                                    }
                                }
                                throw AbstractC10760Rg.A04("Unknown entryPoint ", str6);
                            case 3009503:
                                str = "aymt";
                                if (str6.equals(str)) {
                                    strA0q = AbstractC22356AkH.A0q(c46313LwZ2, ((LSh) c46313LwZ2).A00.A03, 2132021345);
                                    i2 = 2132022775;
                                    String string2 = c46313LwZ2.getString(i2);
                                    if (c46313LwZ2.A00) {
                                    }
                                }
                                throw AbstractC10760Rg.A04("Unknown entryPoint ", str6);
                            case 130106941:
                                str = "boost_screen_load";
                                if (str6.equals(str)) {
                                }
                                throw AbstractC10760Rg.A04("Unknown entryPoint ", str6);
                            case 1731733506:
                                str = "boost_load";
                                if (str6.equals(str)) {
                                }
                                throw AbstractC10760Rg.A04("Unknown entryPoint ", str6);
                            case 1788783896:
                                str = "boost_create";
                                if (str6.equals(str)) {
                                }
                                throw AbstractC10760Rg.A04("Unknown entryPoint ", str6);
                            default:
                                throw AbstractC10760Rg.A04("Unknown entryPoint ", str6);
                        }
                    }
                    i = 2132021339;
                    objArr = new Object[]{dynamicDescriptorParams.A03, dynamicDescriptorParams.A04, dynamicDescriptorParams.A0C};
                    textViewA0D2.setText(strA0q);
                }
                strA0q = getString(i, objArr);
                C24750yX.A0C(strA0q);
                textViewA0D2.setText(strA0q);
            }
        }
        C0DX.A08(-722939725, iA02);
        return viewA0C;
    }
}
