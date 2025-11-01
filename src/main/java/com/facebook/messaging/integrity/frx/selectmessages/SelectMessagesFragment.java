package com.facebook.messaging.integrity.frx.selectmessages;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.fullscreendialog.FullScreenDialogFragment;
import com.facebook.messaging.integrity.frx.model.FRXParams;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$style.C01942;
import com.facebook.user.model.UserKey;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22355AkG;
import p000X.AbstractC26613Cgd;
import p000X.AbstractC272018e;
import p000X.AbstractC90674Kz;
import p000X.AnonymousClass001;
import p000X.C03T;
import p000X.C0DE;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C209189wx;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C28231Dh;
import p000X.C31953EwJ;
import p000X.C32902FeP;
import p000X.C33782Fvd;
import p000X.C34122G7y;
import p000X.C34921ew;
import p000X.C35172Glm;
import p000X.C93774aF;
import p000X.EDI;
import p000X.F0h;
import p000X.G0K;

/* loaded from: classes7.dex */
public final class SelectMessagesFragment extends FullScreenDialogFragment {
    public static final String[] A0A = {"key_is_banner_visible", "key_last_visible_item_position"};
    public FbUserSession A00;
    public C273418w A01;
    public LithoView A02;
    public F0h A03;
    public C209189wx A04;
    public C34122G7y A05;
    public G0K A06;
    public C273418w A07;
    public final AbstractC90674Kz A09 = new C34921ew(this, "SelectMessagesFragment");
    public final C33782Fvd A08 = new C33782Fvd(this);

    public static final MigColorScheme A06(SelectMessagesFragment selectMessagesFragment) {
        FRXParams fRXParams = (FRXParams) selectMessagesFragment.requireArguments().getParcelable("frx_params_key");
        if (fRXParams == null) {
            throw AnonymousClass001.A0O();
        }
        MigColorScheme migColorScheme = fRXParams.A06;
        C24750yX.A0C(migColorScheme);
        return migColorScheme;
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        String str;
        C24750yX.A0G(dialogInterface, 0);
        F0h f0h = this.A03;
        if (f0h == null) {
            str = "presenter";
        } else {
            FbUserSession fbUserSession = this.A00;
            if (fbUserSession != null) {
                f0h.A06(fbUserSession);
                return;
            }
            str = "fbUserSession";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.messaging.fullscreendialog.FullScreenDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(2036448133);
        super.onCreate(bundle);
        Context contextRequireContext = requireContext();
        ContextThemeWrapper contextThemeWrapperA06 = C0DE.A06(contextRequireContext, R.attr._name_removed__res_0x7f040d7f, C01942._name_removed__res_0x7f1f036b);
        this.A00 = C18P.A0L(this);
        this.A03 = (F0h) AbstractC272018e.A07(contextRequireContext, 100170);
        this.A07 = C273318u.A00(49152);
        G0K g0k = (G0K) AbstractC272018e.A05(100136);
        this.A06 = g0k;
        this.A01 = C273318u.A00(67367);
        F0h f0h = this.A03;
        String str = "presenter";
        if (f0h != null) {
            ((EDI) f0h).A00 = this;
            f0h.A05 = this.A05;
            if (g0k == null) {
                str = "stateStore";
            } else {
                String[] strArr = A0A;
                C24750yX.A0G(strArr, 1);
                if (bundle != null) {
                    g0k.A01.set(true);
                    int i = 0;
                    do {
                        String str2 = strArr[i];
                        g0k.A00.put(str2, bundle.get(str2));
                        i++;
                    } while (i < 2);
                }
                AbstractC272018e.A05(100172);
                AbstractC90674Kz abstractC90674Kz = this.A09;
                FbUserSession fbUserSession = this.A00;
                if (fbUserSession != null) {
                    C209189wx c209189wx = new C209189wx(contextRequireContext, fbUserSession, abstractC90674Kz, true);
                    this.A04 = c209189wx;
                    c209189wx.A00(contextThemeWrapperA06, AbstractC22355AkG.A0C(this));
                    C0DX.A08(-1263178435, iA02);
                    return;
                }
                str = "fbUserSession";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x004d  */
    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        String str;
        LithoView lithoView;
        Window window;
        int iA02 = C0DX.A02(-758687031);
        C209189wx c209189wx = this.A04;
        if (c209189wx == null) {
            str = "listComponentManager";
        } else {
            LithoView lithoViewA04 = c209189wx.A01.A04(new C31953EwJ());
            this.A02 = lithoViewA04;
            str = "lithoView";
            C18P.A11(lithoViewA04, A06(this));
            Dialog dialog = this.mDialog;
            if (dialog == null || (window = dialog.getWindow()) == null) {
                lithoView = this.A02;
                if (lithoView != null) {
                    C0DX.A08(-1295657920, iA02);
                    return lithoView;
                }
            } else {
                C273418w c273418w = this.A07;
                if (c273418w == null) {
                    str = "systemBarUiHelper";
                } else {
                    ((C93774aF) C273418w.A0D(c273418w)).A02(window, A06(this));
                    lithoView = this.A02;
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
        int iA02 = C0DX.A02(-256372520);
        super.onDestroy();
        F0h f0h = this.A03;
        if (f0h == null) {
            AbstractC165607oQ.A1C();
            throw C0RU.createAndThrow();
        }
        f0h.A05();
        C0DX.A08(1783137608, iA02);
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        String str;
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        F0h f0h = this.A03;
        if (f0h == null) {
            str = "presenter";
        } else {
            C32902FeP c32902FeP = (C32902FeP) C28231Dh.A01(requireContext(), 100169);
            String str2 = c32902FeP.A03;
            if (str2 != null) {
                bundle.putString("arg_first_message_id", str2);
            }
            int i = c32902FeP.A00;
            if (i > 0) {
                bundle.putInt("arg_message_count", i);
            }
            bundle.putParcelable("frx_params_key", f0h.A01);
            bundle.putStringArrayList("select_messages_key", AnonymousClass001.A0v(f0h.A09));
            bundle.putString("prompt_token_id_key", f0h.A08);
            G0K g0k = this.A06;
            if (g0k != null) {
                Iterator itA12 = AnonymousClass001.A12(g0k.A00);
                while (itA12.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                    String strA0j = AnonymousClass001.A0j(entryA13);
                    Object value = entryA13.getValue();
                    if (value != null) {
                        if (value instanceof Boolean) {
                            bundle.putBoolean(strA0j, AnonymousClass001.A1U(value));
                        } else if (value instanceof Integer) {
                            bundle.putInt(strA0j, AnonymousClass001.A01(value));
                        } else {
                            if (!(value instanceof String)) {
                                throw C18O.A0S("Trying to save invalid value type (", C03T.A00(value.getClass()), ") in LithoStateStore");
                            }
                            bundle.putString(strA0j, (String) value);
                        }
                    }
                }
                return;
            }
            str = "stateStore";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.messaging.fullscreendialog.FullScreenDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        boolean z;
        ThreadKey threadKey;
        String str;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        F0h f0h = this.A03;
        if (f0h == null) {
            str = "presenter";
        } else {
            FbUserSession fbUserSession = this.A00;
            if (fbUserSession != null) {
                Context contextRequireContext = requireContext();
                if (bundle == null) {
                    bundle = requireArguments();
                    z = true;
                } else {
                    z = false;
                }
                f0h.A01 = (FRXParams) bundle.getParcelable("frx_params_key");
                ArrayList<String> stringArrayList = bundle.getStringArrayList("select_messages_key");
                AbstractC26613Cgd.A00(bundle, stringArrayList, "select_messages_key");
                f0h.A08 = bundle.getString("prompt_token_id_key");
                f0h.A09.addAll(stringArrayList);
                FRXParams fRXParams = f0h.A01;
                if (fRXParams == null) {
                    throw AnonymousClass001.A0O();
                }
                f0h.A06 = fRXParams.A05;
                UserKey userKey = fRXParams.A08;
                f0h.A07 = userKey != null ? userKey.f3830id : null;
                C32902FeP c32902FeP = (C32902FeP) C28231Dh.A01(contextRequireContext, 100169);
                if (z) {
                    c32902FeP.A02 = null;
                    c32902FeP.A00 = 0;
                    c32902FeP.A03 = null;
                    c32902FeP.A01.A04.clear();
                } else {
                    String string = bundle.getString("arg_first_message_id", null);
                    if (string != null) {
                        c32902FeP.A03 = string;
                    }
                    int i = bundle.getInt("arg_message_count", 0);
                    if (i > 0) {
                        c32902FeP.A00 = i;
                    }
                }
                FRXParams fRXParams2 = f0h.A01;
                if (fRXParams2 == null || (threadKey = fRXParams2.A04) == null) {
                    F0h.A00(f0h);
                    return;
                } else {
                    c32902FeP.A00(new C35172Glm(fbUserSession, f0h, 1), threadKey);
                    return;
                }
            }
            str = "fbUserSession";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
