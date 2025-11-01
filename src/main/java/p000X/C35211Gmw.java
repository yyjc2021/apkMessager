package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.messaging.service.model.FetchThreadResult;
import com.google.common.base.Preconditions;

/* renamed from: X.Gmw, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35211Gmw implements HNA {
    public final int A00;
    public final EnumC32527FOd A01;
    public final HQ2 A02;
    public final FetchThreadResult A03;
    public final Exception A04;
    public final Integer A05;
    public final String A06;

    /* JADX WARN: Removed duplicated region for block: B:6:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C35211Gmw(EnumC32527FOd enumC32527FOd, HQ2 hq2, FetchThreadResult fetchThreadResult, Exception exc, Integer num, String str, int i) {
        this.A05 = num;
        this.A01 = enumC32527FOd;
        this.A03 = fetchThreadResult;
        this.A00 = i;
        this.A06 = str;
        this.A04 = exc;
        this.A02 = hq2;
        boolean z = false;
        if (num.intValue() != 2) {
            Preconditions.checkState(AbstractC93744aC.A1X(enumC32527FOd, EnumC32527FOd.A0G));
            if (fetchThreadResult == null) {
                z = true;
            }
        } else {
            Preconditions.checkState(C18O.A1W(enumC32527FOd, EnumC32527FOd.A0G));
            if (exc == null) {
            }
        }
        Preconditions.checkState(z);
        if (hq2 != null) {
            hq2.Cym(enumC32527FOd);
            hq2.D0H(C18O.A1W(this.A05, C0RG.A01));
        }
    }

    public final String A00() {
        EnumC32527FOd enumC32527FOd = this.A01;
        int iOrdinal = enumC32527FOd.ordinal();
        if (iOrdinal == 9) {
            String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe(enumC32527FOd.message, this.A04);
            C24750yX.A0C(strLocaleSafe);
            return strLocaleSafe;
        }
        if (iOrdinal != 12) {
            return enumC32527FOd.message;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(enumC32527FOd.message);
        sbA0k.append(' ');
        return AnonymousClass001.A0b(this.A04, sbA0k);
    }

    @Override // p000X.HNA
    public boolean BcC() {
        if (this.A05 != C0RG.A01) {
            return false;
        }
        HQ2 hq2 = this.A02;
        if (hq2 != null) {
            return hq2.BcC();
        }
        return true;
    }
}
