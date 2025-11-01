package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.privacy.e2ee.EncryptedBlob;

/* renamed from: X.3pJ */
/* loaded from: classes3.dex */
public abstract class AbstractC80903pJ {
    public static final EnumC32881av A00() {
        for (C80913pK c80913pK : C272118f.A02(EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1)) {
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
            FbUserSession fbUserSession = C19p.A07;
            FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
            C0G3 c0g3 = c80913pK.A00;
            EnumC32881av enumC32881av = (!c0g3.A03() || ((FbUserSessionImpl) fbUserSessionA06).A04 || C0G4.A00(c0g3.A00) == null || !C0G3.A00()) ? EnumC32881av.ALWAYS : EnumC32881av.APP_USE;
            EnumC32881av enumC32881av2 = EnumC32881av.ALWAYS;
            if (enumC32881av == enumC32881av2) {
                return enumC32881av2;
            }
        }
        return EnumC32881av.APP_USE;
    }
}
