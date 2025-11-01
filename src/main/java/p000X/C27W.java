package p000X;

import android.net.Uri;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.List;

/* renamed from: X.27W, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C27W implements InterfaceC883949w {
    public final Uri A00;
    public final /* synthetic */ C26m A01;

    public C27W(C26m c26m) {
        this.A01 = c26m;
        this.A00 = Uri.withAppendedPath(c26m.A00, "search");
    }

    public final C69783Hh A00(Uri uri) {
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() != 2 && pathSegments.size() != 3) {
            throw AnonymousClass001.A0L("Invalid uri");
        }
        String[] strArrSplit = C18N.A0w(pathSegments, 1).split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
        C1F6 c1f6 = new C1F6();
        for (String str : strArrSplit) {
            c1f6.A08(str);
        }
        return new C69783Hh(this.A01, c1f6.build(), pathSegments.size() < 3 ? "" : C18N.A0w(pathSegments, 2));
    }
}
