package p000X;

import com.facebook.msys.mca.MailboxNullable;
import com.facebook.xapp.messaging.reactions.multi.model.MessageReactionCount;
import com.facebook.xapp.messaging.reactions.multi.model.MessageReactionsCount;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Ab5, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21830Ab5 extends C0RQ implements Function1 {
    public static final C21830Ab5 A00 = new C21830Ab5();

    public C21830Ab5() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        ImmutableList.Builder builder = ImmutableList.builder();
        ECS ecs = (ECS) ((MailboxNullable) obj).value;
        long j = 0;
        if (ecs != null) {
            Iterator it = AbstractC066207a.A09(0, C18N.A04(ecs)).iterator();
            while (it.hasNext()) {
                int iA00 = ((AbstractC09700Me) it).A00();
                String string = ecs.mResultSet.getString(iA00, 4);
                long j2 = ecs.mResultSet.getLong(iA00, 0);
                if (string != null) {
                    j += j2;
                    builder.add((Object) new MessageReactionCount(string, null, null, (int) j2, ecs.mResultSet.getLong(iA00, 2), ecs.mResultSet.getBoolean(iA00, 3)));
                }
            }
        }
        ImmutableList.m410of();
        ImmutableList immutableListBuild = builder.build();
        if (immutableListBuild != null) {
            return new MessageReactionsCount(immutableListBuild, j, false);
        }
        C2N6.A07(immutableListBuild, "reactions");
        throw C0RU.createAndThrow();
    }
}
