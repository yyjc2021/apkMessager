package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.LithoView;
import com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.model.ReachabilitySetting;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import fxcache.model.FxCalAccount;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class F4C extends AbstractC25831CFz {
    public static final String __redex_internal_original_name = "ReachabilitySettingIgAccountsFragment";
    public C33977FzF A00;
    public ReachabilitySetting A01;
    public HashMap A02;
    public FbUserSession A03;
    public FVu A04;
    public final HOD A05 = new C35614Gvp(this);

    @Override // p000X.AbstractC25831CFz, p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A03 = C18P.A0L(this);
        AbstractC272018e.A05(100064);
        FVu fVu = new FVu();
        fVu.A00 = this;
        fVu.A01 = (C34433GRo) AbstractC272018e.A05(82825);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A04 = fVu;
        if (bundle == null) {
            bundle = requireArguments();
        }
        ReachabilitySetting reachabilitySetting = (ReachabilitySetting) bundle.getParcelable("reachability_setting_key");
        if (reachabilitySetting == null) {
            throw AnonymousClass001.A0O();
        }
        this.A01 = reachabilitySetting;
        this.A02 = (HashMap) bundle.getSerializable("obid_to_setting_map_key");
    }

    @Override // p000X.AbstractC25831CFz
    public void A1b() {
        this.mFragmentManager.A0v();
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x00c3  */
    @Override // p000X.AbstractC25831CFz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1d() {
        String str;
        Object next;
        LithoView lithoView = ((AbstractC25831CFz) this).A01;
        if (lithoView == null || getContext() == null) {
            return;
        }
        MigColorScheme migColorSchemeA0k = AbstractC22354AkF.A0k(this);
        C41681s6 c41681s6A0I = AbstractC22357AkI.A0I(this);
        DBB dbbA00 = ((C27464CvY) AbstractC272018e.A05(82246)).A00(c41681s6A0I, migColorSchemeA0k);
        FVu fVu = this.A04;
        if (fVu != null) {
            FbUserSession fbUserSession = this.A03;
            if (fbUserSession != null) {
                ReachabilitySetting reachabilitySetting = this.A01;
                str = "reachabilitySetting";
                if (reachabilitySetting != null) {
                    HashMap map = this.A02;
                    dbbA00.A0D(2132031386);
                    C4BT c4bt = (C4BT) AbstractC272018e.A05(65882);
                    CallerContext callerContextA0B = CallerContext.A0B("ReachabilitySettingDeliveryPresenter");
                    Set setA18 = ECG.A18(new String[]{"FACEBOOK", "INSTAGRAM"});
                    C24750yX.A0G(setA18, 2);
                    List listA0J = c4bt.A00().A0J(callerContextA0B, "msgr_android_linking_cache_mwb_reachability_settings", setA18);
                    if (map != null && !map.isEmpty()) {
                        Iterator itA10 = AnonymousClass001.A10(map);
                        while (itA10.hasNext()) {
                            Object key = AnonymousClass001.A13(itA10).getKey();
                            Iterator it = listA0J.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    next = null;
                                    break;
                                } else {
                                    next = it.next();
                                    if (C24750yX.areEqual(((FxCalAccount) next).A01, key)) {
                                        break;
                                    }
                                }
                            }
                            FxCalAccount fxCalAccount = (FxCalAccount) next;
                            String str2 = reachabilitySetting.A06;
                            C24750yX.A0C(str2);
                            if (fxCalAccount != null) {
                                String str3 = fxCalAccount.A03;
                                String str4 = fxCalAccount.A02;
                                if (str3 != null && str4 != null) {
                                    String str5 = fxCalAccount.A00;
                                    String str6 = fxCalAccount.A01;
                                    if (str5 != null) {
                                        boolean z = false;
                                        if (str5.length() == 0) {
                                            z = true;
                                            str5 = str3;
                                        }
                                        C109795Cw c109795CwA01 = AbstractC157497a8.A01(C0C4.A04(str4), AbstractC53282Ze.A06, EnumC53302Zg.CIRCULAR, migColorSchemeA0k, "", 0);
                                        DAl dAl = new DAl();
                                        dAl.A08(str5);
                                        if (z) {
                                            str3 = null;
                                        }
                                        dAl.A07(str3);
                                        dAl.A07 = migColorSchemeA0k;
                                        dAl.A03 = c109795CwA01;
                                        dAl.A04 = new C35584Gul(fbUserSession, fVu, str5, str6, str2);
                                        InterfaceC163557ke interfaceC163557keA05 = dAl.A05();
                                        if (interfaceC163557keA05 != null) {
                                            dbbA00.A03.add((Object) interfaceC163557keA05);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    Ex4 ex4 = new Ex4();
                    C31873Euq c31873Euq = new C31873Euq(ex4, c41681s6A0I, 0, 0);
                    c31873Euq.A03 = new String[]{"colorScheme", "fbUserSession", "listItems", "title", "upListener"};
                    BitSet bitSetA1D = AbstractC93734aB.A1D(5);
                    c31873Euq.A02 = bitSetA1D;
                    c31873Euq.A01 = ex4;
                    c31873Euq.A00 = c41681s6A0I;
                    bitSetA1D.clear();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    FbUserSession fbUserSession2 = this.A03;
                    if (fbUserSession2 != null) {
                        ex4.A00 = fbUserSession2;
                        bitSetA1D.set(1);
                        ex4.A01 = migColorSchemeA0k;
                        bitSetA1D.set(0);
                        ReachabilitySetting reachabilitySetting2 = this.A01;
                        if (reachabilitySetting2 != null) {
                            ex4.A04 = reachabilitySetting2.A0B;
                            bitSetA1D.set(3);
                            ImmutableList immutableListA01 = C1C4.A01(dbbA00.A03);
                            Ex4 ex42 = c31873Euq.A01;
                            ex42.A03 = immutableListA01;
                            BitSet bitSet = c31873Euq.A02;
                            bitSet.set(2);
                            ex42.A02 = GwU.A00(this, 39);
                            bitSet.set(4);
                            AbstractC88894Cm.A05(bitSet, c31873Euq.A03, 5);
                            c31873Euq.A0D();
                            lithoView.A10(c31873Euq.A01);
                            return;
                        }
                    }
                }
            }
            C24750yX.A0O("fbUserSession");
            throw C0RU.createAndThrow();
        }
        str = "presenter";
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, -1825350782);
        LithoView lithoViewA08 = AbstractC25831CFz.A08(layoutInflater, viewGroup, this);
        C0DX.A08(637286688, iA05);
        return lithoViewA08;
    }

    @Override // p000X.LT4, p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) throws NoSuchMethodException, SecurityException {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        ReachabilitySetting reachabilitySetting = this.A01;
        if (reachabilitySetting == null) {
            C24750yX.A0O("reachabilitySetting");
            throw C0RU.createAndThrow();
        }
        bundle.putParcelable("reachability_setting_key", reachabilitySetting);
        bundle.putSerializable("obid_to_setting_map_key", this.A02);
    }
}
