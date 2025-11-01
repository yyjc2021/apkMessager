package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.io.Serializable;
import java.util.Collection;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class B4Y extends C62082rd {
    public static final int A0O = View.generateViewId();
    public static final String __redex_internal_original_name = "NewGroupChatCreationFragment";
    public FbUserSession A00;
    public InterfaceC875145m A01;
    public E6N A02;
    public CJW A03;
    public EnumC34121dP A04;
    public ImmutableList A05;
    public String A06;
    public String A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public LithoView A0F;
    public final C273418w A0I = C273518x.A00(100340);
    public final C273418w A0H = AbstractC22354AkF.A0I();
    public final C273418w A0G = C273518x.A00(68618);
    public final C273418w A0J = C273518x.A00(68129);
    public final C273418w A0K = AbstractC165607oQ.A0K();
    public final InterfaceC30118E9e A0L = new C35244God(this, 4);
    public final C26974Cmc A0N = new C26974Cmc(this);
    public final C26973Cmb A0M = new C26973Cmb(this);

    /* JADX WARN: Removed duplicated region for block: B:27:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(B4Y b4y) {
        String str;
        boolean z;
        EnumC34121dP enumC34121dP;
        if (b4y.isAdded()) {
            LithoView lithoView = b4y.A0F;
            if (lithoView == null) {
                str = "lithoView";
            } else {
                C271918d c271918dA0K = AbstractC22364AkP.A0K(b4y);
                FbUserSession fbUserSession = b4y.A00;
                if (fbUserSession == null) {
                    str = "fbUserSession";
                } else {
                    MigColorScheme migColorSchemeA0j = AbstractC22354AkF.A0j(c271918dA0K);
                    InterfaceC30118E9e interfaceC30118E9e = b4y.A0L;
                    C26974Cmc c26974Cmc = b4y.A0N;
                    String str2 = b4y.A07;
                    if (str2 == null) {
                        str = "threadName";
                    } else {
                        String str3 = b4y.A06;
                        ImmutableList immutableList = b4y.A05;
                        if (immutableList == null) {
                            str = "selectedGradientColors";
                        } else {
                            E6N e6n = b4y.A02;
                            if (e6n == null) {
                                str = "defaultChannelImage";
                            } else {
                                boolean z2 = b4y.A0A;
                                boolean z3 = b4y.A0B;
                                boolean z4 = b4y.A0C;
                                boolean z5 = b4y.A08;
                                boolean z6 = b4y.A0D;
                                boolean z7 = b4y.A0E;
                                str = "threadName";
                                if (AbstractC93744aC.A0r(str2).length() <= 0) {
                                    z = false;
                                    enumC34121dP = b4y.A04;
                                    if (enumC34121dP != null) {
                                        str = "navButton";
                                    } else {
                                        CJW cjw = b4y.A03;
                                        if (cjw != null) {
                                            AbstractC93764aE.A0k(2, migColorSchemeA0j, interfaceC30118E9e, c26974Cmc);
                                            C25142Br9 c25142Br9 = new C25142Br9();
                                            c25142Br9.A00 = fbUserSession;
                                            c25142Br9.A05 = migColorSchemeA0j;
                                            c25142Br9.A02 = interfaceC30118E9e;
                                            c25142Br9.A04 = c26974Cmc;
                                            c25142Br9.A09 = str2;
                                            c25142Br9.A08 = str3;
                                            c25142Br9.A07 = immutableList;
                                            c25142Br9.A01 = e6n;
                                            c25142Br9.A0C = z2;
                                            c25142Br9.A0D = z3;
                                            c25142Br9.A0E = z4;
                                            c25142Br9.A0B = z5;
                                            c25142Br9.A0F = true;
                                            c25142Br9.A0G = z6;
                                            c25142Br9.A0H = z7;
                                            c25142Br9.A0A = z;
                                            c25142Br9.A06 = enumC34121dP;
                                            c25142Br9.A03 = cjw;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            lithoView.A10(c25142Br9);
                                            return;
                                        }
                                        str = "entryPoint";
                                    }
                                } else {
                                    String str4 = b4y.A07;
                                    if (str4 != null) {
                                        z = true;
                                        if (str4.length() > 30) {
                                        }
                                        enumC34121dP = b4y.A04;
                                        if (enumC34121dP != null) {
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x008f  */
    @Override // p000X.C62082rd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1S(Bundle bundle) {
        EnumC34121dP enumC34121dP;
        String string;
        ImmutableList immutableListA0c;
        this.A00 = C18P.A0L(this);
        this.A08 = requireArguments().getBoolean("for_public_broadcast_chat");
        Bundle bundle2 = this.mArguments;
        Serializable serializable = bundle2 != null ? bundle2.getSerializable("arg_entrypoint") : null;
        if (serializable == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A03 = (CJW) serializable;
        Bundle bundle3 = this.mArguments;
        Serializable serializable2 = bundle3 != null ? bundle3.getSerializable("arg_navbutton") : null;
        if (!(serializable2 instanceof EnumC34121dP) || (enumC34121dP = (EnumC34121dP) serializable2) == null) {
            enumC34121dP = EnumC34121dP.A02;
        }
        this.A04 = enumC34121dP;
        this.A09 = bundle != null ? bundle.getBoolean("broadcast_channel_nux_impression_logged") : this.A09;
        if (bundle == null || (string = bundle.getString("arg_thread_name")) == null) {
            string = "";
        }
        this.A07 = string;
        this.A0A = bundle != null ? bundle.getBoolean("arg_is_admin_approval_enabled") : C18N.A1X(C273418w.A08(this.A0G), 36318990780283677L);
        this.A0B = bundle != null ? bundle.getBoolean("arg_is_featured_unit_enabled") : this.A0D;
        this.A0C = bundle != null ? bundle.getBoolean("arg_is_pin_channel_to_inbox_enabled") : this.A0E;
        this.A06 = bundle != null ? bundle.getString("arg_selected_emoji") : null;
        if (bundle == null) {
            immutableListA0c = C18N.A0c();
        } else {
            int[] intArray = bundle.getIntArray("arg_selected_gradient_colors");
            if (intArray == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            immutableListA0c = ImmutableList.copyOf((Collection) AbstractC061004r.A0B(intArray));
            if (immutableListA0c == null) {
            }
        }
        this.A05 = immutableListA0c;
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        E6N e6nA02 = TMW.A00(requireContext(), fbUserSession, this.A08 ? CJM.A04 : CJM.A03, null, false).A02();
        if (e6nA02 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A02 = e6nA02;
    }

    public final void A1X() {
        InterfaceC875145m interfaceC875145m = this.A01;
        String str = "contentViewManager";
        if (interfaceC875145m != null) {
            if (!interfaceC875145m.Baj()) {
                return;
            }
            AbstractC22354AkF.A17(this);
            InterfaceC875145m interfaceC875145m2 = this.A01;
            if (interfaceC875145m2 != null) {
                interfaceC875145m2.Coh("NEW_GROUP_CHAT_CREATION_FRAGMENT");
                if (this.mFragmentManager.A0a("DISCOVERABLE_PUBLIC_BROADCAST_CHAT_CREATION_NUX_FRAGMENT") == null) {
                    return;
                }
                C53222Yx c53222Yx = (C53222Yx) C273418w.A0D(this.A0G);
                if (this.A00 == null) {
                    str = "fbUserSession";
                } else {
                    if (C18N.A1X(C53222Yx.A00(c53222Yx), 36318990786444101L)) {
                        return;
                    }
                    InterfaceC875145m interfaceC875145m3 = this.A01;
                    if (interfaceC875145m3 != null) {
                        interfaceC875145m3.Coh("DISCOVERABLE_PUBLIC_BROADCAST_CHAT_CREATION_NUX_FRAGMENT");
                        return;
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public final void A1Y() {
        InterfaceC875145m interfaceC875145m = this.A01;
        if (interfaceC875145m != null) {
            if (!interfaceC875145m.Baj()) {
                return;
            }
            String str = this.A08 ? "DISCOVERABLE_PUBLIC_BROADCAST_CHAT_CREATION_NUX_FRAGMENT" : "DISCOVERABLE_PUBLIC_CHAT_CREATION_NUX_FRAGMENT";
            InterfaceC875145m interfaceC875145m2 = this.A01;
            if (interfaceC875145m2 != null) {
                interfaceC875145m2.Coh(str);
                return;
            }
        }
        C24750yX.A0O("contentViewManager");
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1263463875);
        Context contextRequireContext = requireContext();
        this.A0F = AbstractC22356AkH.A0N(contextRequireContext);
        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(contextRequireContext);
        LithoView lithoView = this.A0F;
        if (lithoView != null) {
            AbstractC22354AkF.A1L(new AnonymousClass209(c41681s6A0L), lithoView);
            FrameLayout frameLayoutA08 = AbstractC22352AkD.A08(contextRequireContext);
            frameLayoutA08.setId(A0O);
            frameLayoutA08.setClickable(true);
            LithoView lithoView2 = this.A0F;
            if (lithoView2 != null) {
                frameLayoutA08.addView(lithoView2);
                C0DX.A08(-202934177, iA02);
                return frameLayoutA08;
            }
        }
        C24750yX.A0O("lithoView");
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-1292302855);
        super.onResume();
        A01(this);
        C0DX.A08(-1506382805, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        String str;
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        String str2 = this.A07;
        if (str2 == null) {
            str = "threadName";
        } else {
            bundle.putString("arg_thread_name", str2);
            bundle.putBoolean("arg_is_admin_approval_enabled", this.A0A);
            bundle.putBoolean("arg_is_featured_unit_enabled", this.A0B);
            bundle.putBoolean("arg_is_pin_channel_to_inbox_enabled", this.A0C);
            bundle.putString("arg_selected_emoji", this.A06);
            ImmutableList immutableList = this.A05;
            if (immutableList != null) {
                bundle.putIntArray("arg_selected_gradient_colors", AbstractC12100Xa.A18(immutableList));
                bundle.putBoolean("broadcast_channel_nux_impression_logged", this.A09);
                return;
            }
            str = "selectedGradientColors";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) {
        String str;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A01 = AbstractC44921yC.A00(view);
        this.mFragmentManager.A1M(new DG6(this, 13), getViewLifecycleOwner(), "emoji_selection_request_key");
        A01(this);
        if (!this.A09) {
            if (this.A08) {
                C273418w.A0G(this.A0H);
                CJW cjw = this.A03;
                if (cjw == null) {
                    str = "entryPoint";
                } else {
                    int iOrdinal = cjw.ordinal();
                    C22369AkV.A03(iOrdinal != 1 ? iOrdinal != 2 ? CO7.A0a : CO7.A0G : CO7.A03, null, 7, 2, 7, C118315hS.A00(cjw));
                }
            } else {
                C273418w.A0G(this.A0I);
                FbUserSession fbUserSession = this.A00;
                if (fbUserSession != null) {
                    C30185ECc.A04(fbUserSession, null, 11, 41, 2);
                }
                str = "fbUserSession";
            }
            this.A09 = true;
            if (this.A08) {
            }
        } else if (this.A08) {
            FbUserSession fbUserSession2 = this.A00;
            if (fbUserSession2 != null) {
                new C113215Ss((C4GJ) C1C7.A05(fbUserSession2, 16585)).A00().addResultCallback(C273418w.A0E(this.A0K), new C22388Ako((Function1) C22404Al4.A0B(this, 19), 109));
                if (this.A08) {
                }
            }
            str = "fbUserSession";
        } else {
            if (this.A08) {
                return;
            }
            FbUserSession fbUserSession3 = this.A00;
            if (fbUserSession3 != null) {
                C22388Ako.A04(((C140346hS) C1C7.A05(fbUserSession3, 66924)).A00(), this, MinidumpReader.MODULE_FULL_SIZE);
                return;
            }
            str = "fbUserSession";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
