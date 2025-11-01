package com.facebook.messaging.montage.data.addyours.participation.repository;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22357AkI;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass067;
import p000X.BGI;
import p000X.C06T;
import p000X.C0AX;
import p000X.C0VW;
import p000X.C0WC;
import p000X.C18N;
import p000X.C22372AkY;
import p000X.C22440Alf;
import p000X.C24750yX;
import p000X.C27146Cpd;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C28983DkZ;
import p000X.C43319KdM;
import p000X.C84803wu;
import p000X.C99824lL;
import p000X.ECE;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC17500kW;

/* loaded from: classes6.dex */
public final class AddYoursPromptEditSettingsRepositoryImpl {
    public final C273418w A00 = C273518x.A00(82661);
    public final InterfaceC17500kW A01;
    public final InterfaceC17500kW A02;
    public final C0WC A03;
    public final C0WC A04;

    public AddYoursPromptEditSettingsRepositoryImpl() {
        Boolean boolA0g = C18N.A0g();
        C0VW c0vwA10 = AbstractC22352AkD.A10(boolA0g);
        this.A04 = c0vwA10;
        C0VW c0vwA102 = AbstractC22352AkD.A10(boolA0g);
        this.A03 = c0vwA102;
        this.A02 = AbstractC22352AkD.A0z(c0vwA10);
        this.A01 = AbstractC22352AkD.A0z(c0vwA102);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C22440Alf A00(Context context, FbUserSession fbUserSession, String str, InterfaceC09350Kg interfaceC09350Kg, boolean z, boolean z2) {
        C28983DkZ c28983DkZ;
        boolean z3 = z;
        boolean z4 = z2;
        AddYoursPromptEditSettingsRepositoryImpl addYoursPromptEditSettingsRepositoryImpl = this;
        if (interfaceC09350Kg instanceof C28983DkZ) {
            c28983DkZ = (C28983DkZ) interfaceC09350Kg;
            int i = c28983DkZ.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28983DkZ.label = i - Integer.MIN_VALUE;
            } else {
                c28983DkZ = new C28983DkZ(addYoursPromptEditSettingsRepositoryImpl, interfaceC09350Kg);
            }
        }
        Object objA00 = c28983DkZ.result;
        int i2 = c28983DkZ.label;
        if (i2 == 0) {
            C0AX.A01(objA00);
            AbstractC22355AkG.A1W(addYoursPromptEditSettingsRepositoryImpl.A04, z3);
            C0WC c0wc = addYoursPromptEditSettingsRepositoryImpl.A03;
            Boolean boolValueOf = Boolean.valueOf(z4);
            c0wc.D60(boolValueOf);
            AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
            C24750yX.A0G(str, 0);
            C06T c06tA0Q = AbstractC93734aB.A0Q(anonymousClass067, str, "prompt_id");
            C06T.A00(c06tA0Q, AbstractC22353AkE.A0q(z3), "is_notification_enabled");
            C06T.A00(c06tA0Q, boolValueOf, ECE.A00(534));
            C27146Cpd c27146Cpd = (C27146Cpd) C273418w.A0D(addYoursPromptEditSettingsRepositoryImpl.A00);
            String str2 = ((FbUserSessionImpl) fbUserSession).A02;
            c28983DkZ.L$0 = addYoursPromptEditSettingsRepositoryImpl;
            c28983DkZ.Z$0 = z3;
            c28983DkZ.Z$1 = z4;
            c28983DkZ.label = 1;
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0U, "input");
            objA00 = C22372AkY.A00(C22440Alf.A00(c27146Cpd, AbstractC22357AkI.A0X(c27146Cpd.A01).A01(context, fbUserSession, C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(BGI.class, "AddYoursPromptEditSettings", null, null, "fbandroid", -726804586, 0, 5468875L, 5468875L, false, true)), str2), 20), 9);
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            z4 = c28983DkZ.Z$1;
            z3 = c28983DkZ.Z$0;
            addYoursPromptEditSettingsRepositoryImpl = (AddYoursPromptEditSettingsRepositoryImpl) c28983DkZ.L$0;
            C0AX.A01(objA00);
        }
        C43319KdM c43319KdM = new C43319KdM(addYoursPromptEditSettingsRepositoryImpl, null, z3, z4);
        C24750yX.A0G(objA00, 0);
        return C22440Alf.A00(c43319KdM, objA00, 16);
    }
}
