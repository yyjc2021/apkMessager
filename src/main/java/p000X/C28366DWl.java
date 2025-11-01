package p000X;

import com.facebook.p116ui.emoji.model.Emoji;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.DWl, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28366DWl implements InterfaceC30101E8n {
    public final /* synthetic */ C273418w A00;
    public final /* synthetic */ C44101wk A01;
    public final /* synthetic */ Emoji A02;
    public final /* synthetic */ C23881BPi A03;

    public C28366DWl(C273418w c273418w, C44101wk c44101wk, Emoji emoji, C23881BPi c23881BPi) {
        this.A02 = emoji;
        this.A03 = c23881BPi;
        this.A01 = c44101wk;
        this.A00 = c273418w;
    }

    @Override // p000X.InterfaceC30101E8n
    public final void Bqg(List list, boolean z) {
        String strA00;
        C24750yX.A0G(list, 0);
        Emoji emoji = this.A02;
        if (emoji == null || (strA00 = emoji.A00()) == null) {
            strA00 = "";
        }
        if (this.A03.A02 && strA00.length() == 0) {
            C57152hC c57152hC = InterfaceC77103i2.A00;
            strA00 = C57152hC.A01;
        }
        C44101wk c44101wk = this.A01;
        C22461Am1 c22461Am1 = new C22461Am1(this.A00, 28);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            BWS bws = (BWS) it.next();
            String str = (String) c22461Am1.invoke(bws.url, bws.fallbackUrl);
            if (str != null) {
                boolean zAreEqual = C24750yX.areEqual(bws.emoji.A00(), strA00);
                BWR bwr = new BWR();
                bwr.sticker = bws;
                bwr.active = zAreEqual;
                bwr.urlWithFallback = str;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0t.add(bwr);
            }
        }
        if (c44101wk.A0V() != null) {
            c44101wk.A0S(AbstractC165627oS.A0W(arrayListA0t, 0), "updateState:QuickReactionsPickerSectionWithAvatar.updateStickers");
        }
    }
}
