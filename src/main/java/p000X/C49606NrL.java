package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.dataclasses.threadmetadata.ThreadMetadata;
import com.facebook.pando.TreeWithGraphQL;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import redex.C$StoreFenceHelper;

/* renamed from: X.NrL, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49606NrL implements InterfaceC163657ko {
    public final AnonymousClass289 A00 = C7JR.A06;

    /* JADX WARN: Removed duplicated region for block: B:35:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00fc  */
    @Override // p000X.InterfaceC163657ko
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ InterfaceC161477hB A4o(FbUserSession fbUserSession, InterfaceC21890AcA interfaceC21890AcA, InterfaceC162797jO interfaceC162797jO, Capabilities capabilities) {
        boolean z;
        boolean z2;
        boolean z3;
        Double dValueOf;
        Integer numValueOf;
        Double dValueOf2;
        Integer numValueOf2;
        String strA0B;
        TreeWithGraphQL treeWithGraphQLA02;
        TreeWithGraphQL treeWithGraphQLA022;
        TreeWithGraphQL treeWithGraphQLA023;
        TreeWithGraphQL treeWithGraphQLA01 = null;
        TreeWithGraphQL treeWithGraphQLA012 = null;
        TreeWithGraphQL treeWithGraphQLA013 = null;
        C24750yX.A0G(interfaceC162797jO, 2);
        ThreadMetadata threadMetadataB03 = interfaceC162797jO.B03();
        String strA0B2 = null;
        if (threadMetadataB03 == null || (treeWithGraphQLA023 = threadMetadataB03.A00.A02(-1104702842)) == null) {
            z = false;
        } else {
            TreeWithGraphQL treeWithGraphQLA014 = treeWithGraphQLA023.A01(-2092665867);
            C24750yX.A0G(treeWithGraphQLA014, 1);
            TreeWithGraphQL treeWithGraphQLA024 = treeWithGraphQLA014.A02(983597686);
            if (treeWithGraphQLA024 != null) {
                treeWithGraphQLA013 = treeWithGraphQLA024.A01(-1879690805);
                C24750yX.A0G(treeWithGraphQLA013, 1);
                z = true;
            }
        }
        ThreadMetadata threadMetadataB032 = interfaceC162797jO.B03();
        if (threadMetadataB032 == null || (treeWithGraphQLA022 = threadMetadataB032.A00.A02(-1104702842)) == null) {
            z2 = false;
        } else {
            TreeWithGraphQL treeWithGraphQLA015 = treeWithGraphQLA022.A01(-2092665867);
            C24750yX.A0G(treeWithGraphQLA015, 1);
            TreeWithGraphQL treeWithGraphQLA025 = treeWithGraphQLA015.A02(340047371);
            if (treeWithGraphQLA025 != null) {
                treeWithGraphQLA012 = treeWithGraphQLA025.A01(1891634454);
                C24750yX.A0G(treeWithGraphQLA012, 1);
                z2 = true;
            }
        }
        ThreadMetadata threadMetadataB033 = interfaceC162797jO.B03();
        if (threadMetadataB033 == null || (treeWithGraphQLA02 = threadMetadataB033.A00.A02(-1104702842)) == null) {
            z3 = false;
        } else {
            TreeWithGraphQL treeWithGraphQLA016 = treeWithGraphQLA02.A01(-2092665867);
            C24750yX.A0G(treeWithGraphQLA016, 1);
            TreeWithGraphQL treeWithGraphQLA026 = treeWithGraphQLA016.A02(-984204829);
            if (treeWithGraphQLA026 != null) {
                treeWithGraphQLA01 = treeWithGraphQLA026.A01(-1366127036);
                C24750yX.A0G(treeWithGraphQLA01, 1);
                z3 = true;
            }
        }
        AnonymousClass289 anonymousClass289 = C7JR.A06;
        if (z) {
            dValueOf = Double.valueOf(treeWithGraphQLA013.A0E(-2001122949));
            numValueOf = Integer.valueOf(treeWithGraphQLA013.A00(-331154451));
        } else {
            dValueOf = null;
            numValueOf = null;
        }
        if (z2) {
            dValueOf2 = Double.valueOf(treeWithGraphQLA012.A0E(-374353774));
            numValueOf2 = Integer.valueOf(treeWithGraphQLA012.A00(-2090207396));
        } else {
            dValueOf2 = null;
            numValueOf2 = null;
        }
        if (z3) {
            strA0B = treeWithGraphQLA01.A0B(-1066801768);
            strA0B2 = treeWithGraphQLA01.A0B(510799685);
        } else {
            strA0B = null;
        }
        C7JR c7jr = new C7JR();
        c7jr.A01 = dValueOf;
        c7jr.A03 = numValueOf;
        c7jr.A00 = dValueOf2;
        c7jr.A02 = numValueOf2;
        c7jr.A04 = strA0B;
        c7jr.A05 = strA0B2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c7jr;
    }

    @Override // p000X.InterfaceC163657ko
    public AnonymousClass289 Auy() {
        return this.A00;
    }
}
