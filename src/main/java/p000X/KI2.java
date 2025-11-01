package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.reactions.multi.model.MessageReactionCount;
import com.facebook.xapp.messaging.reactions.reactors.model.MessageReactor;
import com.facebook.xapp.messaging.reactions.reactors.model.Reactor;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableMultimap;
import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes8.dex */
public final class KI2 implements InterfaceC44562Kyi {
    public long A00;
    public Context A01;
    public LifecycleOwner A02;
    public FbUserSession A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public JNS A07;
    public String A08;
    public List A09;
    public Map A0A;
    public boolean A0B;

    private final MessageReactionCount A00(int i) {
        List list;
        if (!this.A0B) {
            list = this.A09;
        } else {
            if (i == 0) {
                return null;
            }
            list = this.A09;
            i--;
        }
        return (MessageReactionCount) list.get(i);
    }

    private final C45040LLi A01(int i) {
        String str;
        MessageReactionCount messageReactionCountA00 = A00(i);
        Long lValueOf = null;
        if (messageReactionCountA00 != null) {
            str = messageReactionCountA00.A02;
            lValueOf = Long.valueOf(messageReactionCountA00.A01);
        } else {
            str = null;
        }
        C273418w.A0G(this.A06);
        C45040LLi c45040LLiA00 = N6T.A00(this.A03, lValueOf, this.A08, this.A00);
        C273418w.A07(this.A04).A06(new KY6(this, c45040LLiA00, str, i));
        return c45040LLiA00;
    }

    public static final ImmutableMultimap A02(SHZ shz, KI2 ki2, int i) {
        AbstractCollection abstractCollection;
        C131236Fl c131236Fl = new C131236Fl();
        if (ki2.A0B && i == 0) {
            Iterator it = ki2.A09.iterator();
            while (it.hasNext()) {
                ki2.A03((MessageReactionCount) it.next(), c131236Fl);
            }
        } else {
            ki2.A03(ki2.A00(i), c131236Fl);
        }
        if (shz != null && (abstractCollection = (AbstractCollection) shz.A00) != null) {
            Iterator it2 = abstractCollection.iterator();
            while (it2.hasNext()) {
                MessageReactor messageReactor = (MessageReactor) it2.next();
                C24750yX.A0F(messageReactor);
                String str = messageReactor.A07;
                String str2 = messageReactor.A04;
                C24750yX.A0C(str2);
                String strValueOf = String.valueOf(messageReactor.A02);
                String str3 = messageReactor.A06;
                C24750yX.A0C(str3);
                c131236Fl.A02(str, new Reactor(str2, strValueOf, str3, C24750yX.areEqual(strValueOf, ((User) C273418w.A0D(ki2.A05)).A17)));
            }
        }
        ImmutableMultimap immutableMultimapA00 = c131236Fl.A00();
        C24750yX.A0C(immutableMultimapA00);
        return immutableMultimapA00;
    }

    private final void A03(MessageReactionCount messageReactionCount, C131236Fl c131236Fl) {
        if (messageReactionCount == null || !messageReactionCount.A05) {
            return;
        }
        String str = messageReactionCount.A02;
        String strA02 = ((User) C273418w.A0D(this.A05)).A0a.A02();
        C24750yX.A0C(strA02);
        String str2 = ((User) C273418w.A0D(this.A05)).A17;
        C24750yX.A0C(str2);
        String strA06 = ((User) C273418w.A0D(this.A05)).A06();
        if (strA06 == null) {
            strA06 = "";
        }
        c131236Fl.A02(str, new Reactor(strA02, str2, strA06, true));
    }

    @Override // p000X.InterfaceC44562Kyi
    public ImmutableMap B8e() {
        List<MessageReactionCount> list = this.A09;
        ImmutableMap.Builder builderA0O = C18O.A0O();
        for (MessageReactionCount messageReactionCount : list) {
            builderA0O.put(messageReactionCount.A02, Integer.valueOf(messageReactionCount.A00));
        }
        ImmutableMap immutableMapBuild = builderA0O.build();
        C24750yX.A0C(immutableMapBuild);
        return immutableMapBuild;
    }

    @Override // p000X.InterfaceC44562Kyi
    public C4G6 B8r(int i) {
        MessageReactionCount messageReactionCountA00 = A00(i);
        C45040LLi c45040LLiA01 = (C45040LLi) this.A0A.get(messageReactionCountA00 != null ? messageReactionCountA00.A02 : null);
        if (c45040LLiA01 == null) {
            c45040LLiA01 = A01(i);
        }
        return A02((SHZ) c45040LLiA01.A01.getValue(), this, i);
    }

    @Override // p000X.InterfaceC44562Kyi
    public int BHe(String str) {
        if (AbstractC18130li.A0Q(str)) {
            return 0;
        }
        Iterator it = this.A09.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (C24750yX.areEqual(((MessageReactionCount) it.next()).A02, str)) {
                break;
            }
            i++;
        }
        return this.A0B ? i + 1 : Math.max(0, i);
    }

    @Override // p000X.InterfaceC44562Kyi
    public void BeI(int i) {
        MessageReactionCount messageReactionCountA00 = A00(i);
        C45040LLi c45040LLiA01 = (C45040LLi) this.A0A.get(messageReactionCountA00 != null ? messageReactionCountA00.A02 : null);
        if (c45040LLiA01 == null) {
            c45040LLiA01 = A01(i);
        }
        C273418w.A07(this.A04).A06(new KTS(c45040LLiA01));
    }
}
