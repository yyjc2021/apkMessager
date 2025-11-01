package p000X;

import com.facebook.expression.effect.avatar.AvatarLoadingProgressManager$runLoaderProgress$1;
import com.facebook.privacy.e2ee.EncryptedBlob;

/* renamed from: X.A0r, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC21063A0r {
    public C206059q0 A00;
    public Integer A01;
    public C4BV A02;
    public boolean A03;

    public static final void A00(AbstractC21063A0r abstractC21063A0r, int i, int i2) {
        int i3 = 101 - i;
        long j = i2 / i3;
        C4BV c4bv = abstractC21063A0r.A02;
        if (c4bv != null) {
            c4bv.ADv(null);
        }
        C4D0 c4d0 = (C4D0) ((C193719Ci) abstractC21063A0r).A00.getValue();
        abstractC21063A0r.A02 = AbstractC42681u7.A01(C0RG.A00, C0AR.A00, new AvatarLoadingProgressManager$runLoaderProgress$1(abstractC21063A0r, null, i3, j), c4d0);
    }

    public static final void A01(AbstractC21063A0r abstractC21063A0r, Integer num) {
        Integer num2;
        abstractC21063A0r.A01 = num;
        C206059q0 c206059q0 = abstractC21063A0r.A00;
        if (c206059q0 != null) {
            C197389Rl c197389Rl = c206059q0.A00;
            AbstractC93754aD.A0I(c197389Rl.A0V).post(new AQ8(c197389Rl));
        }
        if (num == null || num.intValue() != 80 || abstractC21063A0r.A03 || (num2 = abstractC21063A0r.A01) == null) {
            return;
        }
        int iIntValue = num2.intValue();
        A00(abstractC21063A0r, iIntValue, (101 - iIntValue) * EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 * 10);
    }
}
