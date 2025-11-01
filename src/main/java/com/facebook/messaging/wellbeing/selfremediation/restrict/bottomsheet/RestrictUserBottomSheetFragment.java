package com.facebook.messaging.wellbeing.selfremediation.restrict.bottomsheet;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.wellbeing.selfremediation.restrict.bottomsheet.data.RestrictUserBottomSheetFragmentParams;
import com.facebook.messaging.wellbeing.selfremediation.restrict.bottomsheet.data.RestrictUserBottomSheetUserModel;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165627oS;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22360AkL;
import p000X.AbstractC272018e;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C0X0;
import p000X.C18N;
import p000X.C18O;
import p000X.C1Dq;
import p000X.C23905BQi;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C27379Ctt;
import p000X.C28352DVv;
import p000X.E8M;
import p000X.EnumC32502FMu;
import p000X.FNA;
import p000X.InterfaceC34511e5;
import p000X.InterfaceC875145m;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class RestrictUserBottomSheetFragment extends MigBottomSheetDialogFragment implements InterfaceC34511e5 {
    public InterfaceC875145m A00;
    public E8M A01;
    public C27379Ctt A02;
    public RestrictUserBottomSheetFragmentParams A03;

    @Override // p000X.AbstractC48312Ay, p000X.C4C1
    public void A15() {
        super.A15();
        C27379Ctt c27379Ctt = this.A02;
        if (c27379Ctt == null) {
            AbstractC165607oQ.A1C();
            throw C0RU.createAndThrow();
        }
        c27379Ctt.A0A = this;
    }

    @Override // p000X.C4C1
    public void A1B() {
        C27379Ctt c27379Ctt = this.A02;
        if (c27379Ctt == null) {
            AbstractC165607oQ.A1C();
            throw C0RU.createAndThrow();
        }
        c27379Ctt.A0A = null;
    }

    @Override // p000X.InterfaceC34511e5
    public void Cxn(InterfaceC875145m interfaceC875145m) {
        C24750yX.A0G(interfaceC875145m, 0);
        this.A00 = interfaceC875145m;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0055  */
    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onCreate(Bundle bundle) {
        Parcelable parcelable;
        IllegalStateException illegalStateExceptionA0P;
        int i;
        RestrictUserBottomSheetFragmentParams restrictUserBottomSheetFragmentParams;
        Context context;
        int i2;
        Context context2;
        int i3;
        Context context3;
        int i4;
        int iA02 = C0DX.A02(834796225);
        super.onCreate(bundle);
        if (bundle != null) {
            parcelable = bundle.getParcelable("restrict_user_bottom_sheet_params_key");
            if (parcelable == null) {
                illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                i = -559569082;
                C0DX.A08(i, iA02);
                throw illegalStateExceptionA0P;
            }
            this.A03 = (RestrictUserBottomSheetFragmentParams) parcelable;
            AbstractC272018e.A05(148073);
            FbUserSession fbUserSession = this.fbUserSession;
            Context contextRequireContext = requireContext();
            C0X0 parentFragmentManager = getParentFragmentManager();
            restrictUserBottomSheetFragmentParams = this.A03;
            if (restrictUserBottomSheetFragmentParams != null) {
                C24750yX.A0O("fragmentParams");
                throw C0RU.createAndThrow();
            }
            RestrictUserBottomSheetUserModel restrictUserBottomSheetUserModel = restrictUserBottomSheetFragmentParams.A03;
            InterfaceC875145m interfaceC875145m = this.A00;
            E8M e8m = this.A01;
            FNA fna = restrictUserBottomSheetFragmentParams.A01;
            EnumC32502FMu enumC32502FMu = restrictUserBottomSheetFragmentParams.A02;
            ThreadKey threadKey = restrictUserBottomSheetFragmentParams.A00;
            Long l = restrictUserBottomSheetFragmentParams.A04;
            AbstractC22360AkL.A1N(fbUserSession, restrictUserBottomSheetUserModel);
            C24750yX.A0G(fna, 7);
            C27379Ctt c27379Ctt = new C27379Ctt();
            c27379Ctt.A02 = fbUserSession;
            c27379Ctt.A00 = contextRequireContext;
            c27379Ctt.A01 = parentFragmentManager;
            c27379Ctt.A0B = restrictUserBottomSheetUserModel;
            c27379Ctt.A04 = interfaceC875145m;
            c27379Ctt.A09 = e8m;
            c27379Ctt.A07 = fna;
            c27379Ctt.A08 = enumC32502FMu;
            c27379Ctt.A06 = threadKey;
            c27379Ctt.A0E = l;
            c27379Ctt.A05 = C273318u.A00(82147);
            c27379Ctt.A0D = AbstractC22354AkF.A0t(restrictUserBottomSheetUserModel.A04 ? 1 : 0);
            C1Dq c1DqA00 = C1Dq.A00(AbstractC93744aC.A0c(contextRequireContext, 1, 65619));
            c1DqA00.A05(new C28352DVv(c27379Ctt, 10), "com.facebook.messaging.wellbeing.selfremediation.restrict.common.broadcast.RESTRICT_STATUS_UPDATED");
            c27379Ctt.A03 = c1DqA00.A02();
            FbUserSession fbUserSession2 = c27379Ctt.A02;
            RestrictUserBottomSheetUserModel restrictUserBottomSheetUserModel2 = c27379Ctt.A0B;
            int iIntValue = c27379Ctt.A0D.intValue();
            if (iIntValue == 0) {
                context = c27379Ctt.A00;
                i2 = 2132035082;
            } else {
                if (iIntValue != 1) {
                    throw C18N.A16();
                }
                context = c27379Ctt.A00;
                i2 = 2132035088;
            }
            String strA14 = AbstractC165627oS.A14(context, restrictUserBottomSheetUserModel2.A03, i2);
            int iIntValue2 = c27379Ctt.A0D.intValue();
            if (iIntValue2 == 0) {
                context2 = c27379Ctt.A00;
                i3 = 2132035079;
            } else {
                if (iIntValue2 != 1) {
                    throw C18N.A16();
                }
                context2 = c27379Ctt.A00;
                i3 = 2132035087;
            }
            String strA0t = C18N.A0t(context2, i3);
            int iIntValue3 = c27379Ctt.A0D.intValue();
            if (iIntValue3 == 0) {
                context3 = c27379Ctt.A00;
                i4 = 2132035083;
            } else {
                if (iIntValue3 != 1) {
                    throw C18N.A16();
                }
                context3 = c27379Ctt.A00;
                i4 = 2132035089;
            }
            String strA0t2 = C18N.A0t(context3, i4);
            String strA00 = C27379Ctt.A00(c27379Ctt, false);
            Integer num = c27379Ctt.A0D;
            C18O.A1O(fbUserSession2, 1, strA00);
            C24750yX.A0G(num, 8);
            C23905BQi c23905BQi = new C23905BQi();
            c23905BQi.A00 = fbUserSession2;
            c23905BQi.A01 = restrictUserBottomSheetUserModel2;
            c23905BQi.A05 = strA14;
            c23905BQi.A03 = strA0t;
            c23905BQi.A06 = strA0t2;
            c23905BQi.A04 = strA00;
            c23905BQi.A07 = false;
            c23905BQi.A02 = num;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c27379Ctt.A0C = c23905BQi;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A02 = c27379Ctt;
            C0DX.A08(-2124099867, iA02);
            return;
        }
        parcelable = requireArguments().getParcelable("restrict_user_bottom_sheet_params_key");
        if (parcelable == null) {
            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
            i = 1102889262;
            C0DX.A08(i, iA02);
            throw illegalStateExceptionA0P;
        }
        this.A03 = (RestrictUserBottomSheetFragmentParams) parcelable;
        AbstractC272018e.A05(148073);
        FbUserSession fbUserSession3 = this.fbUserSession;
        Context contextRequireContext2 = requireContext();
        C0X0 parentFragmentManager2 = getParentFragmentManager();
        restrictUserBottomSheetFragmentParams = this.A03;
        if (restrictUserBottomSheetFragmentParams != null) {
        }
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.C09Z, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        RestrictUserBottomSheetFragmentParams restrictUserBottomSheetFragmentParams = this.A03;
        if (restrictUserBottomSheetFragmentParams == null) {
            C24750yX.A0O("fragmentParams");
            throw C0RU.createAndThrow();
        }
        bundle.putParcelable("restrict_user_bottom_sheet_params_key", restrictUserBottomSheetFragmentParams);
    }
}
