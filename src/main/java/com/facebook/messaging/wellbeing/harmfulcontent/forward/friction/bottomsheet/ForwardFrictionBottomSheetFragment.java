package com.facebook.messaging.wellbeing.harmfulcontent.forward.friction.bottomsheet;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165647oU;
import p000X.AbstractC203389kh;
import p000X.AbstractC93754aD;
import p000X.AbstractC93764aE;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C18O;
import p000X.C1GB;
import p000X.C200689fd;
import p000X.C206229qL;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C31927Evt;
import p000X.C41681s6;
import p000X.C9ZE;
import p000X.EnumC140696i7;
import p000X.EnumC179148bW;
import p000X.EnumC179158bX;
import p000X.InterfaceC22005Ae2;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class ForwardFrictionBottomSheetFragment extends MigBottomSheetDialogFragment {
    public C9ZE A00;
    public EnumC140696i7 A01;
    public C200689fd A02;
    public InterfaceC22005Ae2 A03;
    public EnumC179158bX A04;
    public Integer A05;
    public String A06;
    public final C273418w A07 = C273318u.A00(148058);
    public final C206229qL A08 = new C206229qL(this);

    @Override // com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment
    public C1GB A1c(C41681s6 c41681s6) {
        C24750yX.A0G(c41681s6, 0);
        AbstractC165607oQ.A1O(c41681s6);
        FbUserSession fbUserSession = this.fbUserSession;
        MigColorScheme migColorSchemeA1U = A1U();
        C206229qL c206229qL = this.A08;
        EnumC179158bX enumC179158bX = this.A04;
        if (enumC179158bX == null) {
            enumC179158bX = EnumC179158bX.A04;
        }
        Integer num = this.A05;
        if (num == null) {
            num = C0RG.A00;
        }
        AbstractC93764aE.A0k(2, fbUserSession, migColorSchemeA1U, c206229qL);
        C31927Evt c31927Evt = new C31927Evt();
        c31927Evt.A00 = fbUserSession;
        c31927Evt.A03 = migColorSchemeA1U;
        c31927Evt.A01 = c206229qL;
        c31927Evt.A02 = enumC179158bX;
        c31927Evt.A04 = num;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c31927Evt;
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        C9ZE c9ze;
        EnumC140696i7 enumC140696i7;
        int iA02 = C0DX.A02(-988702400);
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = requireArguments();
        }
        this.A06 = String.valueOf(bundle.getString("INFORM_TREATMENT_NAME"));
        String strValueOf = String.valueOf(bundle.getString("INFORM_TREATMENT_TYPE"));
        String strValueOf2 = String.valueOf(bundle.getString("INFORM_TREATMENT_MEDIA_TYPE"));
        String strValueOf3 = String.valueOf(bundle.getString("MESSAGE_THREAD_TYPE"));
        String str = this.A06;
        if (str == null) {
            str = "";
        }
        this.A04 = AbstractC203389kh.A00(EnumC179148bW.A06, str).category;
        C24750yX.A0G(strValueOf, 0);
        C9ZE[] c9zeArrValues = C9ZE.values();
        int length = c9zeArrValues.length;
        int i = 0;
        while (true) {
            if (i < length) {
                c9ze = c9zeArrValues[i];
                String strName = c9ze.name();
                if (strName != null && strName.equalsIgnoreCase(strValueOf)) {
                    break;
                } else {
                    i++;
                }
            } else {
                c9ze = null;
                break;
            }
        }
        this.A00 = c9ze;
        Integer num = C0RG.A00;
        C18O.A1K(strValueOf2, 0, num);
        Integer[] numArrA00 = C0RG.A00(2);
        int length2 = numArrA00.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length2) {
                break;
            }
            Integer num2 = numArrA00[i2];
            if ((1 - num2.intValue() != 0 ? "PHOTO" : "VIDEO").equalsIgnoreCase(strValueOf2)) {
                num = num2;
                break;
            }
            i2++;
        }
        this.A05 = num;
        C24750yX.A0G(strValueOf3, 0);
        EnumC140696i7[] enumC140696i7ArrValues = EnumC140696i7.values();
        int length3 = enumC140696i7ArrValues.length;
        int i3 = 0;
        while (true) {
            if (i3 < length3) {
                enumC140696i7 = enumC140696i7ArrValues[i3];
                String strName2 = enumC140696i7.name();
                if (strName2 != null && strName2.equalsIgnoreCase(strValueOf3)) {
                    break;
                } else {
                    i3++;
                }
            } else {
                enumC140696i7 = null;
                break;
            }
        }
        this.A01 = enumC140696i7;
        C273418w.A0G(this.A07);
        Context contextRequireContext = requireContext();
        FbUserSession fbUserSession = this.fbUserSession;
        InterfaceC22005Ae2 interfaceC22005Ae2 = this.A03;
        C9ZE c9ze2 = this.A00;
        String str2 = this.A06;
        EnumC140696i7 enumC140696i72 = this.A01;
        C24750yX.A0G(fbUserSession, 2);
        C200689fd c200689fd = new C200689fd();
        c200689fd.A00 = contextRequireContext;
        c200689fd.A03 = fbUserSession;
        c200689fd.A06 = interfaceC22005Ae2;
        c200689fd.A01 = c9ze2;
        c200689fd.A07 = str2;
        c200689fd.A02 = enumC140696i72;
        C273418w c273418wA01 = C273318u.A01(contextRequireContext, 148059);
        c200689fd.A04 = c273418wA01;
        c200689fd.A08 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = c200689fd;
        c200689fd.A05 = this;
        C273418w.A0G(c273418wA01);
        FbUserSession fbUserSession2 = c200689fd.A03;
        C9ZE c9ze3 = c200689fd.A01;
        String str3 = c200689fd.A07;
        EnumC140696i7 enumC140696i73 = c200689fd.A02;
        C24750yX.A0G(fbUserSession2, 0);
        AbstractC165647oU.A0y(c9ze3, enumC140696i73, C18O.A0A(AbstractC93754aD.A0K(), "mwb_inform_treatment_intervention_shown"), str3, 175);
        C0DX.A08(152435905, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(936267228);
        super.onDestroy();
        C200689fd c200689fd = this.A02;
        if (c200689fd == null) {
            AbstractC165607oQ.A1C();
            throw C0RU.createAndThrow();
        }
        c200689fd.A05 = null;
        if (c200689fd.A08) {
            C273418w.A0G(c200689fd.A04);
            FbUserSession fbUserSession = c200689fd.A03;
            C9ZE c9ze = c200689fd.A01;
            String str = c200689fd.A07;
            EnumC140696i7 enumC140696i7 = c200689fd.A02;
            C24750yX.A0G(fbUserSession, 0);
            AbstractC165647oU.A0y(c9ze, enumC140696i7, C18O.A0A(AbstractC93754aD.A0K(), "mwb_inform_treatment_intervention_dont_share"), str, 173);
        }
        C0DX.A08(-4385404, iA02);
    }
}
