package p000X;

import java.util.Iterator;
import java.util.List;
import java.util.Random;
import kotlin.jvm.functions.Function1;

/* loaded from: classes7.dex */
public final class G3X {
    public int A00;
    public C32892FeC A01;
    public List A02;
    public Random A03;

    public static final CKM A00(String str, List list) {
        if (str != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                CKM ckm = (CKM) ((Function1) it.next()).invoke(str);
                if (ckm != null) {
                    return ckm;
                }
            }
        }
        return null;
    }
}
