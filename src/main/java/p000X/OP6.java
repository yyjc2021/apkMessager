package p000X;

import android.app.Notification;
import android.app.PendingIntent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;
import com.meta.trusteddevice.attestation.credentialstore.ExternalUser;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public final class OP6 extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f3054$t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final String A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OP6(Object obj, Object obj2, Object obj3, Object obj4, String str, int i, int i2) {
        super(1);
        this.f3054$t = i2;
        this.A01 = obj;
        this.A02 = obj2;
        this.A04 = obj3;
        this.A05 = str;
        this.A00 = i;
        this.A03 = obj4;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws NoSuchAlgorithmException, KeyStoreException {
        switch (this.f3054$t) {
            case 0:
                C1518078k c1518078k = (C1518078k) obj;
                C24750yX.A0G(c1518078k, 0);
                c1518078k.A0A((PendingIntent) this.A01);
                c1518078k.A0B((PendingIntent) this.A02);
                c1518078k.A03 = 1;
                AnonymousClass531 anonymousClass531 = (AnonymousClass531) C273418w.A0D(((C46858MTe) this.A04).A03);
                String str = this.A05;
                int i = this.A00;
                Notification notificationA06 = c1518078k.A06();
                C24750yX.A0C(notificationA06);
                anonymousClass531.A08(notificationA06, (MessagingNotification) this.A03, str, i);
                break;
            case 1:
                AnonymousClass804.A01((AnonymousClass804) this.A04).A0V(AnonymousClass804.A00((C70z) this.A01), (FbUserSession) this.A02, (ThreadKey) this.A03, "plus", this.A05, (String) obj, this.A00);
                break;
            default:
                ExternalUser externalUser = (ExternalUser) obj;
                C24750yX.A0G(externalUser, 0);
                NGK ngk = (NGK) ((Function1) this.A03).invoke(externalUser.attestedCredential.keyAlias);
                String str2 = externalUser.attestedCredential.credentialId;
                byte[] bArrA02 = ngk.A02();
                C5I4 c5i4 = NBK.A00;
                String strA16 = AbstractC44812L6r.A16(bArrA02);
                C48460N6a.A00().deleteEntry(ngk.A00);
                NM7 nm7 = (NM7) this.A01;
                String strA0Z = this.A05;
                byte[] bArr = (byte[]) this.A02;
                String strA0v = AbstractC44810L6p.A0v(bArr);
                C24750yX.A0H(strA0Z, 0, str2);
                NM7.A01(nm7, strA0Z, strA0v, null, new C22373AkZ(str2, 42));
                C48366N0i c48366N0i = (C48366N0i) this.A04;
                int i2 = this.A00;
                String str3 = i2 != -257 ? i2 != -7 ? "Unknown" : "ES256" : "RSA256";
                AbstractC48713NMm abstractC48713NMm = AbstractC48713NMm.$redex_init_class;
                C24750yX.A0G(bArr, 0);
                byte[] bArrA1a = AbstractC44813L6s.A1a(bArr);
                C24750yX.A0C(bArrA1a);
                String strA162 = AbstractC44812L6r.A16(bArrA1a);
                List list = c48366N0i.A01;
                C58472je c58472jeA0H = AbstractC22352AkD.A0H(173);
                c58472jeA0H.A0A("action_type", AbstractC47454MiO.A00(C0RG.A01));
                c58472jeA0H.A0A("algorithm", str3);
                c58472jeA0H.A0A("credential_id", str2);
                c58472jeA0H.A0A("external_user_id_hash", strA162);
                c58472jeA0H.A0A(DevicePkeKeypairStoreImplKt.PUBLIC_KEY_JSON_KEY, strA16);
                if (!AbstractC22352AkD.A0y("^http(s)?:\\/\\/(www\\.)?\\w+(\\.\\w+)+$").A08(strA0Z)) {
                    strA0Z = AbstractC22352AkD.A0y("^(www\\.)?\\w+(\\.\\w+)+$").A08(strA0Z) ? AbstractC10760Rg.A0Z("https://", strA0Z) : null;
                }
                c58472jeA0H.A0A("origin", strA0Z);
                c58472jeA0H.A0B("certificates", C17700kr.A00);
                list.add(c58472jeA0H);
                return c48366N0i;
        }
        return C0Es.A00;
    }
}
