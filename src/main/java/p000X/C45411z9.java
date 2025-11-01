package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.1z9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C45411z9 extends C62082rd implements HRL {
    public static final String __redex_internal_original_name = "ZeroRatingTabNavGatingFragment";
    public EnumC34711eb A00;
    public final C273418w A01 = C273318u.A02(this, 66203);
    public final C273418w A02 = C273318u.A00(16396);

    @NeverInline
    public C45411z9() {
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        EnumC34711eb enumC34711eb;
        int iA02 = C0DX.A02(-550502104);
        C24750yX.A0G(layoutInflater, 0);
        Bundle bundle2 = this.mArguments;
        String string = bundle2 != null ? bundle2.getString("arg_tab_type", "") : null;
        EnumC34711eb[] enumC34711ebArrValues = EnumC34711eb.values();
        int length = enumC34711ebArrValues.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                enumC34711eb = EnumC34711eb.A02;
                break;
            }
            enumC34711eb = enumC34711ebArrValues[i];
            if (C24750yX.areEqual(enumC34711eb.name(), string)) {
                break;
            }
            i++;
        }
        this.A00 = enumC34711eb;
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e0830, viewGroup, false);
        C24750yX.A0C(viewInflate);
        C0DX.A08(613312559, iA02);
        return viewInflate;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003b  */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) {
        TextView textView;
        int i;
        String string;
        int i2;
        String string2;
        TextView textView2 = (TextView) C62082rd.A0U(this, R.id._name_removed__res_0x7f0b01af);
        if (textView2 == null) {
            textView = (TextView) C62082rd.A0U(this, R.id._name_removed__res_0x7f0b01ae);
            if (textView != null) {
                EnumC34711eb enumC34711eb = this.A00;
                if (enumC34711eb != null) {
                    C3EI c3ei = C3EI.$redex_init_class;
                    int iOrdinal = enumC34711eb.ordinal();
                    if (iOrdinal == 11) {
                        i = 2132018885;
                    } else if (iOrdinal != 4) {
                        string = "";
                        textView.setText(string);
                        textView.setTextColor(((MigColorScheme) C273418w.A0D(this.A01)).BCT());
                    } else {
                        i = 2132018883;
                    }
                    string = getString(i);
                    textView.setText(string);
                    textView.setTextColor(((MigColorScheme) C273418w.A0D(this.A01)).BCT());
                }
            }
            C62082rd.A0W(C62082rd.A0U(this, R.id._name_removed__res_0x7f0b01ad), this, 6);
            return;
        }
        EnumC34711eb enumC34711eb2 = this.A00;
        if (enumC34711eb2 != null) {
            C3EI c3ei2 = C3EI.$redex_init_class;
            int iOrdinal2 = enumC34711eb2.ordinal();
            if (iOrdinal2 == 11) {
                i2 = 2132018886;
            } else {
                if (iOrdinal2 != 4) {
                    string2 = "";
                    textView2.setText(string2);
                    textView2.setTextColor(((MigColorScheme) C273418w.A0D(this.A01)).B7S());
                    textView = (TextView) C62082rd.A0U(this, R.id._name_removed__res_0x7f0b01ae);
                    if (textView != null) {
                    }
                    C62082rd.A0W(C62082rd.A0U(this, R.id._name_removed__res_0x7f0b01ad), this, 6);
                    return;
                }
                i2 = 2132018884;
            }
            string2 = getString(i2);
            textView2.setText(string2);
            textView2.setTextColor(((MigColorScheme) C273418w.A0D(this.A01)).B7S());
            textView = (TextView) C62082rd.A0U(this, R.id._name_removed__res_0x7f0b01ae);
            if (textView != null) {
            }
            C62082rd.A0W(C62082rd.A0U(this, R.id._name_removed__res_0x7f0b01ad), this, 6);
            return;
        }
        C24750yX.A0O("tabType");
        throw C0RU.createAndThrow();
    }
}
