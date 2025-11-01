package com.facebook.messaging.reactions.customreactions.views;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.ViewTreeObserver;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.graphql.enums.EnumHelper;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.reactions.model.ReactionsSet;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.DarkColorScheme;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.reactions.model.Reaction;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import p000X.AbstractC165597oP;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165637oT;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22360AkL;
import p000X.AbstractC272018e;
import p000X.AbstractC48312Ay;
import p000X.AbstractC76793hO;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0CS;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C113245Sz;
import p000X.C165697oZ;
import p000X.C169507w4;
import p000X.C18170lm;
import p000X.C186188pa;
import p000X.C18960nH;
import p000X.C18M;
import p000X.C18N;
import p000X.C18P;
import p000X.C1C7;
import p000X.C201289gp;
import p000X.C209289xI;
import p000X.C24750yX;
import p000X.C26991Cmt;
import p000X.C26992Cmu;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27791Ba;
import p000X.C28464DbF;
import p000X.C43411vV;
import p000X.C475727j;
import p000X.C4MP;
import p000X.C64X;
import p000X.C8VR;
import p000X.C93814aK;
import p000X.CHJ;
import p000X.CJ3;
import p000X.CL1;
import p000X.DFH;
import p000X.DHY;
import p000X.DMA;
import p000X.DME;
import p000X.EAI;
import p000X.ECE;
import p000X.EnumC52332Tp;
import p000X.InterfaceC22346Ak7;
import p000X.LGT;
import p000X.ViewTreeObserverOnGlobalLayoutListenerC27930DFd;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class CustomReactionEditorDialogFragment extends AbstractC48312Ay implements DialogInterface.OnDismissListener {
    public DHY A00;
    public EAI A01;
    public FbUserSession A02;
    public C93814aK A03;
    public C8VR A04;
    public MigColorScheme A05;
    public C201289gp A06;
    public InterfaceC22346Ak7 A07;
    public final C273418w A0D = C273318u.A00(65538);
    public final C273418w A08 = C273318u.A00(593);
    public final C273418w A09 = C273518x.A00(68152);
    public final C273418w A0A = C273318u.A00(69522);
    public final C273418w A0C = C273518x.A00(67301);
    public final C273418w A0B = C27791Ba.A01(this, 131209);

    @Override // p000X.AbstractC48312Ay, p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        Dialog dialogA0y = super.A0y(bundle);
        Window window = dialogA0y.getWindow();
        if (window != null) {
            window.setBackgroundDrawableResource(R.color.transparent);
            window.setLayout(-1, -1);
            MigColorScheme migColorScheme = this.A05;
            if (migColorScheme == null) {
                AbstractC22352AkD.A15();
                throw C0RU.createAndThrow();
            }
            window.setDimAmount(migColorScheme instanceof DarkColorScheme ? 0.85f : 0.8f);
            window.setSoftInputMode(48);
        }
        return dialogA0y;
    }

    /* JADX WARN: Finally extract failed */
    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        IllegalStateException illegalStateExceptionA0P;
        int i;
        int iA02 = C0DX.A02(-2004203699);
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        this.A02 = fbUserSessionA0L;
        String str = "fbUserSession";
        if (fbUserSessionA0L != null) {
            this.A06 = (C201289gp) AbstractC22359AkK.A0y(fbUserSessionA0L, 69490);
            FbUserSession fbUserSession = this.A02;
            if (fbUserSession != null) {
                this.A04 = (C8VR) AbstractC22359AkK.A0y(fbUserSession, 163904);
                FbUserSession fbUserSession2 = this.A02;
                if (fbUserSession2 != null) {
                    this.A07 = (InterfaceC22346Ak7) AbstractC22359AkK.A0y(fbUserSession2, 66588);
                    super.onCreate(bundle);
                    Bundle bundle2 = this.mArguments;
                    if (bundle2 == null || bundle2.isEmpty()) {
                        C18960nH.A0G("custom_reactions_editor", "CustomReactionsEditorDialogFragment was instantiated without required arguments.");
                        A10();
                    } else {
                        MigColorScheme migColorSchemeA0h = (MigColorScheme) bundle2.getParcelable("color_scheme");
                        if (migColorSchemeA0h == null) {
                            Context context = getContext();
                            if (context == null) {
                                illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                                i = -1606494444;
                                C0DX.A08(i, iA02);
                                throw illegalStateExceptionA0P;
                            }
                            migColorSchemeA0h = AbstractC22354AkF.A0h(context, 66203);
                        }
                        this.A05 = migColorSchemeA0h;
                        Message message = (Message) bundle2.getParcelable("message");
                        int i2 = bundle2.getInt("reaction_index");
                        Serializable serializable = bundle2.getSerializable("controller_mode");
                        CJ3 cj3 = serializable instanceof CJ3 ? (CJ3) serializable : null;
                        ReactionsSet reactionsSet = (ReactionsSet) bundle2.getParcelable("selected_emoji");
                        Integer numA0h = bundle2.containsKey("group_size") ? AbstractC22356AkH.A0h(bundle2, "group_size") : null;
                        Capabilities capabilities = (Capabilities) bundle2.getParcelable("capabilities");
                        String strA00 = AbstractC76793hO.A00(76);
                        Boolean boolA0m = bundle2.containsKey(strA00) ? AbstractC22355AkG.A0m(bundle2, strA00) : null;
                        String string = bundle2.getString(ECE.A00(165));
                        if (string == null) {
                            string = C24750yX.A03(EnumC52332Tp.A0E);
                        }
                        EnumC52332Tp enumC52332Tp = (EnumC52332Tp) EnumHelper.A00(string, EnumC52332Tp.A0E);
                        C24750yX.A0C(enumC52332Tp);
                        FbUserSession fbUserSession3 = this.A02;
                        if (fbUserSession3 != null) {
                            C165697oZ c165697oZ = (C165697oZ) C1C7.A02(null, fbUserSession3, 68154);
                            C4MP c4mp = (C4MP) C273418w.A0D(this.A08);
                            Context contextRequireContext = requireContext();
                            if (message == null) {
                                illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                                i = -1307791970;
                            } else if (cj3 != null) {
                                InterfaceC22346Ak7 interfaceC22346Ak7 = this.A07;
                                if (interfaceC22346Ak7 == null) {
                                    str = "messengerReactionsManager";
                                } else {
                                    C8VR c8vr = this.A04;
                                    if (c8vr == null) {
                                        str = "messageReactionsLoggingHelper";
                                    } else {
                                        MigColorScheme migColorScheme = this.A05;
                                        if (migColorScheme == null) {
                                            str = "colorScheme";
                                        } else {
                                            if (reactionsSet == null) {
                                                C18170lm c18170lm = C18170lm.A00;
                                                reactionsSet = new ReactionsSet(c18170lm, c18170lm);
                                            }
                                            C169507w4 c169507w4 = (C169507w4) C273418w.A0D(this.A09);
                                            FbUserSession fbUserSession4 = this.A02;
                                            if (fbUserSession4 != null) {
                                                AbstractC272018e.A0F(c4mp);
                                                try {
                                                    CallerContext callerContext = DHY.A0e;
                                                    C24750yX.A0G(c169507w4, 9);
                                                    DHY dhy = new DHY();
                                                    dhy.A02 = contextRequireContext;
                                                    dhy.A0H = message;
                                                    dhy.A00 = i2;
                                                    dhy.A0I = cj3;
                                                    dhy.A0R = interfaceC22346Ak7;
                                                    dhy.A0N = c8vr;
                                                    dhy.A0P = migColorScheme;
                                                    dhy.A0O = reactionsSet;
                                                    dhy.A0J = c169507w4;
                                                    dhy.A06 = fbUserSession4;
                                                    dhy.A0V = numA0h;
                                                    dhy.A0Q = capabilities;
                                                    dhy.A0U = boolA0m;
                                                    dhy.A05 = enumC52332Tp;
                                                    dhy.A0M = c165697oZ;
                                                    dhy.A08 = C273318u.A00(65947);
                                                    dhy.A0B = AbstractC165607oQ.A0K();
                                                    dhy.A09 = C273318u.A00(66712);
                                                    dhy.A0A = C273518x.A00(67853);
                                                    dhy.A0b = new String[0];
                                                    dhy.A0c = new String[0];
                                                    dhy.A0d = new boolean[0];
                                                    dhy.A0a = new CL1[0];
                                                    dhy.A0T = C18N.A0c();
                                                    dhy.A0L = new C26992Cmu(dhy);
                                                    dhy.A04 = new ViewTreeObserverOnGlobalLayoutListenerC27930DFd(dhy, 1);
                                                    dhy.A0E = new DMA(dhy, 2);
                                                    dhy.A0F = new DME(dhy);
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    AbstractC272018e.A0D();
                                                    this.A00 = dhy;
                                                } catch (Throwable th) {
                                                    AbstractC272018e.A0D();
                                                    throw th;
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                                i = -1460657853;
                            }
                            C0DX.A08(i, iA02);
                            throw illegalStateExceptionA0P;
                        }
                    }
                    A0q(2, C01942._name_removed__res_0x7f1f0102);
                    C0DX.A08(-1119345336, iA02);
                    return;
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Window window;
        Dialog dialog;
        ViewGroup viewGroup2;
        int iA02 = C0DX.A02(-492538674);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e016e, viewGroup, false);
        C24750yX.A0K(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup3 = (ViewGroup) viewInflate;
        C93814aK c93814aKA00 = ((C186188pa) C273418w.A0D(this.A0D)).A00(getContext());
        this.A03 = c93814aKA00;
        c93814aKA00.A02();
        DFH.A02(viewGroup3, this, 115);
        DHY dhy = this.A00;
        String str = "customReactionsController";
        if (dhy != null) {
            View viewRequireViewById = viewGroup3.requireViewById(com.facebook.orca.R.id._name_removed__res_0x7f0b0ca1);
            C24750yX.A0K(viewRequireViewById, "null cannot be cast to non-null type com.facebook.litho.LithoView");
            dhy.A0C = (LithoView) viewRequireViewById;
            dhy.A0R.B8q(new C28464DbF(dhy, 0));
            if (dhy.A0I == CJ3.A03) {
                AbstractC93754aD.A17(dhy.A0C);
            }
            DHY dhy2 = this.A00;
            if (dhy2 != null) {
                View viewRequireViewById2 = viewGroup3.requireViewById(com.facebook.orca.R.id._name_removed__res_0x7f0b0697);
                C24750yX.A0K(viewRequireViewById2, "null cannot be cast to non-null type android.view.ViewGroup");
                C24750yX.A0G(viewRequireViewById2, 0);
                float fA00 = C0CS.A00(AbstractC93734aB.A0B(viewRequireViewById2), 12.0f);
                float[] fArr = new float[8];
                fArr[0] = fA00;
                AbstractC22360AkL.A1U(fArr, fA00);
                AbstractC165637oT.A1U(fArr, 0.0f);
                viewRequireViewById2.setBackground(new C64X(fArr, dhy2.A0P.AlR()));
                View viewRequireViewById3 = viewGroup3.requireViewById(com.facebook.orca.R.id._name_removed__res_0x7f0b0795);
                C24750yX.A0K(viewRequireViewById3, C18M.A00(4));
                View viewInflate2 = ((ViewStub) viewRequireViewById3).inflate();
                C24750yX.A0K(viewInflate2, "null cannot be cast to non-null type com.facebook.litho.LithoView");
                LithoView lithoView = (LithoView) viewInflate2;
                DHY dhy3 = this.A00;
                if (dhy3 != null) {
                    C209289xI c209289xI = (C209289xI) C273418w.A0D(this.A0A);
                    C201289gp c201289gp = this.A06;
                    if (c201289gp == null) {
                        str = "skinToneHelper";
                    } else {
                        dhy3.A04(lithoView, c209289xI, c201289gp.A00());
                        DHY dhy4 = this.A00;
                        if (dhy4 != null) {
                            int iA04 = AbstractC22360AkL.A04(this.A0C.A00);
                            Object objA0D = C273418w.A0D(this.A0B);
                            C24750yX.A0G(objA0D, 2);
                            dhy4.A03 = viewGroup3;
                            View viewRequireViewById4 = viewGroup3.requireViewById(com.facebook.orca.R.id._name_removed__res_0x7f0b0697);
                            C24750yX.A0C(viewRequireViewById4);
                            BottomSheetBehavior bottomSheetBehaviorA02 = BottomSheetBehavior.A02(viewRequireViewById4);
                            bottomSheetBehaviorA02.A0D((int) (iA04 * 0.8f), false);
                            bottomSheetBehaviorA02.A0I(true);
                            bottomSheetBehaviorA02.A0B(5);
                            bottomSheetBehaviorA02.A0G(new CHJ(objA0D, dhy4, 1));
                            dhy4.A0S = bottomSheetBehaviorA02;
                            if (!dhy4.A0Z && (viewGroup2 = dhy4.A03) != null) {
                                ViewTreeObserver viewTreeObserver = viewGroup2.getViewTreeObserver();
                                if (viewTreeObserver != null) {
                                    viewTreeObserver.addOnGlobalLayoutListener(dhy4.A04);
                                }
                                dhy4.A0Z = true;
                            }
                            View viewRequireViewById5 = viewGroup3.requireViewById(com.facebook.orca.R.id._name_removed__res_0x7f0b09b7);
                            C24750yX.A0C(viewRequireViewById5);
                            viewRequireViewById5.setBackground(new C64X(C0CS.A00(AbstractC93734aB.A0B(viewRequireViewById5), 2.0f), dhy4.A0P.AbF()));
                            DHY dhy5 = this.A00;
                            if (dhy5 != null) {
                                dhy5.A0K = new C26991Cmt(this);
                                if (bundle != null) {
                                    MigColorScheme migColorSchemeA0Z = (MigColorScheme) bundle.getParcelable("color_scheme");
                                    if (migColorSchemeA0Z == null) {
                                        migColorSchemeA0Z = AbstractC93754aD.A0Z(viewGroup3.getContext(), 66203);
                                    }
                                    this.A05 = migColorSchemeA0Z;
                                }
                                if (A1N()) {
                                    if (!this.mShowsDialog || (dialog = this.mDialog) == null) {
                                        FragmentActivity activity = getActivity();
                                        if (activity != null) {
                                            window = activity.getWindow();
                                        }
                                    } else {
                                        window = dialog.getWindow();
                                    }
                                    if (window != null) {
                                        window.clearFlags(67108864);
                                        C43411vV.A02(window, 0);
                                        window.getDecorView().setSystemUiVisibility(0);
                                    }
                                }
                                C0DX.A08(-2042957544, iA02);
                                return viewGroup3;
                            }
                        }
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onDestroy() {
        HashMap mapA0w;
        int iA02 = C0DX.A02(-214080818);
        C93814aK c93814aK = this.A03;
        if (c93814aK != null) {
            c93814aK.A05(-1);
        }
        DHY dhy = this.A00;
        if (dhy == null) {
            C24750yX.A0O("customReactionsController");
            throw C0RU.createAndThrow();
        }
        EAI eai = this.A01;
        LithoView lithoView = dhy.A0C;
        if (lithoView != null) {
            lithoView.A0y();
        }
        ViewGroup viewGroup = dhy.A03;
        if (viewGroup != null) {
            ViewTreeObserver viewTreeObserver = viewGroup.getViewTreeObserver();
            if (viewTreeObserver != null) {
                viewTreeObserver.removeOnGlobalLayoutListener(dhy.A04);
            }
            dhy.A0Z = false;
        }
        if (eai != null) {
            C475727j c475727j = dhy.A07;
            Integer num = null;
            boolean z = true;
            if (c475727j != null) {
                c475727j.A00(true);
                dhy.A07 = null;
            }
            int iOrdinal = dhy.A0I.ordinal();
            if (iOrdinal == 0) {
                boolean z2 = !Arrays.equals(dhy.A0b, dhy.A0c);
                boolean[] zArr = dhy.A0d;
                int length = zArr.length;
                boolean z3 = false;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    if (zArr[i]) {
                        z3 = true;
                        break;
                    }
                    i++;
                }
                C8VR c8vr = dhy.A0N;
                Message message = dhy.A0H;
                String strA01 = DHY.A01(dhy);
                Integer num2 = dhy.A0V;
                boolean z4 = dhy.A0X;
                if (z4 || z2 || z3) {
                    mapA0w = AnonymousClass001.A0w();
                    if (z4) {
                        mapA0w.put("reset", ConstantsKt.CAMERA_ID_BACK);
                    }
                    if (z2) {
                        mapA0w.put("is_changed", ConstantsKt.CAMERA_ID_BACK);
                    }
                    if (z3) {
                        mapA0w.put("emoji_search_used", ConstantsKt.CAMERA_ID_BACK);
                    }
                } else {
                    mapA0w = null;
                }
                c8vr.A00(message, null, num2, "overreact_tray", AbstractC165597oP.A00(528), null, null, strA01, mapA0w);
                eai.BjY();
            } else {
                if (iOrdinal != 1) {
                    throw C18N.A16();
                }
                String str = dhy.A0W;
                if (str == null) {
                    C8VR c8vr2 = dhy.A0N;
                    Message message2 = dhy.A0H;
                    String strA012 = DHY.A01(dhy);
                    Integer num3 = dhy.A0V;
                    C24750yX.A0G(message2, 0);
                    c8vr2.A00(message2, null, num3, null, "exit_overreact_tray", null, null, strA012, null);
                } else {
                    ReactionsSet reactionsSet = dhy.A0O;
                    String str2 = str;
                    if (reactionsSet.A01(str)) {
                        str2 = null;
                    }
                    C273418w.A0G(dhy.A0A);
                    if (C113245Sz.A00(dhy.A05, dhy.A0H.A0V, dhy.A0Q, dhy.A0U)) {
                        num = reactionsSet.A01(str) ? C0RG.A0C : C0RG.A00;
                    } else {
                        str = str2;
                        if (str2 == null) {
                            z = false;
                        }
                    }
                    boolean z5 = dhy.A0d[0];
                    CL1 cl1 = dhy.A0a[0];
                    C24750yX.A0G(cl1, 2);
                    HashMap mapA0w2 = AnonymousClass001.A0w();
                    String strA00 = AbstractC165597oP.A00(579);
                    if (z) {
                        mapA0w2.put(strA00, ConstantsKt.CAMERA_ID_BACK);
                    }
                    if (z5) {
                        mapA0w2.put("emoji_search_used", ConstantsKt.CAMERA_ID_BACK);
                    }
                    if (cl1 != CL1.A03) {
                        mapA0w2.put("emoji_category", cl1.name());
                    }
                    eai.Ckd(num, str, "reaction_tray_overreact", mapA0w2);
                }
            }
            eai.AOq();
        }
        super.onDestroy();
        C0DX.A08(-915334165, iA02);
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        C24750yX.A0G(dialogInterface, 0);
        super.onDismiss(dialogInterface);
        DHY dhy = this.A00;
        if (dhy == null) {
            C24750yX.A0O("customReactionsController");
            throw C0RU.createAndThrow();
        }
        if (Arrays.equals(dhy.A0b, dhy.A0c)) {
            return;
        }
        InterfaceC22346Ak7 interfaceC22346Ak7 = dhy.A0R;
        String[] strArr = dhy.A0b;
        ArrayList arrayListA0u = AnonymousClass001.A0u(strArr.length);
        for (String str : strArr) {
            arrayListA0u.add(new Reaction(str, C0RG.A00));
        }
        interfaceC22346Ak7.DIw(arrayListA0u);
        int length = dhy.A0b.length;
        for (int i = 0; i < length; i++) {
            if (!C24750yX.areEqual(dhy.A0b[i], dhy.A0c[i])) {
                String str2 = dhy.A0c[i];
                String str3 = dhy.A0b[i];
                boolean z = dhy.A0d[i];
                CL1 cl1 = dhy.A0a[i];
                C8VR c8vr = dhy.A0N;
                Message message = dhy.A0H;
                String strA01 = DHY.A01(dhy);
                Integer num = dhy.A0V;
                Boolean boolValueOf = Boolean.valueOf(dhy.A0X);
                Boolean boolValueOf2 = Boolean.valueOf(z);
                LGT lgt = new LGT(i, 7);
                if (boolValueOf != null && boolValueOf.booleanValue()) {
                    lgt.put("reset", ConstantsKt.CAMERA_ID_BACK);
                }
                if (boolValueOf2 != null && boolValueOf2.booleanValue()) {
                    lgt.put("emoji_search_used", ConstantsKt.CAMERA_ID_BACK);
                }
                if (cl1 != null && cl1 != CL1.A03) {
                    lgt.put("emoji_category", cl1.name());
                }
                c8vr.A00(message, null, num, "overreact_tray", "edit_customize_reaction", str2, str3, strA01, lgt);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(1239910742);
        super.onResume();
        C0DX.A08(-1799346304, iA02);
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        MigColorScheme migColorScheme = this.A05;
        if (migColorScheme == null) {
            AbstractC22352AkD.A15();
            throw C0RU.createAndThrow();
        }
        bundle.putParcelable("color_scheme", migColorScheme);
    }
}
