package com.facebook.messaging.integrity.frx.selectmessages;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Layout;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.fullscreendialog.FullScreenDialogFragment;
import com.facebook.messaging.integrity.frx.model.FRXParams;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$style.C01942;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.ArrayList;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22355AkG;
import p000X.AbstractC272018e;
import p000X.AbstractC90674Kz;
import p000X.AnonymousClass001;
import p000X.BZ3;
import p000X.C0DE;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C0X0;
import p000X.C18P;
import p000X.C209109wp;
import p000X.C209189wx;
import p000X.C24750yX;
import p000X.C25470Bx8;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C28231Dh;
import p000X.C31946EwC;
import p000X.C31953EwJ;
import p000X.C32902FeP;
import p000X.C33123FkM;
import p000X.C34122G7y;
import p000X.C34921ew;
import p000X.C35171Gll;
import p000X.C5TE;
import p000X.C93774aF;
import p000X.EDI;
import p000X.F0g;
import p000X.ViewOnClickListenerC34510Gai;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class ReviewSelectedMessagesFragment extends FullScreenDialogFragment {
    public FbUserSession A00;
    public C273418w A01;
    public F0g A02;
    public C209189wx A03;
    public C33123FkM A04;
    public C34122G7y A05;
    public C273418w A06;
    public LithoView A07;
    public final AbstractC90674Kz A08 = new C34921ew(this, "ReviewSelectedMessagesFragment");

    private final MigColorScheme A06() {
        FRXParams fRXParams = (FRXParams) requireArguments().getParcelable("frx_params_key");
        if (fRXParams == null) {
            throw AnonymousClass001.A0O();
        }
        MigColorScheme migColorScheme = fRXParams.A06;
        C24750yX.A0C(migColorScheme);
        return migColorScheme;
    }

    public void A1S() {
        String str;
        LithoView lithoView = this.A07;
        if (lithoView == null) {
            str = "lithoView";
        } else {
            C209189wx c209189wx = this.A03;
            if (c209189wx != null) {
                BZ3 bz3A05 = C25470Bx8.A05(c209189wx.A01.A01);
                bz3A05.A2P(2132032777);
                C25470Bx8 c25470Bx8 = bz3A05.A01;
                c25470Bx8.A04 = false;
                c25470Bx8.A03 = null;
                c25470Bx8.A01 = Layout.Alignment.ALIGN_NORMAL;
                bz3A05.A01.A00 = A06().B7S();
                lithoView.A10(bz3A05.A2N());
                return;
            }
            str = "listComponentManager";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public void A1T(MessagesCollection messagesCollection, ThreadSummary threadSummary, boolean z) {
        String str;
        C24750yX.A0G(messagesCollection, 0);
        LithoView lithoView = this.A07;
        if (lithoView == null) {
            str = "lithoView";
        } else if (this.A04 == null) {
            str = "rowItemCollectionProvider";
        } else {
            FbUserSession fbUserSession = this.A00;
            str = "fbUserSession";
            if (fbUserSession != null) {
                C209109wp c209109wp = new C209109wp(requireContext(), fbUserSession, messagesCollection, threadSummary);
                C273418w c273418w = this.A01;
                if (c273418w == null) {
                    str = "threadCapabilityFactory";
                } else {
                    C5TE c5te = (C5TE) C273418w.A0D(c273418w);
                    Context contextRequireContext = requireContext();
                    FbUserSession fbUserSession2 = this.A00;
                    if (fbUserSession2 != null) {
                        Capabilities capabilitiesA02 = c5te.A02(contextRequireContext, fbUserSession2, threadSummary, null, null);
                        C209189wx c209189wx = this.A03;
                        if (c209189wx == null) {
                            str = "listComponentManager";
                        } else {
                            MigColorScheme migColorSchemeA06 = A06();
                            FbUserSession fbUserSession3 = this.A00;
                            if (fbUserSession3 != null) {
                                ViewOnClickListenerC34510Gai viewOnClickListenerC34510GaiA00 = ViewOnClickListenerC34510Gai.A00(this, 51);
                                ViewOnClickListenerC34510Gai viewOnClickListenerC34510GaiA002 = ViewOnClickListenerC34510Gai.A00(this, 52);
                                C0X0 parentFragmentManager = getParentFragmentManager();
                                C0X0 c0x0A0C = AbstractC22355AkG.A0C(this);
                                C31946EwC c31946EwC = new C31946EwC();
                                c31946EwC.A05 = c209189wx;
                                c31946EwC.A06 = c209109wp;
                                c31946EwC.A01 = viewOnClickListenerC34510GaiA002;
                                c31946EwC.A00 = viewOnClickListenerC34510GaiA00;
                                c31946EwC.A08 = migColorSchemeA06;
                                c31946EwC.A0A = z;
                                c31946EwC.A07 = threadSummary;
                                c31946EwC.A04 = fbUserSession3;
                                c31946EwC.A09 = capabilitiesA02;
                                c31946EwC.A03 = parentFragmentManager;
                                c31946EwC.A02 = c0x0A0C;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                lithoView.A10(c31946EwC);
                                return;
                            }
                        }
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        String str;
        C24750yX.A0G(dialogInterface, 0);
        F0g f0g = this.A02;
        if (f0g == null) {
            str = "presenter";
        } else {
            FbUserSession fbUserSession = this.A00;
            if (fbUserSession != null) {
                f0g.A06(fbUserSession);
                return;
            }
            str = "fbUserSession";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.messaging.fullscreendialog.FullScreenDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(-477771460);
        super.onCreate(bundle);
        Context contextRequireContext = requireContext();
        ContextThemeWrapper contextThemeWrapperA06 = C0DE.A06(contextRequireContext, R.attr._name_removed__res_0x7f040d7f, C01942._name_removed__res_0x7f1f036b);
        this.A00 = C18P.A0L(this);
        this.A02 = (F0g) AbstractC272018e.A07(contextRequireContext, 100168);
        this.A06 = C273318u.A00(49152);
        this.A04 = (C33123FkM) AbstractC272018e.A05(100173);
        this.A01 = C273318u.A00(67367);
        F0g f0g = this.A02;
        String str = "presenter";
        if (f0g != null) {
            ((EDI) f0g).A00 = this;
            f0g.A04 = this.A05;
            AbstractC272018e.A05(100172);
            AbstractC90674Kz abstractC90674Kz = this.A08;
            FbUserSession fbUserSession = this.A00;
            if (fbUserSession != null) {
                C209189wx c209189wx = new C209189wx(contextRequireContext, fbUserSession, abstractC90674Kz, false);
                this.A03 = c209189wx;
                c209189wx.A00(contextThemeWrapperA06, AbstractC22355AkG.A0C(this));
                C0DX.A08(-1579666233, iA02);
                return;
            }
            str = "fbUserSession";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004d  */
    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        String str;
        LithoView lithoView;
        Window window;
        int iA02 = C0DX.A02(1848704092);
        C209189wx c209189wx = this.A03;
        if (c209189wx == null) {
            str = "listComponentManager";
        } else {
            LithoView lithoViewA04 = c209189wx.A01.A04(new C31953EwJ());
            this.A07 = lithoViewA04;
            str = "lithoView";
            C18P.A11(lithoViewA04, A06());
            Dialog dialog = this.mDialog;
            if (dialog == null || (window = dialog.getWindow()) == null) {
                lithoView = this.A07;
                if (lithoView != null) {
                    C0DX.A08(1592828904, iA02);
                    return lithoView;
                }
            } else {
                C273418w c273418w = this.A06;
                if (c273418w == null) {
                    str = "systemBarUiHelper";
                } else {
                    ((C93774aF) C273418w.A0D(c273418w)).A02(window, A06());
                    lithoView = this.A07;
                    if (lithoView != null) {
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(2046995425);
        super.onDestroy();
        F0g f0g = this.A02;
        if (f0g == null) {
            AbstractC165607oQ.A1C();
            throw C0RU.createAndThrow();
        }
        f0g.A05();
        C0DX.A08(-1350710331, iA02);
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        F0g f0g = this.A02;
        if (f0g == null) {
            AbstractC165607oQ.A1C();
            throw C0RU.createAndThrow();
        }
        C32902FeP c32902FeP = (C32902FeP) C28231Dh.A01(requireContext(), 100169);
        String str = c32902FeP.A03;
        if (str != null) {
            bundle.putString("arg_first_message_id", str);
        }
        int i = c32902FeP.A00;
        if (i > 0) {
            bundle.putInt("arg_message_count", i);
        }
        FRXParams fRXParams = f0g.A02;
        ArrayList<String> arrayList = f0g.A08;
        String str2 = f0g.A07;
        bundle.putParcelable("frx_params_key", fRXParams);
        bundle.putStringArrayList("selected_message_ids_params_key", arrayList);
        bundle.putString("prompt_token_id_key", str2);
    }

    @Override // com.facebook.messaging.fullscreendialog.FullScreenDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String str;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        F0g f0g = this.A02;
        if (f0g == null) {
            str = "presenter";
        } else {
            if (bundle == null) {
                bundle = requireArguments();
            }
            if (this.A00 != null) {
                Context contextRequireContext = requireContext();
                if (((EDI) f0g).A00 != null) {
                    f0g.A02 = (FRXParams) bundle.getParcelable("frx_params_key");
                    f0g.A08 = bundle.getStringArrayList("selected_message_ids_params_key");
                    f0g.A07 = bundle.getString("prompt_token_id_key");
                    FRXParams fRXParams = f0g.A02;
                    if (fRXParams == null || f0g.A08 == null) {
                        AbstractC22352AkD.A1Q(f0g.A04());
                        return;
                    }
                    ThreadKey threadKey = fRXParams.A04;
                    ThreadSummary threadSummary = fRXParams.A05;
                    f0g.A05 = threadSummary;
                    UserKey userKey = fRXParams.A08;
                    f0g.A06 = userKey != null ? userKey.f3830id : null;
                    if (threadKey == null || threadSummary == null) {
                        ((ReviewSelectedMessagesFragment) f0g.A04()).A1S();
                        return;
                    }
                    C32902FeP c32902FeP = (C32902FeP) C28231Dh.A01(contextRequireContext, 100169);
                    String string = bundle.getString("arg_first_message_id", null);
                    if (string != null) {
                        c32902FeP.A03 = string;
                    }
                    int i = bundle.getInt("arg_message_count", 0);
                    if (i > 0) {
                        c32902FeP.A00 = i;
                    }
                    c32902FeP.A00(new C35171Gll(f0g, threadKey, threadSummary), threadKey);
                    return;
                }
                return;
            }
            str = "fbUserSession";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
