package com.facebook.messaging.neue.nux.messenger;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.contacts.upload.ContactsUploadRunner;
import com.facebook.litho.LithoView;
import com.facebook.messaging.neue.nux.NuxFragment;
import com.facebook.messaging.neue.nux.annotations.INeueNuxMilestoneFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.runtimepermissions.RequestPermissionsConfig;
import com.facebook.user.model.User;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.base.Preconditions;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import p000X.AbstractC165617oR;
import p000X.AbstractC165627oS;
import p000X.AbstractC22360AkL;
import p000X.AbstractC272018e;
import p000X.AbstractC28041Cc;
import p000X.AbstractC44811L6q;
import p000X.AbstractC44812L6r;
import p000X.AbstractC44813L6s;
import p000X.AbstractC44815L6u;
import p000X.AbstractC47219MeS;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0DK;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C18M;
import p000X.C18N;
import p000X.C18P;
import p000X.C1A9;
import p000X.C1C7;
import p000X.C1CO;
import p000X.C1GB;
import p000X.C1QL;
import p000X.C1YB;
import p000X.C24750yX;
import p000X.C25132Bqz;
import p000X.C26D;
import p000X.C26u;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C27801Bb;
import p000X.C28051Cd;
import p000X.C28061Ce;
import p000X.C29051Hk;
import p000X.C29X;
import p000X.C29Y;
import p000X.C30841Pv;
import p000X.C32965Fg9;
import p000X.C33291be;
import p000X.C37178Hjw;
import p000X.C3K5;
import p000X.C40461pg;
import p000X.C47768Mns;
import p000X.C48198Mvn;
import p000X.C48312Mz6;
import p000X.C48403N2z;
import p000X.C48637NDp;
import p000X.C48c;
import p000X.C49607NrM;
import p000X.C49608NrN;
import p000X.C49627Nrn;
import p000X.C49946O5f;
import p000X.C51p;
import p000X.C61672qw;
import p000X.C6F3;
import p000X.C93914aV;
import p000X.C93934aX;
import p000X.ECE;
import p000X.ECF;
import p000X.ECG;
import p000X.ECI;
import p000X.HXU;
import p000X.L7Y;
import p000X.LFS;
import p000X.MSV;
import p000X.N1W;
import p000X.N3U;
import p000X.N61;
import p000X.NDR;
import p000X.ViewOnClickListenerC48818NbV;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NeueNuxContactImportFragment extends NuxFragment implements CallerContextable, INeueNuxMilestoneFragment {
    public static final RequestPermissionsConfig A0N;
    public static final String[] A0O = {"android.permission.WRITE_CONTACTS", "android.permission.READ_CONTACTS", "android.permission.GET_ACCOUNTS"};
    public FbUserSession A00;
    public NDR A01;
    public ContactsUploadRunner A02;
    public C48403N2z A03;
    public LithoView A04;
    public N3U A05;
    public MSV A06;
    public C51p A07;
    public Integer A08;
    public final C0M4 A0L = C271918d.A00(115370);
    public final C0M4 A0M = C271818c.A00(132373);
    public final C0M4 A0K = AbstractC93744aC.A0F();
    public final C0M4 A0F = C271818c.A00(132390);
    public final C0M4 A0G = C271818c.A00(132398);
    public boolean A09 = false;
    public final View.OnClickListener A0B = ViewOnClickListenerC48818NbV.A00(this, 84);
    public final View.OnClickListener A0C = ViewOnClickListenerC48818NbV.A00(this, 85);
    public final View.OnClickListener A0D = ViewOnClickListenerC48818NbV.A00(this, 86);
    public final View.OnClickListener A0E = ViewOnClickListenerC48818NbV.A00(this, 87);
    public final C47768Mns A0J = new C47768Mns(this);
    public final C0M4 A0H = ECF.A0V(this, 132372);
    public final C0M4 A0I = new C27801Bb(this, 49494);
    public boolean A0A = false;

    static {
        C6F3 c6f3 = new C6F3();
        c6f3.A00 = 1;
        c6f3.A05 = true;
        A0N = new RequestPermissionsConfig(c6f3);
    }

    public static void A01(NeueNuxContactImportFragment neueNuxContactImportFragment) {
        AbstractC44811L6q.A11(neueNuxContactImportFragment, neueNuxContactImportFragment.A05);
        AbstractC44813L6s.A19(AbstractC93754aD.A0K(), "friend_finder_legal_skip", AbstractC47219MeS.A00(neueNuxContactImportFragment.A08));
        NDR ndr = neueNuxContactImportFragment.A01;
        Preconditions.checkNotNull(ndr);
        C0M4 c0m4 = ndr.A02;
        FbSharedPreferences fbSharedPreferencesA0Q = C18N.A0Q(c0m4);
        C0M4 c0m42 = ndr.A01;
        C29051Hk c29051HkA0U = AbstractC44815L6u.A0U(c0m42);
        C28061Ce c28061Ce = AbstractC28041Cc.A0B;
        int iA05 = C18N.A05(fbSharedPreferencesA0Q, c29051HkA0U.A03(c28061Ce, "contacts_upload/continuous_import_upsell_decline_count")) + 1;
        C48c c48cA0V = C18P.A0V(c0m4);
        c48cA0V.CkB(AbstractC44815L6u.A0U(c0m42).A03(c28061Ce, "contacts_upload/continuous_import_upsell_decline_ms"), C18P.A0D(ndr.A00));
        c48cA0V.Ck8(AbstractC44815L6u.A0U(c0m42).A03(c28061Ce, "contacts_upload/continuous_import_upsell_decline_count"), iA05);
        if (iA05 >= 2) {
            c48cA0V.Ck8(AbstractC44815L6u.A0U(c0m42).A03(c28061Ce, "contacts_upload/continuous_import_upsell_completed_version"), 1);
        }
        c48cA0V.commit();
        neueNuxContactImportFragment.A1e(null, "nux_contact_import_not_now");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0064 A[Catch: all -> 0x0115, TryCatch #0 {, blocks: (B:7:0x001b, B:9:0x001f, B:11:0x0025, B:12:0x002b, B:14:0x0037, B:16:0x003b, B:19:0x0043, B:21:0x004c, B:23:0x0054, B:26:0x005b, B:28:0x0064, B:29:0x0080, B:44:0x00d3, B:32:0x00b6), top: B:80:0x001b }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b6 A[Catch: all -> 0x0115, TryCatch #0 {, blocks: (B:7:0x001b, B:9:0x001f, B:11:0x0025, B:12:0x002b, B:14:0x0037, B:16:0x003b, B:19:0x0043, B:21:0x004c, B:23:0x0054, B:26:0x005b, B:28:0x0064, B:29:0x0080, B:44:0x00d3, B:32:0x00b6), top: B:80:0x001b }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x013f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A02(NeueNuxContactImportFragment neueNuxContactImportFragment) {
        boolean z;
        C1GB c1gbA2N;
        String strA0l;
        SpannableString spannableStringA01;
        FragmentActivity activity;
        boolean z2;
        C30841Pv c30841PvA0O;
        String strA04;
        C49946O5f c49946O5fA0M;
        C48403N2z c48403N2z;
        if (neueNuxContactImportFragment.A04 != null) {
            Preconditions.checkNotNull(neueNuxContactImportFragment.A00);
            if (C18N.A1X(C1CO.A08(), 2342164362225010153L)) {
                synchronized (neueNuxContactImportFragment) {
                    if (!neueNuxContactImportFragment.A09) {
                        Context context = neueNuxContactImportFragment.getContext();
                        if (context == null) {
                            neueNuxContactImportFragment.A1e(null, null);
                        } else {
                            boolean zEquals = C0RG.A01.equals(neueNuxContactImportFragment.A08);
                            if (!zEquals || (c48403N2z = neueNuxContactImportFragment.A03) == null) {
                                z2 = false;
                                c30841PvA0O = AbstractC44812L6r.A0O();
                                strA04 = ConstantsKt.CAMERA_ID_FRONT;
                                if (c30841PvA0O != null && ((strA04 = c30841PvA0O.A04(C1QL.A2j)) == null || strA04.isEmpty())) {
                                    strA04 = ConstantsKt.CAMERA_ID_FRONT;
                                }
                                HXU.A00(context);
                                if (neueNuxContactImportFragment.A05()) {
                                    c49946O5fA0M = AbstractC165627oS.A0M();
                                } else {
                                    C48198Mvn c48198Mvn = new C48198Mvn();
                                    Integer numValueOf = Integer.valueOf(R.anim._name_removed__res_0x7f01001c);
                                    Integer numValueOf2 = Integer.valueOf(R.anim._name_removed__res_0x7f01001f);
                                    c48198Mvn.A08 = numValueOf;
                                    c48198Mvn.A09 = numValueOf2;
                                    c49946O5fA0M = new C49946O5f(c48198Mvn);
                                }
                                C0M4 c0m4 = neueNuxContactImportFragment.A0F;
                                c0m4.get();
                                C272118f.A01(147640);
                                HashMap mapA0w = AnonymousClass001.A0w();
                                HashMap mapA0w2 = AnonymousClass001.A0w();
                                HashMap mapA0w3 = AnonymousClass001.A0w();
                                new BitSet(0);
                                AbstractC93734aB.A1U("hide_navbar", mapA0w, !zEquals);
                                AbstractC93734aB.A1U("is_ccu_enable", mapA0w, z2);
                                mapA0w.put("family_device_id", strA04);
                                int iIntValue = neueNuxContactImportFragment.A08.intValue();
                                String str = iIntValue == 0 ? iIntValue != 1 ? iIntValue != 2 ? iIntValue != 4 ? XplatRemoteAsset.UNKNOWN : "messenger_internal_tool" : "messenger_ccu_qp" : "settings" : "nux_ci";
                                c0m4.get();
                                mapA0w.put(Property.SYMBOL_Z_ORDER_SOURCE, str);
                                FbUserSession fbUserSession = neueNuxContactImportFragment.A00;
                                Preconditions.checkNotNull(fbUserSession);
                                AbstractC93734aB.A1U("is_pbj_enabled", mapA0w, C18N.A1X(AbstractC93734aB.A0o(fbUserSession, 0), 72340963095484612L));
                                HashMap mapA01 = C3K5.A01(mapA0w);
                                ArrayList arrayListA0t = AnonymousClass001.A0t();
                                HashMap mapA0w4 = AnonymousClass001.A0w();
                                mapA0w4.putAll(mapA0w3);
                                L7Y.A02(context, c49946O5fA0M, "com.bloks.www.messenger.bloks.contact_import", arrayListA0t, mapA0w4, mapA0w2, mapA01);
                                neueNuxContactImportFragment.A09 = true;
                                ((N1W) neueNuxContactImportFragment.A0G.get()).A00(false);
                            } else {
                                z2 = true;
                                if (!c48403N2z.A02()) {
                                }
                                c30841PvA0O = AbstractC44812L6r.A0O();
                                strA04 = ConstantsKt.CAMERA_ID_FRONT;
                                if (c30841PvA0O != null) {
                                    strA04 = ConstantsKt.CAMERA_ID_FRONT;
                                }
                                HXU.A00(context);
                                if (neueNuxContactImportFragment.A05()) {
                                }
                                C0M4 c0m42 = neueNuxContactImportFragment.A0F;
                                c0m42.get();
                                C272118f.A01(147640);
                                HashMap mapA0w5 = AnonymousClass001.A0w();
                                HashMap mapA0w22 = AnonymousClass001.A0w();
                                HashMap mapA0w32 = AnonymousClass001.A0w();
                                new BitSet(0);
                                AbstractC93734aB.A1U("hide_navbar", mapA0w5, !zEquals);
                                AbstractC93734aB.A1U("is_ccu_enable", mapA0w5, z2);
                                mapA0w5.put("family_device_id", strA04);
                                int iIntValue2 = neueNuxContactImportFragment.A08.intValue();
                                if (iIntValue2 == 0) {
                                }
                                c0m42.get();
                                mapA0w5.put(Property.SYMBOL_Z_ORDER_SOURCE, str);
                                FbUserSession fbUserSession2 = neueNuxContactImportFragment.A00;
                                Preconditions.checkNotNull(fbUserSession2);
                                AbstractC93734aB.A1U("is_pbj_enabled", mapA0w5, C18N.A1X(AbstractC93734aB.A0o(fbUserSession2, 0), 72340963095484612L));
                                HashMap mapA012 = C3K5.A01(mapA0w5);
                                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                                HashMap mapA0w42 = AnonymousClass001.A0w();
                                mapA0w42.putAll(mapA0w32);
                                L7Y.A02(context, c49946O5fA0M, "com.bloks.www.messenger.bloks.contact_import", arrayListA0t2, mapA0w42, mapA0w22, mapA012);
                                neueNuxContactImportFragment.A09 = true;
                                ((N1W) neueNuxContactImportFragment.A0G.get()).A00(false);
                            }
                        }
                    }
                }
                return;
            }
            MigColorScheme migColorScheme = (MigColorScheme) AbstractC272018e.A07(neueNuxContactImportFragment.requireContext(), 66203);
            Integer num = C0RG.A01;
            boolean zEquals2 = num.equals(neueNuxContactImportFragment.A08);
            if (zEquals2) {
                C48403N2z c48403N2z2 = neueNuxContactImportFragment.A03;
                Preconditions.checkNotNull(c48403N2z2);
                z = c48403N2z2.A02();
            }
            if (neueNuxContactImportFragment.A05() && (activity = neueNuxContactImportFragment.getActivity()) != null) {
                activity.overridePendingTransition(R.anim._name_removed__res_0x7f01001c, R.anim._name_removed__res_0x7f01001f);
            }
            if (zEquals2) {
                C93934aX c93934aXA05 = C93914aV.A05(neueNuxContactImportFragment.A04.A0A);
                c93934aXA05.A2c(false);
                c93934aXA05.A2S(2132029397);
                c93934aXA05.A2P();
                c93934aXA05.A2T(migColorScheme);
                LFS.A00(c93934aXA05, neueNuxContactImportFragment, 7);
                c1gbA2N = c93934aXA05.A2N();
            } else {
                c1gbA2N = null;
            }
            LithoView lithoView = neueNuxContactImportFragment.A04;
            C26u c26uA01 = C26D.A01(lithoView.A0A, null, 0);
            c26uA01.A0Y(1.0f);
            c26uA01.A2P(c1gbA2N);
            float f = C25132Bqz.A0D;
            FbUserSession fbUserSession3 = neueNuxContactImportFragment.A00;
            Preconditions.checkNotNull(fbUserSession3);
            Context contextRequireContext = neueNuxContactImportFragment.requireContext();
            C33291be c33291be = new C33291be();
            c33291be.A01 = Integer.valueOf(C01892.contact_upload_light);
            c33291be.A00 = Integer.valueOf(C01892.contact_upload_dark);
            Drawable drawable = contextRequireContext.getDrawable(AnonymousClass001.A01(migColorScheme.CsK(c33291be.A00())));
            MSV msv = neueNuxContactImportFragment.A06;
            Preconditions.checkNotNull(msv);
            FbUserSession fbUserSession4 = neueNuxContactImportFragment.A00;
            Preconditions.checkNotNull(fbUserSession4);
            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A0B(fbUserSession4, 0);
            if (mobileConfigUnsafeContext.Ac4(36319325787405503L)) {
                strA0l = mobileConfigUnsafeContext.BGD(36882275742057822L);
            } else {
                Context context2 = msv.A00;
                strA0l = AbstractC93744aC.A0l(context2.getResources(), AbstractC22360AkL.A0q(context2), 2132029396);
            }
            C24750yX.A0C(strA0l);
            MSV msv2 = neueNuxContactImportFragment.A06;
            FbUserSession fbUserSession5 = neueNuxContactImportFragment.A00;
            Preconditions.checkNotNull(fbUserSession5);
            View.OnClickListener onClickListener = neueNuxContactImportFragment.A0B;
            boolean zA0Q = C24750yX.A0Q(0, fbUserSession5, onClickListener);
            C48312Mz6 c48312Mz6 = (C48312Mz6) AbstractC93744aC.A0f(msv2.A01, 115520);
            MobileConfigUnsafeContext mobileConfigUnsafeContext2 = (MobileConfigUnsafeContext) C1CO.A08();
            boolean zAc4 = mobileConfigUnsafeContext2.Ac4(36319325787405503L);
            boolean zA06 = ((C1A9) C273418w.A0D(msv2.A02)).A06(16, false);
            if (zAc4) {
                String strBGD = mobileConfigUnsafeContext2.BGD(zA06 ? 36882275741926748L : 36882275741992285L);
                C24750yX.A0F(strBGD);
                C49607NrM c49607NrM = new C49607NrM(onClickListener);
                Object objA09 = AbstractC272018e.A09(c48312Mz6.A01, 66203);
                Context context3 = c48312Mz6.A00;
                C0DK c0dkA0M = AbstractC44812L6r.A0M(context3);
                c0dkA0M.A03(StringFormatUtil.formatStrLocaleSafe("%s %s", strBGD, "[[learn_more_link]]"));
                c0dkA0M.A06(new C37178Hjw(3, objA09, c49607NrM, c48312Mz6), "[[learn_more_link]]", ECG.A0v(context3, 2132029721), 33);
                spannableStringA01 = c0dkA0M.A00();
            } else {
                spannableStringA01 = c48312Mz6.A01(new C49608NrN(onClickListener), zA06 ? 2132029388 : 2132029392);
            }
            View.OnClickListener onClickListener2 = neueNuxContactImportFragment.A0E;
            View.OnClickListener onClickListener3 = neueNuxContactImportFragment.A0C;
            View.OnClickListener onClickListener4 = neueNuxContactImportFragment.A0D;
            C29Y c29y = C29X.A02;
            C29X c29x = new C29X(null, new C61672qw(num, 1.0f, zA0Q ? 1 : 0));
            C24750yX.A0H(fbUserSession3, zA0Q ? 1 : 0, drawable);
            C24750yX.A0G(spannableStringA01, 5);
            AbstractC165617oR.A1V(onClickListener2, 9, onClickListener3);
            C24750yX.A0G(onClickListener4, 12);
            C25132Bqz c25132Bqz = new C25132Bqz();
            c25132Bqz.A07 = fbUserSession3;
            c25132Bqz.A02 = drawable;
            c25132Bqz.A0B = strA0l;
            c25132Bqz.A0C = z;
            c25132Bqz.A0A = spannableStringA01;
            c25132Bqz.A09 = migColorScheme;
            c25132Bqz.A00 = 2132029724;
            c25132Bqz.A01 = 2132029723;
            c25132Bqz.A03 = onClickListener2;
            c25132Bqz.A04 = onClickListener;
            c25132Bqz.A05 = onClickListener3;
            c25132Bqz.A06 = onClickListener4;
            c25132Bqz.A08 = c29x;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c26uA01.A2P(c25132Bqz);
            lithoView.A10(c26uA01.A00);
        }
    }

    public static void A03(NeueNuxContactImportFragment neueNuxContactImportFragment, int i) {
        if (neueNuxContactImportFragment.getContext() != null) {
            FbUserSession fbUserSession = neueNuxContactImportFragment.A00;
            Preconditions.checkNotNull(fbUserSession);
            ((C32965Fg9) C1C7.A02(neueNuxContactImportFragment.getContext(), fbUserSession, 99070)).A01(i);
        }
    }

    public static void A04(NeueNuxContactImportFragment neueNuxContactImportFragment, String str) {
        if (C0RG.A0Y.equals(neueNuxContactImportFragment.A08)) {
            neueNuxContactImportFragment.A0L.get();
            Preconditions.checkNotNull(neueNuxContactImportFragment.A00);
            N61.A00("contact_importer", str, ((C48637NDp) neueNuxContactImportFragment.A0M.get()).A02);
        }
    }

    private boolean A05() {
        if (AbstractC272018e.A05(66265) == null) {
            return false;
        }
        C28051Cd c28051CdA0S = C18N.A0S(C1YB.A02, ((User) AbstractC272018e.A05(66265)).A17);
        C0M4 c0m4 = this.A0K;
        boolean zAc7 = C18N.A0Q(c0m4).Ac7(c28051CdA0S, false);
        AbstractC93754aD.A1G(C18N.A0Q(c0m4), c28051CdA0S);
        return zAc7;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x003f  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onActivityCreated(Bundle bundle) {
        int i;
        int iA02 = C0DX.A02(1855303068);
        super.onActivityCreated(bundle);
        if (C0RG.A00.equals(this.A08)) {
            C48403N2z c48403N2z = this.A03;
            Preconditions.checkNotNull(c48403N2z);
            if (c48403N2z.A02()) {
                N3U n3u = this.A05;
                AbstractC44811L6q.A11(this, n3u);
                N3U.A00(n3u, "contact_import_already_granted", null);
                ((NuxFragment) this).A02.A04("contact_import", "contact_importer_already_granted");
                A1e(null, "nux_contact_import_auto_skip");
                i = 167613059;
            } else {
                A04(this, ECE.A00(673));
                A02(this);
                i = 2014233915;
            }
        }
        C0DX.A08(i, iA02);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c5  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Integer num;
        int iA02 = C0DX.A02(-392391755);
        this.A04 = ECI.A0J(this);
        Bundle bundle2 = this.mArguments;
        if (bundle2 == null) {
            Bundle bundle3 = this.mArguments;
            if (bundle3 == null) {
                Bundle bundle4 = this.mArguments;
                if (bundle4 == null) {
                    Bundle bundle5 = this.mArguments;
                    if (bundle5 == null) {
                        num = C0RG.A00;
                    } else {
                        if ("ndx_flow_internal".equals(bundle5.containsKey("nux_flow_context") ? this.mArguments.getString("nux_flow_context") : "")) {
                            num = C0RG.A0Y;
                        }
                    }
                } else {
                    if ("contact_import_connections_tab_flow".equals(bundle4.containsKey("nux_flow_context") ? this.mArguments.getString("nux_flow_context") : "")) {
                        num = C0RG.A0N;
                    }
                }
            } else {
                if ("contact_import_qp_flow".equals(bundle3.containsKey("nux_flow_context") ? this.mArguments.getString("nux_flow_context") : "")) {
                    num = C0RG.A0C;
                }
            }
        } else {
            if ("contact_import_setting_flow".equals(bundle2.containsKey("nux_flow_context") ? this.mArguments.getString("nux_flow_context") : "")) {
                Bundle bundle6 = this.mArguments;
                if (bundle6 != null && "contact_import_setting_flow".equals(bundle6.getString("nux_flow_context", ""))) {
                    num = C0RG.A01;
                }
            }
        }
        this.A08 = num;
        AbstractC44811L6q.A11(this, this.A05);
        AbstractC44813L6s.A19(AbstractC93754aD.A0K(), C18M.A00(1330), AbstractC47219MeS.A00(this.A08));
        ((C40461pg) C272118f.A01(16690)).A01(this, new C49627Nrn(this, 0));
        LithoView lithoView = this.A04;
        C0DX.A08(1329016901, iA02);
        return lithoView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(1121159380);
        super.onPause();
        if (this.A09) {
            this.A0A = true;
        }
        C0DX.A08(211675285, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        bundle.putBoolean("isBloksScreenOpened", this.A09);
        super.onSaveInstanceState(bundle);
    }
}
