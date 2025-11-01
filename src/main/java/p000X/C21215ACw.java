package p000X;

import com.facebook.messaging.reactions.model.ReactionsSet;
import com.facebook.xapp.messaging.reactions.multi.model.MessageReactionCount;
import com.facebook.xapp.messaging.reactions.multi.model.MessageReactionsCount;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* renamed from: X.ACw */
/* loaded from: classes5.dex */
public final class C21215ACw implements InterfaceC22243AiN {
    public final MessageReactionsCount A00;

    public C21215ACw(MessageReactionsCount messageReactionsCount) {
        this.A00 = messageReactionsCount;
    }

    @Override // p000X.InterfaceC22243AiN
    public boolean AOI(InterfaceC12750aj interfaceC12750aj) {
        ImmutableList immutableList;
        MessageReactionsCount messageReactionsCount = this.A00;
        if (messageReactionsCount != null && (immutableList = messageReactionsCount.A01) != null && (!(immutableList instanceof Collection) || !immutableList.isEmpty())) {
            Iterator<E> it = immutableList.iterator();
            while (it.hasNext()) {
                if (((MessageReactionCount) it.next()).A05) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p000X.InterfaceC22243AiN
    public int Ago(String str) {
        ImmutableList immutableList;
        MessageReactionsCount messageReactionsCount = this.A00;
        if (messageReactionsCount != null && (immutableList = messageReactionsCount.A01) != null) {
            Iterator<E> it = immutableList.iterator();
            while (it.hasNext()) {
                MessageReactionCount messageReactionCount = (MessageReactionCount) it.next();
                if (C24750yX.areEqual(messageReactionCount.A02, str)) {
                    return messageReactionCount.A00;
                }
            }
        }
        return 0;
    }

    @Override // p000X.InterfaceC22243AiN
    public Set B8h() {
        ImmutableList immutableList;
        MessageReactionsCount messageReactionsCount = this.A00;
        if (messageReactionsCount == null || (immutableList = messageReactionsCount.A01) == null) {
            return AbstractC165607oQ.A1B();
        }
        LinkedHashSet linkedHashSetA1B = AbstractC165607oQ.A1B();
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            linkedHashSetA1B.add(((MessageReactionCount) it.next()).A02);
        }
        return linkedHashSetA1B;
    }

    @Override // p000X.InterfaceC22243AiN
    public ArrayList B8i() {
        return AnonymousClass001.A0v(B8h());
    }

    @Override // p000X.InterfaceC22243AiN
    public ReactionsSet BOB(InterfaceC12750aj interfaceC12750aj) {
        ImmutableList immutableList;
        LinkedHashSet linkedHashSetA1B = AbstractC165607oQ.A1B();
        LinkedHashSet linkedHashSetA1B2 = AbstractC165607oQ.A1B();
        MessageReactionsCount messageReactionsCount = this.A00;
        if (messageReactionsCount != null && (immutableList = messageReactionsCount.A01) != null) {
            Iterator<E> it = immutableList.iterator();
            while (it.hasNext()) {
                MessageReactionCount messageReactionCount = (MessageReactionCount) it.next();
                if (messageReactionCount.A05) {
                    String str = messageReactionCount.A02;
                    C24750yX.A0C(str);
                    linkedHashSetA1B.add(str);
                    linkedHashSetA1B2.add(messageReactionCount.A04);
                }
            }
        }
        return new ReactionsSet(linkedHashSetA1B, linkedHashSetA1B2);
    }

    @Override // p000X.InterfaceC22243AiN
    public boolean BRK() {
        MessageReactionsCount messageReactionsCount = this.A00;
        return messageReactionsCount != null && ((int) messageReactionsCount.A00) == 1;
    }

    @Override // p000X.InterfaceC22243AiN
    public boolean BaM() {
        ImmutableList immutableList;
        MessageReactionsCount messageReactionsCount = this.A00;
        boolean z = false;
        if (messageReactionsCount != null && (immutableList = messageReactionsCount.A01) != null && !immutableList.isEmpty()) {
            z = true;
        }
        return !z;
    }

    @Override // p000X.InterfaceC22243AiN
    public boolean BaN() {
        MessageReactionsCount messageReactionsCount = this.A00;
        return messageReactionsCount == null || messageReactionsCount.A01 == null;
    }

    @Override // p000X.InterfaceC22243AiN
    public int Bms() {
        ImmutableList immutableList;
        MessageReactionsCount messageReactionsCount = this.A00;
        if (messageReactionsCount == null || (immutableList = messageReactionsCount.A01) == null) {
            return 0;
        }
        return immutableList.size();
    }

    @Override // p000X.InterfaceC22243AiN
    public int Bmt() {
        MessageReactionsCount messageReactionsCount = this.A00;
        if (messageReactionsCount != null) {
            return (int) messageReactionsCount.A00;
        }
        return 0;
    }

    public C21215ACw() {
        this.A00 = null;
    }
}
