package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.quicklog.EventBuilder;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.493 */
/* loaded from: classes3.dex */
public abstract class AnonymousClass493 {
    public final String[] A00;

    public AnonymousClass493(String... strArr) {
        C24750yX.A0G(strArr, 1);
        this.A00 = strArr;
    }

    public void A01(AbstractC82143rW abstractC82143rW) {
        C4SD c4sdA00;
        C81963r9 c81963r9 = (C81963r9) this;
        if (!(abstractC82143rW instanceof C81993rC) || (c4sdA00 = C81963r9.A00(abstractC82143rW.A03)) == null) {
            return;
        }
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = c81963r9.A00;
        int i = c4sdA00.f371id;
        Object obj = XplatRemoteAsset.UNKNOWN;
        Map map = abstractC82143rW.A04;
        Object obj2 = map.get("name");
        if (obj2 != null) {
            obj = obj2;
        }
        EventBuilder eventBuilderMarkEventBuilder = lightweightQuickPerformanceLogger.markEventBuilder(i, (String) obj);
        String[] strArr = c4sdA00.attrs;
        int length = strArr.length;
        if (length == 0) {
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                eventBuilderMarkEventBuilder.annotate(AnonymousClass001.A0j(entryA13), String.valueOf(entryA13.getValue()));
            }
        } else {
            int i2 = 0;
            do {
                String str = strArr[i2];
                eventBuilderMarkEventBuilder.annotate(str, String.valueOf(map.get(str)));
                i2++;
            } while (i2 < length);
        }
        eventBuilderMarkEventBuilder.annotate("thread", abstractC82143rW.A02);
        eventBuilderMarkEventBuilder.report();
    }
}
