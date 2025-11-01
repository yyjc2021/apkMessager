package p000X;

import java.util.List;
import org.json.JSONException;

/* loaded from: classes9.dex */
public final class OE8 implements Runnable {
    public static final String __redex_internal_original_name = "QuicksilverServiceMessageHandler$onGetPlayerDataAsync$1";
    public final /* synthetic */ LID A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ List A02;

    public OE8(LID lid, String str, List list) {
        this.A00 = lid;
        this.A01 = str;
        this.A02 = list;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        this.A00.A0L.A0O(this.A01, this.A02);
    }
}
