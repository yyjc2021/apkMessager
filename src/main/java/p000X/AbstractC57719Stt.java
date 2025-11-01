package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.Stt */
/* loaded from: classes11.dex */
public abstract class AbstractC57719Stt {
    public static SRH A00(AbstractC57227SjE abstractC57227SjE, AbstractC57228SjF abstractC57228SjF, long j) {
        SRH srh = new SRH();
        srh.A00 = j;
        if (abstractC57228SjF == null) {
            throw AnonymousClass001.A0R("Null transportContext");
        }
        srh.A02 = abstractC57228SjF;
        srh.A01 = abstractC57227SjE;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return srh;
    }
}
