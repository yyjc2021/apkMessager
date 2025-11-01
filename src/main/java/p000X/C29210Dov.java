package p000X;

import com.facebook.messaging.aibot.digest.loader.MetaAIDigestFetchService;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.Dov, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29210Dov extends C0RQ implements Function0 {
    public static final C29210Dov A00 = new C29210Dov();

    public C29210Dov() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        MetaAIDigestFetchService metaAIDigestFetchService = (MetaAIDigestFetchService) AbstractC272018e.A05(82587);
        C24750yX.A0G(metaAIDigestFetchService, 1);
        DGM dgm = new DGM();
        dgm.A00 = metaAIDigestFetchService;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return dgm;
    }
}
