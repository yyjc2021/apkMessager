package p000X;

import com.facebook.messaging.analytics.perf.efficiency.connection.MessagingConnectionBlackoutLogger;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.stickers.generatedstickers.search.GeneratedStickerSearchFragment;
import com.facebook.stickers.model.Sticker;
import kotlin.jvm.functions.Function0;

/* renamed from: X.KeV */
/* loaded from: classes8.dex */
public final class C43383KeV extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f2551$t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final String A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43383KeV(Object obj, Object obj2, String str, int i, int i2) {
        super(0);
        this.f2551$t = i2;
        this.A02 = obj;
        this.A00 = i;
        this.A01 = obj2;
        this.A03 = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        String str;
        switch (this.f2551$t) {
            case 0:
                MessagingConnectionBlackoutLogger.A02((MessagingConnectionBlackoutLogger) this.A02).markerAnnotate(729356106, this.A00, AbstractC10760Rg.A0V("kick_caller_", ((C1W0) this.A01).A00), this.A03);
                break;
            case 1:
                C30237EEj c30237EEj = (C30237EEj) this.A02;
                C30237EEj.A01(c30237EEj).A01(this.A00);
                C30237EEj.A07(c30237EEj);
                break;
            case 2:
                GeneratedStickerSearchFragment generatedStickerSearchFragment = (GeneratedStickerSearchFragment) this.A02;
                C41847JqS c41847JqS = (C41847JqS) C273418w.A0D(generatedStickerSearchFragment.A0T);
                if (generatedStickerSearchFragment.A01 != null) {
                    ThreadKey threadKey = generatedStickerSearchFragment.A04;
                    long j = this.A00;
                    String str2 = generatedStickerSearchFragment.A0K;
                    if (str2 != null) {
                        Sticker sticker = (Sticker) this.A01;
                        String str3 = this.A03;
                        String strA00 = ((C208809w7) C273418w.A0D(generatedStickerSearchFragment.A0R)).A00(sticker);
                        Boolean boolValueOf = Boolean.valueOf(generatedStickerSearchFragment.A0M);
                        Boolean boolValueOf2 = Boolean.valueOf(C174048Ar.A00.A05(sticker));
                        C24750yX.A0G(sticker, 4);
                        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c41847JqS.A00), AbstractC22351AkC.A00(644));
                        if (c62112rgA0A.isSampled()) {
                            AbstractC22363AkO.A1H(c62112rgA0A, str2, j);
                            AbstractC22362AkN.A1H(c62112rgA0A, boolValueOf, str3, (threadKey == null || threadKey.A15()) ? 0L : threadKey.A0w());
                            c62112rgA0A.A7f("item_id", sticker.A0D);
                            C41847JqS.A01(c62112rgA0A, threadKey, sticker, strA00);
                            c62112rgA0A.A5N("is_animated", boolValueOf2);
                            c62112rgA0A.Beo();
                            break;
                        }
                    } else {
                        str = "promptSessionId";
                    }
                } else {
                    str = "fbUserSession";
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 3:
                LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = ((RGt) this.A02).A00;
                C142236l4 c142236l4 = (C142236l4) this.A01;
                lightweightQuickPerformanceLogger.markerAnnotateCrucialForUserFlow(c142236l4.A08.A00, c142236l4.A06, this.A03, this.A00);
                break;
            case 4:
                LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger2 = ((RGt) this.A02).A00;
                C142236l4 c142236l42 = (C142236l4) this.A01;
                lightweightQuickPerformanceLogger2.markerAnnotate(c142236l42.A08.A00, c142236l42.A06, this.A03, this.A00);
                break;
            default:
                return AbstractC10760Rg.A13("Can not interpret the string '", this.A03, "' as ", ((J7D) ((C43265Kbu) this.A02).A00.get(this.A00)).A01, ": ", ((InterfaceC44403Kw6) this.A01).AS8());
        }
        return C0Es.A00;
    }
}
