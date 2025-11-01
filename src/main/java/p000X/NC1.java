package p000X;

import java.nio.charset.Charset;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class NC1 {
    public static final C46090Lpv A00;
    public static final byte[] A01;
    public static final byte[] A02;
    public static final byte[] A03;
    public static final byte[] A04;

    static {
        Charset charset = AnonymousClass062.A05;
        C44961LEk c44961LEk = new C44961LEk(AbstractC93744aC.A1Z("PasskeyStaticPrfInputV1", charset));
        C46090Lpv c46090Lpv = new C46090Lpv();
        c46090Lpv.A00 = c44961LEk;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A00 = c46090Lpv;
        A01 = AbstractC93744aC.A1Z("ROOT_SCOPE", charset);
        A03 = AbstractC93744aC.A1Z("ROOT_ROTATABLE_SCOPE", charset);
        A04 = AbstractC93744aC.A1Z("ROOT_STORED_SCOPE", charset);
        A02 = AbstractC93744aC.A1Z("BACKUP_KEY_SCOPE", charset);
    }

    public static final MYV A00(C46074Lpb c46074Lpb, C44961LEk c44961LEk, C44961LEk c44961LEk2) {
        C24750yX.A0I(c46074Lpb, c44961LEk);
        try {
            MZA mzaA00 = c46074Lpb.A00.A00(c44961LEk.A00);
            if (c44961LEk2 != null) {
                mzaA00 = mzaA00.A00(c44961LEk2.A00);
            }
            C44961LEk c44961LEk3 = new C44961LEk(C14O.A0Q(mzaA00.A00(AbstractC44812L6r.A1Z("encryptionKey")).A00, 0, 32));
            MYV myv = new MYV();
            myv.A00 = c44961LEk3;
            if (c44961LEk3.A00.length != 32) {
                throw C18N.A0k();
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return myv;
        } catch (Exception e) {
            C18960nH.A0H("PasskeyBackupKeyDeriver", "Failed to derive use case encryption key", e);
            return null;
        }
    }
}
