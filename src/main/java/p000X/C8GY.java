package p000X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rsys.appstate.gen.AppstateApi;
import com.facebook.rsys.appstate.gen.AppstateModel;

/* renamed from: X.8GY */
/* loaded from: classes5.dex */
public final class C8GY extends AbstractC90684La {
    public final FbUserSession A00;
    public final C1Ae A01;
    public final C273418w A02;
    public final C4JB A03;
    public final C187928so A04;
    public final C08100Dq A05;

    public C8GY(final C1Ae c1Ae) {
        this.A01 = c1Ae;
        C273418w c273418wA03 = C273318u.A03(c1Ae.A00.A00, 65552);
        this.A02 = c273418wA03;
        FbUserSession fbUserSession = C19p.A07;
        this.A00 = C1BN.A06((InterfaceC90234Iy) c273418wA03.A00.get());
        this.A03 = new C4JB() { // from class: X.8GZ
            @Override // p000X.C4JB
            public final void CK3() {
                AppstateApi appstateApi;
                FbUserSession fbUserSession2 = C19p.A07;
                C8GY c8gy = this;
                C0M4 c0m4 = c8gy.A02.A00;
                FbUserSession fbUserSessionA06 = C1BN.A06((InterfaceC90234Iy) c0m4.get());
                C40601pw c40601pw = (C40601pw) AbstractC29061Hl.A05(c1Ae.A00.A00, fbUserSessionA06, 68132);
                C8GY.A00(fbUserSessionA06, c8gy, c40601pw.A05());
                boolean zA05 = c40601pw.A05();
                FbUserSession fbUserSessionA062 = C1BN.A06((InterfaceC90234Iy) c0m4.get());
                InterfaceC76673fl interfaceC76673fl = c8gy.A01.A00.A00;
                AbstractC186988qx abstractC186988qxA01 = ((C40561pr) AbstractC29061Hl.A05(interfaceC76673fl, fbUserSessionA062, 68177)).A01();
                InterfaceC881448s interfaceC881448s = AppstateModel.CONVERTER;
                C24750yX.A0D(interfaceC881448s);
                AppstateModel appstateModel = (AppstateModel) abstractC186988qxA01.A05(interfaceC881448s);
                if ((appstateModel == null || appstateModel.isPictureInPicture != zA05) && (appstateApi = (AppstateApi) AbstractC272018e.A09(interfaceC76673fl, 66376)) != null) {
                    appstateApi.setIsPictureInPicture(zA05);
                }
            }
        };
        C187928so c187928so = new C187928so(this, 0);
        this.A04 = c187928so;
        this.A05 = new C08100Dq(c187928so);
    }

    public static final void A00(FbUserSession fbUserSession, C8GY c8gy, boolean z) {
        AppstateApi appstateApi;
        InterfaceC76673fl interfaceC76673fl = c8gy.A01.A00.A00;
        AbstractC186988qx abstractC186988qxA01 = ((C40561pr) AbstractC29061Hl.A05(interfaceC76673fl, fbUserSession, 68177)).A01();
        InterfaceC881448s interfaceC881448s = AppstateModel.CONVERTER;
        C24750yX.A0D(interfaceC881448s);
        AppstateModel appstateModel = (AppstateModel) abstractC186988qxA01.A05(interfaceC881448s);
        boolean z2 = false;
        if (appstateModel != null && appstateModel.backgroundedStatus == 0) {
            z2 = true;
        }
        if (z2 == z || (appstateApi = (AppstateApi) AbstractC272018e.A09(interfaceC76673fl, 66376)) == null) {
            return;
        }
        appstateApi.setIsBackgrounded(z);
    }

    public static final void A01(FbUserSession fbUserSession, C8GY c8gy, boolean z) {
        AppstateApi appstateApi;
        InterfaceC76673fl interfaceC76673fl = c8gy.A01.A00.A00;
        AbstractC186988qx abstractC186988qxA01 = ((C40561pr) AbstractC29061Hl.A05(interfaceC76673fl, fbUserSession, 68177)).A01();
        InterfaceC881448s interfaceC881448s = AppstateModel.CONVERTER;
        C24750yX.A0D(interfaceC881448s);
        AppstateModel appstateModel = (AppstateModel) abstractC186988qxA01.A05(interfaceC881448s);
        if ((appstateModel == null || appstateModel.isScreenOff != z) && (appstateApi = (AppstateApi) AbstractC272018e.A09(interfaceC76673fl, 66376)) != null) {
            appstateApi.setIsScreenOff(z);
        }
    }

    @Override // p000X.AbstractC90684La, p000X.C4GK
    public void Boc(Bundle bundle, Fragment fragment) {
        C24750yX.A0G(fragment, 0);
        C09a.A00();
        C23940wd.A04(fragment.requireContext(), this.A05);
    }

    @Override // p000X.AbstractC90684La, p000X.C4GK, p000X.C4HL
    public void C05(Fragment fragment) {
        C24750yX.A0G(fragment, 0);
        fragment.requireContext().unregisterReceiver(this.A05);
    }

    @Override // p000X.AbstractC90684La, p000X.C4GK
    public void CQa(Fragment fragment) {
        FbUserSession fbUserSession = this.A00;
        ((C40601pw) AbstractC29061Hl.A05(this.A01.A00.A00, fbUserSession, 68132)).A02(this.A03);
        A00(fbUserSession, this, false);
        A01(fbUserSession, this, false);
    }

    @Override // p000X.AbstractC90684La, p000X.C4GK, p000X.C4HL
    public void CVk(Fragment fragment) {
        A01(this.A00, this, false);
    }

    @Override // p000X.AbstractC90684La, p000X.C4GK, p000X.C4HL
    public void CWv(Fragment fragment) {
        FbUserSession fbUserSession = this.A00;
        ((C40601pw) AbstractC29061Hl.A05(this.A01.A00.A00, fbUserSession, 68132)).A03(this.A03);
        A00(fbUserSession, this, true);
        A01(fbUserSession, this, true);
    }
}
