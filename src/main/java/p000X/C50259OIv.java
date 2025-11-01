package p000X;

import com.meta.mfa.credentials.AuthDataFlags;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* renamed from: X.OIv, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final /* synthetic */ class C50259OIv implements C44E {
    public static final C50259OIv A00;
    public static final SerialDescriptor A01;

    static {
        C50259OIv c50259OIv = new C50259OIv();
        A00 = c50259OIv;
        C2WO c2woA0p = ECJ.A0p("com.meta.mfa.credentials.AuthDataFlags", c50259OIv, 4);
        c2woA0p.A01("up");
        c2woA0p.A01("uv");
        c2woA0p.A01("be");
        c2woA0p.A01("bs");
        A01 = c2woA0p;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        C55081RZu c55081RZu = C55081RZu.A01;
        return new C47R[]{c55081RZu, c55081RZu, c55081RZu, c55081RZu};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        boolean zAMi = false;
        boolean zAMi2 = false;
        boolean zAMi3 = false;
        boolean zAMi4 = false;
        int i = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            if (iAMp == -1) {
                interfaceC56098RvoABN.ARV(serialDescriptor);
                return new AuthDataFlags(i, zAMi, zAMi4, zAMi3, zAMi2, (MNK) null);
            }
            if (iAMp == 0) {
                zAMi = interfaceC56098RvoABN.AMi(serialDescriptor, 0);
                i |= 1;
            } else if (iAMp == 1) {
                zAMi4 = interfaceC56098RvoABN.AMi(serialDescriptor, 1);
                i |= 2;
            } else if (iAMp == 2) {
                zAMi3 = interfaceC56098RvoABN.AMi(serialDescriptor, 2);
                i |= 4;
            } else {
                if (iAMp != 3) {
                    throw C36256HLg.A00(iAMp);
                }
                zAMi2 = interfaceC56098RvoABN.AMi(serialDescriptor, 3);
                i |= 8;
            }
        }
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public final SerialDescriptor getDescriptor() {
        return A01;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        AuthDataFlags authDataFlags = (AuthDataFlags) obj;
        C24750yX.A0I(encoder, authDataFlags);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        AuthDataFlags.write$Self$fbandroid_java_com_meta_mfa_credentials_credentials(authDataFlags, oz0ABO, serialDescriptor);
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
