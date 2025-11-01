package p000X;

import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.MarkerEditor;
import java.util.Map;

/* renamed from: X.JcH, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41108JcH {
    public static final void A00(C111725Lp c111725Lp, MarkerEditor markerEditor) {
        Map map;
        if (c111725Lp == null || (map = c111725Lp.A0F) == null) {
            return;
        }
        markerEditor.annotate("encodedWidth", C18O.A0m(C18M.A00(1254), map));
        markerEditor.annotate("encodedHeight", C18O.A0m(C18M.A00(1252), map));
    }

    public static final void A01(J6W j6w, MarkerEditor markerEditor, String str) {
        if (str != null) {
            markerEditor.annotate(TraceFieldType.Uri, str);
        }
        if (j6w != null) {
            markerEditor.annotate("timesSuccessfullyLoaded", j6w.A04);
            markerEditor.annotate(C18M.A00(2020), j6w.A02);
        }
    }
}
