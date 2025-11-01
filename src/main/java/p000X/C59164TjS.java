package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.blocking.p028ui.ManageMessagesFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.TjS */
/* loaded from: classes11.dex */
public final class C59164TjS implements InterfaceC09450Kv {

    /* renamed from: $t */
    public final int f3409$t;
    public final Object A00;

    public C59164TjS(Object obj, int i) {
        this.f3409$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC09450Kv
    public void CO9(Context context, Intent intent, C0NL c0nl) {
        ArrayList parcelableArrayListExtra;
        InterfaceC60181UCl interfaceC60181UClA07;
        int iA00;
        int i;
        switch (this.f3409$t) {
            case 0:
                iA00 = C0D8.A00(-1803557945);
                SAD sad = (SAD) this.A00;
                synchronized (sad) {
                    Bundle extras = intent.getExtras();
                    AnonymousClass066.A00(extras);
                    Object obj = extras.get(C18M.A00(351));
                    AnonymousClass066.A00(obj);
                    SAD.A02(sad, (EnumC57652i8) obj);
                }
                i = 2116717910;
                break;
            case 1:
                iA00 = C0D8.A00(119171110);
                ManageMessagesFragment manageMessagesFragment = (ManageMessagesFragment) this.A00;
                if (manageMessagesFragment.A03 != null) {
                    ArrayList parcelableArrayListExtra2 = intent.getParcelableArrayListExtra(AnonymousClass000.A00(49));
                    if (parcelableArrayListExtra2 == null || parcelableArrayListExtra2.contains(manageMessagesFragment.A03.A0i)) {
                        C57185SiF c57185SiF = manageMessagesFragment.A02;
                        C1E6.A0E(new S1W(c57185SiF, 1), c57185SiF.A04.A01(c57185SiF.A05.A0n), c57185SiF.A06);
                    }
                    i = 1423114812;
                    break;
                } else {
                    i = -829743016;
                    break;
                }
                break;
            case 2:
                C56319S0n c56319S0n = (C56319S0n) this.A00;
                if (c56319S0n.A1e || (parcelableArrayListExtra = intent.getParcelableArrayListExtra(AnonymousClass000.A00(49))) == null || parcelableArrayListExtra.isEmpty()) {
                    return;
                }
                ImmutableList.Builder builder = ImmutableList.builder();
                Iterator it = parcelableArrayListExtra.iterator();
                while (it.hasNext()) {
                    ThreadKey threadKey = (ThreadKey) it.next();
                    if (ThreadKey.A0s(threadKey)) {
                        return;
                    }
                    EGS egsA04 = c56319S0n.A19.A04(threadKey);
                    if (egsA04 != null && ((interfaceC60181UClA07 = C56319S0n.A07(c56319S0n, threadKey)) == null || !C56319S0n.A13(c56319S0n, egsA04.A03) || interfaceC60181UClA07.D8Q())) {
                        builder.add((Object) egsA04);
                    }
                }
                C56319S0n.A0o(c56319S0n, builder.build(), "thread_removed");
                return;
            case 3:
                ((C56319S0n) this.A00).A1K(4);
                return;
            case 4:
                ((C56319S0n) this.A00).A1L(4);
                return;
            case 5:
                iA00 = C0D8.A00(-935486069);
                EWI ewi = (EWI) this.A00;
                ArrayList parcelableArrayListExtra3 = intent.getParcelableArrayListExtra(AnonymousClass000.A00(49));
                if (ewi.A09 != null && parcelableArrayListExtra3 != null && parcelableArrayListExtra3.contains(ewi.A0B)) {
                    ewi.A09.A00.A04.CZq();
                }
                i = 1995369743;
                break;
            case 6:
                iA00 = C0D8.A00(-1983243749);
                FbUserSession fbUserSessionA0N = AbstractC93754aD.A0N(context);
                SIQ siq = (SIQ) this.A00;
                if (!SIQ.A0H(siq)) {
                    SIQ.A0A(fbUserSessionA0N, siq);
                }
                i = -1619746676;
                break;
            default:
                iA00 = C0D8.A00(-450601192);
                ((SIQ) this.A00).A0R.A00();
                i = -205774670;
                break;
        }
        C0D8.A01(i, iA00);
    }
}
