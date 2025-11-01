package com.facebook.xapp.messaging.contextmenu.fragment;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.msys.thread.aibot.citations.contextmenu.AiSearchCitationContextMenuFragment;
import com.facebook.messaging.msys.thread.aibot.reminders.contextmenu.AiBotRemindersContextMenuFragment;
import com.facebook.messaging.msys.thread.aibot.threadsurfing.contextmenu.AiBotThreadSurfingContextMenuFragment;
import com.facebook.messaging.msys.thread.writewithai.contextmenu.WriteWithAiContextMenuFragment;
import com.facebook.messaging.search.lists.item.aiagent.contextmenu.AiSearchSnippetContextMenuFragment;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R$style.C01942;
import com.facebook.xapp.messaging.contextualmessage.model.ContextualMessageEntity;
import com.facebook.xapp.messaging.threadview.model.xma.citations.AISearchSource;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import p000X.AbstractC12100Xa;
import p000X.AbstractC16250gj;
import p000X.AbstractC165597oP;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22363AkO;
import p000X.AbstractC43401vU;
import p000X.AbstractC48312Ay;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass177;
import p000X.BS0;
import p000X.BT1;
import p000X.C03R;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0M4;
import p000X.C0RU;
import p000X.C0X0;
import p000X.C18N;
import p000X.C18P;
import p000X.C1C7;
import p000X.C1CO;
import p000X.C22382Aki;
import p000X.C22387Akn;
import p000X.C22939AuB;
import p000X.C24713BkE;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C29372DrZ;
import p000X.C29373Dra;
import p000X.C33331bj;
import p000X.C41681s6;
import p000X.C43411vV;
import p000X.C45761zk;
import p000X.C5NW;
import p000X.C5NX;
import p000X.C5TV;
import p000X.C9OH;
import p000X.C9ZB;
import p000X.EnumC34131dQ;
import p000X.FLC;
import p000X.ViewOnClickListenerC27913DEm;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public abstract class AbstractContextMenuFragment extends AbstractC48312Ay {
    public FbUserSession A00;
    public final C273418w A01 = C273318u.A00(68748);

    @Override // p000X.AbstractC48312Ay
    public boolean A1O() {
        return true;
    }

    @Override // p000X.AbstractC48312Ay
    public boolean A1P() {
        return true;
    }

    public int A1R() {
        if (this instanceof AiSearchSnippetContextMenuFragment) {
            return 25;
        }
        return this instanceof AiBotThreadSurfingContextMenuFragment ? ((AiBotThreadSurfingContextMenuFragment) this).A01 : this instanceof AiSearchCitationContextMenuFragment ? 0 : 8;
    }

    public BT1 A1S() {
        if (!(this instanceof AiSearchCitationContextMenuFragment)) {
            return null;
        }
        C0K4 c0k4 = ((AiSearchCitationContextMenuFragment) this).A04;
        String str = ((AISearchSource) c0k4.getValue()).A04;
        String str2 = ((AISearchSource) c0k4.getValue()).A03;
        if (str2 == null) {
            str2 = "";
        }
        return new BT1(str, str2, 22);
    }

    public Integer A1T() {
        if (this instanceof AiBotThreadSurfingContextMenuFragment) {
            return ((AiBotThreadSurfingContextMenuFragment) this).A04;
        }
        return null;
    }

    public List A1U() {
        Collection collectionA0e;
        List listA06;
        if (this instanceof AiSearchSnippetContextMenuFragment) {
            AiSearchSnippetContextMenuFragment aiSearchSnippetContextMenuFragment = (AiSearchSnippetContextMenuFragment) this;
            Iterator itA0z = AbstractC22356AkH.A0z(new FLC[]{FLC.A0E, FLC.A0F, FLC.A07, FLC.A05});
            while (itA0z.hasNext()) {
                ((C5TV) aiSearchSnippetContextMenuFragment.A02.getValue()).A0I((FLC) itA0z.next());
            }
            C45761zk c45761zkA0O = AbstractC93754aD.A0O();
            return AbstractC93734aB.A1E(new BS0[]{!aiSearchSnippetContextMenuFragment.requireArguments().getBoolean("AiSearchSnippetContextMenuFragment.arg_ai_search_snippet_is_summary") ? new BS0((C9ZB) null, (Integer) 2132018308, (Integer) null, AbstractC22356AkH.A0i(EnumC34131dQ.A2H, c45761zkA0O), (String) null, (String) null, (Function0) AbstractC22352AkD.A0w(aiSearchSnippetContextMenuFragment, 112), 43) : null, aiSearchSnippetContextMenuFragment.requireArguments().getBoolean("AiSearchSnippetContextMenuFragment.arg_ai_search_snippet_is_summary") ? null : new BS0((C9ZB) null, (Integer) 2132018310, (Integer) null, AbstractC22356AkH.A0i(EnumC34131dQ.A3Y, c45761zkA0O), (String) null, (String) null, (Function0) AbstractC22352AkD.A0w(aiSearchSnippetContextMenuFragment, 113), 43), new BS0((C9ZB) null, (Integer) 2132018311, (Integer) null, AbstractC22356AkH.A0i(EnumC34131dQ.A4F, c45761zkA0O), (String) null, (String) null, (Function0) AbstractC22352AkD.A0w(aiSearchSnippetContextMenuFragment, 114), 43), new BS0((C9ZB) null, (Integer) 2132018307, (Integer) null, AbstractC22356AkH.A0i(EnumC34131dQ.A4E, c45761zkA0O), (String) null, (String) null, (Function0) AbstractC22352AkD.A0w(aiSearchSnippetContextMenuFragment, 115), 43)});
        }
        if (this instanceof WriteWithAiContextMenuFragment) {
            C45761zk c45761zkA0O2 = AbstractC93754aD.A0O();
            return AbstractC16250gj.A1H(new BS0((C9ZB) null, (Integer) 2132035578, (Integer) null, AbstractC22356AkH.A0i(EnumC34131dQ.A4F, c45761zkA0O2), (String) null, (String) null, (Function0) AbstractC22352AkD.A0w(this, 94), 43), new BS0((C9ZB) null, (Integer) 2132035577, (Integer) null, AbstractC22356AkH.A0i(EnumC34131dQ.A4E, c45761zkA0O2), (String) null, (String) null, (Function0) AbstractC22352AkD.A0w(this, 95), 43));
        }
        if (this instanceof AiBotThreadSurfingContextMenuFragment) {
            C45761zk c45761zkA0O3 = AbstractC93754aD.A0O();
            Object obj = requireArguments().get("AiBotThreadSurfingContextMenuFragment.arg_prompts");
            C24750yX.A0K(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Pair<kotlin.String, kotlin.String?>>");
            List list = (List) obj;
            ArrayList arrayListA1R = AnonymousClass177.A1R(list);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C03R c03rA12 = AbstractC22353AkE.A12(it);
                String str = (String) c03rA12.first;
                arrayListA1R.add(new BS0((C9ZB) null, (Integer) null, (Integer) null, AbstractC22356AkH.A0i(EnumC34131dQ.A3z, c45761zkA0O3), str, (String) null, new C22939AuB(this, str, (String) c03rA12.second, 4), 46));
            }
            return arrayListA1R;
        }
        if (!(this instanceof AiBotRemindersContextMenuFragment)) {
            AiSearchCitationContextMenuFragment aiSearchCitationContextMenuFragment = (AiSearchCitationContextMenuFragment) this;
            String string = aiSearchCitationContextMenuFragment.requireContext().getString(2132029582);
            C0M4 c0m4 = aiSearchCitationContextMenuFragment.A01.A00;
            ArrayList arrayListA1E = AbstractC16250gj.A1E(new BS0((C9ZB) null, (Integer) null, (Integer) null, AbstractC22356AkH.A0i(EnumC34131dQ.A5P, (C45761zk) c0m4.get()), string, (String) null, new C22387Akn(aiSearchCitationContextMenuFragment, 41), 46));
            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) AbstractC22353AkE.A0j(aiSearchCitationContextMenuFragment.A03);
            if (mobileConfigUnsafeContext.Ac4(72341504261102574L)) {
                String str2 = ((AISearchSource) aiSearchCitationContextMenuFragment.A04.getValue()).A02;
                String strBGD = mobileConfigUnsafeContext.BGD(72904454214582653L);
                C24750yX.A0C(strBGD);
                C24750yX.A0G(str2, 0);
                if (str2.startsWith(strBGD)) {
                    return arrayListA1E;
                }
            }
            arrayListA1E.add(new BS0((C9ZB) null, (Integer) null, (Integer) null, AbstractC22356AkH.A0i(EnumC34131dQ.A2H, (C45761zk) c0m4.get()), aiSearchCitationContextMenuFragment.requireContext().getString(2132021062), (String) null, new C22387Akn(aiSearchCitationContextMenuFragment, 40), 46));
            return arrayListA1E;
        }
        AiBotRemindersContextMenuFragment aiBotRemindersContextMenuFragment = (AiBotRemindersContextMenuFragment) this;
        FbUserSession fbUserSession = aiBotRemindersContextMenuFragment.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        C1C7.A02(null, fbUserSession, 69470);
        ContextualMessageEntity contextualMessageEntity = (ContextualMessageEntity) aiBotRemindersContextMenuFragment.requireArguments().getParcelable("AiBotRemindersContextMenuFragment.arg_contextual_message_entity");
        if (contextualMessageEntity != null && C18N.A1X(C1CO.A03(), 72343797773641924L)) {
            int iIntValue = contextualMessageEntity.A00.intValue();
            if (iIntValue == 0) {
                collectionA0e = AbstractC12100Xa.A0e(C24750yX.A07(new BS0((C9ZB) null, (Integer) null, (Integer) null, AbstractC22356AkH.A0i(EnumC34131dQ.A1T, AbstractC93754aD.A0O()), AbstractC93744aC.A05(aiBotRemindersContextMenuFragment).getString(2132020872), (String) null, new C22382Aki(aiBotRemindersContextMenuFragment, 7), 46)), AiBotRemindersContextMenuFragment.A08(aiBotRemindersContextMenuFragment));
                listA06 = AiBotRemindersContextMenuFragment.A06(aiBotRemindersContextMenuFragment);
            } else if (iIntValue == 2) {
                collectionA0e = AiBotRemindersContextMenuFragment.A08(aiBotRemindersContextMenuFragment);
                C45761zk c45761zkA0O4 = AbstractC93754aD.A0O();
                listA06 = AbstractC16250gj.A1H(new BS0((C9ZB) null, (Integer) null, (Integer) null, AbstractC22356AkH.A0i(EnumC34131dQ.A5X, c45761zkA0O4), AbstractC93744aC.A05(aiBotRemindersContextMenuFragment).getString(2132020874), (String) null, C29372DrZ.A00, 46), new BS0((C9ZB) null, (Integer) null, (Integer) null, AbstractC22356AkH.A0i(EnumC34131dQ.A2F, c45761zkA0O4), AbstractC93744aC.A05(aiBotRemindersContextMenuFragment).getString(2132020873), (String) null, C29373Dra.A00, 46));
            }
            return AbstractC12100Xa.A0e(listA06, collectionA0e);
        }
        return AiBotRemindersContextMenuFragment.A06(aiBotRemindersContextMenuFragment);
    }

    public void A1V(C0X0 c0x0, Integer num, String str, int i) {
        Bundle bundle = this.mArguments;
        if (bundle == null) {
            bundle = new Bundle(0);
        }
        if (num != null) {
            bundle.putInt("AbstractContextMenuFragment.arg_view_x_position_px", num.intValue());
        }
        bundle.putInt("AbstractContextMenuFragment.arg_view_y_position_px", i);
        setArguments(bundle);
        A0x(c0x0, str);
    }

    public boolean A1W() {
        if (this instanceof AiBotThreadSurfingContextMenuFragment) {
            return ((AiBotThreadSurfingContextMenuFragment) this).A06;
        }
        return false;
    }

    public boolean A1X() {
        return ((this instanceof AiBotThreadSurfingContextMenuFragment) || (this instanceof AiSearchCitationContextMenuFragment)) ? false : true;
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(1020064702);
        super.onCreate(bundle);
        this.A00 = C18P.A0L(this);
        A0q(2, C01942._name_removed__res_0x7f1f0000);
        C0DX.A08(529082166, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Window window;
        int iA02 = C0DX.A02(-353247637);
        Context contextRequireContext = requireContext();
        A0u(true);
        Dialog dialog = this.mDialog;
        if (dialog != null && (window = dialog.getWindow()) != null) {
            C0M4 c0m4A0I = AbstractC165607oQ.A0I(this.A01);
            Context contextRequireContext2 = requireContext();
            C33331bj c33331bj = C5NW.A01;
            C43411vV.A03(window, C5NX.A00(contextRequireContext2).BWL());
            c0m4A0I.get();
            AbstractC43401vU.A04(window, C5NX.A00(contextRequireContext).BWL());
        }
        Rect rectA07 = AbstractC22363AkO.A07(this);
        int i = requireArguments().getInt("AbstractContextMenuFragment.arg_view_y_position_px");
        if (Build.VERSION.SDK_INT < 35) {
            i -= rectA07.top;
        }
        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(contextRequireContext);
        List listA1U = A1U();
        BT1 bt1A1S = A1S();
        Integer numValueOf = this instanceof AiBotThreadSurfingContextMenuFragment ? Integer.valueOf(((AiBotThreadSurfingContextMenuFragment) this).A02) : null;
        Integer numA1T = A1T();
        C24750yX.A0G(listA1U, 2);
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        C9OH c9oh = new C9OH(fbUserSession, bt1A1S, AbstractC22354AkF.A0j(AbstractC22352AkD.A0J(contextRequireContext, 66203)), numValueOf, numA1T, listA1U, listA1U.size());
        Integer numA0h = requireArguments().containsKey("AbstractContextMenuFragment.arg_view_x_position_px") ? AbstractC22356AkH.A0h(requireArguments(), "AbstractContextMenuFragment.arg_view_x_position_px") : null;
        int i2 = requireArguments().getInt(AbstractC165597oP.A00(281), 0);
        int iA1R = A1R();
        boolean zA1W = A1W();
        Integer numA1T2 = A1T();
        C24713BkE c24713BkE = new C24713BkE();
        c24713BkE.A03 = c9oh;
        c24713BkE.A05 = numA0h;
        c24713BkE.A02 = i;
        c24713BkE.A01 = i2;
        c24713BkE.A00 = iA1R;
        c24713BkE.A06 = zA1W;
        c24713BkE.A04 = numA1T2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        LithoView lithoViewA03 = LithoView.A03(c24713BkE, c41681s6A0L);
        lithoViewA03.setOnClickListener(new ViewOnClickListenerC27913DEm(this, 16));
        C0DX.A08(-143621378, iA02);
        return lithoViewA03;
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onStart() {
        FragmentActivity activity;
        Dialog dialog;
        Window window;
        int iA02 = C0DX.A02(-1265169430);
        super.onStart();
        if (!A1X() && (((activity = getActivity()) == null || !activity.isInMultiWindowMode()) && (dialog = this.mDialog) != null && (window = dialog.getWindow()) != null)) {
            window.setFlags(131072, 131072);
        }
        C0DX.A08(1350695359, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Dialog dialog;
        Window window;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        if (Build.VERSION.SDK_INT < 29 || (dialog = this.mDialog) == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setNavigationBarContrastEnforced(false);
    }
}
