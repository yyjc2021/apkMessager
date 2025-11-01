package p000X;

import java.io.Serializable;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;

/* renamed from: X.PMa */
/* loaded from: classes10.dex */
public abstract class AbstractC51893PMa extends AbstractC54599RDg implements Serializable {
    public transient int A00;
    public transient Map A01;

    public List A00(Object obj, Collection collection) {
        List list = (List) collection;
        return list instanceof RandomAccess ? new PMV(null, this, obj, list) : new PMW(null, this, obj, list);
    }
}
