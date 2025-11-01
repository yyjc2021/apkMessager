package com.facebook.messaging.nativepagereply.privatereply.commentview.activity;

import android.content.Intent;
import android.os.Bundle;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.collapse.event.DeactivatePluginsAndSoftInputEvent;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.Executor;
import p000X.AbstractC08940Hq;
import p000X.AbstractC147176tm;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165627oS;
import p000X.AbstractC167517se;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22361AkM;
import p000X.AbstractC22363AkO;
import p000X.AbstractC22364AkP;
import p000X.AbstractC272018e;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.BOZ;
import p000X.C0RU;
import p000X.C0X0;
import p000X.C120855mo;
import p000X.C137236bs;
import p000X.C145196qB;
import p000X.C146356sR;
import p000X.C146756t5;
import p000X.C146836tE;
import p000X.C187458rp;
import p000X.C188458uW;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C194679Gh;
import p000X.C1C7;
import p000X.C23675BHk;
import p000X.C23682BHr;
import p000X.C23683BHs;
import p000X.C23684BHt;
import p000X.C23685BHu;
import p000X.C23686BHv;
import p000X.C23687BHw;
import p000X.C24750yX;
import p000X.C24769Bl8;
import p000X.C271918d;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C27461CvV;
import p000X.C28012DIj;
import p000X.C28018DIp;
import p000X.C36453HTn;
import p000X.C41681s6;
import p000X.C45761zk;
import p000X.C49332Fj;
import p000X.C84783ws;
import p000X.C84793wt;
import p000X.C866641o;
import p000X.C95214d3;
import p000X.CVh;
import p000X.DW7;
import p000X.DXB;
import p000X.De0;
import p000X.HT4;
import p000X.HU6;
import p000X.NQ3;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class PrivateReplyCommentViewActivity extends FbFragmentActivity {
    public FbUserSession A00;
    public C41681s6 A01;
    public LithoView A02;
    public C120855mo A03;
    public BOZ A04;
    public C23687BHw A05;
    public C137236bs A06;
    public C145196qB A07;
    public LithoView A08;
    public final C27461CvV A09 = new C27461CvV(this);
    public CVh composerController;

    public static final C24769Bl8 A1A(C41681s6 c41681s6, PrivateReplyCommentViewActivity privateReplyCommentViewActivity) {
        String str;
        HT4 ht4A0J;
        HT4 ht4A0O;
        HT4 ht4A0J2;
        HT4 ht4A0O2;
        HT4 ht4A0J3;
        C271918d c271918dA0Q = AbstractC22358AkJ.A0Q(c41681s6, 66203);
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        C23687BHw c23687BHw = privateReplyCommentViewActivity.A05;
        C194679Gh c194679Gh = null;
        if (c23687BHw != null && (ht4A0J = C18N.A0J(c23687BHw, C23686BHv.class, -603244481, 452557630)) != null && (ht4A0O = AbstractC22353AkE.A0O(ht4A0J, C23685BHu.class, 1555731783, 2057131022, 2056217035)) != null && (ht4A0J2 = C18N.A0J(ht4A0O, C23684BHt.class, -594341906, -1372665018)) != null && (ht4A0O2 = AbstractC22353AkE.A0O(ht4A0J2, C23683BHs.class, 410302901, 512924796, 1442188424)) != null && (ht4A0J3 = C18N.A0J(ht4A0O2, C23682BHr.class, 1285028280, 487058813)) != null) {
            c194679Gh = (C194679Gh) AbstractC165607oQ.A0H(ht4A0J3, C194679Gh.class, 17745340, -1772472067);
        }
        FbUserSession fbUserSessionA0B = AbstractC22361AkM.A0B(privateReplyCommentViewActivity);
        C866641o c866641o = (C866641o) AbstractC272018e.A05(32913);
        BOZ boz = privateReplyCommentViewActivity.A04;
        if (boz == null) {
            str = "commItemPart";
        } else {
            MigColorScheme migColorSchemeA0j = AbstractC22354AkF.A0j(c271918dA0Q);
            C188458uW c188458uW = new C188458uW(privateReplyCommentViewActivity, 48);
            C0X0 c0x0BH4 = privateReplyCommentViewActivity.BH4();
            C120855mo c120855mo = privateReplyCommentViewActivity.A03;
            if (c120855mo != null) {
                AbstractC22363AkO.A0u(1, fbUserSessionA0B, migColorSchemeA0j, c866641o, c45761zkA0O);
                C24750yX.A0G(c0x0BH4, 8);
                C24769Bl8 c24769Bl8 = new C24769Bl8();
                c24769Bl8.A01 = fbUserSessionA0B;
                c24769Bl8.A06 = c194679Gh;
                c24769Bl8.A05 = boz;
                c24769Bl8.A07 = migColorSchemeA0j;
                c24769Bl8.A04 = c866641o;
                c24769Bl8.A02 = c45761zkA0O;
                c24769Bl8.A08 = c188458uW;
                c24769Bl8.A00 = c0x0BH4;
                c24769Bl8.A03 = c120855mo;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c24769Bl8;
            }
            str = "lazyListViewController";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        String str;
        String strA0m;
        Object objA02;
        super.A31(bundle);
        this.A00 = AbstractC22361AkM.A0B(this);
        this.A03 = new C120855mo();
        Intent intent = getIntent();
        if (intent != null && (objA02 = NQ3.A02(intent.getExtras(), "extra_comm_item")) != null && (objA02 instanceof BOZ)) {
            this.A04 = (BOZ) objA02;
        }
        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(this);
        this.A01 = c41681s6A0L;
        LithoView lithoView = new LithoView(this, (AttributeSet) null);
        lithoView.setLayoutParams(new LinearLayout.LayoutParams(-1, -1, 1.0f));
        lithoView.A10(A1A(c41681s6A0L, this));
        C18P.A11(lithoView, AbstractC165627oS.A0o(AbstractC22364AkP.A0L(c41681s6A0L)));
        this.A02 = lithoView;
        this.A06 = new C137236bs(this);
        LithoView lithoView2 = new LithoView(this, (AttributeSet) null);
        lithoView2.setLayoutParams(new LinearLayout.LayoutParams(-1, -2, 0.0f));
        this.A08 = lithoView2;
        LithoView lithoView3 = this.A02;
        if (lithoView3 == null) {
            str = "postLithoView";
        } else {
            C137236bs c137236bs = this.A06;
            if (c137236bs != null) {
                C145196qB c145196qB = new C145196qB(c137236bs);
                c145196qB.setOrientation(1);
                c145196qB.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
                c145196qB.addView(lithoView3);
                c145196qB.addView(lithoView2);
                this.A07 = c145196qB;
                String str2 = "linearLayoutRootView";
                setContentView(c145196qB);
                FbUserSession fbUserSession = this.A00;
                str = "fbUserSession";
                if (fbUserSession != null) {
                    ((C36453HTn) C1C7.A02(null, fbUserSession, 115244)).A01(this);
                    C145196qB c145196qB2 = this.A07;
                    if (c145196qB2 != null) {
                        c145196qB2.post(new De0(this));
                        C137236bs c137236bs2 = this.A06;
                        if (c137236bs2 == null) {
                            str2 = "composerContext";
                        } else {
                            LithoView lithoView4 = this.A08;
                            if (lithoView4 == null) {
                                C24750yX.A0O("composerView");
                            } else {
                                ThreadKey threadKeyA0N = ThreadKey.A0N(0L, 0L);
                                BOZ boz = this.A04;
                                if (boz == null) {
                                    str2 = "commItemPart";
                                } else {
                                    C27461CvV c27461CvV = this.A09;
                                    FbUserSession fbUserSession2 = this.A00;
                                    if (fbUserSession2 != null) {
                                        C24750yX.A0G(c27461CvV, 6);
                                        CVh cVh = new CVh();
                                        cVh.A00 = this;
                                        cVh.A07 = c137236bs2;
                                        cVh.A03 = lithoView4;
                                        cVh.A04 = threadKeyA0N;
                                        cVh.A05 = boz;
                                        cVh.A06 = c27461CvV;
                                        cVh.A01 = fbUserSession2;
                                        C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(new C187458rp(cVh, 43));
                                        cVh.A02 = c49332FjA0b;
                                        C146836tE c146836tEA0p = AbstractC22354AkF.A0p(c137236bs2);
                                        DXB dxb = new DXB();
                                        dxb.A00 = this;
                                        dxb.A06 = lithoView4;
                                        dxb.A07 = threadKeyA0N;
                                        dxb.A08 = boz;
                                        dxb.A05 = c49332FjA0b;
                                        dxb.A09 = c27461CvV;
                                        dxb.A01 = fbUserSession2;
                                        C41681s6 c41681s6A0L2 = AbstractC22352AkD.A0L(this);
                                        dxb.A04 = c41681s6A0L2;
                                        dxb.A0B = new C146356sR(c41681s6A0L2);
                                        dxb.A0C = AbstractC147176tm.A00(((C146756t5) C273418w.A0D(C273318u.A01(this, 81960))).A00());
                                        dxb.A02 = C273318u.A01(this, 82801);
                                        dxb.A03 = C273318u.A00(69006);
                                        dxb.A0A = Capabilities.A02;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        c146836tEA0p.A02 = dxb;
                                        c146836tEA0p.A00(this);
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        this.composerController = cVh;
                                        BOZ boz2 = this.A04;
                                        if (boz2 == null) {
                                            str = "commItemPart";
                                        } else {
                                            HT4 ht4A0J = C18N.A0J(boz2, C23675BHk.class, 1014891912, 1389715613);
                                            if (ht4A0J != null && (strA0m = ht4A0J.A0m()) != null) {
                                                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                                                graphQlQueryParamSetA0U.A06("commItemID", strA0m);
                                                C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C23687BHw.class, null, "PrivateReplyCommentDetailQuery", null, "fbandroid", null, 1377368718, 0, 4108750371L, 4108750371L, false, true));
                                                Executor executorA1F = AbstractC93734aB.A1F(16398);
                                                C95214d3 c95214d3 = (C95214d3) AbstractC272018e.A07(this, 49455);
                                                FbUserSession fbUserSession3 = this.A00;
                                                if (fbUserSession3 != null) {
                                                    c95214d3.A0A(fbUserSession3, C28012DIj.A00, new C28018DIp(this, 16), c84793wtA0F, executorA1F);
                                                }
                                            }
                                            C145196qB c145196qB3 = this.A07;
                                            if (c145196qB3 != null) {
                                                DW7.A00(new HU6(c145196qB3), this, 5);
                                                return;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        C24750yX.A0O(str2);
                    } else {
                        C24750yX.A0O(str2);
                    }
                }
                throw C0RU.createAndThrow();
            }
            str = "composerContext";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    @NeverInline
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        super.onBackPressed();
        CVh cVh = this.composerController;
        if (cVh == null) {
            C24750yX.A0O("composerController");
            throw C0RU.createAndThrow();
        }
        AbstractC167517se.A02(cVh.A07, DeactivatePluginsAndSoftInputEvent.A03);
        finish();
    }
}
