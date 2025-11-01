package p000X;

import com.facebook.messaging.highlightstab.model.HighlightsAttachmentContent;
import com.facebook.messaging.highlightstab.model.HighlightsFeedContent;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* renamed from: X.DNl, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28136DNl implements InterfaceC30072E7j {
    public static final C28136DNl A00 = new C28136DNl();

    @Override // p000X.InterfaceC30072E7j
    public final InterfaceC164647mX A4i(HighlightsFeedContent highlightsFeedContent) {
        Integer num;
        Integer num2;
        List list = highlightsFeedContent.A0g;
        if (list.isEmpty()) {
            return null;
        }
        HighlightsAttachmentContent highlightsAttachmentContent = (HighlightsAttachmentContent) AbstractC12100Xa.A0U(list);
        CLM clmA00 = AbstractC26421CdC.A00(highlightsAttachmentContent.A03);
        if (!AbstractC12100Xa.A15(D2W.A00, clmA00)) {
            return null;
        }
        String str = clmA00 == CLM.A09 ? highlightsAttachmentContent.A0D : highlightsAttachmentContent.A0E;
        if (str == null || (num = highlightsAttachmentContent.A04) == null || (num2 = highlightsAttachmentContent.A01) == null) {
            return null;
        }
        C130776Dg c130776Dg = new C130776Dg();
        c130776Dg.A00(highlightsAttachmentContent.A0B);
        c130776Dg.A0H = str;
        int iIntValue = num.intValue();
        c130776Dg.A04 = iIntValue;
        int iIntValue2 = num2.intValue();
        c130776Dg.A03 = iIntValue2;
        c130776Dg.A02 = iIntValue;
        c130776Dg.A01 = iIntValue2;
        c130776Dg.A0I = true;
        ImmutableList immutableListM411of = ImmutableList.m411of((Object) new Photo(c130776Dg));
        C118365ha c118365ha = new C118365ha();
        String str2 = highlightsFeedContent.A0V;
        if (str2 == null) {
            str2 = "";
        }
        c118365ha.A08 = str2;
        C24750yX.A0F(immutableListM411of);
        C24750yX.A0G(immutableListM411of, 0);
        c118365ha.A00 = immutableListM411of;
        return new C5WZ(c118365ha);
    }
}
