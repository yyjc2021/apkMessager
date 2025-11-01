package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.channelcreation.channelcreationmodel.ChannelCreationViewState;
import com.facebook.messaging.communitymessaging.model.CommunityChannelPrivacyType;
import com.facebook.messaging.communitymessaging.model.MessengerApprovalMode;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.commmunitymessaging.category.model.CommunityCategory;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.B4g */
/* loaded from: classes6.dex */
public final class C23336B4g extends C62082rd implements InterfaceC83863v3, C4AH {
    public static final int A0E = View.generateViewId();
    public static final String __redex_internal_original_name = "ChannelCreationFragment";
    public FbUserSession A00;
    public InterfaceC875145m A01;
    public LithoView A02;
    public C23128Axf A03;
    public E6N A04;
    public CXr A05;
    public CommunityCategory A06;
    public String A08;
    public final C273418w A0A = AbstractC22354AkF.A0V(this);
    public final C273418w A09 = C273318u.A02(this, 82570);
    public final C273418w A0D = C273318u.A02(this, 82550);
    public ImmutableList A07 = C18N.A0c();
    public final C26784CjV A0B = new C26784CjV(this);
    public final DLQ A0C = new DLQ(this);

    @NeverInline
    public static final C27807D5h A01(C23336B4g c23336B4g) {
        return (C27807D5h) C273418w.A0D(c23336B4g.A0D);
    }

    public static final ImmutableList A02(C23336B4g c23336B4g) {
        if (!C27816D5r.A01(c23336B4g.A07)) {
            return null;
        }
        ImmutableList immutableList = c23336B4g.A07;
        ImmutableList.Builder builder = ImmutableList.builder();
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            builder.add((Object) AbstractC93754aD.A0t(AbstractC22363AkO.A0p(it)));
        }
        return C1C4.A01(builder);
    }

    private final void A03() {
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 82579);
        Long l = C27807D5h.A00(this).A04;
        if (l != null) {
            AbstractC42681u7.A02(null, null, new C22938AuA(this, c273418wA02, l, (InterfaceC09350Kg) null, 32), AbstractC22356AkH.A13(getViewLifecycleOwner()), 3);
        }
    }

    public static final void A04(C23336B4g c23336B4g) {
        InterfaceC875145m interfaceC875145m = c23336B4g.A01;
        String str = "contentViewManager";
        if (interfaceC875145m != null) {
            if (!interfaceC875145m.Baj()) {
                return;
            }
            LithoView lithoView = c23336B4g.A02;
            if (lithoView == null) {
                str = "lithoView";
            } else {
                AbstractC1072652a.A01(lithoView);
                InterfaceC875145m interfaceC875145m2 = c23336B4g.A01;
                if (interfaceC875145m2 != null) {
                    interfaceC875145m2.Coh(__redex_internal_original_name);
                    return;
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static final void A05(C23336B4g c23336B4g) {
        ChannelCreationViewState channelCreationViewStateA00 = C27807D5h.A00(c23336B4g);
        Long l = channelCreationViewStateA00.A04;
        if (l == null) {
            throw AnonymousClass001.A0O();
        }
        ThreadKey threadKeyA09 = ThreadKey.A09(l.longValue());
        Context contextRequireContext = c23336B4g.requireContext();
        AbstractC272018e.A05(82871);
        String strA0i = C18P.A0i();
        FbUserSession fbUserSession = c23336B4g.A00;
        String str = "fbUserSession";
        if (fbUserSession != null) {
            String strValueOf = String.valueOf(l);
            String str2 = channelCreationViewStateA00.A09;
            DAA.A01(contextRequireContext, Pj8.A0u, fbUserSession, threadKeyA09, strValueOf, str2, strA0i, "ia_inbox", "community_creation_sheet_guided", "community_create_button", "render_direct_invite_sheet");
            FbUserSession fbUserSession2 = c23336B4g.A00;
            if (fbUserSession2 != null) {
                InterfaceC875145m interfaceC875145m = c23336B4g.A01;
                if (interfaceC875145m != null) {
                    DAA.A03(fbUserSession2, interfaceC875145m, CLR.A06, threadKeyA09, str2, strA0i);
                    return;
                }
                str = "contentViewManager";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A06(C23336B4g c23336B4g) {
        boolean z;
        C23128Axf c23128Axf;
        C27566Cxk c27566Cxk = (C27566Cxk) AbstractC272018e.A05(82396);
        FbUserSession fbUserSession = c23336B4g.A00;
        if (fbUserSession != null) {
            LithoView lithoView = c23336B4g.A02;
            String str = "lithoView";
            if (lithoView != null) {
                C41681s6 c41681s6A0O = AbstractC22352AkD.A0O(lithoView);
                MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(c23336B4g.A0A);
                EnumC34121dP enumC34121dP = A09(c23336B4g) ? EnumC34121dP.A03 : EnumC34121dP.A02;
                C23128Axf c23128Axf2 = c23336B4g.A03;
                if (c23128Axf2 != null) {
                    Object value = c23128Axf2.A05.getValue();
                    if (value == null) {
                        throw AnonymousClass001.A0O();
                    }
                    String str2 = (String) value;
                    C23128Axf c23128Axf3 = c23336B4g.A03;
                    if (c23128Axf3 != null) {
                        c23128Axf3.A00();
                        C23128Axf c23128Axf4 = c23336B4g.A03;
                        if (c23128Axf4 != null) {
                            boolean z2 = c23128Axf4.A00() == CommunityChannelPrivacyType.ANNOUNCEMENT;
                            C23128Axf c23128Axf5 = c23336B4g.A03;
                            if (c23128Axf5 != null) {
                                if (c23128Axf5.A03.getValue() == null) {
                                    throw AnonymousClass001.A0O();
                                }
                                if (c23336B4g.A00 != null) {
                                    C23128Axf c23128Axf6 = c23336B4g.A03;
                                    if (c23128Axf6 != null) {
                                        Object value2 = c23128Axf6.A05.getValue();
                                        if (value2 == null) {
                                            throw AnonymousClass001.A0O();
                                        }
                                        boolean zA01 = c27566Cxk.A01((String) value2);
                                        C28261DSh c28261DShA00 = C28261DSh.A00(c23336B4g, 50);
                                        C26784CjV c26784CjV = c23336B4g.A0B;
                                        C23128Axf c23128Axf7 = c23336B4g.A03;
                                        if (c23128Axf7 != null) {
                                            if (c23128Axf7.A0D) {
                                                z = true;
                                                if (c23128Axf7.A00() != CommunityChannelPrivacyType.PUBLIC) {
                                                }
                                                c23128Axf = c23336B4g.A03;
                                                if (c23128Axf != null) {
                                                    boolean zA1W = C18O.A1W(c23128Axf.A01(), MessengerApprovalMode.A03);
                                                    Boolean boolValueOf = Boolean.valueOf(A09(c23336B4g));
                                                    C23128Axf c23128Axf8 = c23336B4g.A03;
                                                    if (c23128Axf8 != null) {
                                                        boolean zA0A = A0A(c23128Axf8.A0A, c23128Axf8.A08);
                                                        Cu6 cu6 = AbstractC26636Ch1.A00;
                                                        FbUserSession fbUserSession2 = c23336B4g.A00;
                                                        if (fbUserSession2 != null) {
                                                            c23336B4g.requireContext();
                                                            C23128Axf c23128Axf9 = c23336B4g.A03;
                                                            if (c23128Axf9 != null) {
                                                                String str3 = c23128Axf9.A0A;
                                                                boolean zA00 = cu6.A00(fbUserSession2, str3 != null ? C18O.A0c(str3) : null, c23128Axf9.A08);
                                                                C23128Axf c23128Axf10 = c23336B4g.A03;
                                                                if (c23128Axf10 != null) {
                                                                    String str4 = c23128Axf10.A0A;
                                                                    Long l = c23128Axf10.A08;
                                                                    String str5 = (String) c23128Axf10.A01.getValue();
                                                                    C23128Axf c23128Axf11 = c23336B4g.A03;
                                                                    if (c23128Axf11 != null) {
                                                                        Object value3 = c23128Axf11.A02.getValue();
                                                                        if (value3 == null) {
                                                                            throw AnonymousClass001.A0O();
                                                                        }
                                                                        ImmutableList immutableListA00 = C27816D5r.A00((List) value3);
                                                                        E6N e6n = c23336B4g.A04;
                                                                        if (e6n == null) {
                                                                            str = "defaultCreationChannelImage";
                                                                        } else {
                                                                            C18O.A1N(migColorSchemeA0o, 3, str2);
                                                                            C24750yX.A0G(c26784CjV, 11);
                                                                            C24750yX.A0G(immutableListA00, 21);
                                                                            C25144BrB c25144BrB = new C25144BrB();
                                                                            c25144BrB.A00 = fbUserSession;
                                                                            c25144BrB.A01 = c41681s6A0O;
                                                                            c25144BrB.A04 = migColorSchemeA0o;
                                                                            c25144BrB.A05 = enumC34121dP;
                                                                            c25144BrB.A0D = str2;
                                                                            c25144BrB.A0J = z2;
                                                                            c25144BrB.A0I = zA01;
                                                                            c25144BrB.A06 = c28261DShA00;
                                                                            c25144BrB.A02 = c26784CjV;
                                                                            c25144BrB.A0H = z;
                                                                            c25144BrB.A0K = zA1W;
                                                                            c25144BrB.A09 = boolValueOf;
                                                                            c25144BrB.A0F = zA0A;
                                                                            c25144BrB.A0E = zA00;
                                                                            c25144BrB.A07 = null;
                                                                            c25144BrB.A0C = str4;
                                                                            c25144BrB.A0A = l;
                                                                            c25144BrB.A0B = str5;
                                                                            c25144BrB.A08 = immutableListA00;
                                                                            c25144BrB.A03 = e6n;
                                                                            c25144BrB.A0G = false;
                                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                            LithoView lithoView2 = c23336B4g.A02;
                                                                            if (lithoView2 != null) {
                                                                                lithoView2.A10(c25144BrB);
                                                                                return;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            z = false;
                                            c23128Axf = c23336B4g.A03;
                                            if (c23128Axf != null) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                C24750yX.A0O("channelCreationViewModel");
                throw C0RU.createAndThrow();
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
        C24750yX.A0O("fbUserSession");
        throw C0RU.createAndThrow();
    }

    public static final void A07(C23336B4g c23336B4g, String str, String str2, Map map) {
        Long l;
        String str3;
        String str4;
        C22724AqU c22724AqUA0a = AbstractC165627oS.A0a();
        if (!A08(c23336B4g)) {
            C23128Axf c23128Axf = c23336B4g.A03;
            if (c23128Axf != null) {
                l = c23128Axf.A08;
            }
            C24750yX.A0O("channelCreationViewModel");
            throw C0RU.createAndThrow();
        }
        l = C27807D5h.A00(c23336B4g).A04;
        String strA0z = AbstractC22358AkJ.A0z(l);
        if (!A08(c23336B4g)) {
            C23128Axf c23128Axf2 = c23336B4g.A03;
            if (c23128Axf2 != null) {
                str3 = c23128Axf2.A0A;
            }
            C24750yX.A0O("channelCreationViewModel");
            throw C0RU.createAndThrow();
        }
        str3 = C27807D5h.A00(c23336B4g).A09;
        String str5 = A09(c23336B4g) ? "first_chat_creation_sheet" : "chat_creation_sheet";
        if (!A08(c23336B4g)) {
            C23128Axf c23128Axf3 = c23336B4g.A03;
            if (c23128Axf3 != null) {
                str4 = c23128Axf3.A0C;
            }
            C24750yX.A0O("channelCreationViewModel");
            throw C0RU.createAndThrow();
        }
        str4 = C27807D5h.A00(c23336B4g).A0C;
        c22724AqUA0a.A03(new CommunityMessagingLoggerModel(null, null, strA0z, str3, null, null, str2, str5, str, str4, null, map));
    }

    public static final boolean A08(C23336B4g c23336B4g) {
        return C1289065j.A02(c23336B4g.requireArguments().getString("ARG_GROUP_ID"));
    }

    public static final boolean A09(C23336B4g c23336B4g) {
        return C24750yX.areEqual(c23336B4g.requireArguments().getString("ARG_CHANNEL_CREATION_ENTRY_POINT"), "messenger_community_messaging:smcc_creation_flow");
    }

    public static final boolean A0A(String str, Long l) {
        Long lA0g;
        return C1289065j.A01(l, (str == null || (lA0g = AbstractC18180ln.A0g(str)) == null) ? 0L : lA0g.longValue());
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        this.A00 = fbUserSessionA0L;
        if (fbUserSessionA0L == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        E6N e6nA02 = TMW.A00(requireContext(), fbUserSessionA0L, CJM.A02, null, false).A02();
        if (e6nA02 == null) {
            throw AnonymousClass001.A0O();
        }
        this.A04 = e6nA02;
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        return "community_chat_creation";
    }

    @Override // p000X.C4AH
    public boolean Bqr() {
        if (getChildFragmentManager().A0T() <= 0) {
            return false;
        }
        getChildFragmentManager().A0v();
        return true;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttachFragment(Fragment fragment) {
        B4E b4e;
        C24750yX.A0G(fragment, 0);
        super.onAttachFragment(fragment);
        if (!(fragment instanceof B4E) || (b4e = (B4E) fragment) == null) {
            return;
        }
        b4e.A01 = new C28072DKr(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(654407288);
        this.A02 = AbstractC22360AkL.A0Q(this);
        FrameLayout frameLayoutA0K = AbstractC22358AkJ.A0K(this);
        frameLayoutA0K.setId(A0E);
        AbstractC22363AkO.A0z(frameLayoutA0K);
        LithoView lithoView = this.A02;
        if (lithoView == null) {
            AbstractC22352AkD.A12();
            throw C0RU.createAndThrow();
        }
        frameLayoutA0K.addView(lithoView);
        C0DX.A08(-1371331430, iA02);
        return frameLayoutA0K;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-1634211173);
        super.onDestroy();
        C27807D5h c27807D5hA01 = A01(this);
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        c27807D5hA01.A03(fbUserSession);
        C0DX.A08(1212135135, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(577047906);
        super.onResume();
        if (!A08(this)) {
            A06(this);
        }
        C0DX.A08(-2023390854, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        bundle.putParcelable("channel_creation_state", C27807D5h.A00(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:217:? A[RETURN, SYNTHETIC] */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) {
        String str;
        String str2;
        Long l;
        CommunityMessagingLoggerModel communityMessagingLoggerModel;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A01 = AbstractC44921yC.A00(view);
        Bundle bundleRequireArguments = requireArguments();
        ChannelCreationViewState channelCreationViewState = bundle != null ? (ChannelCreationViewState) bundle.getParcelable("channel_creation_state") : null;
        if (!A08(this) || channelCreationViewState == null) {
            String string = bundleRequireArguments.getString("ARG_PARENT_SURFACE");
            if (string == null) {
                throw AnonymousClass001.A0O();
            }
            String string2 = bundleRequireArguments.getString("ARG_SOURCE");
            String string3 = bundleRequireArguments.getString("ARG_CHANNEL_CREATION_ENTRY_POINT");
            String string4 = bundleRequireArguments.getString("ARG_GROUP_ID");
            Long lA0j = AbstractC22356AkH.A0j(bundleRequireArguments, "ARG_COMMUNITY_ID");
            Long lA0j2 = bundleRequireArguments.getLong("ARG_CATEGORY_ID") != 0 ? AbstractC22356AkH.A0j(bundleRequireArguments, "ARG_CATEGORY_ID") : null;
            CommunityChannelPrivacyType communityChannelPrivacyType = (CommunityChannelPrivacyType) bundleRequireArguments.getSerializable("INITIAL_CHAT_TYPE");
            if (communityChannelPrivacyType == null) {
                communityChannelPrivacyType = CommunityChannelPrivacyType.PUBLIC;
            }
            boolean z = bundleRequireArguments.getBoolean("REQUEST_TO_JOIN_CHAT_ENABLED");
            boolean z2 = bundleRequireArguments.getBoolean("REQUEST_TO_JOIN_CHAT_SELECTED");
            bundleRequireArguments.getBoolean("AUTO_INVITE_MEMBERS_FROM_POLL_OPTION_ENABLED");
            boolean z3 = bundleRequireArguments.getBoolean("CREATION_IMAGE_ENABLED");
            if (A08(this)) {
                ChannelCreationViewState channelCreationViewStateA00 = C27807D5h.A00(this);
                if (z) {
                    boolean z4 = communityChannelPrivacyType == CommunityChannelPrivacyType.PUBLIC;
                    String string5 = null;
                    ChannelCreationViewState channelCreationViewStateA01 = ChannelCreationViewState.A01(null, channelCreationViewStateA00, communityChannelPrivacyType, null, lA0j, lA0j2, null, null, null, string, string3, string4, null, null, null, 257541, z3, z4);
                    C27807D5h.A01(channelCreationViewStateA01, A01(this));
                    A01(this).A06(z2);
                    C22724AqU c22724AqUA0a = AbstractC165627oS.A0a();
                    boolean zA08 = A08(this);
                    str2 = "fbUserSession";
                    FbUserSession fbUserSession = this.A00;
                    if (zA08) {
                        if (fbUserSession != null) {
                            l = channelCreationViewStateA01.A04;
                            communityMessagingLoggerModel = new CommunityMessagingLoggerModel(null, null, l != null ? l.toString() : null, null, null, null, null, "first_chat_creation_sheet", "first_chat_creation_sheet_rendered", "community_creation_sheet_guided", null, null);
                            c22724AqUA0a.A02(communityMessagingLoggerModel);
                            if (z) {
                                if (A08(this)) {
                                }
                                if (bundleRequireArguments.getBoolean("CREATION_IMAGE_ENABLED")) {
                                }
                            } else {
                                DAX dax = (DAX) C272118f.A01(83060);
                                if (this.A00 != null) {
                                    dax.A0A(l != null ? l.toString() : null, channelCreationViewStateA01.A09, channelCreationViewStateA01.A0C, "chat_creation_sheet");
                                    if (A08(this)) {
                                        Context contextRequireContext = requireContext();
                                        DLQ dlq = this.A0C;
                                        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
                                        FbUserSession fbUserSession2 = this.A00;
                                        if (fbUserSession2 == null) {
                                            str = "fbUserSession";
                                            C24750yX.A0O(str);
                                        } else {
                                            C26710CiJ c26710CiJ = (C26710CiJ) C1Y5.A00("com_facebook_messaging_communitymessaging_plugins_interfaces_channeleditingoperation_ChannelEditingOperationInterfaceSpec", "All", new Object[]{contextRequireContext, true, dlq, viewLifecycleOwner, fbUserSession2});
                                            CXr cXr = new CXr();
                                            cXr.A00 = c26710CiJ;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            this.A05 = cXr;
                                            C23128Axf c23128Axf = this.A03;
                                            if (c23128Axf == null) {
                                                str2 = "channelCreationViewModel";
                                            } else {
                                                cXr.A01("create_chat", c23128Axf.A0B);
                                            }
                                        }
                                    } else {
                                        if (A0A(bundleRequireArguments.getString("ARG_GROUP_ID"), AbstractC22356AkH.A0j(bundleRequireArguments, "ARG_COMMUNITY_ID"))) {
                                            A03();
                                        }
                                        DGL.A00(getViewLifecycleOwner(), A01(this).A00, new C29971E3m(24, ((GDQ) AbstractC165617oR.A0l(this, 82473)).A01(requireContext(), 2132021125), this), 10);
                                    }
                                    if (bundleRequireArguments.getBoolean("CREATION_IMAGE_ENABLED")) {
                                        return;
                                    }
                                    this.mFragmentManager.A1M(new DG6(this, 1), getViewLifecycleOwner(), "emoji_selection_request_key");
                                    return;
                                }
                            }
                        }
                        C24750yX.A0O(str2);
                    } else {
                        if (fbUserSession != null) {
                            l = channelCreationViewStateA01.A04;
                            if (l != null) {
                                string5 = l.toString();
                            }
                            communityMessagingLoggerModel = new CommunityMessagingLoggerModel(null, null, string5, channelCreationViewStateA01.A09, null, null, string2, "chat_creation_sheet", "chat_creation_sheet_rendered_v2", channelCreationViewStateA01.A0C, null, null);
                            c22724AqUA0a.A02(communityMessagingLoggerModel);
                            if (z) {
                            }
                        }
                        C24750yX.A0O(str2);
                    }
                }
            } else {
                Context contextRequireContext2 = requireContext();
                C27961DGj c27961DGj = new C27961DGj();
                c27961DGj.A00 = contextRequireContext2;
                c27961DGj.A06 = string;
                c27961DGj.A04 = string3;
                c27961DGj.A05 = string4;
                c27961DGj.A03 = lA0j;
                c27961DGj.A02 = lA0j2;
                c27961DGj.A01 = communityChannelPrivacyType;
                c27961DGj.A07 = z;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C23128Axf c23128Axf2 = (C23128Axf) new ViewModelProvider(this, c27961DGj).get(C23128Axf.class);
                this.A03 = c23128Axf2;
                str = "channelCreationViewModel";
                if (c23128Axf2 != null) {
                    DGL.A00(getViewLifecycleOwner(), c23128Axf2.A05, C29961E3c.A00(this, 20), 10);
                    C23128Axf c23128Axf3 = this.A03;
                    if (c23128Axf3 != null) {
                        DGL.A00(getViewLifecycleOwner(), c23128Axf3.A01, C29961E3c.A00(this, 21), 10);
                        C23128Axf c23128Axf4 = this.A03;
                        if (c23128Axf4 != null) {
                            DGL.A00(getViewLifecycleOwner(), c23128Axf4.A02, C29961E3c.A00(this, 22), 10);
                            C23128Axf c23128Axf5 = this.A03;
                            if (c23128Axf5 != null) {
                                DGL.A00(getViewLifecycleOwner(), c23128Axf5.A00, C29961E3c.A00(this, 23), 10);
                                C23128Axf c23128Axf6 = this.A03;
                                if (c23128Axf6 != null) {
                                    DGL.A00(getViewLifecycleOwner(), c23128Axf6.A03, C29961E3c.A00(this, 24), 10);
                                    C23128Axf c23128Axf7 = this.A03;
                                    if (c23128Axf7 != null) {
                                        AbstractC22357AkI.A0G(c23128Axf7.A06).A00(c23128Axf7.A04, z2 ? MessengerApprovalMode.A03 : MessengerApprovalMode.A04);
                                        C22724AqU c22724AqUA0a2 = AbstractC165627oS.A0a();
                                        str2 = "fbUserSession";
                                        if (this.A00 != null) {
                                            C23128Axf c23128Axf8 = this.A03;
                                            if (c23128Axf8 != null) {
                                                c22724AqUA0a2.A02(new CommunityMessagingLoggerModel(null, null, AbstractC22358AkJ.A0z(c23128Axf8.A08), c23128Axf8.A0A, null, null, string2, "chat_creation_sheet", "chat_creation_sheet_rendered_v2", c23128Axf8.A0C, null, null));
                                                if (z) {
                                                    C23128Axf c23128Axf9 = this.A03;
                                                    if (c23128Axf9 != null) {
                                                        DGL.A00(getViewLifecycleOwner(), c23128Axf9.A04, C29961E3c.A00(this, 25), 10);
                                                        DAX dax2 = (DAX) C272118f.A01(83060);
                                                        if (this.A00 != null) {
                                                            C23128Axf c23128Axf10 = this.A03;
                                                            if (c23128Axf10 != null) {
                                                                Long l2 = c23128Axf10.A08;
                                                                dax2.A0A(l2 != null ? l2.toString() : null, c23128Axf10.A0A, c23128Axf10.A0C, "chat_creation_sheet");
                                                                if (A08(this)) {
                                                                }
                                                                if (bundleRequireArguments.getBoolean("CREATION_IMAGE_ENABLED")) {
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        C24750yX.A0O(str2);
                                    }
                                }
                            }
                        }
                    }
                }
                C24750yX.A0O(str);
            }
        } else {
            if (A0A(bundleRequireArguments.getString("ARG_GROUP_ID"), AbstractC22356AkH.A0j(bundleRequireArguments, "ARG_COMMUNITY_ID"))) {
                A03();
            }
            C27807D5h c27807D5hA01 = A01(this);
            FbUserSession fbUserSession3 = this.A00;
            if (fbUserSession3 == null) {
                str2 = "fbUserSession";
                C24750yX.A0O(str2);
            } else {
                c27807D5hA01.A04(fbUserSession3, channelCreationViewState);
                if (A08(this)) {
                }
                if (bundleRequireArguments.getBoolean("CREATION_IMAGE_ENABLED")) {
                }
            }
        }
        throw C0RU.createAndThrow();
    }
}
