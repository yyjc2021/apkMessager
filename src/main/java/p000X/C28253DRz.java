package p000X;

import android.view.View;
import com.facebook.messaging.wellbeing.unknowncontact.messagerequests.threadlist.MessageRequestsHomeFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import org.json.JSONException;

/* renamed from: X.DRz, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28253DRz implements S2B {

    /* renamed from: $t */
    public final int f1298$t;
    public final Object A00;

    public C28253DRz(MessageRequestsHomeFragment messageRequestsHomeFragment, int i) {
        this.f1298$t = i;
        this.A00 = messageRequestsHomeFragment;
    }

    @Override // p000X.S2B
    public final void onClick(View view) throws JSONException {
        EOX eoxA01;
        String str;
        switch (this.f1298$t) {
            case 0:
                C24750yX.A0G(view, 0);
                MessageRequestsHomeFragment messageRequestsHomeFragment = (MessageRequestsHomeFragment) this.A00;
                if (messageRequestsHomeFragment.getContext() != null) {
                    C0M4 c0m4 = messageRequestsHomeFragment.A0G.A00;
                    C27293Cs7 c27293Cs7 = (C27293Cs7) c0m4.get();
                    C27028Cne c27028Cne = messageRequestsHomeFragment.A0M;
                    C24750yX.A0G(c27028Cne, 0);
                    c27293Cs7.A00 = c27028Cne;
                    C34491e2 c34491e2 = messageRequestsHomeFragment.A05;
                    if (c34491e2 != null) {
                        C27293Cs7 c27293Cs72 = (C27293Cs7) c0m4.get();
                        if (messageRequestsHomeFragment.A01 != null) {
                            MigColorScheme migColorScheme = messageRequestsHomeFragment.A0A;
                            if (migColorScheme != null) {
                                boolean zA1f = c34491e2.A1f();
                                boolean zA1h = c34491e2.A1h();
                                eoxA01 = ((GQ3) C273418w.A0D(c27293Cs72.A02)).A01(view, migColorScheme);
                                eoxA01.A01 = c27293Cs72.A01;
                                K2O k2o = eoxA01.A04;
                                C24750yX.A0C(k2o);
                                if (zA1h && !C18N.A1X(C1CO.A08(), 36324140445619439L)) {
                                    k2o.add(0, 1, 0, 2132025934);
                                }
                                int i = 2;
                                int i2 = 2132025939;
                                if (zA1f) {
                                    i = 3;
                                    i2 = 2132025946;
                                }
                                k2o.add(0, i, 0, i2);
                                eoxA01.A01();
                                return;
                            }
                            str = "colorScheme";
                            C24750yX.A0O(str);
                            throw C0RU.createAndThrow();
                        }
                        str = "fbUserSession";
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    return;
                }
                return;
            case 1:
                MessageRequestsHomeFragment.A04((MessageRequestsHomeFragment) this.A00);
                return;
            case 2:
                C34491e2 c34491e22 = ((MessageRequestsHomeFragment) this.A00).A05;
                if (c34491e22 != null) {
                    c34491e22.A1b();
                    return;
                }
                return;
            case 3:
                C24750yX.A0G(view, 0);
                GQ3 gq3A0f = AbstractC22359AkK.A0f();
                MessageRequestsHomeFragment messageRequestsHomeFragment2 = (MessageRequestsHomeFragment) this.A00;
                MigColorScheme migColorScheme2 = messageRequestsHomeFragment2.A0A;
                if (migColorScheme2 != null) {
                    eoxA01 = gq3A0f.A01(view, migColorScheme2);
                    if (messageRequestsHomeFragment2.A01 != null) {
                        EnumC28011By enumC28011ByA01 = MessageRequestsHomeFragment.A01(messageRequestsHomeFragment2);
                        B0O b0o = new B0O();
                        AbstractC22352AkD.A1A(EnumC81693qi.A1F, b0o);
                        C30440ENe.A02(b0o, enumC28011ByA01);
                        eoxA01.A04.add(2132028771).setOnMenuItemClickListener(new DEf(messageRequestsHomeFragment2, 5));
                        eoxA01.A01();
                        return;
                    }
                    str = "fbUserSession";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                str = "colorScheme";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 4:
                C34491e2 c34491e23 = ((MessageRequestsHomeFragment) this.A00).A05;
                if (c34491e23 != null) {
                    c34491e23.A1Y();
                    return;
                }
                return;
            default:
                C34491e2 c34491e24 = ((MessageRequestsHomeFragment) this.A00).A05;
                if (c34491e24 != null) {
                    c34491e24.A1c();
                    return;
                }
                return;
        }
    }
}
