package p000X;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public abstract class FQ2 implements HMI {
    public static final Map A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ FQ2[] A02;

    static {
        FQ2[] fq2Arr = new FQ2[0];
        A02 = fq2Arr;
        C268916y c268916yA00 = AbstractC269016z.A00(fq2Arr);
        A01 = c268916yA00;
        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC93764aE.A03(c268916yA00));
        Iterator<E> it = c268916yA00.iterator();
        if (it.hasNext()) {
            it.next();
            throw AnonymousClass001.A0R("getImageName");
        }
        A00 = linkedHashMap;
    }
}
