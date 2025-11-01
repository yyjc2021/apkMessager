package p000X;

import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import com.facebook.messaging.aibot.botpicker.common.AiBotPickerEntryPointResolver;
import com.facebook.messaging.aibot.launcher.activity.AiStudioCreationFragmentActivity;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* loaded from: classes6.dex */
public abstract class CZN {
    public String A00;

    public void A00(long j, String str, String str2) {
        C07 c07 = (C07) this;
        ThreadKey threadKeyA0K = ThreadKey.A0K(j, Long.parseLong((String) C273318u.A05(c07.A00, 66270)));
        C27847D9o c27847D9o = c07.A07;
        AiBotPickerEntryPointResolver aiBotPickerEntryPointResolver = c07.A05;
        c27847D9o.A03(aiBotPickerEntryPointResolver != null ? aiBotPickerEntryPointResolver.A01 : null, threadKeyA0K, null, str, str2);
    }

    public void A01(C2ON c2on) {
        C22367AkT c22367AkT;
        C07 c07 = (C07) this;
        Fragment fragmentA0a = c07.A01.A0a(c07.A09);
        if (fragmentA0a == null || (c22367AkT = c07.A08) == null) {
            C22367AkT c22367AkT2 = c07.A08;
            if (c22367AkT2 != null) {
                c22367AkT2.A0H(c07.A00, c2on);
                return;
            }
            return;
        }
        Context context = c07.A00;
        C24750yX.A0G(context, 0);
        InterfaceC09800Mt[] interfaceC09800MtArr = C22367AkT.A09;
        if (AbstractC22357AkI.A0P(c22367AkT.A00).A0v()) {
            C06I c06iA0q = AbstractC22359AkK.A0q();
            Intent intentA0E = C18N.A0E(context, AiStudioCreationFragmentActivity.class);
            intentA0E.putExtra("AiStudioCreationFragmentActivity.entry_point", c2on);
            c06iA0q.A06().A0D(intentA0E, fragmentA0a, 35986);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CZN) {
            return C24750yX.areEqual(this.A00, ((CZN) obj).A00);
        }
        return false;
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}
