package p000X;

import com.facebook.messaging.highlightstab.model.HighlightsAttachmentContent;
import com.facebook.messaging.highlightstab.model.HighlightsFeedContent;
import com.facebook.messaging.memories.model.MemoryViewModel;

/* renamed from: X.CdD, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26422CdD {
    public static final MemoryViewModel A00(HighlightsFeedContent highlightsFeedContent) {
        String str;
        Long lA0g;
        String str2;
        Integer num;
        C24750yX.A0G(highlightsFeedContent, 0);
        if (highlightsFeedContent.A01 == CLU.A0D.value && (lA0g = AbstractC18180ln.A0g((str = highlightsFeedContent.A0O))) != null) {
            long jLongValue = lA0g.longValue();
            HighlightsAttachmentContent highlightsAttachmentContent = (HighlightsAttachmentContent) AbstractC12100Xa.A0V(highlightsFeedContent.A0g);
            if (highlightsAttachmentContent != null && (str2 = highlightsAttachmentContent.A0E) != null && (num = highlightsAttachmentContent.A04) != null) {
                int iIntValue = num.intValue();
                Integer num2 = highlightsAttachmentContent.A01;
                if (num2 != null) {
                    int iIntValue2 = num2.intValue();
                    Long l = highlightsFeedContent.A0E;
                    if (l != null) {
                        long jLongValue2 = l.longValue();
                        String str3 = highlightsFeedContent.A0V;
                        if (str3 == null) {
                            str3 = "";
                        }
                        C17700kr c17700kr = C17700kr.A00;
                        return new MemoryViewModel(null, null, null, null, str, str3, null, str2, null, "", null, c17700kr, c17700kr, c17700kr, iIntValue, iIntValue2, EnumC198219Yb.A04.modeId, jLongValue, jLongValue2, 1L, false, false, false);
                    }
                }
            }
        }
        return null;
    }
}
