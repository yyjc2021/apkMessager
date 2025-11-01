package p000X;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.fbservice.service.OperationResult;

/* renamed from: X.Gfz */
/* loaded from: classes7.dex */
public final class C34825Gfz implements C4G0 {
    public Context A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;

    /* JADX WARN: Code restructure failed: missing block: B:63:0x0089, code lost:
    
        if (p000X.AnonymousClass001.A1U(r2.A06(r5.A02, r1, r3)) == false) goto L75;
     */
    @Override // p000X.C4G0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public OperationResult BQf(C1NL c1nl) {
        EnumC37701k2 enumC37701k2;
        OperationResult operationResultA02;
        String string;
        C1UK c1uk;
        InterfaceC93664a3 interfaceC93664a3;
        C24750yX.A0G(c1nl, 0);
        String str = c1nl.A06;
        if (C18M.A00(1334).equals(str) || C18M.A00(1333).equals(str)) {
            C24750yX.A0C(c1nl.A01);
            Parcelable parcelable = c1nl.A00.getParcelable("blockUser");
            if (parcelable == null) {
                enumC37701k2 = EnumC37701k2.API_ERROR;
                operationResultA02 = OperationResult.A02(enumC37701k2);
            } else {
                ((C1UK) ECG.A0q()).A08((C54400R4b) C273418w.A0D(this.A03), parcelable);
                operationResultA02 = OperationResult.A00;
            }
        } else {
            if (C18M.A00(1335).equals(str)) {
                C1UK c1uk2 = (C1UK) ECG.A0q();
                Bundle bundle = c1nl.A00;
                Integer numA0h = AbstractC22356AkH.A0h(bundle, "badge_count");
                if (!bundle.containsKey("badge_count")) {
                    numA0h = null;
                }
                c1uk2.A08((C34893Gh8) C273418w.A0D(this.A04), numA0h);
            } else if (C18M.A00(1331).equals(str)) {
                C24750yX.A0C(c1nl.A01);
                string = c1nl.A00.getString("blacklistPeopleYouMayInviteParamsKey");
                if (string != null && string.length() != 0) {
                    c1uk = (C1UK) ECG.A0q();
                    interfaceC93664a3 = (C34886Gh1) C273418w.A0D(this.A01);
                }
                enumC37701k2 = EnumC37701k2.OTHER;
                operationResultA02 = OperationResult.A02(enumC37701k2);
            } else {
                if (!C18M.A00(1332).equals(str)) {
                    throw AnonymousClass001.A0L("Unknown operation type");
                }
                string = c1nl.A00.getString("blacklistPeopleYouShouldFollowParamsKey");
                if (string != null && string.length() != 0) {
                    c1uk = (C1UK) ECG.A0q();
                    interfaceC93664a3 = (C34887Gh2) C273418w.A0D(this.A02);
                }
                enumC37701k2 = EnumC37701k2.OTHER;
                operationResultA02 = OperationResult.A02(enumC37701k2);
            }
            operationResultA02 = OperationResult.A00;
        }
        C24750yX.A0C(operationResultA02);
        return operationResultA02;
    }
}
