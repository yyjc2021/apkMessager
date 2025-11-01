package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.common.calltoaction.model.AdCallToAction;
import com.facebook.messaging.business.contextprofile.view.BusinessProfilePopoverFragment;
import com.facebook.messaging.business.montageads.models.MontageAdsMediaInfo;
import com.facebook.messaging.business.montageads.models.SingleMontageAd;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.user.profilepic.PicSquare;
import com.facebook.user.profilepic.PicSquareUrlWithSize;
import com.facebook.user.tiles.UserTileView;
import com.google.common.base.Preconditions;

/* renamed from: X.GjL, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35028GjL implements HQX {
    public Context A00;
    public Context A01;
    public View A02;
    public C0X0 A03;
    public FbUserSession A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public C0M4 A08;
    public C0M4 A09;
    public GDI A0A;
    public C34107G5o A0B;
    public SingleMontageAd A0C;
    public FhG A0D;
    public D5Q A0E;

    public static void A00(C35028GjL c35028GjL, Integer num) {
        C26078CQv c26078CQv;
        if (!c35028GjL.A0C.A0G) {
            c35028GjL.A0A.A01(null, num, C0RG.A00, "cta_click");
            return;
        }
        C32773FbO c32773FbO = (C32773FbO) c35028GjL.A05.get();
        FbUserSession fbUserSession = c35028GjL.A04;
        Context context = c35028GjL.A01;
        C0X0 c0x0 = c35028GjL.A03;
        SingleMontageAd singleMontageAd = c35028GjL.A0C;
        GDI gdi = c35028GjL.A0A;
        C34527Gaz c34527Gaz = new C34527Gaz(c35028GjL, 4);
        AdCallToAction adCallToAction = ((MontageAdsMediaInfo) C18N.A0p(singleMontageAd.A04)).A03;
        if (adCallToAction == null) {
            c26078CQv = null;
        } else {
            String strA00 = adCallToAction.A00();
            C24750yX.A0G(strA00, 1);
            c26078CQv = new C26078CQv();
            c26078CQv.A00 = strA00;
        }
        String str = singleMontageAd.A0B;
        C34076G3n c34076G3n = new C34076G3n(c34527Gaz, fbUserSession, gdi, singleMontageAd, c32773FbO);
        if (str == null || str.length() == 0 || c0x0 == null || AbstractC31971Xk.A00(context) || c0x0.A0a("BusinessProfilePopoverFragment") != null) {
            return;
        }
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("pageId", str);
        C30603EVs c30603EVs = new C30603EVs();
        c30603EVs.A03 = c34076G3n;
        c30603EVs.A02 = c26078CQv;
        c30603EVs.setArguments(bundleA0G);
        BusinessProfilePopoverFragment businessProfilePopoverFragment = new BusinessProfilePopoverFragment();
        businessProfilePopoverFragment.A00 = c30603EVs;
        businessProfilePopoverFragment.A0x(c0x0, "BusinessProfilePopoverFragment");
        C34107G5o c34107G5o = c35028GjL.A0B;
        c34107G5o.A05 = true;
        C34107G5o.A00(c34107G5o);
        GQH gqh = (GQH) c35028GjL.A08.get();
        String str2 = c35028GjL.A0C.A08;
        C62112rg c62112rgA0A = C18O.A0A(GQH.A00(gqh), "mn_story_ads_business_profile_open");
        if (c62112rgA0A.isSampled()) {
            ECF.A1N(c62112rgA0A, str2);
            c62112rgA0A.Beo();
        }
    }

    public void A01(int i) {
        EnumC113315Th enumC113315Th;
        C140926iV c140926iV;
        FbUserSession fbUserSession;
        Context context;
        Uri uri;
        if (i == R.id._name_removed__res_0x7f0b00d0 || i == 29) {
            enumC113315Th = EnumC113315Th.A0B;
        } else {
            if (i != R.id._name_removed__res_0x7f0b00d1 && i != 30) {
                if (i == R.id._name_removed__res_0x7f0b00d2 || i == 31) {
                    c140926iV = (C140926iV) this.A07.get();
                    fbUserSession = this.A04;
                    context = this.A01;
                    uri = this.A0C.A02;
                } else {
                    if (i != R.id._name_removed__res_0x7f0b00cf && i != 32) {
                        return;
                    }
                    c140926iV = (C140926iV) this.A07.get();
                    fbUserSession = this.A04;
                    context = this.A01;
                    uri = this.A0C.A01;
                }
                c140926iV.A0L(context, uri, fbUserSession, EnumC93794aH.A10);
                return;
            }
            GQH gqh = (GQH) this.A08.get();
            String str = this.A0C.A08;
            C62112rg c62112rgA0A = C18O.A0A(GQH.A00(gqh), "mn_story_ads_report_flow_click");
            if (c62112rgA0A.isSampled()) {
                ECF.A1N(c62112rgA0A, str);
                c62112rgA0A.Beo();
            }
            enumC113315Th = EnumC113315Th.A0L;
        }
        C35161Glb c35161Glb = new C35161Glb(this, 0);
        C0M4 c0m4 = this.A06;
        HRJ hrj = (HRJ) c0m4.get();
        FbUserSession fbUserSession2 = this.A04;
        ThreadKey threadKeyA02 = ((C51S) this.A09.get()).A02(Long.parseLong(this.A0C.A0B));
        hrj.D9n(this.A03, fbUserSession2, EnumC113335Tj.A13, threadKeyA02, enumC113315Th, this.A0C.A08);
        C34107G5o c34107G5o = this.A0B;
        c34107G5o.A09 = true;
        C34107G5o.A00(c34107G5o);
        ((HRJ) c0m4.get()).A5R(c35161Glb);
    }

    @Override // p000X.HQX
    public void BrI() {
    }

    @Override // p000X.HQX
    public void Brn(C62082rd c62082rd, SingleMontageAd singleMontageAd, int i) throws Resources.NotFoundException {
        this.A0C = singleMontageAd;
        FbUserSession fbUserSession = this.A04;
        View view = this.A02;
        View viewFindViewById = view.findViewById(R.id._name_removed__res_0x7f0b009a);
        Preconditions.checkNotNull(viewFindViewById);
        ((TextView) viewFindViewById).setText(this.A0C.A0D);
        C1C7.A04(fbUserSession, 163997);
        if (C18N.A1X(C1CO.A08(), 36311831070445610L)) {
            Preconditions.checkNotNull(viewFindViewById);
            ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
            layoutParams.width = -2;
            viewFindViewById.setLayoutParams(layoutParams);
        }
        ViewOnClickListenerC34508Gag.A00(viewFindViewById, this, fbUserSession, 8);
        int dimensionPixelSize = this.A01.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190061);
        boolean zIsEmpty = TextUtils.isEmpty(this.A0C.A07);
        SingleMontageAd singleMontageAd2 = this.A0C;
        C53512a1 c53512a1A05 = C53512a1.A05(new PicSquare(new PicSquareUrlWithSize(dimensionPixelSize, zIsEmpty ? singleMontageAd2.A0C : singleMontageAd2.A07)));
        View viewFindViewById2 = view.findViewById(R.id._name_removed__res_0x7f0b0099);
        Preconditions.checkNotNull(viewFindViewById2);
        ((UserTileView) viewFindViewById2).A03(c53512a1A05);
        ViewOnClickListenerC34508Gag.A00(viewFindViewById2, this, fbUserSession, 9);
        View viewFindViewById3 = this.A02.findViewById(R.id._name_removed__res_0x7f0b0de2);
        C29931Lm c29931LmA0J = ECF.A0J(fbUserSession, 163997);
        Preconditions.checkNotNull(viewFindViewById3);
        viewFindViewById3.setOnClickListener(new GaD(2, this, fbUserSession, c29931LmA0J));
        C1C7.A04(fbUserSession, 163997);
        if (C18N.A1X(C1CO.A08(), 36311831070314536L)) {
            View viewFindViewById4 = this.A02.findViewById(R.id._name_removed__res_0x7f0b0480);
            Preconditions.checkNotNull(viewFindViewById4);
            viewFindViewById4.setVisibility(0);
            ViewOnClickListenerC34508Gag.A00(viewFindViewById4, this, c62082rd, 10);
        }
    }

    @Override // p000X.HQX
    public void CG1() {
    }

    @Override // p000X.HQX
    public void CKL(boolean z) {
    }
}
