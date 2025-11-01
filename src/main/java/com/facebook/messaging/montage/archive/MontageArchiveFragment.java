package com.facebook.messaging.montage.archive;

import android.app.Dialog;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.inputmethod.EditorInfoCompat;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.montage.viewer.MontageViewerFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import java.util.BitSet;
import java.util.Locale;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22357AkI;
import p000X.AbstractC30342EIz;
import p000X.AbstractC48312Ay;
import p000X.AbstractC88894Cm;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.Bu0;
import p000X.C02P;
import p000X.C06D;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C18P;
import p000X.C1C7;
import p000X.C23K;
import p000X.C24750yX;
import p000X.C26D;
import p000X.C26u;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C27791Ba;
import p000X.C31819Etu;
import p000X.C33813Fw9;
import p000X.C41681s6;
import p000X.C45661za;
import p000X.C58462jc;
import p000X.ECF;
import p000X.ECr;
import p000X.EGJ;
import p000X.G9X;
import p000X.HSW;
import p000X.ViewOnClickListenerC34510Gai;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class MontageArchiveFragment extends AbstractC48312Ay {
    public TextView A00;
    public Toolbar A01;
    public FbUserSession A02;
    public C02P A03;
    public HSW A04;
    public C58462jc A05;
    public C41681s6 A06;
    public LithoView A07;
    public C33813Fw9 A08;
    public AbstractC30342EIz A09;
    public MigColorScheme A0A;
    public C23K A0B;
    public boolean A0C;
    public boolean A0D;
    public final C273418w A0H = C27791Ba.A01(this, 65901);
    public final C45661za A0E = (C45661za) C272118f.A01(16709);
    public final C273418w A0I = ECF.A0Z();
    public final C273418w A0F = C273318u.A02(this, 49530);
    public final C273418w A0G = C273318u.A02(this, 82787);
    public final String A0K = "MontageArchiveFragment";
    public final MailboxCallback A0J = ECr.A00(this, 49);

    @Override // p000X.AbstractC48312Ay, p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        A0q(2, C01942._name_removed__res_0x7f1f0505);
        return super.A0y(bundle);
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int i;
        int iA02 = C0DX.A02(759662167);
        Context context = getContext();
        if (context != null) {
            super.onCreate(bundle);
            this.A03 = (C02P) AbstractC93734aB.A11();
            this.A0A = AbstractC93754aD.A0Y(context);
            FbUserSession fbUserSessionA0L = C18P.A0L(this);
            this.A02 = fbUserSessionA0L;
            if (fbUserSessionA0L != null) {
                this.A04 = (HSW) C1C7.A05(fbUserSessionA0L, 132588);
                FbUserSession fbUserSession = this.A02;
                if (fbUserSession != null) {
                    this.A0B = (C23K) C1C7.A05(fbUserSession, 66145);
                    i = -792812101;
                }
            }
            C24750yX.A0O("fbUserSession");
            throw C0RU.createAndThrow();
        }
        i = -191944240;
        C0DX.A08(i, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Window window;
        int iA02 = C0DX.A02(963926956);
        C24750yX.A0G(layoutInflater, 0);
        View viewA0F = AbstractC22353AkE.A0F(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e0450, false);
        Dialog dialog = this.mDialog;
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setSoftInputMode(16);
            window.addFlags(EditorInfoCompat.IME_FLAG_NO_PERSONALIZED_LEARNING);
            window.addFlags(256);
            Context context = getContext();
            if (context != null) {
                window.setStatusBarColor(context.getColor(C01872._name_removed__res_0x7f1802f7));
            }
        }
        C0DX.A08(-636263212, iA02);
        return viewA0F;
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onDestroy() {
        Fragment fragmentA0a;
        EGJ egjA0B;
        int iA02 = C0DX.A02(1641875828);
        C33813Fw9 c33813Fw9 = this.A08;
        if (c33813Fw9 != null && (fragmentA0a = c33813Fw9.A00.A0a("montage_viewer_fragment")) != null && (egjA0B = MontageViewerFragment.A0B((MontageViewerFragment) fragmentA0a)) != null) {
            egjA0B.onResume();
        }
        super.onDestroy();
        C0DX.A08(-1677060435, iA02);
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onStart() {
        int i;
        int iA02 = C0DX.A02(525887000);
        super.onStart();
        Dialog dialog = this.mDialog;
        if (dialog == null) {
            i = -544288465;
        } else {
            Window window = dialog.getWindow();
            if (window != null) {
                window.setWindowAnimations(C01942._name_removed__res_0x7f1f024b);
            }
            i = 74024822;
        }
        C0DX.A08(i, iA02);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0126  */
    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) {
        String str;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        LithoView lithoViewA0J = AbstractC22357AkI.A0J(this, R.id._name_removed__res_0x7f0b15a8);
        this.A07 = lithoViewA0J;
        if (lithoViewA0J != null) {
            this.A06 = lithoViewA0J.A0A;
            Toolbar toolbar = (Toolbar) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b15a7);
            this.A01 = toolbar;
            String str2 = "toolbar";
            if (toolbar != null) {
                TextView textViewA0D = ECF.A0D(toolbar, R.id._name_removed__res_0x7f0b173c);
                this.A00 = textViewA0D;
                if (textViewA0D != null) {
                    textViewA0D.setText(2132027006);
                    Toolbar toolbar2 = this.A01;
                    if (toolbar2 != null) {
                        toolbar2.A0K(2132019039);
                        Toolbar toolbar3 = this.A01;
                        if (toolbar3 != null) {
                            toolbar3.A0P(ViewOnClickListenerC34510Gai.A00(this, 58));
                            FbUserSession fbUserSession = this.A02;
                            if (fbUserSession == null) {
                                str = "fbUserSession";
                            } else {
                                G9X g9x = new G9X(fbUserSession, this);
                                Toolbar toolbar4 = this.A01;
                                if (toolbar4 != null) {
                                    MigColorScheme migColorScheme = this.A0A;
                                    C06D.A02(migColorScheme);
                                    C18P.A11(toolbar4, migColorScheme);
                                    Toolbar toolbar5 = this.A01;
                                    if (toolbar5 != null) {
                                        Drawable drawableA0E = toolbar5.A0E();
                                        if (drawableA0E != null) {
                                            MigColorScheme migColorScheme2 = this.A0A;
                                            C06D.A02(migColorScheme2);
                                            drawableA0E.setColorFilter(migColorScheme2.B7P(), PorterDuff.Mode.MULTIPLY);
                                        }
                                        TextView textView = this.A00;
                                        if (textView != null) {
                                            MigColorScheme migColorScheme3 = this.A0A;
                                            C06D.A02(migColorScheme3);
                                            AbstractC22355AkG.A16(textView, migColorScheme3);
                                            C41681s6 c41681s6 = this.A06;
                                            str2 = "componentContext";
                                            if (c41681s6 != null) {
                                                Locale locale = AbstractC165607oQ.A09(c41681s6).getConfiguration().locale;
                                                if (Locale.getDefault() != locale) {
                                                    Locale.setDefault(locale);
                                                }
                                                LithoView lithoView = this.A07;
                                                if (lithoView == null) {
                                                    str2 = "lithoView";
                                                } else {
                                                    C41681s6 c41681s62 = this.A06;
                                                    if (c41681s62 != null) {
                                                        C26u c26uA00 = C26D.A00(c41681s62);
                                                        C41681s6 c41681s63 = this.A06;
                                                        if (c41681s63 != null) {
                                                            Bu0 bu0 = new Bu0();
                                                            C31819Etu c31819Etu = new C31819Etu(bu0, c41681s63, 0, 0);
                                                            c31819Etu.A03 = new String[]{"fbUserSession", "listener", "migColorScheme"};
                                                            BitSet bitSetA1D = AbstractC93734aB.A1D(3);
                                                            c31819Etu.A02 = bitSetA1D;
                                                            c31819Etu.A01 = bu0;
                                                            c31819Etu.A00 = c41681s63;
                                                            bitSetA1D.clear();
                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                            bu0.A00 = fbUserSession;
                                                            bitSetA1D.set(0);
                                                            MigColorScheme migColorScheme4 = this.A0A;
                                                            C06D.A02(migColorScheme4);
                                                            AbstractC22353AkE.A1G(c31819Etu, migColorScheme4);
                                                            c31819Etu.A0K();
                                                            c31819Etu.A01.A01 = g9x;
                                                            c31819Etu.A02.set(1);
                                                            MigColorScheme migColorScheme5 = this.A0A;
                                                            C06D.A02(migColorScheme5);
                                                            c31819Etu.A01.A02 = migColorScheme5;
                                                            BitSet bitSet = c31819Etu.A02;
                                                            bitSet.set(2);
                                                            AbstractC88894Cm.A05(bitSet, c31819Etu.A03, 3);
                                                            c31819Etu.A0D();
                                                            lithoView.A11(AbstractC165607oQ.A0X(c26uA00, c31819Etu.A01));
                                                            return;
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            str2 = "titleTextView";
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                throw C0RU.createAndThrow();
            }
            C24750yX.A0O(str2);
            throw C0RU.createAndThrow();
        }
        str = "lithoView";
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
