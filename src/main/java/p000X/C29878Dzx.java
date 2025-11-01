package p000X;

import com.facebook.messaging.highlightstab.model.HighlightsMemberContent;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Dzx, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29878Dzx extends C0RQ implements Function1 {
    public static final C29878Dzx A00 = new C29878Dzx();

    public C29878Dzx() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        HighlightsMemberContent highlightsMemberContent = (HighlightsMemberContent) obj;
        C24750yX.A0G(highlightsMemberContent, 0);
        String str = highlightsMemberContent.A08;
        if (str != null) {
            return str;
        }
        String str2 = highlightsMemberContent.A05;
        return str2 == null ? "" : str2;
    }
}
