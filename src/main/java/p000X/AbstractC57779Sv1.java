package p000X;

import com.facebook.acra.util.minidump.MinidumpReader;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Sv1 */
/* loaded from: classes11.dex */
public abstract class AbstractC57779Sv1 {
    public static final ImmutableList A00;

    static {
        String[] strArr = new String[180];
        System.arraycopy(AbstractC56226RyZ.A1R(), 0, strArr, 0, 27);
        AbstractC56227Rya.A05(strArr);
        System.arraycopy(AbstractC56227Rya.A0L(), 0, strArr, 54, 27);
        System.arraycopy(AbstractC56227Rya.A0j(), 0, strArr, 81, 27);
        System.arraycopy(AbstractC56227Rya.A0r(), 0, strArr, MinidumpReader.MODULE_FULL_SIZE, 27);
        System.arraycopy(AbstractC56227Rya.A0f(), 0, strArr, 135, 27);
        A00 = AbstractC56227Rya.A00(strArr);
    }
}
