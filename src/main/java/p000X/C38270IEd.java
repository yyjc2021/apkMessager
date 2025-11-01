package p000X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.interstitial.api.InterstitialNUXFetchResult;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.style.layers.Property;

/* renamed from: X.IEd, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38270IEd extends K9D implements InterfaceC50833Of3, InterfaceC162227iO {
    public C0M4 A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public InterfaceC76673fl A05;
    public JLJ A06;
    public ImmutableList A07;
    public static final ImmutableList A09 = ImmutableList.m411of((Object) new InterstitialTrigger(331, (String) null));
    public static final C28051Cd A08 = C18N.A0S(AbstractC28041Cc.A04, "on_login_bg_dialog_seen");

    @Override // p000X.InterfaceC50833Of3
    public Class Ank() {
        return InterstitialNUXFetchResult.class;
    }

    @Override // p000X.InterfaceC50833Of3
    public Class AqU() {
        return L0L.class;
    }

    @Override // p000X.InterfaceC58382jU, p000X.InterfaceC164617mU
    public String AuD() {
        return "6849";
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x003a  */
    @Override // p000X.InterfaceC58382jU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public EnumC1288965i BFM(InterstitialTrigger interstitialTrigger) {
        boolean zAc7;
        Integer num;
        FbUserSession fbUserSessionA0F = ECI.A0F(this.A05);
        this.A03.get();
        Integer num2 = C0RG.A01;
        C41086Jbv.A00(num2, C0RG.A00, true);
        C28051Cd c28051Cd = A08;
        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSessionA0F;
        if (!fbUserSessionImpl.A04) {
            C28051Cd c28051CdA0S = C18N.A0S(c28051Cd, fbUserSessionImpl.A00);
            zAc7 = c28051CdA0S != null ? C18N.A0Q(this.A02).Ac7(c28051CdA0S, false) : false;
            String strA03 = ((C30851Pw) this.A04.get()).A03();
            boolean z = this.A07 != null ? !r2.contains(strA03) : true;
            C0M4 c0m4 = this.A03;
            if (zAc7) {
                c0m4.get();
                C41086Jbv.A00(num2, num2, true);
                if (z) {
                    c0m4.get();
                    num = C0RG.A0C;
                } else if (((C99214kJ) this.A01.get()).A05() || !C18N.A1X(C1CO.A08(), 36310671430583431L)) {
                    c0m4.get();
                    C41086Jbv.A00(num2, C0RG.A0Y, false);
                } else {
                    c0m4.get();
                    num = C0RG.A0N;
                }
                C41086Jbv.A00(num2, num, true);
                return EnumC1288965i.A02;
            }
            c0m4.get();
            C41086Jbv.A00(num2, num2, false);
            return EnumC1288965i.A03;
        }
        C18N.A0I(this.A00).DBI("android_background_location_resurrection_on_login_fetch_user_id_fail", "Cannot fetch logged in user id");
        String strA032 = ((C30851Pw) this.A04.get()).A03();
        if (this.A07 != null) {
        }
        C0M4 c0m42 = this.A03;
        if (zAc7) {
        }
        return EnumC1288965i.A03;
    }

    @Override // p000X.InterfaceC58382jU
    public ImmutableList BLB() {
        return A09;
    }

    @Override // p000X.InterfaceC162227iO
    public void Cgx(Context context, InterstitialTrigger interstitialTrigger, Object obj) {
        Bundle bundleA0G;
        GSD gsd;
        String str;
        if (AnonymousClass039.A00(context, Activity.class) == null) {
            C18N.A0I(this.A00).DBR("OnLoginBGLocationUpsellInterstitialController", "Needed an Activity object but this controller did not run within an activity");
            return;
        }
        FbUserSession fbUserSessionA0N = AbstractC93754aD.A0N(context);
        this.A03.get();
        Integer num = C0RG.A01;
        C41086Jbv.A00(num, C0RG.A15, true);
        String strA03 = ((C30851Pw) this.A04.get()).A03();
        if (this.A07 == null || (!r0.contains(strA03))) {
            JLJ jlj = this.A06;
            String strA00 = AbstractC53004Pxg.A00(C0RG.A07);
            String strA002 = JDG.A00(C0RG.A00);
            bundleA0G = C18N.A0G();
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
            bundleA0G.putBoolean("location_storage", true);
            bundleA0G.putBoolean("background_collection", true);
            if (!TextUtils.isEmpty(null)) {
                bundleA0G.putString("format", null);
            }
            gsd = (GSD) jlj.A00.get();
            str = C33651cP.A00;
        } else {
            if (!C18N.A1X(C1CO.A08(), 36310671430583431L)) {
                return;
            }
            JLJ jlj2 = this.A06;
            String strA003 = AbstractC53004Pxg.A00(C0RG.A07);
            String strA004 = JDG.A00(num);
            bundleA0G = C18N.A0G();
            if (!TextUtils.isEmpty(strA003)) {
                bundleA0G.putString(Property.SYMBOL_Z_ORDER_SOURCE, strA003);
            }
            if (!TextUtils.isEmpty(strA004)) {
                bundleA0G.putString("entry_point", strA004);
            }
            if (!TextUtils.isEmpty(null)) {
                bundleA0G.putString("session_id", null);
            }
            if (!TextUtils.isEmpty(null)) {
                bundleA0G.putString("unit_id", null);
            }
            bundleA0G.putBoolean("location_service_always", true);
            if (!TextUtils.isEmpty(null)) {
                bundleA0G.putString("format", null);
            }
            gsd = (GSD) jlj2.A00.get();
            str = C33651cP.A05;
        }
        gsd.A03(context, bundleA0G, str);
        C28051Cd c28051Cd = A08;
        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSessionA0N;
        if (fbUserSessionImpl.A04) {
            C18N.A0I(this.A00).DBI("android_background_location_resurrection_on_login_fetch_user_id_fail", "Cannot fetch logged in user id");
            return;
        }
        C28051Cd c28051CdA0S = C18N.A0S(c28051Cd, fbUserSessionImpl.A00);
        if (c28051CdA0S != null) {
            C18N.A1I(C18P.A0V(this.A02), c28051CdA0S, true);
        }
    }

    @Override // p000X.InterfaceC50833Of3
    public /* bridge */ /* synthetic */ void Cif(Parcelable parcelable) {
    }

    @Override // p000X.InterfaceC50833Of3
    public /* bridge */ /* synthetic */ void Cig(Object obj) {
        Object obj2 = (L0L) obj;
        if (obj2 != null) {
            this.A07 = ((HT4) obj2).A0Z(85784434);
        }
    }
}
