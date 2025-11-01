package p000X;

import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.reactions.M4MessageReactionsReactorsFragment;
import com.facebook.msys.mca.MailboxNullable;
import java.util.Map;

/* renamed from: X.Tuu, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC59664Tuu implements Runnable {
    public static final String __redex_internal_original_name = "M4MessageReactionsReactorsFragment$11$1";
    public final /* synthetic */ MailboxNullable A00;
    public final /* synthetic */ S0X A01;

    public RunnableC59664Tuu(MailboxNullable mailboxNullable, S0X s0x) {
        this.A01 = s0x;
        this.A00 = mailboxNullable;
    }

    @Override // java.lang.Runnable
    public void run() {
        Object obj = this.A00.value;
        if (obj != null) {
            S0X s0x = this.A01;
            M4MessageReactionsReactorsFragment m4MessageReactionsReactorsFragment = (M4MessageReactionsReactorsFragment) s0x.A00;
            String str = s0x.A02;
            Long lValueOf = Long.valueOf(((ECS) obj).mResultSet.getLong(0, 0));
            Message message = m4MessageReactionsReactorsFragment.A09;
            AnonymousClass066.A00(message);
            String str2 = message.A1f;
            ThreadKey threadKey = m4MessageReactionsReactorsFragment.A09.A0V;
            if (str2 == null || threadKey == null || m4MessageReactionsReactorsFragment.A0F == null) {
                return;
            }
            long jA0w = threadKey.A0w();
            AbstractC272018e.A05(115074);
            Map map = m4MessageReactionsReactorsFragment.A0W;
            m4MessageReactionsReactorsFragment.getContext();
            map.put(str, N6T.A00(m4MessageReactionsReactorsFragment.A04, lValueOf, str2, jA0w));
            C45040LLi c45040LLi = (C45040LLi) map.get(str);
            if (c45040LLi != null) {
                c45040LLi.A01.observe(m4MessageReactionsReactorsFragment, new C56255Rz7(m4MessageReactionsReactorsFragment, 19));
            }
        }
    }
}
