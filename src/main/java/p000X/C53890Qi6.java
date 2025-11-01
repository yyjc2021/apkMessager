package p000X;

import com.google.crypto.tink.BinaryKeysetReader;
import java.io.IOException;
import java.io.InputStream;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Qi6, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53890Qi6 {
    public QQY A00;
    public PQH A01;
    public List A02;

    public static final C53890Qi6 A00(InterfaceC55833RqY reader, BinaryKeysetReader masterKey) throws GeneralSecurityException, IOException {
        byte[] bArr = new byte[0];
        try {
            InputStream inputStream = masterKey.A00;
            PQP pqp = (PQP) PPK.A03(C53853QhN.A00(), PQP.DEFAULT_INSTANCE, inputStream);
            inputStream.close();
            if (pqp != null) {
                RKR rkr = pqp.encryptedKeyset_;
                if (rkr.A02() != 0) {
                    try {
                        PQH pqh = (PQH) PPK.A04(C53853QhN.A00(), PQH.DEFAULT_INSTANCE, reader.ANM(rkr.A04(), bArr));
                        A02(pqh);
                        A02(pqh);
                        List listA01 = A01(pqh);
                        C53890Qi6 c53890Qi6 = new C53890Qi6();
                        c53890Qi6.A01 = pqh;
                        c53890Qi6.A02 = listA01;
                        c53890Qi6.A00 = QQY.A01;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return c53890Qi6;
                    } catch (Pd2 unused) {
                        throw AbstractC44810L6p.A0w("invalid keyset, corrupted key material");
                    }
                }
            }
            throw AbstractC44810L6p.A0w("empty keyset");
        } catch (Throwable th) {
            masterKey.A00.close();
            throw th;
        }
    }

    public static List A01(PQH pqh) {
        Throwable c55170Rbj;
        PlJ plJA04;
        int iOrdinal;
        C53527QMs c53527QMs;
        ArrayList arrayListA0r = C18O.A0r(pqh.key_);
        for (C51969PQe c51969PQe : pqh.key_) {
            int i = c51969PQe.keyId_;
            try {
                PjK pjKA0B = AbstractC54628REk.A0B(c51969PQe);
                Integer numValueOf = pjKA0B == PjK.RAW ? null : Integer.valueOf(i);
                try {
                    C51967PQc c51967PQc = c51969PQe.keyData_;
                    C51967PQc c51967PQc2 = c51967PQc;
                    if (c51967PQc == null) {
                        c51967PQc = C51967PQc.DEFAULT_INSTANCE;
                    }
                    String str = c51967PQc.typeUrl_;
                    C51967PQc c51967PQc3 = c51967PQc2;
                    if (c51967PQc2 == null) {
                        c51967PQc3 = C51967PQc.DEFAULT_INSTANCE;
                    }
                    RKR rkr = c51967PQc3.value_;
                    if (c51967PQc2 == null) {
                        c51967PQc2 = C51967PQc.DEFAULT_INSTANCE;
                    }
                    C54619REb c54619REbA00 = C54619REb.A00(c51967PQc2.A0H(), pjKA0B, rkr, numValueOf, str);
                    C54042Qmq c54042Qmq = C54042Qmq.A01;
                    if (((C53486QJp) c54042Qmq.A00.get()).A00.containsKey(new C53591QQf(c54619REbA00.A03, c54619REbA00.getClass()))) {
                        plJA04 = c54042Qmq.A04(c54619REbA00);
                    } else {
                        C51930POr c51930POr = new C51930POr();
                        c51930POr.A00 = c54619REbA00;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        plJA04 = c51930POr;
                    }
                    iOrdinal = c51969PQe.A0H().ordinal();
                } catch (GeneralSecurityException e) {
                    c55170Rbj = new C55170Rbj("Creating a protokey serialization failed", e);
                }
                if (iOrdinal == 1) {
                    c53527QMs = C53527QMs.A03;
                } else if (iOrdinal == 2) {
                    c53527QMs = C53527QMs.A02;
                } else {
                    if (iOrdinal != 3) {
                        c55170Rbj = AbstractC44810L6p.A0w("Unknown key status");
                        throw c55170Rbj;
                    }
                    c53527QMs = C53527QMs.A01;
                }
                PoC poC = new PoC();
                poC.A00 = plJA04;
                poC.A01 = c53527QMs;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0r.add(poC);
            } catch (GeneralSecurityException unused) {
                arrayListA0r.add(null);
            }
        }
        return Collections.unmodifiableList(arrayListA0r);
    }

    public static void A02(PQH keyset) {
        if (keyset == null || keyset.key_.size() <= 0) {
            throw AbstractC44810L6p.A0w("empty keyset");
        }
    }

    public String toString() {
        return AbstractC53823Qgm.A00(this.A01).toString();
    }
}
