package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import java.util.LinkedHashMap;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GAG {
    public final C0M4 A02 = C271918d.A00(99232);
    public final C0M4 A00 = C271918d.A00(98583);
    public final C0M4 A01 = C271918d.A00(67325);

    public C35364Gql A00(Context context, FbUserSession fbUserSession, InterfaceC36371HPw interfaceC36371HPw, C2B8 c2b8, HNW hnw, ImmutableList immutableList) {
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        linkedHashMapA10.putAll(F3T.A00(fbUserSession, c2b8, ((GCG) AbstractC272018e.A07(context, 99171)).A01(fbUserSession, c2b8), C272118f.A01(99200)));
        GLC glcA00 = GLC.A00(new C30413EMb(), immutableList, "universal_search");
        F3L f3l = F3L.A01;
        ImmutableList.Builder builder = glcA00.A08;
        builder.add((Object) f3l);
        C35329GqB c35329GqB = new C35329GqB();
        c35329GqB.A01 = fbUserSession;
        c35329GqB.A00 = -1;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        builder.add((Object) c35329GqB);
        glcA00.A09.add((Object) hnw);
        glcA00.A02(linkedHashMapA10.keySet());
        C35333GqF c35333GqF = (C35333GqF) C28231Dh.A01(context, 98584);
        c35333GqF.A01 = fbUserSession;
        builder.add((Object) c35333GqF);
        this.A00.get();
        builder.add((Object) new C35338GqK(fbUserSession, context));
        this.A01.get();
        C1070951h c1070951h = new C1070951h(fbUserSession, C2B8.A0S);
        GAH gah = (GAH) C272118f.A01(99165);
        C30419EMh c30419EMh = new C30419EMh();
        c30419EMh.A01 = interfaceC36371HPw;
        c30419EMh.A00 = c1070951h;
        c30419EMh.A02 = linkedHashMapA10;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ImmutableList.Builder builder2 = glcA00.A07;
        builder2.add((Object) c30419EMh);
        builder2.add((Object) gah.A00.A0x(fbUserSession, linkedHashMapA10));
        this.A02.get();
        return new C35364Gql(c1070951h, C34259GFd.A00(context, fbUserSession, glcA00), linkedHashMapA10.keySet());
    }
}
