package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.memberlist.extradata.RequestToJoinChatInfo;
import com.facebook.messaging.communitymessaging.memberlist.extradata.RequestToJoinVersion;
import com.facebook.messaging.data.communitymessaging.memberlist.model.CommunityMemberListSource;
import com.facebook.messaging.model.threadkey.ThreadKey;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;

/* renamed from: X.TLf, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58530TLf {
    public static final C58530TLf A00 = new C58530TLf();

    public final void A00(FbUserSession fbUserSession, InterfaceC875145m interfaceC875145m, C5qI c5qI, C27620Cyl c27620Cyl) throws Exception {
        Long lValueOf;
        String string;
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0J(interfaceC875145m, c27620Cyl);
        JsonObject jsonObjectA01 = C158057bA.A01(c5qI);
        ThreadKey threadKeyA0Q = ThreadKey.A0Q(Spe.A00(jsonObjectA01), true);
        if (threadKeyA0Q != null) {
            C27775D3n c27775D3n = C23338B4i.A0d;
            C27797D4s c27797D4s = new C27797D4s();
            c27797D4s.A02(CommunityMemberListSource.A0L);
            c27797D4s.A02(new RequestToJoinChatInfo(RequestToJoinVersion.A03));
            c27775D3n.A01(interfaceC875145m, EnumC28011By.A0E, threadKeyA0Q, c27797D4s.A01());
            C27618Cyj c27618Cyj = (C27618Cyj) C272118f.A01(83061);
            JsonElement jsonElement = (JsonElement) jsonObjectA01.get(AbstractC44809L6o.A00(29));
            if (jsonElement != null) {
                try {
                    lValueOf = Long.valueOf(new C5IE(AbstractC51127Okb.A07(jsonElement).A00()).A08());
                } catch (C55463RiJ unused) {
                    lValueOf = null;
                }
            } else {
                lValueOf = null;
            }
            if (!c27618Cyj.A00(fbUserSession, AbstractC56224RyX.A0O("group_id", jsonObjectA01)) || lValueOf == null) {
                string = threadKeyA0Q.toString();
                C24750yX.A0F(string);
            } else {
                StringBuilder sbA0o = AbstractC44811L6q.A0o(threadKeyA0Q);
                sbA0o.append(':');
                string = AnonymousClass001.A0b(lValueOf, sbA0o);
            }
            c27620Cyl.A02(string, AbstractC58499TJs.A00(c5qI.A04));
        }
    }
}
