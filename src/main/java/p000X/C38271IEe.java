package p000X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.interstitial.api.InterstitialNUXFetchResult;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.style.layers.Property;

/* renamed from: X.IEe, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38271IEe extends K9D implements InterfaceC50833Of3, InterfaceC162227iO {
    public static final ImmutableList A0A = ImmutableList.m411of((Object) new InterstitialTrigger(331, (String) null));
    public Context A00;
    public C4EB A01;
    public C49Y A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public InterfaceC76673fl A06;
    public C99214kJ A07;
    public JLJ A08;
    public boolean A09;

    @Override // p000X.InterfaceC50833Of3
    public Class Ank() {
        return InterstitialNUXFetchResult.class;
    }

    @Override // p000X.InterfaceC50833Of3
    public Class AqU() {
        return L0M.class;
    }

    @Override // p000X.InterfaceC58382jU, p000X.InterfaceC164617mU
    public String AuD() {
        return "3931";
    }

    @Override // p000X.InterfaceC58382jU
    public EnumC1288965i BFM(InterstitialTrigger interstitialTrigger) {
        C28051Cd c28051CdA0S;
        Integer num;
        FbUserSession fbUserSessionA0F = ECI.A0F(this.A06);
        this.A05.get();
        Integer num2 = C0RG.A00;
        C41086Jbv.A00(num2, num2, true);
        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSessionA0F;
        if (fbUserSessionImpl.A04) {
            C18N.A0I(this.A03).DBI("location_setting_resurrection_on_login_fetch_user_id_fail", "Cannot fetch logged in user id");
            c28051CdA0S = null;
        } else {
            c28051CdA0S = C18N.A0S(C41563Jjf.A02, fbUserSessionImpl.A00);
        }
        if (c28051CdA0S == null || !(!C18N.A0Q(this.A04).Ac7(c28051CdA0S, false))) {
            this.A05.get();
            num = C0RG.A01;
        } else {
            C0M4 c0m4 = this.A05;
            c0m4.get();
            C41086Jbv.A00(num2, C0RG.A01, true);
            Integer numA04 = this.A07.A04();
            num = C0RG.A0N;
            boolean zA1X = AbstractC93744aC.A1X(numA04, num);
            c0m4.get();
            if (zA1X) {
                C41086Jbv.A00(num2, num, true);
                return EnumC1288965i.A02;
            }
        }
        C41086Jbv.A00(num2, num, false);
        return EnumC1288965i.A03;
    }

    @Override // p000X.InterfaceC58382jU
    public ImmutableList BLB() {
        return A0A;
    }

    @Override // p000X.InterfaceC162227iO
    public void Cgx(Context context, InterstitialTrigger interstitialTrigger, Object obj) {
        if (AnonymousClass039.A00(context, Activity.class) == null) {
            C18N.A0I(this.A03).DBR("OnLoginLocationUpsellInterstitialController", "Needed an Activity object but this controller did not run within an activity");
            return;
        }
        FbUserSession fbUserSessionA0N = AbstractC93754aD.A0N(context);
        C1Dq c1Dq = new C1Dq((C4DX) this.A02);
        c1Dq.A05(new HTU(this, 1), C41563Jjf.A04);
        C28301Dr c28301DrA0N = AbstractC93734aB.A0N(c1Dq, new HTU(this, 0), C41563Jjf.A05);
        this.A01 = c28301DrA0N;
        c28301DrA0N.Cm1();
        this.A05.get();
        C41086Jbv.A00(C0RG.A00, C0RG.A15, true);
        JLJ jlj = this.A08;
        String strA00 = AbstractC53004Pxg.A00(C0RG.A07);
        String strA002 = JDG.A00(C0RG.A0I);
        Boolean boolValueOf = Boolean.valueOf(this.A09);
        Bundle bundleA0G = C18N.A0G();
        if (!TextUtils.isEmpty(strA00)) {
            bundleA0G.putString(Property.SYMBOL_Z_ORDER_SOURCE, strA00);
        }
        if (!TextUtils.isEmpty(strA002)) {
            bundleA0G.putString("entry_point", strA002);
        }
        if (!TextUtils.isEmpty(null)) {
            bundleA0G.putString("session_id", null);
        }
        if (!TextUtils.isEmpty(null)) {
            bundleA0G.putString("unit_id", null);
        }
        if (boolValueOf != null) {
            bundleA0G.putBoolean("location_service_always", boolValueOf.booleanValue());
        }
        if (!TextUtils.isEmpty(null)) {
            bundleA0G.putString("format", null);
        }
        ((GSD) jlj.A00.get()).A03(context, bundleA0G, C33651cP.A05);
        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSessionA0N;
        if (fbUserSessionImpl.A04) {
            C18N.A0I(this.A03).DBI("location_setting_resurrection_on_login_fetch_user_id_fail", "Cannot fetch logged in user id");
            return;
        }
        C28051Cd c28051CdA0S = C18N.A0S(C41563Jjf.A02, fbUserSessionImpl.A00);
        if (c28051CdA0S != null) {
            C18N.A1I(C18P.A0V(this.A04), c28051CdA0S, true);
        }
    }

    @Override // p000X.InterfaceC50833Of3
    public /* bridge */ /* synthetic */ void Cif(Parcelable parcelable) {
    }

    @Override // p000X.InterfaceC50833Of3
    public /* bridge */ /* synthetic */ void Cig(Object obj) {
        Object obj2 = (L0M) obj;
        if (obj2 != null) {
            this.A09 = ((TreeJNI) obj2).getBooleanValue(-2086453735);
        }
    }
}
