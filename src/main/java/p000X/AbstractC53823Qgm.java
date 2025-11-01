package p000X;

import java.nio.charset.Charset;

/* renamed from: X.Qgm, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53823Qgm {
    public static final Charset A00 = Charset.forName("UTF-8");

    public static PQI A00(PQH keyset) {
        PQI pqi = PQI.DEFAULT_INSTANCE;
        Integer num = C0RG.A0Y;
        PPJ ppj = (PPJ) pqi.A0G(num);
        ((PQI) PPJ.A00(ppj)).primaryKeyId_ = keyset.primaryKeyId_;
        for (C51969PQe c51969PQe : keyset.key_) {
            PPJ ppj2 = (PPJ) PQZ.DEFAULT_INSTANCE.A0G(num);
            C51967PQc c51967PQc = c51969PQe.keyData_;
            if (c51967PQc == null) {
                c51967PQc = C51967PQc.DEFAULT_INSTANCE;
            }
            String str = c51967PQc.typeUrl_;
            PQZ pqz = (PQZ) PPJ.A00(ppj2);
            str.getClass();
            pqz.typeUrl_ = str;
            PjH pjHA0H = c51969PQe.A0H();
            PQZ pqz2 = (PQZ) PPJ.A00(ppj2);
            if (pjHA0H == PjH.UNRECOGNIZED) {
                throw AbstractC50863Ofy.A0e();
            }
            pqz2.status_ = pjHA0H.value;
            PjK pjKA0B = AbstractC54628REk.A0B(c51969PQe);
            ((PQZ) PPJ.A00(ppj2)).outputPrefixType_ = pjKA0B.A01();
            ((PQZ) PPJ.A00(ppj2)).keyId_ = c51969PQe.keyId_;
            PPK ppkA04 = ppj2.A04();
            PQI pqi2 = (PQI) PPJ.A00(ppj);
            Ry8 ry8Bkn = pqi2.keyInfo_;
            if (!((AbstractC55217Rch) ry8Bkn).A00) {
                ry8Bkn = ry8Bkn.Bkn(AbstractC50864Ofz.A0E(ry8Bkn));
                pqi2.keyInfo_ = ry8Bkn;
            }
            ry8Bkn.add(ppkA04);
        }
        return (PQI) ppj.A04();
    }

    public static void A01(PQH keyset) {
        int i = keyset.primaryKeyId_;
        int i2 = 0;
        boolean z = false;
        boolean z2 = true;
        for (C51969PQe c51969PQe : keyset.key_) {
            PjH pjHA0H = c51969PQe.A0H();
            if (pjHA0H == PjH.ENABLED) {
                if ((c51969PQe.bitField0_ & 1) == 0) {
                    throw AbstractC50864Ofz.A1A("key %d has no key data", AnonymousClass001.A1Z(c51969PQe.keyId_));
                }
                if (AbstractC54628REk.A0B(c51969PQe) == PjK.UNKNOWN_PREFIX) {
                    throw AbstractC50864Ofz.A1A("key %d has unknown prefix", AnonymousClass001.A1Z(c51969PQe.keyId_));
                }
                if (pjHA0H == PjH.UNKNOWN_STATUS) {
                    throw AbstractC50864Ofz.A1A("key %d has unknown status", AnonymousClass001.A1Z(c51969PQe.keyId_));
                }
                if (c51969PQe.keyId_ == i) {
                    if (z) {
                        throw AbstractC44810L6p.A0w("keyset contains multiple primary keys");
                    }
                    z = true;
                }
                C51967PQc c51967PQc = c51969PQe.keyData_;
                if (c51967PQc == null) {
                    c51967PQc = C51967PQc.DEFAULT_INSTANCE;
                }
                if (c51967PQc.A0H() != PjI.ASYMMETRIC_PUBLIC) {
                    z2 = false;
                }
                i2++;
            }
        }
        if (i2 == 0) {
            throw AbstractC44810L6p.A0w("keyset must contain at least one ENABLED key");
        }
        if (!z && !z2) {
            throw AbstractC44810L6p.A0w("keyset doesn't contain a valid primary key");
        }
    }
}
