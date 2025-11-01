package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.DHc */
/* loaded from: classes6.dex */
public final class C27980DHc implements C48Y {
    public final /* synthetic */ C22A A00;
    public final /* synthetic */ C34446GSu A01;
    public final /* synthetic */ Function1 A02;

    public C27980DHc(C22A c22a, C34446GSu c34446GSu, Function1 function1) {
        this.A01 = c34446GSu;
        this.A02 = function1;
        this.A00 = c22a;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x002b  */
    @Override // p000X.C48Y
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void Ct4(Object obj) {
        String str;
        Function1 function1;
        CKQ ckq;
        C34446GSu c34446GSu;
        CP8 cp8 = (CP8) obj;
        if (cp8 instanceof C93844aN) {
            int iOrdinal = ((C21n) ((C93844aN) cp8).A00).ordinal();
            if (iOrdinal == 1) {
                C34446GSu.A01(this.A01);
                function1 = this.A02;
                ckq = CKQ.A0A;
            } else if (iOrdinal == 0) {
                C34446GSu c34446GSu2 = this.A01;
                if (C34446GSu.A07(c34446GSu2)) {
                    AbstractC22362AkN.A1Q(c34446GSu2, C34446GSu.A00(c34446GSu2), "FETCH_STATUS_NOBACKUPSPRESENT");
                }
                function1 = this.A02;
                ckq = CKQ.A06;
            } else {
                if (iOrdinal == 2) {
                    C34446GSu c34446GSu3 = this.A01;
                    if (C34446GSu.A07(c34446GSu3)) {
                        C34446GSu.A00(c34446GSu3).markerPoint(948058566, 0, "IS_META_OWNED_EB_START");
                    }
                    C22A c22a = this.A00;
                    c22a.A09().A04(new C27984DHg(4, this.A02, c22a, c34446GSu3));
                    return;
                }
                if (iOrdinal != 3) {
                    throw C18N.A16();
                }
                str = "Error fetching backup status";
            }
            function1.invoke(ckq);
        }
        if (cp8 instanceof C23227AzL) {
            C18960nH.A0H("EncryptedBackupsMetaOwnedHelpers", "Failed to fetch backup status", ((C23227AzL) cp8).A00);
            c34446GSu = this.A01;
            if (C34446GSu.A07(c34446GSu)) {
                AbstractC22362AkN.A1Q(c34446GSu, C34446GSu.A00(c34446GSu), "FETCH_STATUS_ERROR");
            }
            function1 = this.A02;
            ckq = CKQ.A03;
            function1.invoke(ckq);
        }
        if (cp8 != null) {
            throw C18N.A16();
        }
        str = "Fetch backup status result is null";
        C18960nH.A0E("EncryptedBackupsMetaOwnedHelpers", str);
        c34446GSu = this.A01;
        if (C34446GSu.A07(c34446GSu)) {
        }
        function1 = this.A02;
        ckq = CKQ.A03;
        function1.invoke(ckq);
    }
}
