package p000X;

import com.facebook.videolite.transcoder.base.composition.MediaEffect;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes10.dex */
public final class RU4 implements Runnable {
    public static final String __redex_internal_original_name = "ARFrameLiteRenderer$enableTrack$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ RBR A01;
    public final /* synthetic */ String A02;

    public RU4(RBR rbr, String str, int i) {
        this.A01 = rbr;
        this.A02 = str;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RBR rbr = this.A01;
        C54044Qmv c54044Qmv = rbr.A0b;
        PfR pfR = PfR.A05;
        HashMap mapA0D = c54044Qmv.A0D(pfR);
        rbr.A0b.A0E(pfR);
        InterfaceC56156Rwv interfaceC56156Rwv = ((C51665OxI) rbr.A0A).A07.A00;
        if (interfaceC56156Rwv instanceof InterfaceC56155Rwu) {
            String str = this.A02;
            RBR.A02(str, mapA0D);
            ((InterfaceC56155Rwu) interfaceC56156Rwv).A7o(str, this.A00);
        }
        AbstractMap abstractMapA10 = AbstractC50863Ofy.A10("-1", mapA0D);
        if (abstractMapA10 != null) {
            Iterator itA10 = AnonymousClass001.A10(abstractMapA10);
            while (itA10.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                String strA0j = AnonymousClass001.A0j(entryA13);
                MediaEffect mediaEffect = ((C53906QiN) entryA13.getValue()).A01;
                if (mediaEffect instanceof P6O) {
                    P6O p6o = (P6O) mediaEffect;
                    String str2 = this.A02;
                    int i = this.A00;
                    C24750yX.A0F(strA0j);
                    InterfaceC56156Rwv interfaceC56156Rwv2 = p6o.A01;
                    if ((interfaceC56156Rwv2 instanceof InterfaceC55803Rpx) && ((InterfaceC55803Rpx) interfaceC56156Rwv2).Cl8(i)) {
                        InterfaceC56156Rwv interfaceC56156Rwv3 = ((C51665OxI) rbr.A0A).A07.A00;
                        if (interfaceC56156Rwv3 instanceof InterfaceC56155Rwu) {
                            ((InterfaceC56155Rwu) interfaceC56156Rwv3).A5j(p6o, strA0j, str2);
                        }
                    }
                }
            }
        }
    }
}
