package androidx.lifecycle;

import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class ViewModelStore {
    public final Map map = new LinkedHashMap();

    @NeverInline
    public final void clear() {
        Iterator it = this.map.values().iterator();
        while (it.hasNext()) {
            ((ViewModel) it.next()).clear$lifecycle_viewmodel_release();
        }
        this.map.clear();
    }
}
