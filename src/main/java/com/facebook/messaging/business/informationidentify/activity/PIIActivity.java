package com.facebook.messaging.business.informationidentify.activity;

import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.ScrollView;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.http.interfaces.RequestPriority;
import com.facebook.litho.LithoView;
import com.facebook.messaging.business.common.calltoaction.model.CTAInformationIdentify;
import com.facebook.messaging.business.informationidentify.model.PIIQuestion;
import com.facebook.messaging.business.informationidentify.model.PIISinglePage;
import com.facebook.messaging.business.informationidentify.p031ui.PIICancelFormConfirmationDialogFragment;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbFrameLayout;
import com.google.common.collect.ImmutableList;
import java.util.AbstractCollection;
import java.util.BitSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import p000X.AbstractC08940Hq;
import p000X.AbstractC10760Rg;
import p000X.AbstractC1283062i;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22351AkC;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22356AkH;
import p000X.AbstractC272018e;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36438HSt;
import p000X.AbstractC36439HSu;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44814L6t;
import p000X.AbstractC77843jV;
import p000X.AbstractC88894Cm;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.AnonymousClass066;
import p000X.AnonymousClass271;
import p000X.AnonymousClass273;
import p000X.AnonymousClass277;
import p000X.BX2;
import p000X.C06T;
import p000X.C0A7;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C0X0;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1O9;
import p000X.C1OB;
import p000X.C25414BwE;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C28231Dh;
import p000X.C2GF;
import p000X.C2GG;
import p000X.C2H9;
import p000X.C2HE;
import p000X.C3jX;
import p000X.C41681s6;
import p000X.C45184LWe;
import p000X.C45761zk;
import p000X.C47752Mnb;
import p000X.C47753Mnc;
import p000X.C48174MvI;
import p000X.C48730NNz;
import p000X.C49400NnS;
import p000X.C49625Nrl;
import p000X.C4GG;
import p000X.C58462jc;
import p000X.C64352vo;
import p000X.C84783ws;
import p000X.C84793wt;
import p000X.C93974ab;
import p000X.C93994ad;
import p000X.ECE;
import p000X.ECF;
import p000X.EnumC34121dP;
import p000X.EnumC34131dQ;
import p000X.EnumC45451zD;
import p000X.LFS;
import p000X.LSs;
import p000X.LWn;
import p000X.Lh4;
import p000X.NFS;
import p000X.NLV;
import p000X.ViewOnClickListenerC48818NbV;

/* loaded from: classes9.dex */
public class PIIActivity extends FbFragmentActivity {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public InputMethodManager A04;
    public ScrollView A05;
    public C0X0 A06;
    public FbUserSession A07;
    public C58462jc A08;
    public LithoView A09;
    public LithoView A0A;
    public C3jX A0B;
    public LSs A0C;
    public LSs A0D;
    public PIISinglePage A0E;
    public NFS A0F;
    public FbFrameLayout A0G;
    public String A0H;
    public String A0I;
    public String A0J;
    public String A0K;
    public String A0L;
    public String A0M;
    public String A0N;
    public HashMap A0O;
    public HashSet A0P;
    public CTAInformationIdentify A0S;
    public final C0M4 A0e = AbstractC44814L6t.A0G();
    public final C0M4 A0Y = C271818c.A00(16710);
    public final C0M4 A0Z = C271818c.A00(132704);
    public final C0M4 A0b = AbstractC22352AkD.A0J(this, 99058);
    public final C0M4 A0c = AbstractC22352AkD.A0J(this, 99059);
    public final C0M4 A0X = AbstractC36437HSs.A0i(this);
    public final C0M4 A0a = C271918d.A00(132705);
    public final C0M4 A0W = C271918d.A00(67847);
    public final C0M4 A0d = AbstractC36436HSr.A0X();
    public boolean A0R = false;
    public final HashMap A0f = AnonymousClass001.A0w();
    public final LinkedList A0g = C18N.A11();
    public boolean A0Q = false;
    public final View.OnClickListener A0U = ViewOnClickListenerC48818NbV.A00(this, 68);
    public final View.OnClickListener A0T = ViewOnClickListenerC48818NbV.A00(this, 69);
    public final View.OnClickListener A0V = ViewOnClickListenerC48818NbV.A00(this, 70);

    public static C93974ab A1A(LithoView lithoView, PIIActivity pIIActivity, boolean z) {
        AnonymousClass271 anonymousClass271;
        C41681s6 c41681s6 = lithoView.A0A;
        String str = pIIActivity.A0J;
        boolean z2 = pIIActivity.A01 >= pIIActivity.A02 - 1;
        C93994ad c93994adA05 = C93974ab.A05(c41681s6);
        FbUserSession fbUserSession = pIIActivity.A07;
        AnonymousClass066.A00(fbUserSession);
        c93994adA05.A2P(fbUserSession);
        c93994adA05.A01.A0G = false;
        C0M4 c0m4 = pIIActivity.A0X;
        c93994adA05.A2R(ECF.A0v(c0m4));
        if (pIIActivity.A0Q) {
            anonymousClass271 = null;
        } else {
            AnonymousClass273 anonymousClass273A05 = AnonymousClass271.A05(c41681s6);
            C2GG c2ggA05 = C2GF.A05(c41681s6);
            c2ggA05.A2P(ECF.A0v(c0m4).B7P());
            c2ggA05.A2S(C01892.fb_ic_privacy_filled_16);
            AnonymousClass277 anonymousClass277 = AnonymousClass277.RIGHT;
            EnumC45451zD enumC45451zD = EnumC45451zD.A05;
            C18O.A13(c2ggA05, enumC45451zD, anonymousClass277);
            float fA02 = 0.0f;
            c2ggA05.A0Z(0.0f);
            c2ggA05.A0D();
            anonymousClass273A05.A2P(c2ggA05.A00);
            C2HE c2heA05 = C2H9.A05(c41681s6, 0);
            c2heA05.A2v(false);
            c2heA05.A2p(ECF.A0v(c0m4));
            c2heA05.A2q(str);
            C0M4 c0m42 = pIIActivity.A0a;
            c0m42.get();
            c2heA05.A2d();
            c2heA05.A2U();
            c2heA05.A0Z(0.0f);
            if (((C48174MvI) c0m42.get()).A01 && z) {
                fA02 = AbstractC165607oQ.A02(enumC45451zD);
            }
            c2heA05.A0y(fA02);
            AbstractC22355AkG.A1O(anonymousClass273A05, c2heA05);
            anonymousClass273A05.A2P((((C48174MvI) c0m42.get()).A01 && z) ? pIIActivity.A3F(c41681s6, z2) : null);
            AbstractC1283062i.A01(anonymousClass273A05, 2132344832);
            anonymousClass271 = anonymousClass273A05.A00;
        }
        c93994adA05.A2Q(anonymousClass271);
        c93994adA05.A0T();
        c93994adA05.A2S(EnumC34121dP.A03);
        c93994adA05.A2T(new LFS(pIIActivity, 4));
        c93994adA05.A0l(0.0f);
        return c93994adA05.A2N();
    }

    public static void A1B(PIIActivity pIIActivity) {
        if (TextUtils.isEmpty(pIIActivity.A0L)) {
            return;
        }
        String str = pIIActivity.A0L;
        String str2 = pIIActivity.A0K;
        String str3 = pIIActivity.A0H;
        int i = pIIActivity.A03;
        LinkedList linkedList = pIIActivity.A0g;
        HashMap map = pIIActivity.A0f;
        Integer num = C0RG.A00;
        String strA00 = C48730NNz.A00(num, str, str2, str3, map, linkedList, i);
        if (TextUtils.isEmpty(strA00) || TextUtils.isEmpty(pIIActivity.A0N) || TextUtils.isEmpty(pIIActivity.A0M)) {
            return;
        }
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putInt("form_num_screens", pIIActivity.A02);
        bundleA0G.putSerializable("user_input_data", map);
        pIIActivity.A0F.A01(bundleA0G, num, strA00, pIIActivity.A0N, pIIActivity.A0M, true);
    }

    public static void A1C(PIIActivity pIIActivity) {
        if (pIIActivity.A0B == C3jX.A08) {
            pIIActivity.finish();
            return;
        }
        String str = pIIActivity.A0I;
        PIICancelFormConfirmationDialogFragment pIICancelFormConfirmationDialogFragment = new PIICancelFormConfirmationDialogFragment();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("business_name", str);
        pIICancelFormConfirmationDialogFragment.setArguments(bundleA0G);
        pIICancelFormConfirmationDialogFragment.A00 = new C47752Mnb(pIIActivity);
        pIICancelFormConfirmationDialogFragment.A0x(pIIActivity.BH4(), PIICancelFormConfirmationDialogFragment.class.getName());
    }

    public static void A1D(PIIActivity pIIActivity, Integer num) {
        if (pIIActivity.A0B != C3jX.A08) {
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            GraphQlQueryParamSet.A00(AbstractC93734aB.A0Q(GraphQlCallInput.A02, pIIActivity.A0H, "form_id"), graphQlQueryParamSetA0U, "input");
            FbUserSession fbUserSession = pIIActivity.A07;
            AnonymousClass066.A00(fbUserSession);
            C1OB c1obA02 = C1O9.A02(fbUserSession);
            C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(Lh4.class, null, "MessengerPIIUserActionInfoQuery", null, "fbandroid", null, 1233031474, 0, 3429170697L, 3429170697L, false, true));
            AbstractC93754aD.A1B(c84793wtA0F, false);
            c84793wtA0F.A03.A01 = RequestPriority.INTERACTIVE;
            AbstractC93734aB.A1N(c84793wtA0F, 628899357744450L);
            AbstractC36439HSu.A0b(pIIActivity.A0e).A04(new C45184LWe(num, pIIActivity, 3), c1obA02.A03(c84793wtA0F), "messenger_PII_user_action_query");
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        this.A07 = AbstractC36438HSt.A0Z(this);
        C0M4 c0m4 = this.A0d;
        C18N.A0V(c0m4).markerStart(508639163);
        setContentView(C01932._name_removed__res_0x7f1e0649);
        this.A04 = (InputMethodManager) C28231Dh.A01(this, 131209);
        this.A0F = (NFS) AbstractC272018e.A05(132703);
        Bundle bundleA0B = AbstractC22356AkH.A0B(this);
        if (bundleA0B != null) {
            this.A0K = bundleA0B.getString("page_id");
            String string = bundleA0B.getString("user_id");
            this.A0S = (CTAInformationIdentify) bundleA0B.getParcelable(ECE.A00(544));
            this.A0B = AbstractC77843jV.A00(bundleA0B.getString("cta_type"));
            if (this.A0K != null && this.A0S != null) {
                this.A06 = BH4();
                CTAInformationIdentify cTAInformationIdentify = this.A0S;
                PIISinglePage pIISinglePage = cTAInformationIdentify.A00;
                this.A0E = pIISinglePage;
                if (pIISinglePage != null) {
                    String str = cTAInformationIdentify.A02;
                    AnonymousClass066.A00(str);
                    this.A01 = Integer.parseInt(str);
                    String str2 = this.A0S.A04;
                    AnonymousClass066.A00(str2);
                    this.A02 = Integer.parseInt(str2);
                    CTAInformationIdentify cTAInformationIdentify2 = this.A0S;
                    this.A0H = cTAInformationIdentify2.A03;
                    this.A00 = TextUtils.isEmpty(cTAInformationIdentify2.A01) ? getBaseContext().getColor(C01872._name_removed__res_0x7f1802a5) : Color.parseColor(AbstractC10760Rg.A0Z("#", this.A0S.A01));
                    C0M4 c0m42 = this.A0Z;
                    AbstractC44810L6p.A0M(c0m42).A02 = this.A0H;
                    AbstractC44810L6p.A0M(c0m42).A03 = this.A0K;
                    AbstractC44810L6p.A0M(c0m42).A06 = string;
                    C18P.A11(A2e(R.id._name_removed__res_0x7f0b114e), ECF.A0v(this.A0X));
                    this.A0J = this.A0E.A01;
                    this.A0R = false;
                    A3G();
                    this.A05 = (ScrollView) A2e(R.id._name_removed__res_0x7f0b117c);
                    this.A09 = (LithoView) A2e(R.id._name_removed__res_0x7f0b0f52);
                    this.A0G = (FbFrameLayout) A2e(R.id._name_removed__res_0x7f0b0cb4);
                    LithoView lithoView = this.A09;
                    lithoView.A10(A1A(lithoView, this, true));
                    this.A0A = (LithoView) A2e(R.id._name_removed__res_0x7f0b15bd);
                    if (((C48174MvI) this.A0a.get()).A01) {
                        this.A0A.setVisibility(8);
                    }
                    this.A0F.A01 = new C47753Mnc(this);
                    A1D(this, C0RG.A01);
                    return;
                }
            }
        }
        C18N.A0V(c0m4).markerEnd(508639163, (short) 433);
    }

    public C25414BwE A3F(C41681s6 c41681s6, boolean z) {
        int i;
        BX2 bx2A05 = C25414BwE.A05(c41681s6);
        FbUserSession fbUserSession = this.A07;
        AnonymousClass066.A00(fbUserSession);
        C25414BwE c25414BwE = bx2A05.A01;
        c25414BwE.A02 = fbUserSession;
        BitSet bitSet = bx2A05.A02;
        bitSet.set(1);
        c25414BwE.A00 = this.A0R ? this.A00 : C01872._name_removed__res_0x7f180036;
        bitSet.set(0);
        bx2A05.A01.A04 = ECF.A0v(this.A0X);
        bx2A05.A02.set(2);
        bx2A05.A01.A01 = z ? ((C45761zk) this.A0Y.get()).A04(EnumC34131dQ.A4n) : 0;
        if (this.A0Q) {
            i = 2132030505;
        } else {
            i = 2132030503;
            if (z) {
                i = 2132030509;
            }
        }
        String strA0P = c41681s6.A0P(i);
        C25414BwE c25414BwE2 = bx2A05.A01;
        c25414BwE2.A05 = strA0P;
        BitSet bitSet2 = bx2A05.A02;
        bitSet2.set(3);
        c25414BwE2.A03 = new C49625Nrl(this, 0);
        AbstractC88894Cm.A02(bitSet2, bx2A05.A03);
        bx2A05.A0D();
        return bx2A05.A01;
    }

    public void A3G() {
        C64352vo c64352voA00 = C64352vo.A00(27);
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, this.A0H, "form_id");
        c64352voA00.A0A(this.A0K, "page_id");
        c64352voA00.A07(AbstractC22351AkC.A00(691), 100);
        c64352voA00.A07(AbstractC22351AkC.A00(692), 100);
        GraphQlQueryParamSet.A00(c06tA0Q, c64352voA00.A00, "input");
        NLV.A00(this.A0Z, c64352voA00).A02("pii_initial_query_start", null);
        FbUserSession fbUserSession = this.A07;
        AnonymousClass066.A00(fbUserSession);
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        C84793wt c84793wtA0e = AbstractC36438HSt.A0e(c64352voA00);
        c84793wtA0e.A0F(false);
        c84793wtA0e.A03.A01 = RequestPriority.INTERACTIVE;
        AbstractC93734aB.A1N(c84793wtA0e, 628899357744450L);
        AbstractC36439HSu.A0b(this.A0e).A04(LWn.A00(this, 2), c1obA02.A03(c84793wtA0e), "messenger_PII_business_profile_query");
    }

    public void A3H() {
        C49400NnS c49400NnS = new C49400NnS();
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, this.A0H, "form_id");
        C06T.A00(c06tA0Q, Integer.valueOf(this.A01), "screen_index");
        GraphQlQueryParamSet.A00(c06tA0Q, c49400NnS.A01, "input");
        NLV.A00(this.A0Z, c49400NnS).A02("pii_single_page_query_start", null);
        FbUserSession fbUserSession = this.A07;
        AnonymousClass066.A00(fbUserSession);
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        C84793wt c84793wt = (C84793wt) c49400NnS.ACR();
        c84793wt.A04 = 0L;
        c84793wt.A0F(false);
        c84793wt.A03.A01 = RequestPriority.INTERACTIVE;
        AbstractC93734aB.A1N(c84793wt, 628899357744450L);
        AbstractC36439HSu.A0b(this.A0e).A04(LWn.A00(this, 1), c1obA02.A03(c84793wt), "messenger_PII_form_query");
    }

    public void A3I(View.OnClickListener onClickListener, String str, String str2) {
        View viewFindViewById = findViewById(R.id._name_removed__res_0x7f0b114f);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(0);
            TextView textView = (TextView) findViewById(R.id._name_removed__res_0x7f0b1151);
            AnonymousClass066.A00(textView);
            textView.setText(str);
            AbstractC22355AkG.A16(textView, ECF.A0v(this.A0X));
            textView.setVisibility(0);
            TextView textView2 = (TextView) findViewById(R.id._name_removed__res_0x7f0b1150);
            if (TextUtils.isEmpty(str2)) {
                AnonymousClass066.A00(textView2);
                textView2.setVisibility(8);
                return;
            }
            AnonymousClass066.A00(textView2);
            textView2.setText(str2);
            textView2.setVisibility(0);
            if (onClickListener != null) {
                textView2.setOnClickListener(onClickListener);
            }
        }
    }

    public void A3J(ImmutableList immutableList) {
        LinkedList linkedList;
        int i;
        while (true) {
            linkedList = this.A0g;
            int size = linkedList.size();
            i = this.A01;
            if (size > i) {
                break;
            } else {
                linkedList.add(C18N.A11());
            }
        }
        Object obj = linkedList.get(i);
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            PIIQuestion pIIQuestion = (PIIQuestion) it.next();
            AnonymousClass066.A00(obj);
            ((AbstractCollection) obj).add(pIIQuestion.A02);
        }
    }

    public void A3K(boolean z) {
        this.A0C = (LSs) this.A06.A0a(String.valueOf(this.A01));
        int i = this.A01;
        int i2 = i - 1;
        if (z) {
            i2 = i + 1;
        }
        this.A01 = i2;
        LSs lSs = (LSs) this.A06.A0a(String.valueOf(i2));
        this.A0D = lSs;
        if (lSs == null) {
            A3H();
            return;
        }
        C0A7 c0a7A0F = ECF.A0F(this.A06);
        c0a7A0F.A0K(this.A0C);
        c0a7A0F.A0N(this.A0D);
        c0a7A0F.A06();
        this.A0C = this.A0D;
        LithoView lithoView = this.A0A;
        lithoView.A10(A3F(lithoView.A0A, this.A01 >= this.A02 - 1));
        HashSet hashSet = this.A0P;
        if (hashSet == null || !C18O.A1Z(hashSet, this.A01)) {
            return;
        }
        this.A0C.A1X(this.A0O);
        this.A0P.remove(Integer.valueOf(this.A01));
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        if (this.A01 > 0) {
            A3K(false);
        } else {
            A1C(this);
        }
    }
}
