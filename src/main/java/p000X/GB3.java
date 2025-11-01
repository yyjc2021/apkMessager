package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.util.Collection;

/* loaded from: classes7.dex */
public final class GB3 {
    public final Context A00;
    public final FbUserSession A01;
    public final EEH A02;
    public final G8X A03;
    public final C34227GDm A04;
    public final C0M4 A05 = C271818c.A00(16397);

    public GB3(FbUserSession fbUserSession, Context context) {
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A02 = (EEH) AbstractC272018e.A07(context, 98468);
        this.A04 = (C34227GDm) AbstractC272018e.A07(context, 100324);
        this.A03 = (G8X) AbstractC272018e.A07(context, 99349);
    }

    public C2AH A00(C32814Fca c32814Fca) {
        C64352vo c64352voA00 = C64352vo.A00(81);
        GK7 gk7 = c32814Fca.A02;
        ImmutableSet immutableSet = gk7.A00;
        c64352voA00.A0A(c32814Fca.A06, "search_query");
        c64352voA00.A08("unified_config", gk7.A01);
        C1F6 c1f6A17 = ECF.A17();
        C4GG it = immutableSet.iterator();
        while (it.hasNext()) {
            String str = "recommended_communities";
            switch (((C51b) it.next()).ordinal()) {
                case 0:
                case 1:
                case 2:
                    str = "user";
                    c1f6A17.A08(str);
                    break;
                case 3:
                    str = "group_thread";
                    c1f6A17.A08(str);
                    break;
                case 4:
                case 5:
                case 14:
                case 21:
                case 22:
                case 26:
                    c1f6A17.A08(str);
                    break;
                case 6:
                case 7:
                case 19:
                case 20:
                    str = "cm_thread";
                    c1f6A17.A08(str);
                    break;
                case 8:
                    str = "page";
                    c1f6A17.A08(str);
                    break;
                case 11:
                    str = "matched_message_thread";
                    c1f6A17.A08(str);
                    break;
                case 12:
                    str = "search_cta";
                    c1f6A17.A08(str);
                    break;
            }
        }
        c64352voA00.A04(ImmutableList.copyOf((Collection) c1f6A17.build()), "entity_types");
        ImmutableList.Builder builder = ImmutableList.builder();
        if (immutableSet.contains(C51b.A07)) {
            builder.add((Object) "CONTACT");
        }
        if (immutableSet.contains(C51b.A0R)) {
            builder.add((Object) "NON_FRIEND_NON_CONTACT");
        }
        c64352voA00.A04(builder.build(), "user_types");
        c64352voA00.A08("session_id", c32814Fca.A08);
        c64352voA00.A08(C18M.A00(570), c32814Fca.A07);
        String str2 = c32814Fca.A05;
        if (str2 != null) {
            c64352voA00.A08("query_id", str2);
        }
        int i = c32814Fca.A01;
        if (i > 0) {
            Integer numValueOf = Integer.valueOf(i);
            c64352voA00.A07("results_limit", numValueOf);
            c64352voA00.A07("num_users_query", numValueOf);
            c64352voA00.A07("num_group_threads_query", numValueOf);
        }
        int i2 = c32814Fca.A00;
        if (i2 > 0) {
            c64352voA00.A07("num_pages_query", Integer.valueOf(i2));
        }
        ImmutableList immutableList = c32814Fca.A03;
        if (!immutableList.isEmpty()) {
            c64352voA00.A04(immutableList, "exclude_ids");
        }
        if (immutableSet.contains(C51b.A0U)) {
            c64352voA00.A06("include_pages", AnonymousClass001.A0K());
        }
        ImmutableSet immutableSet2 = c32814Fca.A04;
        if (immutableSet2 != null) {
            c64352voA00.A04(immutableSet2.asList(), "group_participants");
        }
        this.A02.A01(c64352voA00);
        this.A04.A02(c64352voA00);
        C84793wt c84793wtA00 = C84793wt.A00(c64352voA00);
        G8X g8x = this.A03;
        FbUserSession fbUserSession = this.A01;
        g8x.A00(fbUserSession, c84793wtA00);
        ECI.A1J(c84793wtA00);
        AbstractC93734aB.A1N(c84793wtA00, 2971616476299527L);
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        AbstractC93734aB.A1N(c84793wtA00, 2971616476299527L);
        C2AH c2ahA00 = AbstractC119455kA.A00(c1obA02.A06(c84793wtA00));
        return ECI.A0o(this.A05, ECW.A00(this, 39), c2ahA00);
    }
}
