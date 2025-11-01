package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.composer.tabbedextensions.TabbedExtensionsSegmentedControlLithoView;
import com.facebook.messaging.internalprefs.presence.MessengerInternalPresenceDebugActivity;
import com.facebook.widget.CustomViewPager;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public final class DST implements E8T {

    /* renamed from: $t */
    public final int f1317$t;
    public final Object A00;

    public DST(Object obj, int i) {
        this.f1317$t = i;
        this.A00 = obj;
    }

    @Override // p000X.E8T
    public final void CZ9(int i) {
        int i2;
        int i3;
        Object obj;
        Function1 function1;
        String str;
        switch (this.f1317$t) {
            case 0:
                obj = EnumC25938CKk.values()[i];
                function1 = ((C24178Bbb) this.A00).A02;
                break;
            case 1:
                ((C24857BmY) this.A00).A03.CZ9(i);
                return;
            case 2:
                C27116Cp8 c27116Cp8 = ((TabbedExtensionsSegmentedControlLithoView) this.A00).A09;
                TabbedExtensionsSegmentedControlLithoView tabbedExtensionsSegmentedControlLithoView = c27116Cp8.A01;
                if (tabbedExtensionsSegmentedControlLithoView.A00 != i) {
                    tabbedExtensionsSegmentedControlLithoView.A00 = i;
                    tabbedExtensionsSegmentedControlLithoView.A03 = C18N.A0w(tabbedExtensionsSegmentedControlLithoView.A04, i);
                    C41V c41v = tabbedExtensionsSegmentedControlLithoView.A01;
                    if (c41v != null) {
                        FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(c27116Cp8.A00);
                        ((C114775aW) C273418w.A0D(tabbedExtensionsSegmentedControlLithoView.A08)).A0C(AbstractC76793hO.A00(25));
                        C24750yX.areEqual(tabbedExtensionsSegmentedControlLithoView.A03, "GIFS");
                        String str2 = tabbedExtensionsSegmentedControlLithoView.A03;
                        if (str2 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        c41v.A04(fbUserSessionA0M, str2);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                B66.A01((B66) this.A00, i);
                return;
            case 4:
                EnumC25940CKm enumC25940CKm = EnumC25940CKm.A03;
                if (i != enumC25940CKm.index) {
                    enumC25940CKm = EnumC25940CKm.A02;
                    if (i != enumC25940CKm.index) {
                        return;
                    }
                }
                AbstractC22352AkD.A1U(this.A00, enumC25940CKm);
                return;
            case 5:
                CER cer = (CER) this.A00;
                boolean zA1X = C18N.A1X(C1CO.A03(), 72341723305877049L);
                if (i != 0 ? !zA1X : zA1X) {
                    i3 = 8;
                    i2 = 0;
                } else {
                    i2 = 8;
                    i3 = 0;
                }
                cer.A04.setVisibility(i3);
                LithoView lithoView = cer.A05;
                if (lithoView != null) {
                    lithoView.setVisibility(i2);
                    return;
                }
                return;
            case 6:
                ((C24860Bmb) this.A00).A05.CZ9(i);
                return;
            case 7:
                MessengerInternalPresenceDebugActivity messengerInternalPresenceDebugActivity = (MessengerInternalPresenceDebugActivity) this.A00;
                messengerInternalPresenceDebugActivity.A02 = AbstractC22354AkF.A1b()[i];
                C273418w.A0E(messengerInternalPresenceDebugActivity.A0A).execute(new RunnableC28601Ddc(messengerInternalPresenceDebugActivity));
                return;
            case 8:
                Bs5 bs5 = (Bs5) this.A00;
                obj = ((BTJ) AbstractC22352AkD.A0o(((C22571Anq) bs5.A02.A04).A00, i)).A00;
                function1 = bs5.A09;
                break;
            default:
                B68 b68 = (B68) this.A00;
                C23120AxW c23120AxW = b68.A04;
                if (c23120AxW != null) {
                    c23120AxW.A00 = i;
                    CustomViewPager customViewPager = b68.A0B;
                    if (customViewPager != null) {
                        customViewPager.A0S(i, false);
                    }
                    C26157CUn c26157CUnA01 = B68.A01(b68);
                    if (c26157CUnA01 != null) {
                        CZT czt = b68.A06;
                        if (czt == null) {
                            str = "logger";
                        } else if (b68.A00 == null) {
                            str = "fbUserSession";
                        } else {
                            czt.A09(c26157CUnA01.A03);
                        }
                    }
                    B68.A05(b68);
                    B68.A04(b68);
                    B68.A06(b68);
                    return;
                }
                str = "viewModel";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
        }
        function1.invoke(obj);
    }
}
