package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.facebook.stickers.model.StickerPack;
import com.google.common.base.Objects;
import com.google.common.base.Optional;

/* loaded from: classes9.dex */
public final class LTZ extends C62082rd implements InterfaceC09450Kv, CallerContextable {
    public static final CallerContext A0N = CallerContext.A08(LTZ.class, "sticker_store_pack");
    public static final String __redex_internal_original_name = "StickerStorePackFragment";
    public ImageView A00;
    public ProgressBar A01;
    public FbUserSession A02;
    public StickerPack A03;
    public Optional A04;
    public boolean A05;
    public boolean A06;
    public Context A07;
    public LayoutInflater A08;
    public Button A09;
    public ImageView A0A;
    public LinearLayout A0B;
    public ProgressBar A0C;
    public ScrollView A0D;
    public TextView A0E;
    public TextView A0F;
    public TextView A0G;
    public C4EB A0H;
    public C49Y A0I;
    public C125865w9 A0J;
    public final C34911ev A0K = (C34911ev) C272118f.A01(67673);
    public final C49022NfC A0M = (C49022NfC) C272118f.A01(100964);
    public final C34144G8w A0L = (C34144G8w) C272118f.A01(101081);

    public static void A01(FbUserSession fbUserSession, LTZ ltz) {
        StickerPack stickerPack = ltz.A03;
        AnonymousClass066.A00(stickerPack);
        ltz.A03(stickerPack, "sticker_pack_download_tapped");
        ltz.A09.setEnabled(false);
        ltz.A0C.setProgress(0);
        ltz.A0C.setVisibility(0);
        ltz.A0M.A01(fbUserSession, ltz.A03);
    }

    public static void A02(FbUserSession fbUserSession, LTZ ltz) {
        Button button;
        int i;
        if (ltz.A03 == null || ltz.A0A == null) {
            return;
        }
        ltz.A0D.scrollTo(0, 0);
        Resources.Theme theme = ltz.A07.getTheme();
        TypedValue typedValue = new TypedValue();
        theme.resolveAttribute(R.attr._name_removed__res_0x7f040caf, typedValue, true);
        Uri uri = ltz.A03.A05;
        C53F c53f = C53F.A0P;
        C53G c53gA00 = C53T.A00(c53f);
        InterfaceC84623wX interfaceC84623wX = InterfaceC84623wX.A05;
        c53gA00.A01(interfaceC84623wX);
        c53gA00.A09(interfaceC84623wX, typedValue.data);
        C53F c53f2 = new C53F(c53gA00);
        CallerContext callerContext = A0N;
        AbstractC1286864n.A01(uri, ltz.A0A, c53f2, callerContext);
        ltz.A0G.setText(ltz.A03.A0C);
        ltz.A0E.setText(ltz.A03.A09);
        StickerPack stickerPack = ltz.A03;
        boolean z = stickerPack.A0J;
        TextView textView = ltz.A0F;
        if (z) {
            textView.setText(2132033482);
        } else {
            textView.setText(stickerPack.A0A);
        }
        C49022NfC c49022NfC = ltz.A0M;
        if (c49022NfC.A02(ltz.A03)) {
            ltz.A09.setText(2132033481);
            ltz.A09.setEnabled(false);
            ltz.A0C.setIndeterminate(false);
            ProgressBar progressBar = ltz.A0C;
            StickerPack stickerPack2 = ltz.A03;
            C24750yX.A0G(stickerPack2, 0);
            progressBar.setProgress(C18P.A03((Number) c49022NfC.A06.get(stickerPack2.A0B)));
            ltz.A0C.setVisibility(0);
        } else {
            if (ltz.A05) {
                ltz.A09.setText(2132033480);
                ltz.A09.setEnabled(false);
            } else {
                StickerPack stickerPack3 = ltz.A03;
                if (stickerPack3.A0J) {
                    button = ltz.A09;
                    i = 2132033479;
                } else {
                    boolean z2 = stickerPack3.A0D;
                    button = ltz.A09;
                    i = 2132033496;
                    if (z2) {
                        button.setText(2132033479);
                        ltz.A09.setEnabled(true);
                    }
                }
                button.setText(i);
                ltz.A09.setEnabled(false);
                ltz.A09.setTextColor(LightColorScheme.A00().Ak8());
            }
            ltz.A0C.setVisibility(8);
        }
        if (ltz.A04.isPresent() && !ltz.A03.A06.A01((EnumC147146tj) ltz.A04.get())) {
            ltz.A09.setEnabled(false);
        }
        ltz.A01.setVisibility(0);
        HzD hzD = new HzD(ltz, 4);
        Uri uri2 = ltz.A03.A02;
        C53G c53gA002 = C53T.A00(c53f);
        c53gA002.A01(interfaceC84623wX);
        c53gA002.A09(InterfaceC84623wX.A00, C01872._name_removed__res_0x7f1800cf);
        C53F c53f3 = new C53F(c53gA002);
        AbstractC1286864n.A00(uri2, ltz.A00, new AnonymousClass547(hzD), c53f3, callerContext);
        ltz.A0B.removeAllViews();
        C4GG it = ltz.A03.A07.iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            if (!AbstractC29281Ij.A0A(strA0h)) {
                TextView textView2 = (TextView) ltz.A08.inflate(C01932._name_removed__res_0x7f1e05ba, (ViewGroup) ltz.A0B, false);
                textView2.setText(strA0h);
                ltz.A0B.addView(textView2);
            }
        }
        if (ltz.A06) {
            A01(fbUserSession, ltz);
            ltz.A06 = false;
        }
    }

    private void A03(StickerPack stickerPack, String str) {
        C34144G8w c34144G8w = this.A0L;
        C2R7 c2r7A0A = AbstractC44813L6s.A0A("sticker_store_pack");
        c2r7A0A.A0E("action", str);
        c2r7A0A.A0E("sticker_pack", stickerPack.A0B);
        c2r7A0A.A0G(AbstractC93724aA.A00(373), stickerPack.A0G);
        AnonymousClass066.A00(this.A02);
        c34144G8w.A00(c2r7A0A);
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A02 = AbstractC44815L6u.A0B(this);
    }

    @Override // p000X.InterfaceC09450Kv
    public void CO9(Context context, Intent intent, C0NL c0nl) {
        int i;
        int iA00 = C0D8.A00(-1231125185);
        Parcelable parcelableExtra = intent.getParcelableExtra("stickerPack");
        if (Objects.equal(this.A03, parcelableExtra)) {
            if (AnonymousClass001.A1W("com.facebook.orca.stickers.DOWNLOAD_PROGRESS", intent)) {
                this.A09.setText(2132033481);
                this.A09.setEnabled(false);
                this.A0C.setIndeterminate(false);
                this.A0C.setProgress(intent.getIntExtra("progress", 0));
                this.A0C.setVisibility(0);
            } else if (AnonymousClass001.A1W("com.facebook.orca.stickers.DOWNLOAD_SUCCESS", intent)) {
                AnonymousClass066.A00(parcelableExtra);
                A03((StickerPack) parcelableExtra, "sticker_pack_downloaded");
                this.A05 = true;
                FbUserSession fbUserSession = this.A02;
                AnonymousClass066.A00(fbUserSession);
                A02(fbUserSession, this);
            } else if (AnonymousClass001.A1W("com.facebook.orca.stickers.DOWNLOAD_FAILURE", intent)) {
                AnonymousClass066.A00(parcelableExtra);
                A03((StickerPack) parcelableExtra, "sticker_pack_download_error");
                FbUserSession fbUserSession2 = this.A02;
                AnonymousClass066.A00(fbUserSession2);
                A02(fbUserSession2, this);
                if (C125865w9.A00(requireContext())) {
                    C125865w9 c125865w9 = this.A0J;
                    GD1 gd1 = new GD1(AbstractC93744aC.A05(this));
                    gd1.A05 = AbstractC22360AkL.A0q(requireContext());
                    gd1.A00(2132023194);
                    GRP.A01(gd1, c125865w9);
                }
            }
            i = -1756610444;
        } else {
            i = -988752867;
        }
        C0D8.A01(i, iA00);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        int iA02 = C0DX.A02(1164350254);
        super.onActivityCreated(bundle);
        this.A0A = (ImageView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b16ef);
        this.A0G = AbstractC44812L6r.A0G(this, R.id._name_removed__res_0x7f0b0f3b);
        this.A0E = AbstractC44812L6r.A0G(this, R.id._name_removed__res_0x7f0b0151);
        this.A0F = AbstractC44812L6r.A0G(this, R.id._name_removed__res_0x7f0b068e);
        this.A0C = (ProgressBar) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b1226);
        this.A09 = (Button) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0707);
        this.A01 = (ProgressBar) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0cc8);
        this.A00 = (ImageView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b11f0);
        this.A0B = (LinearLayout) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b05cc);
        this.A0C.setMax(100);
        this.A09.setBackgroundResource(C0DE.A03(this.A07, R.attr._name_removed__res_0x7f040cab, C01903.orca_button_blue));
        ViewOnClickListenerC48815NbS.A01(this.A09, this, 64);
        C1Dq c1Dq = new C1Dq((C4DX) this.A0I);
        c1Dq.A05(this, "com.facebook.orca.stickers.DOWNLOAD_PROGRESS");
        c1Dq.A05(this, "com.facebook.orca.stickers.DOWNLOAD_SUCCESS");
        this.A0H = AbstractC93734aB.A0N(c1Dq, this, "com.facebook.orca.stickers.DOWNLOAD_FAILURE");
        FbUserSession fbUserSession = this.A02;
        AnonymousClass066.A00(fbUserSession);
        A02(fbUserSession, this);
        C0DX.A08(-1481909596, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(696797267);
        ContextThemeWrapper contextThemeWrapperA06 = C0DE.A06(requireContext(), R.attr._name_removed__res_0x7f040cb6, C01942._name_removed__res_0x7f1f050a);
        this.A07 = contextThemeWrapperA06;
        this.A08 = layoutInflater.cloneInContext(contextThemeWrapperA06);
        this.A0D = (ScrollView) ECF.A0C(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e05bb);
        this.A0I = (C49Y) AbstractC22356AkH.A0l(this, 65619);
        this.A0J = (C125865w9) AbstractC22356AkH.A0l(this, 49309);
        this.A0K.A01(this.A0D, this, "sticker_store");
        ScrollView scrollView = this.A0D;
        C0DX.A08(1748594589, iA02);
        return scrollView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-550350786);
        super.onDestroy();
        this.A0H.DGl();
        C0DX.A08(30918894, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-2114972185);
        super.onResume();
        this.A0H.Cm1();
        FbUserSession fbUserSession = this.A02;
        AnonymousClass066.A00(fbUserSession);
        A02(fbUserSession, this);
        C0DX.A08(470628963, iA02);
    }
}
