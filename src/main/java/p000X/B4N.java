package p000X;

import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.events.creation.EventCreationState;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.orca.R;
import java.util.Calendar;
import kotlin.Deprecated;

/* loaded from: classes6.dex */
public abstract class B4N extends C62082rd {
    public static final int A09 = View.generateViewId();
    public static final String __redex_internal_original_name = "BaseEventCreationFragment";
    public long A00;
    public C34820Gfu A01;
    public D9H A02;
    public EAU A03;
    public String A04;
    public FbUserSession A05;
    public final C273418w A06 = AbstractC22354AkF.A0V(this);
    public final C273418w A07 = C273518x.A00(82490);
    public final C27567Cxl A08 = new C27567Cxl(this);

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1L(Bundle bundle) {
        Object objA0u;
        C02M.A00(1148587928);
        boolean z = this instanceof C25664C0w;
        if (z) {
            C25664C0w c25664C0w = (C25664C0w) this;
            Integer num = c25664C0w.A04;
            if (num == null) {
                C24750yX.A0O("eventThreadType");
                throw C0RU.createAndThrow();
            }
            int iIntValue = num.intValue();
            if (iIntValue == 0) {
                C34921ew c34921ew = c25664C0w.A06;
                c25664C0w.requireContext();
                objA0u = AbstractC22358AkJ.A0u(c34921ew, 82493);
            } else {
                if (iIntValue != 1) {
                    throw C18N.A16();
                }
                C34921ew c34921ew2 = c25664C0w.A06;
                C24750yX.A0G(c34921ew2, 1);
                objA0u = c34921ew2.A00(82492);
            }
        } else {
            objA0u = AbstractC22358AkJ.A0u(((C25663C0v) this).A05, 82492);
        }
        EAU eau = (EAU) objA0u;
        C24750yX.A0G(eau, 0);
        this.A03 = eau;
        FbUserSession fbUserSession = this.A05;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        eau.BTw(requireContext(), requireArguments(), this, fbUserSession, z ? ((C25664C0w) this).A06 : ((C25663C0v) this).A05);
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A05 = C18P.A0L(this);
        this.A00 = requireArguments().getLong("arg_community_id");
    }

    public final D9H A1X() {
        D9H d9h = this.A02;
        if (d9h != null) {
            return d9h;
        }
        C24750yX.A0O("eventCreationUiModel");
        throw C0RU.createAndThrow();
    }

    public final void A1Y(Pi7 pi7, String str) {
        String str2;
        D5P d5p = (D5P) C273418w.A0D(this.A07);
        Calendar calendar = D9H.A00(this).A08;
        C24750yX.A0G(calendar, 0);
        if (calendar.getTimeInMillis() < D5P.A00(d5p).getTimeInMillis()) {
            C23061AwO c23061AwOA0U = AbstractC22361AkM.A0U(AbstractC22358AkJ.A0D(this), this.A06);
            c23061AwOA0U.A0M(2132022369);
            c23061AwOA0U.A05(2132022368);
            c23061AwOA0U.A09(DCG.A00);
            c23061AwOA0U.A03();
            return;
        }
        C34820Gfu c34820GfuA01 = this.A01;
        if (c34820GfuA01 == null) {
            c34820GfuA01 = ((GDQ) AbstractC165617oR.A0l(this, 82473)).A01(requireContext(), 2132021132);
            this.A01 = c34820GfuA01;
        }
        c34820GfuA01.ABM();
        EAU eau = this.A03;
        if (eau != null) {
            FbUserSession fbUserSession = this.A05;
            if (fbUserSession != null) {
                requireContext();
                eau.DC4(pi7, fbUserSession, this.A08, str);
                return;
            }
            str2 = "fbUserSession";
        } else {
            str2 = "eventCreationViewData";
        }
        C24750yX.A0O(str2);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0136  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1Z(String str) {
        boolean z;
        Fragment c23358B5e;
        Fragment c23360B5g;
        Bundle bundleA0G;
        String str2;
        if (C24750yX.areEqual(this.A04, str)) {
            return;
        }
        this.A04 = str;
        switch (str.hashCode()) {
            case -4084754:
                if (str.equals("external_link")) {
                    z = this instanceof C25664C0w ? ((C25664C0w) this).A08 : false;
                    c23358B5e = new C23359B5f();
                    AbstractC22362AkN.A19(c23358B5e, "arg_use_elevation_background_color", Boolean.valueOf(z));
                    c23360B5g = c23358B5e;
                    C0A7 c0a7A0L = AbstractC22358AkJ.A0L(this);
                    if (!"create_event".equals(str)) {
                        c0a7A0L.A0F(R.anim._name_removed__res_0x7f010067, R.anim._name_removed__res_0x7f01006d, R.anim._name_removed__res_0x7f010066, R.anim._name_removed__res_0x7f01006e);
                    }
                    c0a7A0L.A0T(c23360B5g, str, A09);
                    c0a7A0L.A06();
                    return;
                }
                throw AbstractC10760Rg.A04("Unsupported fragmentType: ", str);
            case 214947003:
                if (str.equals("select_chat")) {
                    long j = this.A00;
                    String string = getString(2132029131);
                    Bundle bundleA0G2 = C18N.A0G();
                    bundleA0G2.putLong("community_id", j);
                    bundleA0G2.putBoolean("display_categories", true);
                    bundleA0G2.putBoolean("display_empty_categories", false);
                    bundleA0G2.putBoolean("display_unjoined_channels", false);
                    bundleA0G2.putIntArray("thread_caopability_filters", new int[0]);
                    bundleA0G2.putString("error_message_if_no_eligible_chats", string);
                    c23358B5e = new B4D();
                    c23358B5e.setArguments(bundleA0G2);
                    c23360B5g = c23358B5e;
                    C0A7 c0a7A0L2 = AbstractC22358AkJ.A0L(this);
                    if (!"create_event".equals(str)) {
                    }
                    c0a7A0L2.A0T(c23360B5g, str, A09);
                    c0a7A0L2.A06();
                    return;
                }
                throw AbstractC10760Rg.A04("Unsupported fragmentType: ", str);
            case 1865599383:
                if (str.equals("create_event")) {
                    if (this instanceof C25664C0w) {
                        C25664C0w c25664C0w = (C25664C0w) this;
                        Integer num = c25664C0w.A04;
                        if (num != null) {
                            int iIntValue = num.intValue();
                            str2 = "threadKey";
                            if (iIntValue == 0) {
                                ThreadKey threadKey = c25664C0w.A03;
                                if (threadKey != null) {
                                    String strA0g = C18O.A0g(threadKey);
                                    c23360B5g = new C23360B5g();
                                    bundleA0G = C18N.A0G();
                                    bundleA0G.putString("arg_thread_id", strA0g);
                                    bundleA0G.putString("arg_event_thread_type", "PUBLIC_CHATS");
                                }
                            } else {
                                if (iIntValue != 1) {
                                    throw C18N.A16();
                                }
                                long j2 = ((B4N) c25664C0w).A00;
                                ThreadKey threadKey2 = c25664C0w.A03;
                                if (threadKey2 != null) {
                                    String strA0g2 = C18O.A0g(threadKey2);
                                    c23360B5g = new C23360B5g();
                                    bundleA0G = C18N.A0G();
                                    bundleA0G.putLong("arg_community_id", j2);
                                    bundleA0G.putString("arg_thread_id", strA0g2);
                                    bundleA0G.putString("arg_event_thread_type", "COMMUNITY_MESSAGING");
                                    bundleA0G.putBoolean("arg_is_standalone_community_event_creation", false);
                                }
                            }
                            C0A7 c0a7A0L22 = AbstractC22358AkJ.A0L(this);
                            if (!"create_event".equals(str)) {
                            }
                            c0a7A0L22.A0T(c23360B5g, str, A09);
                            c0a7A0L22.A06();
                            return;
                        }
                        str2 = "eventThreadType";
                        C24750yX.A0O(str2);
                        throw C0RU.createAndThrow();
                    }
                    long j3 = this.A00;
                    c23360B5g = new C23360B5g();
                    bundleA0G = C18N.A0G();
                    bundleA0G.putLong("arg_community_id", j3);
                    bundleA0G.putString("arg_thread_id", null);
                    bundleA0G.putString("arg_event_thread_type", "COMMUNITY_MESSAGING");
                    bundleA0G.putBoolean("arg_is_standalone_community_event_creation", true);
                    c23360B5g.setArguments(bundleA0G);
                    C0A7 c0a7A0L222 = AbstractC22358AkJ.A0L(this);
                    if (!"create_event".equals(str)) {
                    }
                    c0a7A0L222.A0T(c23360B5g, str, A09);
                    c0a7A0L222.A06();
                    return;
                }
                throw AbstractC10760Rg.A04("Unsupported fragmentType: ", str);
            case 1901043637:
                if (str.equals("location")) {
                    z = this instanceof C25664C0w ? ((C25664C0w) this).A08 : false;
                    c23358B5e = new C23358B5e();
                    AbstractC22362AkN.A19(c23358B5e, "arg_use_elevation_background_color", Boolean.valueOf(z));
                    c23360B5g = c23358B5e;
                    C0A7 c0a7A0L2222 = AbstractC22358AkJ.A0L(this);
                    if (!"create_event".equals(str)) {
                    }
                    c0a7A0L2222.A0T(c23360B5g, str, A09);
                    c0a7A0L2222.A06();
                    return;
                }
                throw AbstractC10760Rg.A04("Unsupported fragmentType: ", str);
            default:
                throw AbstractC10760Rg.A04("Unsupported fragmentType: ", str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    @Deprecated(message = "See https://developer.android.com/reference/androidx/fragment/app/Fragment.html#onAttachFragment(androidx.fragment.app.Fragment)")
    public void onAttachFragment(Fragment fragment) {
        E7S e7s;
        E7Q e7q;
        C24750yX.A0G(fragment, 0);
        super.onAttachFragment(fragment);
        if ((fragment instanceof E7Q) && (e7q = (E7Q) fragment) != null) {
            e7q.Cwq(this instanceof C25664C0w ? ((C25664C0w) this).A07 : ((C25663C0v) this).A06);
        }
        if (!(fragment instanceof E7S) || (e7s = (E7S) fragment) == null) {
            return;
        }
        e7s.CzL(this instanceof C25664C0w ? ((C25664C0w) this).A06 : ((C25663C0v) this).A05);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        bundle.putString("arg_active_fragment_type", this.A04);
        bundle.putLong("arg_community_id", this.A00);
        bundle.putParcelable("arg_creation_view_data", D9H.A00(this));
        EAU eau = this.A03;
        if (eau != null) {
            bundle.putParcelable("arg_view_data_state", eau.BFK());
        } else {
            C24750yX.A0O("eventCreationViewData");
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        String string = bundle != null ? bundle.getString("arg_active_fragment_type") : null;
        this.A04 = string;
        if (string == null) {
            A1Z("create_event");
        }
        getChildFragmentManager().A1M(new DG6(this, 3), getViewLifecycleOwner(), "request_key_location_click");
        getChildFragmentManager().A1M(new DG6(this, 4), getViewLifecycleOwner(), "request_key_external_url_click");
        getChildFragmentManager().A1M(new DG6(this, 5), getViewLifecycleOwner(), "request_key_location_submitted");
        getChildFragmentManager().A1M(new DG6(this, 6), getViewLifecycleOwner(), "request_key_external_link_submitted");
        C34921ew c34921ew = this instanceof C25664C0w ? ((C25664C0w) this).A06 : ((C25663C0v) this).A05;
        requireContext();
        D9H d9h = (D9H) AbstractC22358AkJ.A0u(c34921ew, 82489);
        C24750yX.A0G(d9h, 0);
        this.A02 = d9h;
        if (bundle != null) {
            Parcelable parcelable = bundle.getParcelable("arg_creation_view_data");
            if (parcelable == null) {
                throw AnonymousClass001.A0O();
            }
            A1X().A03((EventCreationState) parcelable);
            Parcelable parcelable2 = bundle.getParcelable("arg_view_data_state");
            if (parcelable2 != null) {
                EAU eau = this.A03;
                if (eau != null) {
                    eau.BeR(requireContext(), parcelable2);
                } else {
                    C24750yX.A0O("eventCreationViewData");
                    throw C0RU.createAndThrow();
                }
            }
        }
    }
}
