package com.facebook.games.nativetos;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.google.common.util.concurrent.SettableFuture;
import java.util.List;
import p000X.AbstractC07540Bh;
import p000X.AbstractC1519679d;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22364AkP;
import p000X.AbstractC272018e;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C0A7;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0C4;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C133746Pz;
import p000X.C18P;
import p000X.C1C7;
import p000X.C1OB;
import p000X.C23416B7l;
import p000X.C23423B7s;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C27614Cyd;
import p000X.C27791Ba;
import p000X.C27804D5e;
import p000X.C28231Dh;
import p000X.C29009Dkz;
import p000X.C45907LmD;
import p000X.C48215Mw4;
import p000X.C58472je;
import p000X.C5L7;
import p000X.C62082rd;
import p000X.C84783ws;
import p000X.C84793wt;
import p000X.CWj;
import p000X.CX9;
import p000X.DFJ;
import p000X.DialogC37896Hzm;
import p000X.E78;
import p000X.E9G;
import p000X.InterfaceC09350Kg;
import p000X.MJ1;
import p000X.ViewOnClickListenerC27914DEn;
import p000X.ViewOnClickListenerC27916DEp;

/* loaded from: classes6.dex */
public final class GamingLoginNativeToSFragment extends C62082rd {
    public View A00;
    public View A01;
    public TextView A02;
    public TextView A03;
    public TextView A04;
    public TextView A05;
    public MJ1 A06;
    public FbUserSession A07;
    public C27614Cyd A08;
    public E9G A09;
    public CWj A0A;
    public E78 A0B;
    public CX9 A0C;
    public LithoView A0D;
    public C48215Mw4 A0E;
    public C27804D5e A0F;
    public C133746Pz A0G;
    public boolean A0H;
    public View A0I;
    public DialogC37896Hzm A0J;
    public final C273418w A0L = AbstractC22354AkF.A09();
    public final C273418w A0K = AbstractC165607oQ.A0O();

    /* JADX WARN: Removed duplicated region for block: B:40:0x00df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A01(GamingLoginNativeToSFragment gamingLoginNativeToSFragment, InterfaceC09350Kg interfaceC09350Kg) {
        C29009Dkz c29009DkzA01;
        C45907LmD c45907LmD;
        C23416B7l c23416B7lA0w;
        if (C29009Dkz.A03(19, interfaceC09350Kg)) {
            c29009DkzA01 = (C29009Dkz) interfaceC09350Kg;
            int i = c29009DkzA01.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29009DkzA01.A00 = i - Integer.MIN_VALUE;
            } else {
                c29009DkzA01 = C29009Dkz.A01(gamingLoginNativeToSFragment, interfaceC09350Kg, 19);
            }
        }
        Object objA00 = c29009DkzA01.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29009DkzA01.A00;
        if (i2 == 0) {
            C58472je c58472jeA0G = AbstractC22364AkP.A0G(objA00);
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            C58472je c58472jeA0H = AbstractC22352AkD.A0H(32);
            C27614Cyd c27614Cyd = gamingLoginNativeToSFragment.A08;
            String str = "gamingLoginNativeToSContextController";
            if (c27614Cyd != null) {
                List list = c27614Cyd.A08;
                if (list != null) {
                    c58472jeA0H.A0B("requested_permissions", list);
                    C27614Cyd c27614Cyd2 = gamingLoginNativeToSFragment.A08;
                    if (c27614Cyd2 != null) {
                        c58472jeA0H.A0B("selected_permissions", c27614Cyd2.A01());
                        C27614Cyd c27614Cyd3 = gamingLoginNativeToSFragment.A08;
                        if (c27614Cyd3 != null) {
                            c58472jeA0H.A0A("selected_privacy_option", c27614Cyd3.A00());
                            C48215Mw4 c48215Mw4 = gamingLoginNativeToSFragment.A0E;
                            c58472jeA0H.A0A("app_id", (c48215Mw4 == null || (c45907LmD = c48215Mw4.A0C) == null || (c23416B7lA0w = c45907LmD.A0w()) == null) ? null : c23416B7lA0w.A0m());
                            c58472jeA0H.A0A("context_type", String.valueOf(gamingLoginNativeToSFragment.A06));
                            graphQlQueryParamSetA0U.A01(c58472jeA0H, "input");
                            graphQlQueryParamSetA0U.A01(c58472jeA0G, "nt_context");
                            C84783ws c84783ws = new C84783ws(C23423B7s.class, null, "GamingLoginNativeToSEditPermissionDialogQuery", null, "fbandroid", null, 1720609337, 0, 3364051615L, 3364051615L, false, true);
                            AbstractC22364AkP.A0y(graphQlQueryParamSetA0U, c84783ws);
                            C84793wt c84793wtA07 = AbstractC22354AkF.A07(c84783ws);
                            FbUserSession fbUserSession = gamingLoginNativeToSFragment.A07;
                            if (fbUserSession == null) {
                                str = "fbUserSession";
                            } else {
                                SettableFuture settableFutureA06 = ((C1OB) C1C7.A02(null, fbUserSession, 16586)).A06(c84793wtA07);
                                c29009DkzA01.A00 = 1;
                                objA00 = C5L7.A00(settableFutureA06, c29009DkzA01);
                                if (objA00 == c0ay) {
                                    return c0ay;
                                }
                            }
                        }
                    }
                } else {
                    str = "requestedPermissions";
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
        if (i2 != 1) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(objA00);
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) objA00;
        if (abstractC1519679d != null) {
            return abstractC1519679d.A03;
        }
        return null;
    }

    public static final void A02(Context context, GamingLoginNativeToSFragment gamingLoginNativeToSFragment) {
        A04(gamingLoginNativeToSFragment);
        DialogC37896Hzm dialogC37896Hzm = new DialogC37896Hzm(context);
        gamingLoginNativeToSFragment.A0J = dialogC37896Hzm;
        dialogC37896Hzm.setCancelable(false);
        DialogC37896Hzm dialogC37896Hzm2 = gamingLoginNativeToSFragment.A0J;
        if (dialogC37896Hzm2 != null) {
            dialogC37896Hzm2.A05(true);
        }
        DialogC37896Hzm dialogC37896Hzm3 = gamingLoginNativeToSFragment.A0J;
        if (dialogC37896Hzm3 != null) {
            dialogC37896Hzm3.A04(AbstractC93744aC.A05(gamingLoginNativeToSFragment).getText(2132023201));
        }
        DialogC37896Hzm dialogC37896Hzm4 = gamingLoginNativeToSFragment.A0J;
        if (dialogC37896Hzm4 != null) {
            dialogC37896Hzm4.show();
        }
    }

    public static final void A03(GamingLoginNativeToSFragment gamingLoginNativeToSFragment) {
        View view = gamingLoginNativeToSFragment.A0I;
        if (view == null) {
            C24750yX.A0O("nativeToSView");
            throw C0RU.createAndThrow();
        }
        view.setVisibility(8);
        try {
            C0A7 c0a7A0H = AbstractC22353AkE.A0H(gamingLoginNativeToSFragment);
            c0a7A0H.A0L(gamingLoginNativeToSFragment);
            c0a7A0H.A07();
        } catch (NullPointerException e) {
            C273418w.A06(gamingLoginNativeToSFragment.A0K).softReport("fb_gaming_login_native_tos_screen", "GamingLoginNativeToSFragment is already destroyed", e);
        }
    }

    public static final void A04(GamingLoginNativeToSFragment gamingLoginNativeToSFragment) {
        try {
            DialogC37896Hzm dialogC37896Hzm = gamingLoginNativeToSFragment.A0J;
            if (dialogC37896Hzm != null) {
                dialogC37896Hzm.dismiss();
            }
            gamingLoginNativeToSFragment.A0J = null;
        } catch (IllegalArgumentException e) {
            C273418w.A06(gamingLoginNativeToSFragment.A0K).softReport("fb_gaming_login_native_tos_screen", "QuicksilverStartScreenOverlayActivity is already destroyed, no need to dismiss Progress dialog here", e);
        }
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A07 = C18P.A0L(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1641916646);
        C24750yX.A0G(layoutInflater, 0);
        View viewA0F = AbstractC22353AkE.A0F(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e0263, false);
        C0DX.A08(-952502694, iA02);
        return viewA0F;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00e0 A[Catch: Exception -> 0x01a9, NullPointerException -> 0x01b6, IllegalStateException -> 0x01bd, TryCatch #2 {IllegalStateException -> 0x01bd, NullPointerException -> 0x01b6, Exception -> 0x01a9, blocks: (B:9:0x0094, B:11:0x0099, B:81:0x01a8, B:12:0x00a0, B:14:0x00a4, B:16:0x00a8, B:18:0x00b3, B:20:0x00b9, B:22:0x00bf, B:24:0x00c6, B:26:0x00d1, B:28:0x00dd, B:77:0x0197, B:29:0x00e0, B:31:0x00e4, B:32:0x00eb, B:34:0x00ef, B:35:0x00f1, B:37:0x00f8, B:39:0x0101, B:41:0x0105, B:43:0x0109, B:44:0x0110, B:46:0x0117, B:48:0x011f, B:50:0x0123, B:51:0x0129, B:53:0x012d, B:55:0x0136, B:57:0x0141, B:58:0x0147, B:60:0x0154, B:62:0x0158, B:64:0x015e, B:67:0x0166, B:69:0x016c, B:71:0x0178, B:72:0x017e, B:80:0x01a4, B:74:0x0187, B:75:0x018c, B:76:0x0191, B:79:0x019f), top: B:98:0x0094 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00e4 A[Catch: Exception -> 0x01a9, NullPointerException -> 0x01b6, IllegalStateException -> 0x01bd, TryCatch #2 {IllegalStateException -> 0x01bd, NullPointerException -> 0x01b6, Exception -> 0x01a9, blocks: (B:9:0x0094, B:11:0x0099, B:81:0x01a8, B:12:0x00a0, B:14:0x00a4, B:16:0x00a8, B:18:0x00b3, B:20:0x00b9, B:22:0x00bf, B:24:0x00c6, B:26:0x00d1, B:28:0x00dd, B:77:0x0197, B:29:0x00e0, B:31:0x00e4, B:32:0x00eb, B:34:0x00ef, B:35:0x00f1, B:37:0x00f8, B:39:0x0101, B:41:0x0105, B:43:0x0109, B:44:0x0110, B:46:0x0117, B:48:0x011f, B:50:0x0123, B:51:0x0129, B:53:0x012d, B:55:0x0136, B:57:0x0141, B:58:0x0147, B:60:0x0154, B:62:0x0158, B:64:0x015e, B:67:0x0166, B:69:0x016c, B:71:0x0178, B:72:0x017e, B:80:0x01a4, B:74:0x0187, B:75:0x018c, B:76:0x0191, B:79:0x019f), top: B:98:0x0094 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00eb A[Catch: Exception -> 0x01a9, NullPointerException -> 0x01b6, IllegalStateException -> 0x01bd, TryCatch #2 {IllegalStateException -> 0x01bd, NullPointerException -> 0x01b6, Exception -> 0x01a9, blocks: (B:9:0x0094, B:11:0x0099, B:81:0x01a8, B:12:0x00a0, B:14:0x00a4, B:16:0x00a8, B:18:0x00b3, B:20:0x00b9, B:22:0x00bf, B:24:0x00c6, B:26:0x00d1, B:28:0x00dd, B:77:0x0197, B:29:0x00e0, B:31:0x00e4, B:32:0x00eb, B:34:0x00ef, B:35:0x00f1, B:37:0x00f8, B:39:0x0101, B:41:0x0105, B:43:0x0109, B:44:0x0110, B:46:0x0117, B:48:0x011f, B:50:0x0123, B:51:0x0129, B:53:0x012d, B:55:0x0136, B:57:0x0141, B:58:0x0147, B:60:0x0154, B:62:0x0158, B:64:0x015e, B:67:0x0166, B:69:0x016c, B:71:0x0178, B:72:0x017e, B:80:0x01a4, B:74:0x0187, B:75:0x018c, B:76:0x0191, B:79:0x019f), top: B:98:0x0094 }] */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) {
        String str;
        String str2;
        TextView textView;
        C45907LmD c45907LmD;
        C23416B7l c23416B7lA0w;
        C45907LmD c45907LmD2;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        Context context = getContext();
        if (context == null) {
            throw AnonymousClass001.A0O();
        }
        this.A08 = (C27614Cyd) C28231Dh.A01(context, 82423);
        this.A0A = (CWj) AbstractC272018e.A07(context, 82935);
        this.A0C = (CX9) C28231Dh.A01(context, 82936);
        this.A0F = new C27804D5e(view);
        this.A05 = (TextView) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b0cc0);
        this.A02 = (TextView) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b0cb6);
        this.A00 = AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b0cb7);
        this.A04 = (TextView) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b0cbe);
        this.A01 = AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b0cb8);
        this.A03 = (TextView) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b0cc0);
        this.A0D = (LithoView) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b0f43);
        this.A0I = view;
        C27614Cyd c27614Cyd = this.A08;
        if (c27614Cyd == null) {
            C24750yX.A0O("gamingLoginNativeToSContextController");
            throw C0RU.createAndThrow();
        }
        c27614Cyd.A07 = AbstractC93734aB.A1C(this);
        try {
            C27804D5e c27804D5e = this.A0F;
            String strA0m = null;
            if (c27804D5e == null) {
                C24750yX.A0O("loadingIndicatorViewHolder");
            } else {
                C48215Mw4 c48215Mw4 = this.A0E;
                if (c48215Mw4 == null || (str2 = c48215Mw4.A0i) == null) {
                    throw AnonymousClass001.A0O();
                }
                c27804D5e.A03(C0C4.A04(str2));
                C48215Mw4 c48215Mw42 = this.A0E;
                if (c48215Mw42 != null) {
                    String str3 = c48215Mw42.A0c;
                    String str4 = c48215Mw42.A0d;
                    if (str4 != null) {
                        TextView textView2 = this.A02;
                        String str5 = "developerPrivacyTextView";
                        if (textView2 != null) {
                            textView2.setText(str3);
                            TextView textView3 = this.A02;
                            if (textView3 != null) {
                                textView3.setTextSize(18.0f);
                                View view2 = this.A00;
                                str5 = "developerPrivacyLinkView";
                                if (view2 != null) {
                                    view2.setOnClickListener(new ViewOnClickListenerC27914DEn(str4, this, 0));
                                    View view3 = this.A00;
                                    if (view3 != null) {
                                        view3.setContentDescription(str3);
                                        textView = this.A05;
                                        if (textView != null) {
                                            C24750yX.A0O("privacyTextView");
                                        } else {
                                            C48215Mw4 c48215Mw43 = this.A0E;
                                            textView.setText(c48215Mw43 != null ? c48215Mw43.A0l : null);
                                            TextView textView4 = this.A04;
                                            if (textView4 == null) {
                                                C24750yX.A0O("playButton");
                                            } else {
                                                C48215Mw4 c48215Mw44 = this.A0E;
                                                textView4.setText((c48215Mw44 == null || (c45907LmD2 = c48215Mw44.A0C) == null) ? null : c45907LmD2.A0t(-665663753));
                                                TextView textView5 = this.A03;
                                                if (textView5 == null) {
                                                    C24750yX.A0O("permissionDescriptionView");
                                                } else {
                                                    C27614Cyd c27614Cyd2 = this.A08;
                                                    if (c27614Cyd2 == null) {
                                                        C24750yX.A0O("gamingLoginNativeToSContextController");
                                                    } else {
                                                        CharSequence charSequence = c27614Cyd2.A02;
                                                        if (charSequence != null) {
                                                            textView5.setText(charSequence);
                                                            Context context2 = getContext();
                                                            if (context2 == null) {
                                                                throw AnonymousClass001.A0O();
                                                            }
                                                            C273418w c273418wA00 = C27791Ba.A00(context2, 49494);
                                                            View view4 = this.A01;
                                                            if (view4 == null) {
                                                                C24750yX.A0O("editPermissionButton");
                                                            } else {
                                                                view4.setOnClickListener(DFJ.A01(context2, c273418wA00, this, 9));
                                                                C48215Mw4 c48215Mw45 = this.A0E;
                                                                if (c48215Mw45 != null && (c45907LmD = c48215Mw45.A0C) != null && (c23416B7lA0w = c45907LmD.A0w()) != null) {
                                                                    strA0m = c23416B7lA0w.A0m();
                                                                }
                                                                if (strA0m == null) {
                                                                    throw AnonymousClass001.A0P("Required value was null.");
                                                                }
                                                                Context context3 = getContext();
                                                                if (context3 == null) {
                                                                    throw AnonymousClass001.A0P("Required value was null.");
                                                                }
                                                                this.A0G = (C133746Pz) C28231Dh.A01(context3, 49494);
                                                                TextView textView6 = this.A04;
                                                                if (textView6 != null) {
                                                                    textView6.setOnClickListener(new ViewOnClickListenerC27916DEp(context3, this, strA0m, 0));
                                                                    return;
                                                                }
                                                                C24750yX.A0O("playButton");
                                                            }
                                                        } else {
                                                            C24750yX.A0O("permissionDescription");
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        C24750yX.A0O(str5);
                    } else {
                        textView = this.A05;
                        if (textView != null) {
                        }
                    }
                }
            }
        } catch (IllegalStateException e) {
            e = e;
            if (getActivity() != null) {
                AbstractC22353AkE.A1B(this);
            }
            str = "GamingLoginNativeToSFragment has null iconUri: gameInformation?.iconUri";
            C273418w.A06(this.A0K).softReport("fb_gaming_login_native_tos_screen", str, e);
        } catch (NullPointerException e2) {
            e = e2;
            str = "GamingLoginNativeToSFragment isn't destroyed properly in previous session which causes NPE";
            A03(this);
            C273418w.A06(this.A0K).softReport("fb_gaming_login_native_tos_screen", str, e);
        } catch (Exception e3) {
            e = e3;
            if (getActivity() != null) {
                AbstractC22353AkE.A1B(this);
            }
            str = "GamingLoginNativeToSFragment isn't initialized properly due to unknown issue";
            C273418w.A06(this.A0K).softReport("fb_gaming_login_native_tos_screen", str, e);
        }
    }
}
