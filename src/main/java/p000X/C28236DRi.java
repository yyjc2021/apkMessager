package p000X;

import com.facebook.messaging.advancedcrypto.receiverfetch.nux.ReceiverFetchNuxFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.mapbox.mapboxsdk.C0424R;

/* renamed from: X.DRi, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28236DRi implements E8O {
    public final /* synthetic */ ReceiverFetchNuxFragment A00;

    public C28236DRi(ReceiverFetchNuxFragment receiverFetchNuxFragment) {
        this.A00 = receiverFetchNuxFragment;
    }

    @Override // p000X.E8O
    public C1GB AJi(C41681s6 c41681s6, MigColorScheme migColorScheme) {
        C24750yX.A0I(c41681s6, migColorScheme);
        AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
        anonymousClass273A00.A2S(EnumC49622Gn.FLEX_END);
        C18O.A13(anonymousClass273A00, EnumC45451zD.A04, AnonymousClass277.END);
        C195349Jh c195349JhA05 = C196989Pr.A05(c41681s6);
        c195349JhA05.A2P(migColorScheme);
        c195349JhA05.A2L(c41681s6.A0P(C0424R.string.mapbox_style_mapbox_streets));
        c195349JhA05.A01.A00 = C9YR.A03;
        AbstractC165617oR.A1L(c195349JhA05, new C22399Akz(this.A00, 18));
        anonymousClass273A00.A2O(c195349JhA05);
        return anonymousClass273A00.A00;
    }
}
