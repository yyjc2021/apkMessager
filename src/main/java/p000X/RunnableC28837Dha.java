package p000X;

import android.content.Context;
import com.facebook.xapp.messaging.generatedsticker.fragment.GeneratedStickersSearchFragment;

/* renamed from: X.Dha, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28837Dha implements Runnable {
    public static final String __redex_internal_original_name = "GeneratedStickersSearchFragment$textChangedListener$1$1";
    public final /* synthetic */ C41681s6 A00;
    public final /* synthetic */ GeneratedStickersSearchFragment A01;
    public final /* synthetic */ String A02;

    public RunnableC28837Dha(C41681s6 c41681s6, GeneratedStickersSearchFragment generatedStickersSearchFragment, String str) {
        this.A01 = generatedStickersSearchFragment;
        this.A00 = c41681s6;
        this.A02 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        GeneratedStickersSearchFragment generatedStickersSearchFragment = this.A01;
        Context contextA00 = C41681s6.A00(this.A00);
        String str2 = this.A02;
        CWQ cwq = (CWQ) C28231Dh.A01(contextA00, 82987);
        generatedStickersSearchFragment.A0A = false;
        C27615Cyf c27615Cyf = generatedStickersSearchFragment.A05;
        if (c27615Cyf == null) {
            str = "viewData";
        } else {
            c27615Cyf.A07 = str2;
            C27556CxS c27556CxSA00 = cwq.A00("generated_suggested_sticker_search_fragment_loader_key");
            if (c27556CxSA00 == null) {
                return;
            }
            if (generatedStickersSearchFragment.A00 != null) {
                c27556CxSA00.A01(new C195009Hp(generatedStickersSearchFragment.A03, false, str2));
                return;
            }
            str = "fbUserSession";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
