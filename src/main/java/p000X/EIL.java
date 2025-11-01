package p000X;

import com.facebook.messaging.montage.forked.viewer.model.StoryCardTextModel;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Deprecated;

/* loaded from: classes7.dex */
public abstract class EIL {
    @Deprecated(message = "")
    public static final Integer A00(InterfaceC36408HRi interfaceC36408HRi) {
        String str;
        if (interfaceC36408HRi != null) {
            if (interfaceC36408HRi.AwC() != null) {
                return C0RG.A0u;
            }
            EIM eimAyG = interfaceC36408HRi.AyG();
            if (eimAyG != null && (str = eimAyG.A08) != null && str.length() != 0) {
                return C0RG.A01;
            }
            StoryCardTextModel storyCardTextModelBIc = interfaceC36408HRi.BIc();
            if (storyCardTextModelBIc != null && storyCardTextModelBIc.A04) {
                return C0RG.A0N;
            }
            StoryCardTextModel storyCardTextModelBIc2 = interfaceC36408HRi.BIc();
            if (storyCardTextModelBIc2 != null && storyCardTextModelBIc2.A00 != null) {
                return C0RG.A0Y;
            }
            HT4 ht4 = (HT4) ((EIG) interfaceC36408HRi).A06.get();
            if (ht4 != null) {
                ImmutableList immutableListA0x = AbstractC165607oQ.A0x(ht4, C58462jc.class, -738997328, 906223158);
                if (!(immutableListA0x instanceof Collection) || !immutableListA0x.isEmpty()) {
                    Iterator<E> it = immutableListA0x.iterator();
                    while (it.hasNext()) {
                        HT4 ht42 = (HT4) it.next();
                        if (ht42.A0L(-880905839, C58462jc.class, 37170545) != null && ht42.A0e(C6GL.A1K, 139866732).contains(C6GL.A05)) {
                            return C0RG.A0j;
                        }
                    }
                }
            }
            if (interfaceC36408HRi.AyG() != null) {
                return C0RG.A00;
            }
        }
        return C0RG.A1O;
    }

    public static final Integer A01(InterfaceC36408HRi interfaceC36408HRi) {
        EIM eimAyG = interfaceC36408HRi.AyG();
        if (interfaceC36408HRi.AwC() != null) {
            return C0RG.A0u;
        }
        StoryCardTextModel storyCardTextModelBIc = interfaceC36408HRi.BIc();
        if (storyCardTextModelBIc == null || !storyCardTextModelBIc.A04) {
            StoryCardTextModel storyCardTextModelBIc2 = interfaceC36408HRi.BIc();
            if (storyCardTextModelBIc2 != null && storyCardTextModelBIc2.A00 != null) {
                return C0RG.A0Y;
            }
            if (eimAyG != null) {
                String str = eimAyG.A08;
                if (str != null && str.length() != 0) {
                    return C0RG.A01;
                }
                String str2 = eimAyG.A03;
                if (str2 != null && str2.length() != 0) {
                    return C0RG.A15;
                }
                String str3 = eimAyG.A04;
                if (str3 == null || str3.length() == 0) {
                    throw AnonymousClass001.A0P("Can't find media type");
                }
                return C0RG.A00;
            }
        }
        return C0RG.A0N;
    }
}
