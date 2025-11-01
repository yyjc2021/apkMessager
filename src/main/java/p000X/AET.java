package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.livelocation.xma.LiveLocationInactiveXMAView;
import com.facebook.messaging.model.messages.Message;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbTextView;
import java.util.Date;
import java.util.concurrent.TimeUnit;

/* loaded from: classes5.dex */
public final class AET implements InterfaceC163777l0, InterfaceC183898l1 {
    @Override // p000X.InterfaceC183898l1
    public void AC3(View view, FbUserSession fbUserSession, InterfaceC187048r6 interfaceC187048r6, C181488gO c181488gO, InterfaceC187018r0 interfaceC187018r0) {
        String str;
        I8V i8vBHs;
        HT4 ht4A0J;
        C24750yX.A0H(fbUserSession, 0, c181488gO);
        Message message = c181488gO.A03;
        InterfaceC22304AjR interfaceC22304AjR = message.A09;
        if (interfaceC22304AjR == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        LiveLocationInactiveXMAView liveLocationInactiveXMAView = (LiveLocationInactiveXMAView) view;
        if (message.A0V == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C118265hN c118265hNBG0 = interfaceC22304AjR.BG0();
        C205719pO c205719pO = liveLocationInactiveXMAView.A01;
        if (c205719pO == null) {
            str = "liveLocationXMAValidator";
        } else if (c118265hNBG0 == null || (i8vBHs = c118265hNBG0.BHs()) == null || (ht4A0J = C18N.A0J(i8vBHs, C58462jc.class, -905962955, -1753023504)) == null || ht4A0J.A0m() == null) {
            C273418w.A06(c205719pO.A00).DBI("live_location_attachment_validation", "Attachment validation failed");
            FbTextView fbTextView = liveLocationInactiveXMAView.A02;
            if (fbTextView != null) {
                fbTextView.setVisibility(4);
                FbTextView fbTextView2 = liveLocationInactiveXMAView.A03;
                if (fbTextView2 != null) {
                    fbTextView2.setText(2132024751);
                    if (interfaceC187048r6 != null || interfaceC187048r6.B0P() == null) {
                        return;
                    }
                    MigColorScheme migColorSchemeA0m = AbstractC93734aB.A0m(interfaceC187048r6);
                    liveLocationInactiveXMAView.setBackgroundColor(migColorSchemeA0m.Az7());
                    FbTextView fbTextView3 = liveLocationInactiveXMAView.A03;
                    if (fbTextView3 != null) {
                        fbTextView3.setTextColor(migColorSchemeA0m.B7S());
                        FbTextView fbTextView4 = liveLocationInactiveXMAView.A02;
                        if (fbTextView4 != null) {
                            fbTextView4.setTextColor(migColorSchemeA0m.BCT());
                            return;
                        }
                    }
                }
                str = "title";
            }
            str = "subtitle";
        } else {
            Date date = new Date(TimeUnit.SECONDS.toMillis(i8vBHs.getTimeValue(767170141)));
            FbTextView fbTextView5 = liveLocationInactiveXMAView.A02;
            str = "subtitle";
            if (fbTextView5 != null) {
                Context context = liveLocationInactiveXMAView.A00;
                if (context != null) {
                    Resources resources = context.getResources();
                    C56862gg c56862gg = liveLocationInactiveXMAView.A04;
                    fbTextView5.setText(AbstractC165617oR.A0t(resources, c56862gg.A07().format(date), c56862gg.A00().format(date), 2132024771));
                    FbTextView fbTextView6 = liveLocationInactiveXMAView.A02;
                    if (fbTextView6 != null) {
                        fbTextView6.setVisibility(0);
                        FbTextView fbTextView7 = liveLocationInactiveXMAView.A03;
                        if (fbTextView7 != null) {
                            Context context2 = liveLocationInactiveXMAView.A00;
                            if (context2 != null) {
                                fbTextView7.setText(AbstractC93744aC.A0k(context2.getResources(), 2132024772));
                                if (interfaceC187048r6 != null) {
                                    return;
                                } else {
                                    return;
                                }
                            }
                            str = "context";
                        }
                        str = "title";
                    }
                } else {
                    str = "context";
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC163777l0
    public void AFM() {
        throw new UnsupportedOperationException();
    }

    @Override // p000X.InterfaceC183898l1
    public View AMC(ViewGroup viewGroup) {
        View viewInflate = View.inflate(viewGroup.getContext(), C01932._name_removed__res_0x7f1e0394, null);
        C24750yX.A0C(viewInflate);
        return viewInflate;
    }

    @Override // p000X.InterfaceC163777l0
    public void Csm(View view) {
        throw new UnsupportedOperationException();
    }
}
