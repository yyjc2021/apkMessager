package p000X;

import android.preference.ListPreference;
import android.preference.Preference;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.Ewb, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31971Ewb extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public String A02;
    public List A03;
    public List A04;
    public Map A05;
    public boolean A06;

    /* JADX WARN: Multi-variable type inference failed */
    public static final void A05(DBB dbb, List list, Map map) {
        String string;
        String string2;
        String string3;
        String strA0c = AnonymousClass001.A0c(list, map);
        if (strA0c != null) {
            dbb.A0M(strA0c);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C32742Faf c32742Faf = (C32742Faf) it.next();
            if (c32742Faf != null) {
                Preference preference = c32742Faf.A01;
                if (preference instanceof InterfaceC36307HNi) {
                    ((InterfaceC36307HNi) preference).ABu();
                }
                int i = c32742Faf.A00;
                String str = "";
                if (i == 1) {
                    CharSequence charSequenceA19 = ECF.A19(preference);
                    CharSequence summary = preference.getSummary();
                    if (summary != null && (string3 = summary.toString()) != null) {
                        str = string3;
                    }
                    dbb.A0H(c32742Faf.A02, charSequenceA19, str);
                } else if (i == 2) {
                    CharSequence charSequenceA192 = ECF.A19(preference);
                    CharSequence summary2 = preference.getSummary();
                    if (summary2 != null && (string2 = summary2.toString()) != null) {
                        str = string2;
                    }
                    dbb.A0I(c32742Faf.A02, charSequenceA192, str, c32742Faf.A04);
                } else if (i == 3 && (preference instanceof LIP)) {
                    C27858DAo c27858DAo = new C27858DAo();
                    ListPreference listPreference = (ListPreference) preference;
                    c27858DAo.A06 = ECF.A19(listPreference);
                    CharSequence summary3 = listPreference.getSummary();
                    if (summary3 != null && (string = summary3.toString()) != null) {
                        str = string;
                    }
                    c27858DAo.A05 = str;
                    dbb.A0F(c27858DAo.A05());
                    CharSequence[] entries = listPreference.getEntries();
                    CharSequence[] entryValues = listPreference.getEntryValues();
                    C27808D5i c27808D5i = new C27808D5i();
                    C35431Grv.A00(c27808D5i, preference, 2);
                    c27808D5i.A01 = c32742Faf.A03;
                    for (int i2 = 0; i2 < entries.length; i2++) {
                        CharSequence charSequence = entries[i2];
                        C24750yX.A0A(charSequence);
                        CharSequence charSequence2 = entryValues[i2];
                        C24750yX.A0A(charSequence2);
                        c27808D5i.A06(charSequence, charSequence2);
                    }
                    DBB.A04(c27808D5i, dbb);
                }
            }
        }
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C27464CvY c27464CvYA0T = AbstractC22361AkM.A0T(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        MigColorScheme migColorScheme = this.A01;
        DBB dbbA00 = c27464CvYA0T.A00(c41681s6, migColorScheme);
        if (!this.A06) {
            int i = D9Y.A00;
            int i2 = D9Y.A01;
            LightColorScheme.A00();
            C24750yX.A0G(migColorScheme, 0);
            String str = this.A02;
            if (str == null) {
                str = "";
            }
            dbbA00.A03.add((Object) D9Y.A02(migColorScheme, str, i2, i, i2));
        }
        List list = this.A03;
        if (list.isEmpty()) {
            A05(dbbA00, this.A04, this.A05);
        } else {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                A05(dbbA00, (List) it.next(), this.A05);
                if (it.hasNext()) {
                    dbbA00.A0B();
                }
            }
        }
        return dbbA00.A0A();
    }
}
