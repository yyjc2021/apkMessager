package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.preference.Preference;
import android.preference.PreferenceManager;
import com.facebook.messaging.messengerprefs.RingtonePreferenceActivity;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.prefs.shared.FbSharedPreferences;

/* loaded from: classes7.dex */
public abstract class EOC extends Preference implements InterfaceC36307HNi {
    public final ThreadKey A00;
    public final C34423GQp A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EOC(Context context, C0NH c0nh, ThreadKey threadKey, GFL gfl, C114775aW c114775aW, FbSharedPreferences fbSharedPreferences) {
        super(context);
        AbstractC22363AkO.A0u(3, fbSharedPreferences, c0nh, gfl, c114775aW);
        this.A00 = threadKey;
        this.A01 = new C34423GQp(context, c0nh, threadKey, gfl, c114775aW, fbSharedPreferences, A00(), this instanceof C32161F0w ? 1 : 2);
    }

    private C28051Cd A00() {
        boolean z = this instanceof C32161F0w;
        ThreadKey threadKey = this.A00;
        if (!z) {
            if (threadKey == null) {
                return C1DM.A3Z;
            }
            C28051Cd c28051Cd = C1DM.A08;
            return C18O.A0K(C1DM.A3S.A06(Uri.encode(threadKey.toString())), "/thread_ringtone");
        }
        if (threadKey == null) {
            return AbstractC103204s7.A0F;
        }
        String strEncode = Uri.encode(threadKey.toString());
        C24750yX.A0F(strEncode);
        C28051Cd c28051Cd2 = AbstractC103204s7.A04;
        C24750yX.A0G(strEncode, 0);
        return C18O.A0K(AbstractC103204s7.A04.A06(strEncode), "/thread_ringtone");
    }

    public final String A01() {
        C34423GQp c34423GQp = this.A01;
        c34423GQp.A01 = this instanceof C32161F0w ? ((C32161F0w) this).A00.A00() : ((AnonymousClass345) this).A01;
        return c34423GQp.A04(C1BN.A02());
    }

    @Override // p000X.InterfaceC36307HNi
    public void ABu() {
        setSummary(A01());
    }

    @Override // android.preference.Preference
    public void onAttachedToHierarchy(PreferenceManager preferenceManager) {
        C24750yX.A0G(preferenceManager, 0);
        super.onAttachedToHierarchy(preferenceManager);
        ABu();
    }

    @Override // android.preference.Preference
    public void onClick() {
        super.onClick();
        if (isEnabled()) {
            Context context = getContext();
            C24750yX.A0C(context);
            ThreadKey threadKey = this.A00;
            boolean z = this instanceof C32161F0w;
            int i = z ? 1 : 2;
            C28051Cd c28051CdA00 = A00();
            String str = (String) getTitle();
            String strA00 = z ? ((C32161F0w) this).A00.A00() : ((AnonymousClass345) this).A01;
            C24750yX.A0G(c28051CdA00, 3);
            Intent intentA0A = ECI.A0A(context, threadKey, RingtonePreferenceActivity.class);
            intentA0A.putExtra("ringtone_preference_type_extra", i);
            intentA0A.putExtra("ringtone_prefkey_extra", c28051CdA00.toString());
            intentA0A.putExtra("ringtone_setting_title_extra", str);
            intentA0A.putExtra("messenger_tone_uri", strA00);
            AbstractC10200Or.A09(getContext(), intentA0A);
        }
    }
}
