package p000X;

import java.util.Map;
import org.json.JSONException;

/* loaded from: classes9.dex */
public final class OCO implements Runnable {
    public static final String __redex_internal_original_name = "VideoPrefetchFb4aMarkerStateHelper$markerStartInternal$2";
    public final /* synthetic */ int A00;
    public final /* synthetic */ C139446fu A01;

    public OCO(C139446fu c139446fu, int i) {
        this.A01 = c139446fu;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        C139446fu c139446fu = this.A01;
        Map map = c139446fu.A03;
        int i = this.A00;
        if (map.containsKey(Integer.valueOf(i))) {
            C139446fu.A00(c139446fu, i, c139446fu.A00.now(), (short) 113);
        }
    }
}
