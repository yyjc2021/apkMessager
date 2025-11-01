package p000X;

import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;

/* renamed from: X.6Tq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C134686Tq extends C79Z implements InterfaceC1519378y {
    public MessagesCollection A00;
    public ThreadKey A01;
    public ThreadSummary A02;
    public C60U A03;
    public User A04;
    public ImmutableList A05;

    @Override // p000X.InterfaceC1519378y
    public C60U AiQ() {
        return this.A03;
    }

    @Override // p000X.InterfaceC1519378y
    public MessagesCollection Azv() {
        return this.A00;
    }

    @Override // p000X.InterfaceC1519378y
    public ImmutableList BBL() {
        return this.A05;
    }

    @Override // p000X.InterfaceC1519378y
    public User BED() {
        return this.A04;
    }

    @Override // p000X.InterfaceC1519378y
    public ThreadKey BIw() {
        return this.A01;
    }

    @Override // p000X.InterfaceC1519378y
    public ThreadSummary BJ8() {
        return this.A02;
    }
}
