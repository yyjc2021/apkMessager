package p000X;

import java.io.IOException;
import java.security.GeneralSecurityException;

/* renamed from: X.QUp, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53645QUp {
    public static final Object A00 = AnonymousClass001.A0S();

    public static void A00(InterfaceC55833RqY handle, C53890Qi6 writer, C53449QHv masterAead) throws GeneralSecurityException, IOException {
        try {
            if (handle == null) {
                if (!masterAead.A00.putString(masterAead.A01, AbstractC53617QTc.A00(writer.A01.A0F())).commit()) {
                    throw AnonymousClass001.A0H("Failed to write to SharedPreferences");
                }
                return;
            }
            byte[] bArr = new byte[0];
            PQH pqh = writer.A01;
            byte[] bArrARB = handle.ARB(pqh.A0F(), bArr);
            try {
                if (!PPK.A04(C53853QhN.A00(), PQH.DEFAULT_INSTANCE, handle.ANM(bArrARB, bArr)).equals(pqh)) {
                    throw AbstractC44810L6p.A0w("cannot encrypt keyset");
                }
                PPJ ppjA0C = AbstractC54628REk.A0C(PQP.DEFAULT_INSTANCE);
                ((PQP) PPJ.A00(ppjA0C)).encryptedKeyset_ = RKR.A01(bArrARB, 0, bArrARB.length);
                PQI pqiA00 = AbstractC53823Qgm.A00(pqh);
                PQP pqp = (PQP) PPJ.A00(ppjA0C);
                pqiA00.getClass();
                pqp.keysetInfo_ = pqiA00;
                pqp.bitField0_ |= 1;
                if (!masterAead.A00.putString(masterAead.A01, AbstractC53617QTc.A00(ppjA0C.A04().A0F())).commit()) {
                }
            } catch (Pd2 unused) {
                throw AbstractC44810L6p.A0w("invalid keyset, corrupted key material");
            }
        } catch (IOException e) {
            throw new GeneralSecurityException(e);
        }
    }
}
