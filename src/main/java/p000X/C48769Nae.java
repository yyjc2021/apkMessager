package p000X;

import android.preference.Preference;
import android.widget.EditText;
import com.facebook.quickpromotion.debug.SeguePreviewSettingsActivity;

/* renamed from: X.Nae, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48769Nae implements Preference.OnPreferenceClickListener {
    public final /* synthetic */ SeguePreviewSettingsActivity A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ boolean A02;

    public C48769Nae(SeguePreviewSettingsActivity seguePreviewSettingsActivity, String str, boolean z) {
        this.A02 = z;
        this.A00 = seguePreviewSettingsActivity;
        this.A01 = str;
    }

    @Override // android.preference.Preference.OnPreferenceClickListener
    public final boolean onPreferenceClick(Preference preference) {
        if (!this.A02) {
            SeguePreviewSettingsActivity seguePreviewSettingsActivity = this.A00;
            GSD gsd = (GSD) C273418w.A0D(seguePreviewSettingsActivity.A03);
            String str = this.A01;
            C24750yX.A0F(str);
            gsd.A05(seguePreviewSettingsActivity, str);
            return true;
        }
        SeguePreviewSettingsActivity seguePreviewSettingsActivity2 = this.A00;
        EditText editText = new EditText(seguePreviewSettingsActivity2);
        editText.setText(this.A01);
        C41804Jnv c41804Jnv = new C41804Jnv(seguePreviewSettingsActivity2);
        c41804Jnv.A0B("Replace parameters");
        c41804Jnv.A09(editText);
        c41804Jnv.A08(new NQZ(seguePreviewSettingsActivity2, editText, 11), "Ok");
        c41804Jnv.A06(null, "Cancel");
        c41804Jnv.A01();
        return true;
    }
}
