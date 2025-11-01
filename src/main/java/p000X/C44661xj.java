package p000X;

import android.content.res.Resources;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.orca.R;
import com.facebook.secure.secrettypes.SecretString;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: X.1xj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C44661xj extends AbstractC90354Jp {
    public final Map A00;

    public C44661xj(RecyclerView recyclerView) {
        super(recyclerView, (ScheduledExecutorService) C272118f.A01(16429));
        this.A00 = new LinkedHashMap();
    }

    @Override // p000X.AbstractC90354Jp
    public InterfaceC88554As A0d() {
        return new InterfaceC88554As() { // from class: X.1xl
            @Override // p000X.InterfaceC88554As
            public /* bridge */ /* synthetic */ void add(Object obj) {
                ThreadSummary threadSummary = (ThreadSummary) obj;
                C24750yX.A0G(threadSummary, 0);
                C44661xj c44661xj = this.A00;
                ImmutableSet immutableSet = AbstractC90354Jp.A05;
                c44661xj.A00.put(threadSummary.A0i, threadSummary);
            }

            @Override // p000X.InterfaceC88554As
            public void clear() {
                C44661xj c44661xj = this.A00;
                ImmutableSet immutableSet = AbstractC90354Jp.A05;
                c44661xj.A00.clear();
            }

            @Override // p000X.InterfaceC88554As
            public boolean isEmpty() {
                C44661xj c44661xj = this.A00;
                ImmutableSet immutableSet = AbstractC90354Jp.A05;
                return c44661xj.A00.isEmpty();
            }
        };
    }

    @Override // p000X.AbstractC90354Jp
    public String A0e() {
        SecretString secretString;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (ThreadSummary threadSummary : this.A00.values()) {
            String str = threadSummary.A1s;
            if (str == null) {
                ThreadKey threadKey = threadSummary.A0i;
                if (ThreadKey.A0q(threadKey)) {
                    ThreadParticipant threadParticipantA03 = C2P5.A03(threadSummary, ThreadKey.A0R(threadKey));
                    if (threadParticipantA03 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    secretString = threadParticipantA03.A05.A0A;
                } else if (ThreadKey.A0m(threadKey) || threadKey.A1P()) {
                    ParticipantInfo participantInfo = threadSummary.A0e;
                    str = null;
                    if (participantInfo != null && (secretString = participantInfo.A0A) != null) {
                    }
                }
                str = secretString.A00;
            }
            linkedHashSet.add(str);
        }
        View view = ((AbstractC90354Jp) this).A00;
        if (view == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        Resources resources = view.getResources();
        String quantityString = linkedHashSet.iterator().next() == null ? resources.getQuantityString(R.plurals._name_removed__res_0x7f1200d5, linkedHashSet.size()) : linkedHashSet.size() == 1 ? resources.getString(2132029734, linkedHashSet.iterator().next()) : resources.getQuantityString(R.plurals._name_removed__res_0x7f1200d4, linkedHashSet.size() - 1, linkedHashSet.iterator().next(), Integer.valueOf(linkedHashSet.size() - 1));
        C24750yX.A0F(quantityString);
        return quantityString;
    }

    @Override // p000X.AbstractC90354Jp
    public /* bridge */ /* synthetic */ boolean A0h(Object obj) {
        ThreadSummary threadSummary = (ThreadSummary) obj;
        C24750yX.A0G(threadSummary, 0);
        ParticipantInfo participantInfo = threadSummary.A0e;
        if (participantInfo != null) {
            if (AbstractC272018e.A05(66265) == null) {
                return false;
            }
            UserKey userKey = participantInfo.A0G;
            User user = (User) AbstractC272018e.A05(66265);
            if (C24750yX.areEqual(userKey, user != null ? user.A0n : null)) {
                return false;
            }
        }
        if (!C2P5.A0H(threadSummary)) {
            return false;
        }
        Map map = this.A00;
        ThreadKey threadKey = threadSummary.A0i;
        if (map.containsKey(threadKey)) {
            ThreadSummary threadSummary2 = (ThreadSummary) map.get(threadKey);
            if ((threadSummary2 != null ? threadSummary2.A0A : -1L) >= threadSummary.A0A) {
                return false;
            }
        }
        return true;
    }
}
