package p000X;

import android.net.Uri;
import com.facebook.quicklog.reliability.CancelReason;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

/* renamed from: X.NfL, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49030NfL implements InterfaceC50505OVw {
    public final /* synthetic */ C273418w A00;
    public final /* synthetic */ C118825ig A01;
    public final /* synthetic */ C36624HaZ A02;
    public final /* synthetic */ InterfaceC44543KyP A03;
    public final /* synthetic */ InterfaceC44543KyP A04;

    public C49030NfL(C273418w c273418w, C118825ig c118825ig, C36624HaZ c36624HaZ, InterfaceC44543KyP interfaceC44543KyP, InterfaceC44543KyP interfaceC44543KyP2) {
        this.A04 = interfaceC44543KyP;
        this.A01 = c118825ig;
        this.A02 = c36624HaZ;
        this.A00 = c273418w;
        this.A03 = interfaceC44543KyP2;
    }

    @Override // p000X.InterfaceC50505OVw
    public void C4h(Integer num) {
        String strA00;
        C24750yX.A0G(num, 0);
        InterfaceC44543KyP interfaceC44543KyP = this.A03;
        if (interfaceC44543KyP != null) {
            C273418w.A0G(this.A00);
            C118825ig c118825ig = this.A01;
            switch (num.intValue()) {
                case 0:
                    strA00 = AbstractC93724aA.A00(421);
                    break;
                case 1:
                    strA00 = "no_permission";
                    break;
                case 2:
                    strA00 = CancelReason.USER_CANCELLED;
                    break;
                default:
                    strA00 = "internal_error";
                    break;
            }
            C44871L9k c44871L9kA0U = AbstractC44813L6s.A0U(c118825ig, strA00);
            C36624HaZ c36624HaZ = this.A02;
            C18P.A1I(c44871L9kA0U, c36624HaZ);
            AbstractC36680HbT.A00(c36624HaZ, c44871L9kA0U, interfaceC44543KyP);
        }
    }

    @Override // p000X.InterfaceC50505OVw
    public void CXe(Uri uri) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        C24750yX.A0G(uri, 0);
        InterfaceC44543KyP interfaceC44543KyP = this.A04;
        if (interfaceC44543KyP != null) {
            C44899LBa c44899LBa = C44899LBa.A01;
            Uri uriA00 = AbstractC44900LBb.A00(uri);
            C273418w.A0G(this.A00);
            C44871L9k c44871L9kA0U = AbstractC44813L6s.A0U(this.A01, uriA00.toString());
            C36624HaZ c36624HaZ = this.A02;
            C18P.A1I(c44871L9kA0U, c36624HaZ);
            AbstractC36680HbT.A00(c36624HaZ, c44871L9kA0U, interfaceC44543KyP);
        }
    }
}
