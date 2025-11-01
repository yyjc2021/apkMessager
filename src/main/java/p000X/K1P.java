package p000X;

import android.widget.CompoundButton;
import android.widget.TextView;
import com.facebook.messaging.montage.composer.mention.MentionSuggestionView;
import com.facebook.messaging.professionalservices.booking.calendar.CalendarExportUpsellActivity;

/* loaded from: classes8.dex */
public final class K1P implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: $t */
    public final int f2335$t;
    public final Object A00;
    public final Object A01;

    public K1P(Object obj, Object obj2, int i) {
        this.f2335$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        String str;
        if (this.f2335$t != 0) {
            ((TextView) this.A01).setText(((CalendarExportUpsellActivity) this.A00).A02.A0t(z ? -139564718 : 1077325273));
            return;
        }
        MentionSuggestionView mentionSuggestionView = (MentionSuggestionView) this.A01;
        InterfaceC44603KzN interfaceC44603KzN = MentionSuggestionView.A0B;
        C0M4 c0m4 = mentionSuggestionView.A03;
        if (c0m4 == null) {
            str = "mentionReshareSettingHelper";
        } else {
            ((C34193GBw) c0m4.get()).A01(z);
            C0M4 c0m42 = mentionSuggestionView.A04;
            if (c0m42 != null) {
                c0m42.get();
                return;
            }
            str = "montagePreferenceChangeLogger";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
