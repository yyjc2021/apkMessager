package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.inject.FbInjector;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.Gf4 */
/* loaded from: classes7.dex */
public final class C34772Gf4 implements HQV {
    public final C0M4 A01 = C271818c.A00(114740);
    public final C0M4 A00 = AbstractC22352AkD.A0J(FbInjector.A00(), 98828);

    /* JADX WARN: Removed duplicated region for block: B:96:0x00ab A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Intent A00(Context context, Intent intent, String str) {
        AbstractC19670oU abstractC19670oUA00;
        C08860Hi c08860HiA00;
        if (intent == null) {
            C17700kr c17700kr = C17700kr.A00;
            C24750yX.A0G(c17700kr, 0);
            abstractC19670oUA00 = new C18540mQ(EnumC83853uz.A05, c17700kr, c17700kr);
        } else {
            abstractC19670oUA00 = AbstractC08840Hg.A00(context, intent);
        }
        C0M4 c0m4 = this.A01;
        C4UO c4uo = (C4UO) c0m4.get();
        synchronized (C08860Hi.class) {
            c08860HiA00 = C08860Hi.A01.A00(c4uo);
        }
        Intent intentA00 = c08860HiA00.A00(context, abstractC19670oUA00, str, null);
        if (intentA00 == null && (intentA00 = AbstractC83583uP.A02(context, (C4UO) c0m4.get(), str)) != null) {
            C56332fO c56332fOA07 = C56332fO.A07(AbstractC187008qz.A00());
            if (C0JZ.A00(c56332fOA07)) {
                c56332fOA07.A0C("callsite", "DefaultUriIntentMapper");
                String host = "";
                String scheme = intentA00.getScheme() != null ? intentA00.getScheme() : "";
                if (intentA00.getData() != null && intentA00.getData().getHost() != null) {
                    host = intentA00.getData().getHost();
                }
                c56332fOA07.A0C("scheme", AbstractC10760Rg.A0k(scheme, ":", host));
                c56332fOA07.Beo();
            }
        }
        if (C18960nH.A01.BYv(3)) {
            if (intentA00 != null) {
                intentA00.getExtras();
            } else {
                Set setA02 = C272118f.A02(331);
                C24750yX.A0C(setA02);
                Iterator it = setA02.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        intentA00 = null;
                        break;
                    }
                    intentA00 = ((GDA) it.next()).A01(context, str);
                    if (intentA00 != null) {
                        break;
                    }
                }
                if (intentA00 == null) {
                    Iterator it2 = C273318u.A08(C18N.A0D(), 369).iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            intentA00 = null;
                            break;
                        }
                        intentA00 = ((GDA) it2.next()).A01(context, str);
                        if (intentA00 != null) {
                            break;
                        }
                    }
                }
                if (C18960nH.A01.BYv(3)) {
                    if (intentA00 != null) {
                        intentA00.getExtras();
                    }
                } else if (intentA00 != null) {
                }
            }
            intentA00 = AbstractC41578Jju.A00(intentA00, (AbstractC41578Jju) this.A00.get());
            if (intentA00.getIntExtra(AbstractC76793hO.A00(494), 248) != 1166) {
                return null;
            }
        } else if (intentA00 != null) {
            intentA00 = AbstractC41578Jju.A00(intentA00, (AbstractC41578Jju) this.A00.get());
            if (intentA00.getIntExtra(AbstractC76793hO.A00(494), 248) != 1166) {
            }
        }
        return intentA00;
    }

    @Override // p000X.HQV
    public Intent Au0(Context context, String str) {
        return null;
    }

    @Override // p000X.HQV
    public Intent Au1(Context context, String str) {
        if (context == null || str == null) {
            return null;
        }
        AbstractC93744aC.A17(context);
        return A00(context, null, str);
    }

    @Override // p000X.HQV
    public Intent Au2(Context context, Intent intent, String str) {
        AbstractC93744aC.A17(context);
        return A00(context, intent, str);
    }

    @Override // p000X.HQV
    public Intent Au8(Context context, String str) {
        if (context == null || str == null) {
            return null;
        }
        AbstractC93744aC.A17(context);
        return A00(context, null, str);
    }
}
