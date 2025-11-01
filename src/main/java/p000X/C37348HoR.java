package p000X;

import android.content.Context;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.phonenumbers.PhoneNumberUtil;
import java.text.Collator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;

@Deprecated
/* renamed from: X.HoR, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37348HoR extends Spinner {
    public int A00;
    public int A01;
    public C89744Gn A02;
    public C47742MnR A03;
    public PhoneNumberUtil A04;
    public Locale A05;
    public ArrayList A06;
    public KQC[] A07;
    public final AdapterView.OnItemSelectedListener A08;
    public final C1D3 A09;

    public C37348HoR(Context context) {
        super(context, 0);
        this.A09 = AbstractC36440HSv.A0J();
        this.A00 = C01932._name_removed__res_0x7f1e0164;
        A00(context, this);
        this.A08 = new K1L(this, 3);
        this.A01 = EnumC22631Aot.PRIMARY.colorInt;
    }

    public static void A00(Context context, C37348HoR c37348HoR) {
        c37348HoR.A04 = (PhoneNumberUtil) C272118f.A01(131168);
        String str = (String) AbstractC272018e.A07(context, 114745);
        c37348HoR.A05 = c37348HoR.A09.A04();
        String[] iSOCountries = Locale.getISOCountries();
        c37348HoR.A06 = AnonymousClass001.A0t();
        for (String str2 : iSOCountries) {
            int countryCodeForRegion = c37348HoR.A04.getCountryCodeForRegion(str2);
            if (countryCodeForRegion != 0) {
                Collator collator = KQC.A04;
                c37348HoR.A06.add(new C39255IkZ(c37348HoR, str2, AbstractC10760Rg.A0V("+", countryCodeForRegion), new Locale(c37348HoR.A05.getLanguage(), str2).getDisplayCountry(c37348HoR.A05)));
            }
        }
        Collections.sort(c37348HoR.A06);
        ArrayList arrayList = c37348HoR.A06;
        KQC[] kqcArr = (KQC[]) arrayList.toArray(new KQC[arrayList.size()]);
        c37348HoR.A07 = kqcArr;
        c37348HoR.setAdapter((SpinnerAdapter) new ArrayAdapter(c37348HoR.getContext(), c37348HoR.A00, R.id._name_removed__res_0x7f0b05d5, kqcArr));
        c37348HoR.A01(str);
    }

    public void A01(String str) {
        if (AbstractC29281Ij.A09(str)) {
            return;
        }
        int i = 0;
        while (true) {
            KQC[] kqcArr = this.A07;
            if (i >= kqcArr.length) {
                return;
            }
            if (kqcArr[i].A02.equals(str)) {
                if (i != -1) {
                    setSelection(i);
                    return;
                }
                return;
            }
            i++;
        }
    }
}
