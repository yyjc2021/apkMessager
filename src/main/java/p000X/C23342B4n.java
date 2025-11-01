package p000X;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.litho.LithoView;
import com.facebook.messaging.quickpromotion.model.MessengerQuickPromotionViewModel;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;

/* renamed from: X.B4n, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23342B4n extends C62082rd implements CallerContextable {
    public static final String __redex_internal_original_name = "MessengerInterstitialMDSFragment";
    public InterstitialTrigger A00;
    public C23Q A01;
    public MessengerQuickPromotionViewModel A02;
    public boolean A03;
    public final C273418w A04;

    public C23342B4n(int i) {
        this.A04 = AbstractC22354AkF.A0V(this);
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1A() {
        String str;
        super.A1A();
        if (this.A03) {
            return;
        }
        C23Q c23q = this.A01;
        if (c23q == null) {
            str = "quickPromotionMsysManager";
        } else {
            long j = A1X().A00;
            InterstitialTrigger interstitialTrigger = this.A00;
            if (interstitialTrigger != null) {
                InterstitialTriggerContext interstitialTriggerContext = interstitialTrigger.A01;
                c23q.A04(interstitialTriggerContext != null ? interstitialTriggerContext.A00("contextual_id") : null, null, j);
                this.A03 = true;
                return;
            }
            str = "trigger";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        Intent intent;
        MessengerQuickPromotionViewModel messengerQuickPromotionViewModel;
        Intent intent2;
        InterstitialTrigger interstitialTrigger;
        Intent intent3;
        Intent intent4;
        Intent intent5;
        int i = Build.VERSION.SDK_INT;
        FragmentActivity activity = getActivity();
        if (i >= 33) {
            if (activity == null || (intent5 = activity.getIntent()) == null || (messengerQuickPromotionViewModel = (MessengerQuickPromotionViewModel) intent5.getParcelableExtra("qp_view_model", MessengerQuickPromotionViewModel.class)) == null) {
                throw AnonymousClass001.A0P("A MessengerQuickPromotionViewModel object must be passed via intent");
            }
        } else if (activity == null || (intent = activity.getIntent()) == null || (messengerQuickPromotionViewModel = (MessengerQuickPromotionViewModel) intent.getParcelableExtra("qp_view_model")) == null) {
            throw AnonymousClass001.A0P("A MessengerQuickPromotionViewModel object must be passed via intent");
        }
        this.A02 = messengerQuickPromotionViewModel;
        FragmentActivity activity2 = getActivity();
        if (i >= 33) {
            if (activity2 == null || (intent4 = activity2.getIntent()) == null || (interstitialTrigger = (InterstitialTrigger) intent4.getParcelableExtra("qp_trigger", InterstitialTrigger.class)) == null) {
                throw AnonymousClass001.A0P("An InterstitialTrigger must be passed via intent.");
            }
        } else if (activity2 == null || (intent2 = activity2.getIntent()) == null || (interstitialTrigger = (InterstitialTrigger) intent2.getParcelableExtra("qp_trigger")) == null) {
            throw AnonymousClass001.A0P("An InterstitialTrigger must be passed via intent.");
        }
        this.A00 = interstitialTrigger;
        FragmentActivity activity3 = getActivity();
        if (activity3 != null && (intent3 = activity3.getIntent()) != null) {
            int intExtra = intent3.getIntExtra(AbstractC93724aA.A00(1517), -1);
            if (Integer.valueOf(intExtra) != null) {
                if (intExtra == -1) {
                    throw AnonymousClass001.A0P("The nux id must be passed via intent");
                }
                this.A01 = (C23Q) AbstractC29061Hl.A06(C18P.A0L(this), 115545);
                return;
            }
        }
        throw AnonymousClass001.A0P("The nux id must be passed via arguments");
    }

    public final MessengerQuickPromotionViewModel A1X() {
        MessengerQuickPromotionViewModel messengerQuickPromotionViewModel = this.A02;
        if (messengerQuickPromotionViewModel != null) {
            return messengerQuickPromotionViewModel;
        }
        C24750yX.A0O("quickPromotionViewModel");
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, 1017383774);
        LithoView lithoViewA0N = AbstractC22356AkH.A0N(layoutInflater.getContext());
        C0DX.A08(289527082, iA05);
        return lithoViewA0N;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        ArrayList arrayListA0t;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        LithoView lithoView = (LithoView) view;
        C41681s6 c41681s6A0O = AbstractC22352AkD.A0O(lithoView);
        C0M4 c0m4 = this.A04.A00;
        C18P.A11(lithoView, AbstractC22354AkF.A0i(c0m4));
        C26u c26uA01 = C26D.A01(c41681s6A0O, null, 0);
        C93934aX c93934aXA0l = AbstractC22354AkF.A0l(c41681s6A0O, AbstractC22354AkF.A0i(c0m4));
        c93934aXA0l.A2U(EnumC34121dP.A06);
        c93934aXA0l.A2a(false);
        Long l = A1X().A02;
        if (l == null) {
            throw AnonymousClass001.A0O();
        }
        if (l.longValue() != 0) {
            c93934aXA0l.A2Q();
            C28260DSg.A01(c93934aXA0l, this, 26);
        }
        AbstractC22355AkG.A1E(c26uA01, c93934aXA0l);
        MigColorScheme migColorSchemeA0i = AbstractC22354AkF.A0i(c0m4);
        A1X();
        CAa cAa = new CAa(null, null, null, A1X().A06);
        String str = A1X().A09;
        if (str == null) {
            str = "";
        }
        String str2 = A1X().A05;
        String str3 = A1X().A07;
        String str4 = str3 != null ? str3 : "";
        String str5 = A1X().A08;
        if (A1X().A01 == null) {
            arrayListA0t = null;
        } else {
            arrayListA0t = AnonymousClass001.A0t();
            ImmutableList immutableList = A1X().A01;
            C24750yX.A0K(immutableList, "null cannot be cast to non-null type com.google.common.collect.ImmutableList<com.facebook.messaging.quickpromotion.model.MessengerQuickPromotionViewModel.BulletListItem>");
            C4GG c4ggA0e = C18N.A0e(immutableList);
            while (c4ggA0e.hasNext()) {
                MessengerQuickPromotionViewModel.BulletListItem bulletListItem = (MessengerQuickPromotionViewModel.BulletListItem) c4ggA0e.next();
                String str6 = bulletListItem.A01;
                if (str6 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                String str7 = bulletListItem.A00;
                if (str7 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C33291be c33291beA0Z = AbstractC22352AkD.A0Z();
                c33291beA0Z.A01 = str6;
                c33291beA0Z.A00 = str7;
                arrayListA0t.add(new BSR(null, C29V.A09, C29T.A0D, bulletListItem.A03, bulletListItem.A02, (String) AbstractC22354AkF.A0i(c0m4).CsK(c33291beA0Z.A00())));
            }
        }
        lithoView.A11(AbstractC165607oQ.A0X(c26uA01, new C25014Bp5(null, CJ9.A02, new BW5(new BT7(DFH.A01(this, EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1), str5 != null ? DFH.A01(this, 105) : null, str4, str5), cAa, str2, null, str, arrayListA0t, true, true), null, migColorSchemeA0i, false)));
    }

    public C23342B4n() {
        this(0);
    }
}
