package p000X;

import com.facebook.quicklog.MarkerEditor;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Locale;

/* renamed from: X.GCw */
/* loaded from: classes7.dex */
public final class C34214GCw {
    public final C0M4 A05 = C271818c.A00(65857);
    public final C0M4 A02 = C271818c.A00(98351);
    public final C0M4 A01 = C271918d.A00(99742);
    public final C0M4 A00 = C271818c.A00(68428);
    public final C0M4 A04 = C271818c.A00(16469);
    public final C0M4 A03 = C271818c.A00(16397);

    public ListenableFuture A00(String str) {
        Locale localeA00 = C05D.A00(str);
        return !C1FG.A00((C1FG) this.A05.get(), C0RG.A01, localeA00) ? AbstractC76803hP.A0E(true) : EDO.A00((AnonymousClass469) this.A03.get(), this, localeA00, 13);
    }

    public void A01(String str) {
        Locale localeA00 = C05D.A00(str);
        if (C1FG.A00((C1FG) this.A05.get(), C0RG.A01, localeA00)) {
            C4DS c4ds = (C4DS) this.A00.get();
            G7W g7w = (G7W) this.A01.get();
            Locale localeA04 = ((C1D3) this.A04.get()).A04();
            C273418w.A0G(((C55122dJ) c4ds).A00);
            String strA00 = AbstractC55142dL.A00(C0RG.A00);
            C0M4 c0m4 = g7w.A00.A00;
            C18N.A0W(c0m4).markerStart(30474249);
            MarkerEditor markerEditorWithMarker = C18N.A0W(c0m4).withMarker(30474249);
            markerEditorWithMarker.annotate("current_locale", localeA04.toString());
            markerEditorWithMarker.annotate("new_locale", localeA00.toString());
            markerEditorWithMarker.annotate("prefetch_type", "RLX_DIGLOSSIA_SWITCH");
            markerEditorWithMarker.annotate("language_format", strA00);
            markerEditorWithMarker.markerEditingCompleted();
            C0M4 c0m42 = this.A03;
            ListenableFuture listenableFutureSubmit = ((AnonymousClass469) c0m42.get()).submit(new HGI(17, this, c4ds, localeA00));
            ListenableFuture listenableFutureA00 = EDO.A00((AnonymousClass469) c0m42.get(), this, localeA00, 14);
            SettableFuture settableFutureA0f = C18N.A0f();
            C1E6.A0D(ED8.A00(settableFutureA0f, this, 79), C1E6.A03(listenableFutureSubmit, listenableFutureA00));
        }
    }
}
