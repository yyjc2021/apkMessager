package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.Executor;

/* renamed from: X.3pb */
/* loaded from: classes3.dex */
public final class C81053pb {
    public final C273418w A00 = C273518x.A00(16436);

    public static final void A00(FbUserSession fbUserSession, final EnumC476227t enumC476227t, C81053pb c81053pb, ImmutableList immutableList) {
        if (EnumC476227t.A02 == enumC476227t || immutableList.isEmpty()) {
            return;
        }
        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 65658);
        final C273418w c273418wA022 = AbstractC29061Hl.A02(fbUserSession, 68045);
        if (enumC476227t == EnumC476227t.A03 || enumC476227t == EnumC476227t.A04) {
            ((C56392fW) c273418wA02.A00.get()).A04(new InterfaceC88814Cc() { // from class: X.3pc
                @Override // p000X.InterfaceC88814Cc
                public /* bridge */ /* synthetic */ void CBv(Object obj) {
                    ImmutableList immutableList2 = (ImmutableList) obj;
                    C24750yX.A0G(immutableList2, 0);
                    ((C868842l) c273418wA022.get()).A00(enumC476227t, immutableList2);
                }
            }, immutableList, (Executor) c81053pb.A00.A00.get());
        }
    }

    public final void A01(FbUserSession fbUserSession, EnumC476227t enumC476227t, long j) {
        ImmutableList immutableListM411of = ImmutableList.m411of((Object) Long.valueOf(j));
        C24750yX.A0C(immutableListM411of);
        A00(fbUserSession, enumC476227t, this, immutableListM411of);
    }
}
