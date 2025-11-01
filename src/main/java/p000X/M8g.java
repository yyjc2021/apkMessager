package p000X;

import android.database.CursorWindow;
import android.net.Uri;
import android.util.Log;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.google.android.gms.common.data.DataHolder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class M8g extends N33 {
    public int A00;

    public final String toString() {
        String str;
        int i = super.A00;
        int i2 = this.A01;
        DataHolder dataHolder = this.A02;
        DataHolder.A00(dataHolder, "event_type", i);
        CursorWindow[] cursorWindowArr = dataHolder.A07;
        if (cursorWindowArr[i2].getInt(i, dataHolder.A01.getInt("event_type")) == 1) {
            str = "changed";
        } else {
            DataHolder.A00(dataHolder, "event_type", i);
            str = cursorWindowArr[i2].getInt(i, dataHolder.A01.getInt("event_type")) == 2 ? "deleted" : XplatRemoteAsset.UNKNOWN;
        }
        int i3 = this.A00;
        if (i >= dataHolder.A00) {
            throw new IllegalStateException();
        }
        int iA01 = dataHolder.A01(i);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        boolean zIsLoggable = Log.isLoggable("DataItem", 3);
        DataHolder.A00(dataHolder, "data", i);
        byte[] blob = cursorWindowArr[iA01].getBlob(i, dataHolder.A01.getInt("data"));
        HashMap map = new HashMap(i3);
        for (int i4 = 0; i4 < i3; i4++) {
            C46492M8h c46492M8h = new C46492M8h(dataHolder, i + i4);
            if (c46492M8h.A00("asset_key") != null) {
                map.put(c46492M8h.A00("asset_key"), c46492M8h);
            }
        }
        StringBuilder sbA0o = AnonymousClass001.A0o("DataItemRef{ ");
        DataHolder.A00(dataHolder, "path", i);
        sbA0o.append("uri=".concat(String.valueOf(String.valueOf(Uri.parse(cursorWindowArr[iA01].getString(i, dataHolder.A01.getInt("path")))))));
        sbA0o.append(", dataSz=".concat((blob == null ? StrictModeDI.empty : Integer.valueOf(blob.length)).toString()));
        sbA0o.append(AbstractC10760Rg.A0V(", numAssets=", map.size()));
        if (zIsLoggable && !map.isEmpty()) {
            sbA0o.append(", assets=[");
            Iterator itA10 = AnonymousClass001.A10(map);
            String str2 = "";
            while (itA10.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                sbA0o.append(AbstractC10760Rg.A0x(str2, AnonymousClass001.A0j(entryA13), ": ", ((N33) ((OSS) entryA13.getValue())).A00("asset_id")));
                str2 = ", ";
            }
            sbA0o.append("]");
        }
        return AbstractC10760Rg.A12("DataEventRef{ type=", str, ", dataitem=", AnonymousClass001.A0e(" }", sbA0o), " }");
    }
}
