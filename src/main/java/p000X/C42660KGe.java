package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.KGe, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42660KGe implements InterfaceC44533KyF {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C41886Jr7 A01;
    public final /* synthetic */ InterfaceC44533KyF A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;

    public C42660KGe(FbUserSession fbUserSession, C41886Jr7 c41886Jr7, InterfaceC44533KyF interfaceC44533KyF, String str, String str2) {
        this.A01 = c41886Jr7;
        this.A00 = fbUserSession;
        this.A04 = str;
        this.A03 = str2;
        this.A02 = interfaceC44533KyF;
    }

    @Override // p000X.InterfaceC44533KyF
    public void onPermissionsCheckCanceled() {
        this.A02.onPermissionsCheckCanceled();
    }

    @Override // p000X.InterfaceC44533KyF
    public void onPermissionsGranted() {
        String str;
        C41886Jr7 c41886Jr7 = this.A01;
        FbUserSession fbUserSession = this.A00;
        String[] strArr = C41886Jr7.A08;
        C24750yX.A0G(strArr, 0);
        InterfaceC165107nL interfaceC165107nL = c41886Jr7.A00;
        if (interfaceC165107nL.BRi(strArr)) {
            str = "precise";
        } else {
            String[] strArr2 = C41886Jr7.A07;
            C24750yX.A0G(strArr2, 0);
            str = interfaceC165107nL.BRi(strArr2) ? "imprecise" : null;
        }
        C41886Jr7.A00(fbUserSession, c41886Jr7, "os_prompt_action_while_in_use", str, this.A04, this.A03, AnonymousClass001.A0w());
        this.A02.onPermissionsGranted();
    }

    @Override // p000X.InterfaceC44533KyF
    public void onPermissionsNotGranted(String[] strArr, String[] strArr2) {
        C24750yX.A0I(strArr, strArr2);
        C41886Jr7 c41886Jr7 = this.A01;
        String[] strArr3 = C41886Jr7.A07;
        C24750yX.A0G(strArr3, 0);
        boolean zBRi = c41886Jr7.A00.BRi(strArr3);
        FbUserSession fbUserSession = this.A00;
        String str = this.A04;
        String str2 = this.A03;
        if (zBRi) {
            C41886Jr7.A00(fbUserSession, c41886Jr7, "os_prompt_action_while_in_use", "imprecise", str, str2, AnonymousClass001.A0w());
        } else {
            C41886Jr7.A00(fbUserSession, c41886Jr7, "os_prompt_action_denied", null, str, str2, AnonymousClass001.A0w());
        }
        this.A02.onPermissionsNotGranted(strArr, strArr2);
    }
}
