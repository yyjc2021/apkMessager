package p000X;

import com.facebook.p116ui.media.contentsearch.ContentSearchResultsView;
import com.facebook.stickers.model.Sticker;

/* renamed from: X.JVr */
/* loaded from: classes8.dex */
public final class C40865JVr {
    public final /* synthetic */ ContentSearchResultsView A00;

    public C40865JVr(ContentSearchResultsView contentSearchResultsView) {
        this.A00 = contentSearchResultsView;
    }

    public void A00(Sticker sticker, int i) {
        JOZ joz = this.A00.A03;
        if (joz != null) {
            C42018Jtu c42018Jtu = (C42018Jtu) joz.A00.A00;
            C41683Jli c41683Jli = c42018Jtu.A06;
            C37529HsO c37529HsO = ((ContentSearchResultsView) c42018Jtu.A0H.A01()).A07;
            int size = c37529HsO.A01;
            if (size < 0) {
                size = c37529HsO.A0F.size();
            }
            c41683Jli.A01(i, size);
            InterfaceC44601KzL interfaceC44601KzL = c42018Jtu.A0A;
            if (interfaceC44601KzL != null) {
                String str = c42018Jtu.A0K;
                interfaceC44601KzL.CWk(sticker, c42018Jtu.A09, c42018Jtu.A0D, str, i);
            }
        }
    }
}
