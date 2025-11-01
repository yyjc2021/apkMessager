package p000X;

import com.google.android.gms.fido.fido2.api.common.AttestationConveyancePreference;
import com.google.android.gms.fido.fido2.api.common.AuthenticationExtensions;
import com.google.android.gms.fido.fido2.api.common.AuthenticatorSelectionCriteria;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialCreationOptions;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialRpEntity;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialUserEntity;
import java.util.List;

/* renamed from: X.N0y, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48379N0y {
    public AttestationConveyancePreference A00;
    public AuthenticationExtensions A01;
    public AuthenticatorSelectionCriteria A02;
    public PublicKeyCredentialRpEntity A03;
    public PublicKeyCredentialUserEntity A04;
    public Double A05;
    public List A06;
    public List A07;
    public byte[] A08;

    public PublicKeyCredentialCreationOptions A00() {
        PublicKeyCredentialRpEntity publicKeyCredentialRpEntity = this.A03;
        PublicKeyCredentialUserEntity publicKeyCredentialUserEntity = this.A04;
        byte[] bArr = this.A08;
        List list = this.A06;
        Double d = this.A05;
        List list2 = this.A07;
        return new PublicKeyCredentialCreationOptions(null, this.A01, this.A02, publicKeyCredentialRpEntity, publicKeyCredentialUserEntity, null, d, null, AbstractC44814L6t.A0r(this.A00), null, list, list2, bArr);
    }
}
