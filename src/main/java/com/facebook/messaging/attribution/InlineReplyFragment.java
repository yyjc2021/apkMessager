package com.facebook.messaging.attribution;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.Window;
import androidx.core.view.inputmethod.EditorInfoCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.attribution.ContentAppAttribution;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.runtimepermissions.RequestPermissionsConfig;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC07540Bh;
import p000X.AbstractC272018e;
import p000X.AbstractC48312Ay;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.AnonymousClass469;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C113465Tw;
import p000X.C113475Ty;
import p000X.C136156Zw;
import p000X.C136166Zx;
import p000X.C187318rZ;
import p000X.C18P;
import p000X.C1C7;
import p000X.C1CI;
import p000X.C1E6;
import p000X.C1O9;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C29971E3m;
import p000X.C2AA;
import p000X.C32994Fgt;
import p000X.C37233Hky;
import p000X.C37246Hlg;
import p000X.C37493Hro;
import p000X.C37610Htj;
import p000X.C39041IfD;
import p000X.C39272Il1;
import p000X.C39273Il2;
import p000X.C40694JOl;
import p000X.C51p;
import p000X.C64352vo;
import p000X.C6F3;
import p000X.C7Lp;
import p000X.C84793wt;
import p000X.C865641e;
import p000X.EG8;
import p000X.FDP;
import p000X.G7Z;
import p000X.G7a;
import p000X.GQ9;
import p000X.MSJ;
import redex.C$StoreFenceHelper;

/* loaded from: classes4.dex */
public final class InlineReplyFragment extends AbstractC48312Ay {
    public Intent A00;
    public FbUserSession A01;
    public C1CI A02;
    public C7Lp A03;
    public C136156Zw A04;
    public ContentAppAttribution A05;
    public GQ9 A06;
    public ThreadKey A07;
    public C32994Fgt A08;
    public MediaResource A09;
    public C37246Hlg A0A;
    public AnonymousClass469 A0B;
    public String A0C;
    public String A0D;
    public boolean A0E;
    public long A0F;
    public C37493Hro A0G;
    public String A0H;
    public String A0I;
    public String A0J;
    public final C136166Zx A0K = (C136166Zx) C272118f.A01(131861);

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) throws NumberFormatException {
        Intent intent;
        String str;
        GQ9 gq9;
        IllegalStateException illegalStateExceptionA0P;
        int i;
        int iA02 = C0DX.A02(-730904044);
        super.onActivityCreated(bundle);
        Intent intent2 = this.A00;
        if (intent2 != null && !intent2.getBooleanExtra("IS_CHAT_HEADS_HARDWARE_ACCELERATION_DISABLED", true)) {
            Dialog dialog = this.mDialog;
            if (dialog != null) {
                Window window = dialog.getWindow();
                if (window != null) {
                    window.setFlags(EditorInfoCompat.IME_FLAG_NO_PERSONALIZED_LEARNING, EditorInfoCompat.IME_FLAG_NO_PERSONALIZED_LEARNING);
                } else {
                    illegalStateExceptionA0P = AnonymousClass001.A0P("window");
                    i = -1177186569;
                }
            } else {
                illegalStateExceptionA0P = AnonymousClass001.A0P("dialog");
                i = 793648637;
            }
            C0DX.A08(i, iA02);
            throw illegalStateExceptionA0P;
        }
        if (this.A0E && (intent = this.A00) != null && (str = this.A0D) != null && (gq9 = this.A06) != null) {
            FbUserSession fbUserSession = this.A01;
            if (fbUserSession == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            ContentAppAttribution contentAppAttributionA02 = gq9.A02(intent, fbUserSession, str);
            if (contentAppAttributionA02 != null) {
                FbUserSession fbUserSession2 = this.A01;
                if (fbUserSession2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                MSJ msj = (MSJ) C1C7.A05(fbUserSession2, 131860);
                C64352vo c64352vo = new C64352vo(36);
                c64352vo.A0A(contentAppAttributionA02.A04, "app_fbid");
                c64352vo.A08("verification_type", "OTHER");
                String str2 = contentAppAttributionA02.A05;
                if (str2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                c64352vo.A08("hash_key", str2);
                C84793wt c84793wtA00 = C84793wt.A00(c64352vo);
                c84793wtA00.A0C(86400L);
                c84793wtA00.A0B(86400L);
                C1E6.A0E(new EG8(this, 1), C2AA.A01(new C187318rZ((Function1) new C29971E3m(0, contentAppAttributionA02, msj), 3), C1O9.A02(msj.A01).A03(c84793wtA00)), this.A0B);
            }
        }
        C51p c51p = (C51p) AbstractC272018e.A05(49243);
        Context context = getContext();
        String[] strArr = (Build.VERSION.SDK_INT < 33 || context == null || context.getApplicationInfo().targetSdkVersion < 33) ? new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"} : new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_AUDIO"};
        C6F3 c6f3 = new C6F3();
        c6f3.A00(AbstractC93744aC.A05(this).getString(2132026323));
        c6f3.A00 = 2;
        c6f3.A05 = false;
        c51p.A01(this).AHe(new RequestPermissionsConfig(c6f3), new FDP(this), strArr);
        C0DX.A08(625582548, iA02);
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        C24750yX.A0G(context, 0);
        super.onAttach(context);
        this.A01 = C18P.A0L(this);
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(743932909);
        super.onCreate(bundle);
        this.A02 = (C1CI) C272118f.A01(16424);
        this.A06 = (GQ9) AbstractC272018e.A05(100765);
        this.A0B = (AnonymousClass469) C272118f.A01(16434);
        this.A08 = (C32994Fgt) AbstractC272018e.A07(requireContext(), 100992);
        Bundle bundleRequireArguments = requireArguments();
        this.A09 = (MediaResource) bundleRequireArguments.getParcelable("media_resource");
        this.A0C = bundleRequireArguments.getString("app_id");
        this.A0D = bundleRequireArguments.getString("app_package");
        this.A0J = bundleRequireArguments.getString("title");
        this.A0I = bundleRequireArguments.getString("description");
        this.A0H = bundleRequireArguments.getString("cancel_label");
        this.A00 = (Intent) bundleRequireArguments.getParcelable("reply_intent");
        this.A07 = (ThreadKey) bundleRequireArguments.getParcelable("thread_key");
        this.A0E = bundleRequireArguments.getBoolean("is_platform_instance", false);
        this.A0F = bundleRequireArguments.getLong("dialog_id");
        A0q(0, C01942._name_removed__res_0x7f1f0513);
        C0DX.A08(615357365, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        String str;
        int iA02 = C0DX.A02(-17458392);
        Context context = getContext();
        C24750yX.A0F(context);
        C24750yX.A0G(context, 1);
        C7Lp c7Lp = new C7Lp(context);
        c7Lp.A0T(C01932._name_removed__res_0x7f1e02b9);
        c7Lp.A03 = (MediaResourceView) AbstractC07540Bh.A02(c7Lp, R.id._name_removed__res_0x7f0b0d91);
        c7Lp.A00 = AbstractC07540Bh.A02(c7Lp, R.id._name_removed__res_0x7f0b0a70);
        c7Lp.A01 = AbstractC07540Bh.A02(c7Lp, R.id._name_removed__res_0x7f0b1436);
        c7Lp.A04 = (FbTextView) AbstractC07540Bh.A02(c7Lp, R.id._name_removed__res_0x7f0b03de);
        c7Lp.A06 = (FbTextView) AbstractC07540Bh.A02(c7Lp, R.id._name_removed__res_0x7f0b1707);
        c7Lp.A05 = (FbTextView) AbstractC07540Bh.A02(c7Lp, R.id._name_removed__res_0x7f0b068e);
        View view = c7Lp.A00;
        if (view != null) {
            AbstractC93744aC.A18(view, c7Lp, 0);
        }
        View view2 = c7Lp.A01;
        if (view2 == null) {
            str = "sendButton";
        } else {
            AbstractC93744aC.A18(view2, c7Lp, 1);
            FbTextView fbTextView = c7Lp.A04;
            if (fbTextView == null) {
                str = "cancelButton";
            } else {
                AbstractC93744aC.A18(fbTextView, c7Lp, 2);
                this.A03 = c7Lp;
                Context context2 = getContext();
                C24750yX.A0F(context2);
                C37246Hlg c37246Hlg = new C37246Hlg(context2);
                c37246Hlg.A0C = AnonymousClass001.A0x();
                c37246Hlg.A01 = 0.5f;
                c37246Hlg.A00 = 0.5f;
                c37246Hlg.A0E = true;
                c37246Hlg.A0A = new C40694JOl(c37246Hlg);
                c37246Hlg.A09 = (C113465Tw) AbstractC272018e.A05(49282);
                c37246Hlg.setBackgroundDrawable(new ColorDrawable(-16777216));
                if (c37246Hlg.getBackground() != null) {
                    c37246Hlg.getBackground().mutate().setAlpha(0);
                }
                Context context3 = c37246Hlg.getContext();
                c37246Hlg.A02 = ViewConfiguration.get(context3).getScaledMinimumFlingVelocity();
                c37246Hlg.A0B = new C39273Il2(c37246Hlg, new C39272Il1(c37246Hlg));
                c37246Hlg.A05 = new LinearLayoutManager(context3);
                C37610Htj c37610Htj = new C37610Htj(context3, c37246Hlg);
                c37246Hlg.A06 = c37610Htj;
                c37610Htj.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                c37246Hlg.A06.A1G(c37246Hlg.A05);
                c37246Hlg.A06.setBackgroundDrawable(new ColorDrawable(-1));
                c37246Hlg.addView(c37246Hlg.A06);
                C37233Hky c37233Hky = new C37233Hky(context3, c37246Hlg);
                c37246Hlg.A04 = c37233Hky;
                c37246Hlg.addView(c37233Hky, new ViewGroup.LayoutParams(0, -1));
                C113475Ty c113475Ty = new C113475Ty(c37246Hlg.A09);
                c113475Ty.A04 = new C865641e(700.0d, 48.0d);
                c113475Ty.A0A(new C39041IfD(c37246Hlg));
                c37246Hlg.A08 = c113475Ty;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                this.A0A = c37246Hlg;
                c37246Hlg.A00 = 1.0f;
                str = "slideUpDialogView";
                c37246Hlg.A01 = 1.0f;
                c37246Hlg.A06.setBackgroundDrawable(new ColorDrawable(0));
                C7Lp c7Lp2 = this.A03;
                if (c7Lp2 == null) {
                    str = "inlineReplyView";
                } else {
                    C37493Hro c37493Hro = new C37493Hro();
                    c37493Hro.A00 = c7Lp2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    this.A0G = c37493Hro;
                    C37246Hlg c37246Hlg2 = this.A0A;
                    if (c37246Hlg2 != null) {
                        RecyclerView recyclerView = c37246Hlg2.A06;
                        if (recyclerView != null) {
                            recyclerView.A19(c37493Hro);
                        }
                        C37246Hlg c37246Hlg3 = this.A0A;
                        if (c37246Hlg3 != null) {
                            c37246Hlg3.A07 = new G7Z(this);
                            C0DX.A08(1948533765, iA02);
                            return c37246Hlg3;
                        }
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        bundle.putParcelable("media_resource", this.A09);
        bundle.putString("app_id", this.A0C);
        bundle.putString("app_package", this.A0D);
        bundle.putString("title", this.A0J);
        bundle.putString("description", this.A0I);
        bundle.putString("cancel_label", this.A0H);
        bundle.putParcelable("reply_intent", this.A00);
        bundle.putParcelable("thread_key", this.A07);
        bundle.putBoolean("is_platform_instance", this.A0E);
        bundle.putLong("dialog_id", this.A0F);
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0067 A[PHI: r0
      0x0067: PHI (r0v4 java.lang.String) = (r0v3 java.lang.String), (r0v3 java.lang.String), (r0v7 java.lang.String), (r0v7 java.lang.String) binds: [B:42:0x001c, B:44:0x0023, B:51:0x0038, B:53:0x003f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x006b  */
    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        C7Lp c7Lp = this.A03;
        if (c7Lp != null) {
            c7Lp.A02 = new G7a(this);
            String str = this.A0J;
            FbTextView fbTextView = c7Lp.A06;
            String str2 = "titleTextView";
            if (fbTextView != null) {
                fbTextView.setText(str);
                FbTextView fbTextView2 = c7Lp.A06;
                if (fbTextView2 != null) {
                    fbTextView2.setVisibility(str == null ? 8 : 0);
                    C7Lp c7Lp2 = this.A03;
                    if (c7Lp2 != null) {
                        String str3 = this.A0I;
                        FbTextView fbTextView3 = c7Lp2.A05;
                        str2 = "descriptionTextView";
                        if (fbTextView3 != null) {
                            fbTextView3.setText(str3);
                            FbTextView fbTextView4 = c7Lp2.A05;
                            if (fbTextView4 != null) {
                                fbTextView4.setVisibility(str3 == null ? 8 : 0);
                                C7Lp c7Lp3 = this.A03;
                                if (c7Lp3 != null) {
                                    String str4 = this.A0H;
                                    if (str4 == null) {
                                        FbTextView fbTextView5 = c7Lp3.A04;
                                        if (fbTextView5 != null) {
                                            fbTextView5.setText(2132021593);
                                            return;
                                        }
                                    } else {
                                        FbTextView fbTextView6 = c7Lp3.A04;
                                        if (fbTextView6 != null) {
                                            fbTextView6.setText(str4);
                                            return;
                                        }
                                    }
                                    C24750yX.A0O("cancelButton");
                                } else {
                                    C24750yX.A0O("inlineReplyView");
                                }
                            } else {
                                C24750yX.A0O(str2);
                            }
                        }
                    }
                }
            }
        }
        throw C0RU.createAndThrow();
    }
}
