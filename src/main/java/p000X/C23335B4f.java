package p000X;

import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.GroupThreadData;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.B4f, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23335B4f extends C62082rd implements InterfaceC83863v3, C4AH {
    public static final Cu8 A0L = new Cu8();
    public static final String __redex_internal_original_name = "ChannelImageEditingFragment";
    public int A00;
    public FbUserSession A01;
    public InterfaceC875145m A02;
    public C34820Gfu A03;
    public LithoView A04;
    public E6N A05;
    public C27109Cp0 A06;
    public ThreadKey A07;
    public ThreadSummary A08;
    public InterfaceC78183kB A09;
    public String A0B;
    public boolean A0C;
    public boolean A0D;
    public final C273418w A0E;
    public final C26786CjX A0I;
    public final C28076DKv A0J;
    public final ImmutableList A0K;
    public ImmutableList A0A = C18N.A0c();
    public final C273418w A0F = AbstractC22354AkF.A0V(this);
    public final C273418w A0H = C273318u.A00(69522);
    public final C273418w A0G = C273518x.A00(82551);

    public C23335B4f() {
        C273418w c273418wA00 = C273518x.A00(82529);
        this.A0E = c273418wA00;
        this.A0K = ((C27589CyA) C273418w.A0D(c273418wA00)).A01();
        this.A0J = new C28076DKv(this);
        this.A0I = new C26786CjX(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(Bundle bundle, C23335B4f c23335B4f) {
        ImmutableList immutableListCopyOf;
        FbUserSession fbUserSession;
        String str;
        if (c23335B4f.A08 != null) {
            c23335B4f.A09 = AbstractC22356AkH.A0W(C18P.A0L(c23335B4f)).A0G(c23335B4f.A08, 0, false, !C2TH.A04(r2));
        }
        if (bundle == null) {
            ThreadSummary threadSummary = c23335B4f.A08;
            if (threadSummary != null) {
                GroupThreadData groupThreadDataAqk = threadSummary.Aqk();
                c23335B4f.A0B = groupThreadDataAqk.A0C;
                immutableListCopyOf = groupThreadDataAqk.A09;
                if (immutableListCopyOf == null) {
                    immutableListCopyOf = C18N.A0c();
                }
            }
            boolean zA02 = ((C22937Au9) C273418w.A0D(c23335B4f.A0G)).A02();
            fbUserSession = c23335B4f.A01;
            if (fbUserSession != null) {
                C18N.A1A();
            } else {
                TMW tmwA00 = TMW.A00(c23335B4f.requireContext(), fbUserSession, null, c23335B4f.A08, false);
                E6N e6nA02 = tmwA00.A02();
                if (e6nA02 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                c23335B4f.A05 = e6nA02;
                C27109Cp0 c27109Cp0A03 = tmwA00.A03();
                if (zA02) {
                    if (c27109Cp0A03 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                } else {
                    if (c27109Cp0A03 == null) {
                        throw AnonymousClass001.A0L("Required value was null.");
                    }
                    c27109Cp0A03 = new C27109Cp0(c27109Cp0A03.A00, ((C27589CyA) C273418w.A0D(c23335B4f.A0E)).A00());
                }
                c23335B4f.A06 = c27109Cp0A03;
                FbUserSession fbUserSession2 = c23335B4f.A01;
                if (fbUserSession2 == null) {
                    str = "fbUserSession";
                } else {
                    N3J n3j = (N3J) C1C7.A05(fbUserSession2, 131658);
                    ThreadKey threadKey = c23335B4f.A07;
                    if (threadKey != null) {
                        MutableLiveData mutableLiveDataA01 = n3j.A01(threadKey.A04);
                        mutableLiveDataA01.observe(c23335B4f, new DGD(mutableLiveDataA01, c23335B4f, zA02));
                        return;
                    }
                    str = "threadKey";
                }
                C24750yX.A0O(str);
            }
            throw C0RU.createAndThrow();
        }
        c23335B4f.A0B = bundle.getString("selected_emoji");
        int[] intArray = bundle.getIntArray("selected_gradient_colors");
        immutableListCopyOf = ImmutableList.copyOf(intArray != null ? AbstractC061004r.A0B(intArray) : ImmutableList.m410of());
        c23335B4f.A0A = immutableListCopyOf;
        boolean zA022 = ((C22937Au9) C273418w.A0D(c23335B4f.A0G)).A02();
        fbUserSession = c23335B4f.A01;
        if (fbUserSession != null) {
        }
        throw C0RU.createAndThrow();
    }

    public static final void A02(C23335B4f c23335B4f) {
        String str;
        if (c23335B4f.A0D) {
            c23335B4f.A0D = false;
            A03(c23335B4f);
            LithoView lithoView = c23335B4f.A04;
            if (lithoView != null) {
                AbstractC1072652a.A01(lithoView);
                return;
            }
            str = "lithoView";
        } else {
            InterfaceC875145m interfaceC875145m = c23335B4f.A02;
            str = "contentViewManager";
            if (interfaceC875145m != null) {
                if (!interfaceC875145m.Baj()) {
                    return;
                }
                InterfaceC875145m interfaceC875145m2 = c23335B4f.A02;
                if (interfaceC875145m2 != null) {
                    interfaceC875145m2.Coh(__redex_internal_original_name);
                    return;
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A03(C23335B4f c23335B4f) {
        CJL cjl;
        E6N e6n;
        boolean z;
        String str;
        if (c23335B4f.A01 != null) {
            LithoView lithoView = c23335B4f.A04;
            String str2 = "lithoView";
            if (lithoView != null) {
                C24750yX.A0C(lithoView.A0A);
                C22602AoL c22602AoLA01 = C22602AoL.A01(c23335B4f, 36);
                LithoView lithoView2 = c23335B4f.A04;
                if (lithoView2 != null) {
                    FbUserSession fbUserSession = c23335B4f.A01;
                    if (fbUserSession == null) {
                        str2 = "fbUserSession";
                    } else {
                        MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(c23335B4f.A0F);
                        int i = C2TH.A08(c23335B4f.A08) ? 2132019872 : 2132020007;
                        C28076DKv c28076DKv = c23335B4f.A0J;
                        boolean z2 = c23335B4f.A0D;
                        int i2 = c23335B4f.A00;
                        if (c23335B4f.A0B == null || !(!AbstractC18130li.A0Q(r0))) {
                            cjl = (c23335B4f.A09 == null || c23335B4f.A0C) ? CJL.A02 : CJL.A04;
                            String str3 = c23335B4f.A0B;
                            ImmutableList immutableList = c23335B4f.A0A;
                            e6n = c23335B4f.A05;
                            if (e6n != null) {
                                str2 = "defaultChannelImage";
                            } else {
                                C27109Cp0 c27109Cp0 = c23335B4f.A06;
                                if (c27109Cp0 != null) {
                                    ImmutableList immutableList2 = c23335B4f.A0K;
                                    C209289xI c209289xI = (C209289xI) C273418w.A0D(c23335B4f.A0H);
                                    C28261DSh c28261DShA00 = C28261DSh.A00(c23335B4f, 53);
                                    InterfaceC78183kB interfaceC78183kB = c23335B4f.A09;
                                    if (c23335B4f.A0C || ((str = c23335B4f.A0B) != null && (!AbstractC18130li.A0Q(str)))) {
                                        z = true;
                                    } else {
                                        z = false;
                                        if (C27816D5r.A01(c23335B4f.A0A)) {
                                        }
                                    }
                                    C28943DjJ c28943DjJ = new C28943DjJ(c22602AoLA01);
                                    C18P.A1I(fbUserSession, migColorSchemeA0o);
                                    AbstractC93744aC.A1L(c28076DKv, 5, immutableList);
                                    AbstractC22360AkL.A1R(immutableList2, c209289xI);
                                    C24857BmY c24857BmY = new C24857BmY();
                                    c24857BmY.A02 = fbUserSession;
                                    c24857BmY.A09 = migColorSchemeA0o;
                                    c24857BmY.A01 = i;
                                    c24857BmY.A0A = c28261DShA00;
                                    c24857BmY.A03 = c28076DKv;
                                    c24857BmY.A0G = z2;
                                    c24857BmY.A00 = i2;
                                    c24857BmY.A04 = cjl;
                                    c24857BmY.A0E = str3;
                                    c24857BmY.A0D = immutableList;
                                    c24857BmY.A06 = e6n;
                                    c24857BmY.A07 = c27109Cp0;
                                    c24857BmY.A0C = immutableList2;
                                    c24857BmY.A08 = c209289xI;
                                    c24857BmY.A0F = z;
                                    c24857BmY.A05 = c28943DjJ;
                                    c24857BmY.A0B = interfaceC78183kB;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    lithoView2.A10(c24857BmY);
                                    return;
                                }
                                str2 = "channelImagePresets";
                            }
                        } else {
                            ImmutableList immutableList3 = c23335B4f.A0A;
                            C24750yX.A0G(immutableList3, 0);
                            if (C27816D5r.A01(immutableList3)) {
                                cjl = CJL.A03;
                            }
                            String str32 = c23335B4f.A0B;
                            ImmutableList immutableList4 = c23335B4f.A0A;
                            e6n = c23335B4f.A05;
                            if (e6n != null) {
                            }
                        }
                    }
                }
            }
            C24750yX.A0O(str2);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1H() {
        super.A1H();
        A03(this);
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) throws IllegalAccessException, IllegalArgumentException {
        Parcelable.Creator creator;
        this.A01 = C18P.A0L(this);
        Bundle bundleRequireArguments = requireArguments();
        Object obj = ThreadKey.class.getDeclaredField("CREATOR").get(null);
        if (!(obj instanceof Parcelable.Creator) || (creator = (Parcelable.Creator) obj) == null) {
            throw AbstractC22361AkM.A0i(ThreadKey.class);
        }
        Parcelable parcelableA0I = AbstractC22358AkJ.A0I(bundleRequireArguments, creator, ThreadKey.class, "thread_key");
        if (parcelableA0I == null) {
            throw AnonymousClass001.A0O();
        }
        this.A07 = (ThreadKey) parcelableA0I;
        A01(bundle, this);
        E9N e9nA0Z = AbstractC22359AkK.A0Z();
        ThreadKey threadKey = this.A07;
        if (threadKey == null) {
            AbstractC22352AkD.A13();
            throw C0RU.createAndThrow();
        }
        DGL.A00(this, e9nA0Z.AU7(threadKey), new C29971E3m(26, bundle, this), 12);
        this.A00 = bundle != null ? bundle.getInt("selected_tab_index") : 0;
        this.A0D = bundle != null ? bundle.getBoolean("show_custom_picker") : false;
        this.A0C = bundle != null ? bundle.getBoolean("custom_image_removed") : false;
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        ThreadKey threadKey = this.A07;
        if (threadKey != null) {
            return threadKey.A17() ? "community_messenger_channel_image_editing" : "messenger_channel_image_editing";
        }
        AbstractC22352AkD.A13();
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C4AH
    public boolean Bqr() {
        A02(this);
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(685224788);
        this.A04 = AbstractC22360AkL.A0Q(this);
        FrameLayout frameLayoutA0K = AbstractC22358AkJ.A0K(this);
        AbstractC22363AkO.A0z(frameLayoutA0K);
        LithoView lithoView = this.A04;
        if (lithoView == null) {
            AbstractC22352AkD.A12();
            throw C0RU.createAndThrow();
        }
        frameLayoutA0K.addView(lithoView);
        C0DX.A08(1093212171, iA02);
        return frameLayoutA0K;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        bundle.putInt("selected_tab_index", this.A00);
        bundle.putBoolean("show_custom_picker", this.A0D);
        bundle.putString("selected_emoji", this.A0B);
        bundle.putIntArray("selected_gradient_colors", AbstractC12100Xa.A18(this.A0A));
        bundle.putBoolean("custom_image_removed", this.A0C);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        AbstractC1072652a.A01(view);
        this.A02 = AbstractC44921yC.A00(view);
    }
}
