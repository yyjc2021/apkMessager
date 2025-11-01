package p000X;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.collect.ImmutableSet;
import dalvik.annotation.optimization.NeverInline;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: X.8fg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C181138fg extends AbstractC90354Jp {
    public long A00;
    public ThreadSummary A01;
    public String A02;
    public Set A03;
    public boolean A04;
    public final FbUserSession A05;
    public final C273418w A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C181138fg(RecyclerView recyclerView, FbUserSession fbUserSession) {
        super(recyclerView, (ScheduledExecutorService) C272118f.A01(16429));
        C24750yX.A0G(recyclerView, 1);
        this.A05 = fbUserSession;
        Context context = recyclerView.getContext();
        C24750yX.A0C(context);
        this.A06 = C273318u.A01(context, 98766);
        this.A00 = -1L;
    }

    @Override // p000X.AbstractC90354Jp
    public long A0c() {
        return this.A04 ? 3000L : 1000L;
    }

    @Override // p000X.AbstractC90354Jp
    public InterfaceC88554As A0d() {
        this.A03 = new LinkedHashSet();
        return new InterfaceC88554As() { // from class: X.8fh
            @Override // p000X.InterfaceC88554As
            public /* bridge */ /* synthetic */ void add(Object obj) {
                C24750yX.A0G(obj, 0);
                C181138fg c181138fg = this.A00;
                ImmutableSet immutableSet = AbstractC90354Jp.A05;
                Set set = c181138fg.A03;
                if (set != null) {
                    set.add(obj);
                }
            }

            @Override // p000X.InterfaceC88554As
            public void clear() {
                C181138fg c181138fg = this.A00;
                ImmutableSet immutableSet = AbstractC90354Jp.A05;
                Set set = c181138fg.A03;
                if (set != null) {
                    set.clear();
                }
            }

            @Override // p000X.InterfaceC88554As
            public boolean isEmpty() {
                C181138fg c181138fg = this.A00;
                ImmutableSet immutableSet = AbstractC90354Jp.A05;
                Set set = c181138fg.A03;
                if (set != null) {
                    return set.isEmpty();
                }
                return true;
            }
        };
    }

    @Override // p000X.AbstractC90354Jp
    public /* bridge */ /* synthetic */ String A0e() {
        Message[] messageArr;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        Set set = this.A03;
        if (set == null || (messageArr = (Message[]) set.toArray(new Message[0])) == null) {
            messageArr = new Message[0];
        }
        for (Message message : messageArr) {
            C184688mO c184688mO = (C184688mO) C273418w.A0D(this.A06);
            FbUserSession fbUserSession = this.A05;
            ThreadSummary threadSummary = this.A01;
            AbstractC49542Gf.A08(c184688mO.A01(fbUserSession, message, threadSummary != null ? threadSummary.BIp() : null, false), sbA0k, true);
        }
        return C24750yX.A03(sbA0k);
    }

    @Override // p000X.AbstractC90354Jp
    public boolean A0g(int i) {
        Set set;
        if (AbstractC90354Jp.A05.contains(Integer.valueOf(i))) {
            return this.A04 || ((set = this.A03) != null && (set.isEmpty() ^ true));
        }
        return false;
    }

    @Override // p000X.AbstractC90354Jp
    public /* bridge */ /* synthetic */ boolean A0h(Object obj) {
        C24750yX.A0G((Message) obj, 0);
        return !C24750yX.areEqual(r3.A1f, this.A02);
    }

    @NeverInline
    public void A0i(Message message) {
        C24750yX.A0G(message, 0);
        super.A0f(message);
        Set set = this.A03;
        if (set == null || !set.contains(message)) {
            return;
        }
        this.A02 = message.A1f;
    }
}
