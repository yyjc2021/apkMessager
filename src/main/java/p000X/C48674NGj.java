package p000X;

import android.content.Context;
import android.os.Bundle;
import android.util.SparseArray;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.fbavatar.CdsEditorParams;
import com.facebook.fbavatar.navigation.NavigationParams;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.meta.foa.cds.CdsOpenScreenCallerDismissCallback;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.NGj, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48674NGj {
    public Context A00;
    public Context A01;
    public NavigationParams A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;

    public static final C48392N2j A00(C48674NGj c48674NGj) {
        return (C48392N2j) C273418w.A0D(c48674NGj.A08);
    }

    public static final void A01(FbUserSession fbUserSession, C48674NGj c48674NGj, boolean z) {
        C48392N2j c48392N2jA00 = A00(c48674NGj);
        C0X0 c0x0A00 = C48392N2j.A00(c48392N2jA00);
        if (c0x0A00 != null) {
            if (c0x0A00.A1S()) {
                c48392N2jA00.A01();
            } else {
                c0x0A00.A1O(null, 1);
            }
        }
        AbstractC272018e.A05(148119);
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A03();
        if (!mobileConfigUnsafeContext.Ac4(72342307419988578L) && !mobileConfigUnsafeContext.Ac4(72342307420054115L)) {
            Context context = c48674NGj.A00;
            if (context == null) {
                throw AnonymousClass001.A0O();
            }
            C24750yX.areEqual(context.getPackageName(), "com.facebook.katana");
            C48392N2j c48392N2jA002 = A00(c48674NGj);
            C37765Hx5 c37765Hx5 = new C37765Hx5();
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putBoolean(AbstractC36434HSp.A00(280), z);
            c37765Hx5.setArguments(bundleA0G);
            c48392N2jA002.A02(c37765Hx5, null, 0, false);
            return;
        }
        String strA0i = C18P.A0i();
        ((C42028Ju8) C273418w.A0D(c48674NGj.A04)).A0D("self", ((C42028Ju8) C273418w.A0D(c48674NGj.A04)).A01.A01, ((C42028Ju8) C273418w.A0D(c48674NGj.A04)).A01.A00, strA0i);
        String str = ((FbUserSessionImpl) fbUserSession).A02;
        String str2 = ((C42028Ju8) C273418w.A0D(c48674NGj.A04)).A01.A01;
        String str3 = ((C42028Ju8) C273418w.A0D(c48674NGj.A04)).A01.A00;
        C03R c03rA17 = C18N.A17("session_id", strA0i);
        String strA00 = AbstractC22351AkC.A00(31);
        C03R c03rA172 = C18N.A17(strA00, "self");
        String strA002 = C18M.A00(224);
        C24750yX.A0K(str2, strA002);
        C03R c03rA173 = C18N.A17("surface", str2);
        C24750yX.A0K(str3, strA002);
        Map mapA0D = C05A.A0D(C18N.A17(AbstractC22351AkC.A00(68), AbstractC165637oT.A10("mechanism", str3, c03rA17, c03rA172, c03rA173)), C18N.A17("on_dismiss", null), C18N.A17(C18M.A00(241), null), C18N.A17(AbstractC22351AkC.A00(734), AbstractC165637oT.A0z("mechanism", str3, C18N.A17(strA00, "self"), C18N.A17("surface", str2))), C18N.A17("user_id", Long.valueOf(Long.parseLong(str))));
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        if (AbstractC165637oT.A09(linkedHashMapA10, mapA0D) < 0) {
            throw AnonymousClass001.A0P("Missing required params");
        }
        LinkedHashMap linkedHashMapA102 = C18N.A10();
        Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            AbstractC165637oT.A1R(entryA13.getKey(), linkedHashMapA102, entryA13, DHJ.A03);
        }
        C48944Ndo c48944Ndo = new C48944Ndo(true, AbstractC22351AkC.A00(476), null, C05A.A0A(linkedHashMapA10), linkedHashMapA102, 719983200, 0L, true);
        SparseArray sparseArrayA0f = AbstractC36435HSq.A0f();
        Context context2 = c48674NGj.A01;
        sparseArrayA0f.put(R.id._name_removed__res_0x7f0b0233, context2);
        HYA hya = new HYA(sparseArrayA0f);
        AbstractC26286Cav.A00(context2, str2, str3);
        LG4 lg4A00 = L7U.A00(LG4.A0Y, LG4.A0a, LFq.A04, EnumC44982LFw.A06, new CdsOpenScreenCallerDismissCallback(new C49950O5l(c48674NGj, 0)), EnumC39955Ixc.A02, C0RG.A0C, true, false, false);
        C24750yX.A0G(context2, 0);
        C24750yX.A0G(lg4A00, 2);
        c48944Ndo.A01(context2, lg4A00, hya);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A02(String str) {
        String str2;
        C24750yX.A0G(str, 0);
        C48392N2j c48392N2jA00 = A00(this);
        int iHashCode = str.hashCode();
        if (iHashCode != -623703101) {
            if (iHashCode != 1058671746) {
                str2 = (iHashCode == 1782764648 && str.equals("profile_picture")) ? "profile_picture_flow" : "default";
            } else {
                str2 = "share_to_feed";
                if (!str.equals("share_to_feed")) {
                }
            }
        } else if (str.equals("profile_upsell")) {
            str2 = "profile_upsell_flow";
        }
        LSt lStA00 = AbstractC47137Mcx.A00(str2, 0);
        Bundle bundle = lStA00.mArguments;
        if (bundle != null) {
            bundle.putBoolean("is_after_avatar_save", true);
            bundle.putString("target_user_id", null);
            bundle.putString("deeplink_url", null);
        }
        c48392N2jA00.A02(lStA00, null, 0, false);
    }

    public final void A03(String str, String str2) {
        int iMax = Math.max(((N1O) C273418w.A0D(this.A05)).A00(this.A02.A00), 0);
        String str3 = this.A02.A03;
        C24750yX.A0C(str3);
        A05(null, str3, this.A02.A04, str, str2, 0, iMax);
    }

    public final void A04(String str, String str2, String str3) {
        C48392N2j c48392N2jA00 = A00(this);
        LSt lStA00 = AbstractC47137Mcx.A00(str, 0);
        Bundle bundle = lStA00.mArguments;
        if (bundle != null) {
            bundle.putBoolean("is_after_avatar_save", false);
            bundle.putString("target_user_id", str2);
            bundle.putString("deeplink_url", str3);
        }
        c48392N2jA00.A02(lStA00, null, 0, false);
    }

    public final void A05(String str, String str2, String str3, String str4, String str5, int i, int i2) {
        ((C42028Ju8) C273418w.A0D(this.A04)).A09();
        HashSet hashSetA0x = AnonymousClass001.A0x();
        N1O n1o = (N1O) C273418w.A0D(this.A05);
        String str6 = i2 == n1o.A00(n1o.A01("OUTFIT")) ? "OutfitStyle" : i2 == n1o.A00(n1o.A01("HAIR")) ? "HairStyle" : null;
        HashSet hashSetA0e = AbstractC93764aE.A0e("postSaveShareOption", hashSetA0x, hashSetA0x);
        boolean z = this.A02.A05;
        CdsEditorParams cdsEditorParams = new CdsEditorParams();
        cdsEditorParams.A01 = null;
        cdsEditorParams.A02 = str5;
        cdsEditorParams.A08 = z;
        cdsEditorParams.A03 = str2;
        cdsEditorParams.A04 = str3;
        cdsEditorParams.A05 = str6;
        cdsEditorParams.A00 = i;
        cdsEditorParams.A06 = str4;
        cdsEditorParams.A07 = Collections.unmodifiableSet(hashSetA0e);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C48392N2j c48392N2jA00 = A00(this);
        LTS lts = new LTS();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("params", cdsEditorParams);
        lts.setArguments(bundleA0G);
        c48392N2jA00.A02(lts, str, 0, false);
    }
}
