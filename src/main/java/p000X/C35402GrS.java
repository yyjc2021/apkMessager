package p000X;

import com.facebook.messaging.business.search.model.PlatformSearchUserData;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.search.lists.model.MessageSearchMessageModel;
import com.facebook.messaging.search.lists.model.MessageSearchThreadModel;
import com.facebook.user.model.User;
import redex.C$StoreFenceHelper;

/* renamed from: X.GrS, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35402GrS implements HR5 {
    public static final C35402GrS A00 = new C35402GrS();

    @Override // p000X.HR5
    public /* bridge */ /* synthetic */ Object DKi(PlatformSearchUserData platformSearchUserData, Object obj) {
        FOY foy = FOY.PLATFORM_SEARCH;
        C32689FWt c32689FWt = new C32689FWt();
        c32689FWt.A00 = (ThreadKey) obj;
        c32689FWt.A02 = foy;
        c32689FWt.A01 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c32689FWt;
    }

    @Override // p000X.HR5
    public /* bridge */ /* synthetic */ Object DKk(ThreadSummary threadSummary, Object obj) {
        FOZ foz = FOZ.SEARCH_RESULT;
        C32689FWt c32689FWt = new C32689FWt();
        c32689FWt.A00 = (ThreadKey) obj;
        c32689FWt.A02 = foz;
        c32689FWt.A01 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c32689FWt;
    }

    @Override // p000X.HR5
    public /* bridge */ /* synthetic */ Object DKl(G3O g3o, Object obj) {
        return null;
    }

    @Override // p000X.HR5
    public /* bridge */ /* synthetic */ Object DKm(C31757Es4 c31757Es4, Object obj) {
        return null;
    }

    @Override // p000X.HR5
    public /* bridge */ /* synthetic */ Object DKq(MessageSearchMessageModel messageSearchMessageModel, Object obj) {
        return null;
    }

    @Override // p000X.HR5
    public /* bridge */ /* synthetic */ Object DKs(MessageSearchThreadModel messageSearchThreadModel, Object obj) {
        return null;
    }

    @Override // p000X.HR5
    public /* bridge */ /* synthetic */ Object DKx(User user, Object obj) {
        C24750yX.A0G(user, 0);
        EnumC32524FOa enumC32524FOa = EnumC32524FOa.SEARCH_RESULT;
        C32689FWt c32689FWt = new C32689FWt();
        c32689FWt.A00 = (ThreadKey) obj;
        c32689FWt.A02 = enumC32524FOa;
        c32689FWt.A01 = user;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c32689FWt;
    }

    @Override // p000X.HR5
    public /* bridge */ /* synthetic */ Object DL7(C32731FaG c32731FaG) {
        return null;
    }
}
