package p000X;

import android.content.Intent;
import android.preference.Preference;

/* renamed from: X.Naf */
/* loaded from: classes9.dex */
public final class C48770Naf implements Preference.OnPreferenceClickListener {
    public final /* synthetic */ Preference A00;
    public final /* synthetic */ M2U A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;

    public C48770Naf(Preference preference, M2U m2u, String str, String str2) {
        this.A01 = m2u;
        this.A02 = str;
        this.A03 = str2;
        this.A00 = preference;
    }

    @Override // android.preference.Preference.OnPreferenceClickListener
    public boolean onPreferenceClick(Preference preference) {
        M2U m2u = this.A01;
        m2u.A00.A00(preference);
        C35291fi c35291fiA09 = AbstractC44810L6p.A09(m2u.A04);
        if (LNK.A00 == null) {
            synchronized (LNK.class) {
                if (LNK.A00 == null) {
                    LNK.A00 = new LNK(c35291fiA09);
                }
            }
        }
        C45075LNs.A06(LNK.A00, this.A02, "p2p_settings");
        Intent intentA0C = AbstractC93734aB.A0C();
        AbstractC44814L6t.A11(intentA0C, this.A03);
        this.A00.setIntent(intentA0C);
        try {
            AbstractC10200Or.A0B(m2u.getContext(), intentA0C);
            return true;
        } catch (Exception unused) {
            return true;
        }
    }
}
