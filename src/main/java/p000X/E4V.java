package p000X;

import com.facebook.messaging.highlightstab.model.HighlightsReactionContent;
import kotlin.jvm.functions.Function2;

/* loaded from: classes6.dex */
public final class E4V extends C0RQ implements Function2 {
    public static final E4V A00 = new E4V();

    public E4V() {
        super(2);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        HighlightsReactionContent highlightsReactionContent = (HighlightsReactionContent) obj;
        HighlightsReactionContent highlightsReactionContent2 = (HighlightsReactionContent) obj2;
        C24750yX.A0I(highlightsReactionContent, highlightsReactionContent2);
        return Integer.valueOf((int) (highlightsReactionContent2.A01 - highlightsReactionContent.A01));
    }
}
