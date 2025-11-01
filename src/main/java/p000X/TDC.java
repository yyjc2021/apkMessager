package p000X;

import com.facebook.privacy.e2ee.genericimpl.backup.common.BackupException;

/* loaded from: classes11.dex */
public final class TDC {
    public int A00;
    public C22A A01;
    public C58564TSs A02;
    public boolean A03;
    public boolean A04;

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0041, code lost:
    
        if (r1 != 13) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final EnumC56750SUk A00(BackupException backupException) {
        Integer num;
        Throwable th = backupException.failureReason;
        if (!(th instanceof C56849SYo) || (num = ((C56849SYo) th).vestaErrorCode) == null) {
            int iOrdinal = backupException.exceptionType.ordinal();
            if (iOrdinal == 4) {
                return EnumC56750SUk.A09;
            }
            if (iOrdinal != 9) {
                if (iOrdinal == 8) {
                    return EnumC56750SUk.A08;
                }
            }
            return EnumC56750SUk.A0B;
        }
        int iIntValue = num.intValue();
        if (iIntValue == SUi.A02.value) {
            return EnumC56750SUk.A0H;
        }
        if (iIntValue != SUi.A06.value) {
            if (iIntValue != SUi.A0C.value) {
                if (iIntValue == SUi.A0E.value) {
                    return EnumC56750SUk.A0C;
                }
                return EnumC56750SUk.A0A;
            }
            return EnumC56750SUk.A07;
        }
        return EnumC56750SUk.A0B;
    }
}
