package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.BadParcelableException;
import androidx.fragment.app.Fragment;
import com.facebook.dialtone.activity.DialtoneIntentInterstitialActivity;
import com.facebook.dialtone.whitelist.DialtoneWhitelistRegexes;
import com.google.common.base.Preconditions;

/* renamed from: X.Hya, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37840Hya extends FDX {
    public final C0M4 A00 = AbstractC36436HSr.A0d();
    public final C0V8 A01 = new C070809h(C070309c.A00(C18N.A0B(C1CO.A08(), 36592653211010089L)), new C83953vD(C18O.A0D(), "DialtoneAwareExternalIntentHandler"));

    public static Intent A00(Context context, Intent intent, int i, boolean z) {
        Intent intent2 = new Intent();
        intent2.setClass(context, DialtoneIntentInterstitialActivity.class);
        intent2.putExtra("destination_intent", intent);
        intent2.putExtra("request_code", i);
        intent2.putExtra("start_for_result", z);
        intent2.addFlags(65536);
        if ((intent.getFlags() & 268435456) != 0) {
            intent2.addFlags(268435456);
        }
        Preconditions.checkNotNull(intent.getComponent());
        Preconditions.checkNotNull(intent.getComponent().getClassName());
        return intent2;
    }

    public static boolean A01(Intent intent, AbstractC90794Lp abstractC90794Lp) {
        try {
            int intExtra = intent.getIntExtra("target_fragment", -1);
            if (intent.getComponent() == null || abstractC90794Lp == null || abstractC90794Lp.A0G() == null || !abstractC90794Lp.A0G().contains(intent.getComponent().getClassName())) {
                if (intExtra != 0) {
                    return false;
                }
                String stringExtra = intent.getStringExtra("mobile_page");
                C41801sJ c41801sJ = (C41801sJ) abstractC90794Lp;
                if (C41821sL.A00(stringExtra, ((DialtoneWhitelistRegexes) c41801sJ.A07.A00.get()).A01(EnumC39934IxH.A01))) {
                    C41801sJ.A02(null, c41801sJ, C0RG.A0C, stringExtra, null, false);
                    return false;
                }
            }
            return true;
        } catch (BadParcelableException e) {
            C18960nH.A0H("DialtoneIntentHelper", "Could not parse the extra value, instead of crashing do not block the intent", e);
            return false;
        }
    }

    @Override // p000X.C10E
    public boolean A0A(Activity activity, Intent intent, int i) {
        Intent intentA0G;
        AbstractC93744aC.A17(activity);
        C0M4 c0m4 = this.A00;
        if (!AbstractC36438HSt.A1Z(c0m4) || !A01(intent, AbstractC93734aB.A0S(c0m4)) || (intentA0G = AbstractC36436HSr.A0G(activity, A00(activity, intent, i, true), this.A01)) == null) {
            return false;
        }
        AbstractC10200Or.A06(activity, intentA0G, i);
        return true;
    }

    @Override // p000X.C10E
    public boolean A0B(Context context, Intent intent) {
        Intent intentA0G;
        AbstractC93744aC.A17(context);
        C0M4 c0m4 = this.A00;
        if (!AbstractC36438HSt.A1Z(c0m4) || !A01(intent, AbstractC93734aB.A0S(c0m4)) || (intentA0G = AbstractC36436HSr.A0G(context, A00(context, intent, 0, false), this.A01)) == null) {
            return false;
        }
        AbstractC10200Or.A09(context, intentA0G);
        return true;
    }

    @Override // p000X.C10E
    public boolean A0D(Intent intent, Fragment fragment, int i) {
        AbstractC93744aC.A17(fragment.getContext());
        C0M4 c0m4 = this.A00;
        if (AbstractC36438HSt.A1Z(c0m4) && A01(intent, AbstractC93734aB.A0S(c0m4))) {
            Context context = fragment.getContext();
            Intent intentA0G = AbstractC36436HSr.A0G(context, A00(context, intent, i, true), this.A01);
            if (intentA0G != null) {
                fragment.startActivityForResult(intentA0G, i);
                return true;
            }
        }
        return false;
    }
}
