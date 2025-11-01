package p000X;

import com.facebook.xapp.messaging.reactions.multi.model.MessageReactionCount;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Km6, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43834Km6 extends C0RQ implements Function1 {
    public static final C43834Km6 A00 = new C43834Km6();

    public C43834Km6() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        MessageReactionCount messageReactionCount = (MessageReactionCount) obj;
        C24750yX.A0G(messageReactionCount, 0);
        return AbstractC10760Rg.A0e(messageReactionCount.A02, messageReactionCount.A05 ? " REACTED" : "", 'x', messageReactionCount.A00);
    }
}
