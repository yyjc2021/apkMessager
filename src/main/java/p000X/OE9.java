package p000X;

import org.json.JSONException;

/* loaded from: classes9.dex */
public final class OE9 implements Runnable {
    public static final String __redex_internal_original_name = "QuicksilverServiceMessageHandler$onInitializeAsync$1";
    public final /* synthetic */ LID A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ String A02;

    public OE9(LID lid, String str, String str2) {
        this.A00 = lid;
        this.A01 = str;
        this.A02 = str2;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        this.A00.A0L.A0L(this.A01, this.A02);
    }
}
