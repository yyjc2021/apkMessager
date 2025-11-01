package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;

/* renamed from: X.Gqg, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35359Gqg implements HQE {
    public final Context A00;
    public final FbUserSession A01;
    public final C0M4 A02;
    public final C0M4 A03;
    public final C0M4 A04 = C271818c.A00(16745);
    public final C0M4 A05 = C271818c.A00(66086);
    public final C0M4 A06 = C271818c.A00(16744);
    public final C2B8 A07;

    public C35359Gqg(Context context, FbUserSession fbUserSession, C2B8 c2b8) {
        this.A07 = c2b8;
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A02 = AbstractC22352AkD.A0J(context, 16740);
        this.A03 = AbstractC22352AkD.A0J(context, 67644);
    }

    @Override // p000X.HQE
    public DataSourceIdentifier Aie() {
        this.A03.get();
        return ClientDataSourceIdentifier.A0j;
    }

    @Override // p000X.HQE
    public /* bridge */ /* synthetic */ ImmutableList BAs(G65 g65, Object obj) {
        String str = (String) obj;
        if (AbstractC29281Ij.A09(str)) {
            return ImmutableList.m410of();
        }
        String strTrim = str.trim();
        String str2 = g65 != null ? g65.A04 : "";
        C473126d c473126dA00 = ((C472926b) this.A02.get()).A00("MessengerContactsSearchItemDataSource facebook users");
        c473126dA00.A03 = strTrim;
        C2B8 c2b8 = this.A07;
        ImmutableList.Builder builder = ImmutableList.builder();
        builder.addAll(C26W.A05);
        C41321rL c41321rLA0u = ECF.A0u(this.A05);
        C24750yX.A0G(c2b8, 0);
        if (c41321rLA0u.A06() && (c2b8 == C2B8.A0M || c2b8 == C2B8.A0N || c2b8 == C2B8.A0S || c2b8 == C2B8.A0W || c2b8 == C2B8.A0O || c2b8 == C2B8.A0P || c2b8 == C2B8.A0L || c2b8 == C2B8.A0K)) {
            builder.add((Object) C26W.A08);
        }
        C2B8 c2b82 = C2B8.A08;
        if (c2b8 != c2b82) {
            builder.add((Object) C26W.A0D);
        }
        c473126dA00.A05 = builder.build();
        boolean zEquals = c2b8.equals(c2b82);
        c473126dA00.A07 = zEquals;
        c473126dA00.A0A = zEquals;
        c473126dA00.A09 = true;
        c473126dA00.A0C = true;
        c473126dA00.A01 = EnumC473326g.A04;
        c473126dA00.A0I = true;
        c473126dA00.A00 = zEquals ? -1 : 30;
        c473126dA00.A02 = str2;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        HashSet hashSetA0y = C18N.A0y(((C26m) this.A04.get()).A06);
        this.A06.get();
        FbUserSession fbUserSession = this.A01;
        C56432fa c56432faA00 = C473726k.A00(fbUserSession, c473126dA00, hashSetA0y);
        while (c56432faA00.hasNext()) {
            User user = (User) c56432faA00.next();
            String str3 = user.A17;
            if (str3 != null && !str3.isEmpty()) {
                arrayListA0t.add(user);
            }
        }
        Object[] objArrA1a = AnonymousClass001.A1a(strTrim, arrayListA0t.size());
        Context context = this.A00;
        ((C100454mZ) C1C7.A02(context, fbUserSession, 98459)).A00("ContactsSearchItemDataSource", "getContacts(\"%s\") found %d results", objArrA1a);
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) new C36721iF(ECW.A00(this, 43), arrayListA0t));
        ((C100454mZ) C1C7.A02(context, fbUserSession, 98459)).A00("ContactsSearchItemDataSource", "getResult(\"%s\") returned %d results", AnonymousClass001.A1a(strTrim, immutableListCopyOf.size()));
        return immutableListCopyOf;
    }

    @Override // p000X.HQE
    public String getFriendlyName() {
        return "ContactsSearchItemDataSource";
    }
}
