package p000X;

import android.content.Intent;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;

/* loaded from: classes9.dex */
public final class Nt3 implements InterfaceC50856OfS {
    public static void A00(FragmentActivity fragmentActivity, String str) {
        Uri uriA0G = AbstractC93734aB.A0G(str);
        Intent intent = fragmentActivity.getIntent();
        Intent intent2 = intent != null ? (Intent) intent.getParcelableExtra("iab_intent") : null;
        if (intent2 != null) {
            Intent flags = new Intent(intent2).setData(uriA0G).setFlags(268435456);
            C24750yX.A0C(flags);
            AbstractC10200Or.A09(fragmentActivity, flags);
        } else {
            Intent flags2 = AbstractC93734aB.A0D(uriA0G).setFlags(268435456);
            C24750yX.A0C(flags2);
            flags2.putExtra("fb_iab_click_source_intent_key", AbstractC27654CzP.A01(C0RG.A0Y));
            AbstractC22359AkK.A0q().A05().A0B(fragmentActivity.getApplicationContext(), flags2);
        }
    }

    @Override // p000X.InterfaceC50856OfS
    public String B2w() {
        return "MSGR";
    }

    @Override // p000X.InterfaceC50856OfS
    public void BdW(FragmentActivity fragmentActivity, EnumC46621MId enumC46621MId, String str) {
        if (enumC46621MId == null || enumC46621MId.ordinal() != 3) {
            A00(fragmentActivity, str);
            return;
        }
        try {
            ((C06I) C272118f.A01(3)).A03().A0B(fragmentActivity, AbstractC93734aB.A0D(AbstractC93734aB.A0G(str)));
        } catch (Exception unused) {
            A00(fragmentActivity, str);
        }
    }
}
