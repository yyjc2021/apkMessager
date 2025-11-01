package p000X;

/* renamed from: X.JcN, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41114JcN {
    public static EnumC36982HgW A00(ENZ enz) {
        C36791HdL c36791HdL;
        int iOrdinal = A01(enz).ordinal();
        if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 3) {
            return EnumC36982HgW.UNSET;
        }
        boolean z = (((C112265Nr) enz).A00 == 1 || (c36791HdL = enz.A03) == null || 3 != c36791HdL.A00) ? false : true;
        EnumC94414bQ enumC94414bQ = enz.A01;
        if (!z) {
            int iOrdinal2 = enumC94414bQ.ordinal();
            if (iOrdinal2 == 0) {
                return EnumC36982HgW.FROM_NETWORK;
            }
            if (iOrdinal2 == 2) {
                return EnumC36982HgW.FROM_LOCAL_STALE_CACHE;
            }
        }
        return EnumC36982HgW.FROM_LOCAL_CACHE;
    }

    public static EnumC46569MFw A01(C112265Nr c112265Nr) {
        int i = c112265Nr.A02;
        if (i == 0) {
            return EnumC46569MFw.INITIAL_STATE;
        }
        if (i == 1) {
            return EnumC46569MFw.DOWNLOADING_STATE;
        }
        if (i == 2) {
            return (c112265Nr.A05 == null || c112265Nr.A04 != null) ? EnumC46569MFw.IDLE_STATE : EnumC46569MFw.DOWNLOAD_ERROR;
        }
        throw C18O.A0V("Unsupported GraphServiceResponse.State ", i);
    }
}
