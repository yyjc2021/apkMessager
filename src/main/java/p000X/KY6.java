package p000X;

import androidx.lifecycle.LiveData;

/* loaded from: classes8.dex */
public final class KY6 implements Runnable {
    public static final String __redex_internal_original_name = "ReactorsV2DataHandler$createResource$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ KI2 A01;
    public final /* synthetic */ C45040LLi A02;
    public final /* synthetic */ String A03;

    public KY6(KI2 ki2, C45040LLi c45040LLi, String str, int i) {
        this.A02 = c45040LLi;
        this.A01 = ki2;
        this.A03 = str;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C45040LLi c45040LLi = this.A02;
        LiveData liveData = c45040LLi.A01;
        KI2 ki2 = this.A01;
        liveData.observe(ki2.A02, new HUD(new C22691Apr(this.A00, 23, ki2), 31));
        ki2.A0A.put(this.A03, c45040LLi);
        c45040LLi.A02(true);
    }
}
