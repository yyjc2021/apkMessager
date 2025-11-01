package p000X;

import com.facebook.messaging.model.platformmetadata.types.quickreply.QuickReplyItem;
import kotlin.jvm.functions.Function1;

/* renamed from: X.DzC, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29831DzC extends C0RQ implements Function1 {
    public static final C29831DzC A00 = new C29831DzC();

    public C29831DzC() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        QuickReplyItem quickReplyItem = (QuickReplyItem) obj;
        C24750yX.A0G(quickReplyItem, 0);
        AbstractC38141kx abstractC38141kx = quickReplyItem.A06;
        return String.valueOf(C0FA.A0J(abstractC38141kx != null ? abstractC38141kx.A0G("sticker_id") : null, null));
    }
}
