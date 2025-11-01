package p000X;

import com.facebook.proxygen.TraceFieldType;
import redex.C$StoreFenceHelper;

/* renamed from: X.LNr, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C45074LNr extends C2R7 {
    public static MZp A04(String str) {
        MZp mZp = new MZp();
        C45074LNr c45074LNr = new C45074LNr(AbstractC10760Rg.A0Z("p2p2_", str));
        mZp.A00 = c45074LNr;
        c45074LNr.A0E("pigeon_reserved_keyword_module", "p2p");
        c45074LNr.A0E(TraceFieldType.AdhocEventName, str);
        mZp.A01 = AnonymousClass001.A0w();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return mZp;
    }
}
