package p000X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class C5V extends C8r3 {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C8r3
    public /* bridge */ /* synthetic */ void A0Y(InterfaceC21975AdY interfaceC21975AdY) {
        C27246CrK c27246CrK;
        C24750yX.A0G(interfaceC21975AdY, 0);
        if (A0U().isPresent()) {
            DQ0 dq0 = (DQ0) A0U().get();
            c27246CrK = new C27246CrK();
            C2N6.A06(dq0);
            if (dq0 == null) {
                throw AnonymousClass001.A0R("mBlockedUsers");
            }
            c27246CrK.A00 = dq0.A00;
            c27246CrK.A01 = dq0.A01;
            c27246CrK.A02 = dq0.A02;
        } else {
            c27246CrK = new C27246CrK();
        }
        C273418w.A0G(this.A02);
        FbUserSession fbUserSession = this.A01;
        ImmutableList immutableListA01 = GS8.A01(fbUserSession);
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        C4GG c4ggA0e = C18N.A0e(immutableListA01);
        while (c4ggA0e.hasNext()) {
            builderA0x.add((Object) C18N.A0Z(c4ggA0e).A0n);
        }
        c27246CrK.A00 = C1C4.A01(builderA0x);
        C273418w.A0G(this.A02);
        ImmutableList immutableListA012 = GS8.A01(fbUserSession);
        Context context = ((Fragment) A0V().get()).getContext();
        if (context == null) {
            throw AnonymousClass001.A0O();
        }
        String str = ((User) immutableListA012.get(0)).A0a.firstName;
        String string = (immutableListA012.size() != 1 || str == null) ? context.getString(2132032314) : C18O.A0f(context, str, 2132032312);
        C24750yX.A0C(string);
        c27246CrK.A02 = string;
        C273418w.A0G(this.A02);
        ImmutableList immutableListA013 = GS8.A01(fbUserSession);
        Context context2 = ((Fragment) A0V().get()).getContext();
        if (context2 == null) {
            throw AnonymousClass001.A0O();
        }
        String strA0z = AbstractC22353AkE.A0z((User) immutableListA013.get(0));
        String str2 = ((User) immutableListA013.get(0)).A0a.firstName;
        String string2 = (immutableListA013.size() != 1 || str2 == null || strA0z == null) ? context2.getString(2132032313) : AbstractC165617oR.A0s(context2, strA0z, str2, 2132032311);
        C24750yX.A0C(string2);
        c27246CrK.A01 = string2;
        DQ0 dq02 = new DQ0();
        ImmutableList immutableList = c27246CrK.A00;
        C2N6.A07(immutableList, "blockedUsers");
        dq02.A00 = immutableList;
        String str3 = c27246CrK.A01;
        C2N6.A07(str3, "messageText");
        dq02.A01 = str3;
        String str4 = c27246CrK.A02;
        C2N6.A07(str4, "titleText");
        dq02.A02 = str4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A0a(dq02);
    }
}
