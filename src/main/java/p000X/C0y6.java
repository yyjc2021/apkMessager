package p000X;

import android.content.Context;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageItemInfo;
import android.os.Bundle;
import java.util.LinkedList;

/* renamed from: X.0y6 */
/* loaded from: classes.dex */
public abstract class C0y6 {
    public static LinkedList A00(Context context, ComponentInfo[] componentInfoArr) {
        LinkedList linkedList = new LinkedList();
        if (componentInfoArr != null) {
            String strA0Z = AbstractC10760Rg.A0Z(context.getPackageName(), ":nodex");
            C09U c09u = new C09U(componentInfoArr);
            while (c09u.hasNext()) {
                ComponentInfo componentInfo = (ComponentInfo) c09u.next();
                if (componentInfo != null) {
                    Bundle bundle = ((PackageItemInfo) componentInfo).metaData;
                    boolean z = bundle != null ? bundle.getBoolean("crash.loop.exclude", false) : false;
                    if (!C24750yX.areEqual(strA0Z, componentInfo.processName) && !z) {
                        linkedList.add(componentInfo);
                    }
                }
            }
        }
        return linkedList;
    }
}
