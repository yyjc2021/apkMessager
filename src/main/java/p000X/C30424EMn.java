package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.business.search.model.PlatformSearchUserData;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.search.lists.model.MessageSearchMessageModel;
import com.facebook.messaging.search.lists.model.MessageSearchThreadModel;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;

/* renamed from: X.EMn */
/* loaded from: classes7.dex */
public final class C30424EMn implements HR2 {

    /* renamed from: $t */
    public final int f1692$t;
    public final Object A00;

    public C30424EMn(Object obj, int i) {
        this.f1692$t = i;
        this.A00 = obj;
    }

    @Override // p000X.HR2
    public /* bridge */ /* synthetic */ Object DKh(PlatformSearchUserData platformSearchUserData) {
        boolean z;
        switch (this.f1692$t) {
            case 0:
            case 3:
            case 4:
                z = true;
                break;
            case 1:
            case 2:
            default:
                z = false;
                break;
        }
        return Boolean.valueOf(z);
    }

    @Override // p000X.HR2
    public /* bridge */ /* synthetic */ Object DKj(ThreadSummary threadSummary) {
        boolean z;
        switch (this.f1692$t) {
            case 0:
            case 3:
            case 4:
                z = true;
                break;
            case 1:
            case 2:
            default:
                z = false;
                break;
        }
        return Boolean.valueOf(z);
    }

    @Override // p000X.HR2
    public /* bridge */ /* synthetic */ Object DKp(MessageSearchMessageModel messageSearchMessageModel) {
        boolean z;
        switch (this.f1692$t) {
            case 0:
            case 3:
            case 4:
                z = true;
                break;
            case 1:
            case 2:
            default:
                z = false;
                break;
        }
        return Boolean.valueOf(z);
    }

    @Override // p000X.HR2
    public /* bridge */ /* synthetic */ Object DKr(MessageSearchThreadModel messageSearchThreadModel) {
        boolean z;
        switch (this.f1692$t) {
            case 0:
            case 3:
            case 4:
                z = true;
                break;
            case 1:
            case 2:
            default:
                z = false;
                break;
        }
        return Boolean.valueOf(z);
    }

    @Override // p000X.HR2
    public /* bridge */ /* synthetic */ Object DKv(C32998Fgy c32998Fgy) {
        boolean z;
        switch (this.f1692$t) {
            case 0:
            case 3:
            case 4:
                z = true;
                break;
            case 1:
            case 2:
            default:
                z = false;
                break;
        }
        return Boolean.valueOf(z);
    }

    @Override // p000X.HR2
    public /* bridge */ /* synthetic */ Object DKw(User user) {
        boolean zA00;
        String str;
        C32944Ffe c32944Ffe;
        UserKey userKey;
        C2BR c2brA0L;
        FbUserSession fbUserSession;
        String str2;
        String str3;
        boolean zA002;
        boolean z;
        switch (this.f1692$t) {
            case 0:
                C24750yX.A0G(user, 0);
                try {
                    c32944Ffe = (C32944Ffe) this.A00;
                    userKey = user.A0n;
                    C24750yX.A0C(userKey);
                    try {
                        c2brA0L = AbstractC165617oR.A0L(c32944Ffe.A03);
                        fbUserSession = c32944Ffe.A01;
                    } catch (Exception e) {
                        AnonymousClass214 anonymousClass214 = c32944Ffe.A05;
                        if (anonymousClass214 == null) {
                            C24750yX.A0O("debugLogger");
                            throw C0RU.createAndThrow();
                        }
                        anonymousClass214.A01("HideContactSearchHelper", "isNotHiddenUserVisitor failed to fetch user", e);
                        zA00 = false;
                    }
                } catch (Exception e2) {
                    AnonymousClass214 anonymousClass2142 = ((C32944Ffe) this.A00).A05;
                    if (anonymousClass2142 == null) {
                        str = "debugLogger";
                        break;
                    } else {
                        anonymousClass2142.A01("HideContactSearchHelper", "isNotHiddenUserVisitor failed to fetch user", e2);
                        zA00 = user.A0r.A00(74);
                    }
                }
                if (fbUserSession == null) {
                    C18N.A1A();
                } else {
                    Context context = c32944Ffe.A00;
                    if (context != null) {
                        zA00 = ((User) c2brA0L.A00(context, fbUserSession, userKey).A00().get()).A0r.A00(74);
                        z = !zA00;
                        return Boolean.valueOf(z);
                    }
                    C24750yX.A0O("context");
                }
                throw C0RU.createAndThrow();
            case 1:
                C24750yX.A0G(user, 0);
                str2 = user.A17;
                str3 = ((C35334GqG) this.A00).A05;
                if (!C24750yX.areEqual(str2, str3) && !user.A0D()) {
                    zA002 = user.A0r.A00(74);
                    z = true;
                    if (zA002) {
                    }
                    return Boolean.valueOf(z);
                }
                z = false;
                return Boolean.valueOf(z);
            case 2:
                C24750yX.A0G(user, 0);
                str2 = user.A17;
                str3 = ((FbUserSessionImpl) ((C35332GqE) this.A00).A00).A00;
                if (!C24750yX.areEqual(str2, str3)) {
                    zA002 = user.A0r.A00(74);
                    z = true;
                    if (zA002) {
                    }
                    return Boolean.valueOf(z);
                }
                z = false;
                return Boolean.valueOf(z);
            case 3:
                C24750yX.A0G(user, 0);
                try {
                    C30299EHe c30299EHe = (C30299EHe) C273418w.A0D(((C32915Fei) this.A00).A02);
                    UserKey userKey2 = user.A0n;
                    C24750yX.A0C(userKey2);
                    zA00 = C5S5.A00((User) c30299EHe.A01(userKey2).get());
                } catch (Exception unused) {
                    zA00 = C5S5.A00(user);
                }
                z = !zA00;
                return Boolean.valueOf(z);
            case 4:
                C24750yX.A0G(user, 0);
                try {
                    C30299EHe c30299EHe2 = (C30299EHe) C273418w.A0D(((C35918H7i) this.A00).A01);
                    UserKey userKey3 = user.A0n;
                    C24750yX.A0C(userKey3);
                    user = (User) c30299EHe2.A01(userKey3).get();
                } catch (Exception unused2) {
                }
                z = true;
                if (C5S5.A00(user)) {
                    String strA0r = AbstractC93744aC.A0r(AbstractC22358AkJ.A0y(user));
                    C35918H7i c35918H7i = (C35918H7i) this.A00;
                    String str4 = c35918H7i.A03;
                    str = "searchInput";
                    if (str4 != null) {
                        if (!AbstractC18140lj.A0d(strA0r, str4, true)) {
                            return false;
                        }
                        String str5 = c35918H7i.A03;
                        if (str5 != null) {
                            if ((str5.length() * 100) / AbstractC22358AkJ.A06(strA0r) < 70) {
                                z = false;
                            }
                        }
                    }
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                return Boolean.valueOf(z);
            default:
                C24750yX.A0G(user, 0);
                if (!C24750yX.areEqual(user.A17, ((FbUserSessionImpl) ((C35336GqI) this.A00).A00).A00) && !user.A0D()) {
                    zA002 = C5S5.A00(user);
                    z = true;
                    if (zA002) {
                    }
                    return Boolean.valueOf(z);
                }
                z = false;
                return Boolean.valueOf(z);
        }
    }

    @Override // p000X.HR2
    public /* bridge */ /* synthetic */ Object DL6() {
        boolean z;
        switch (this.f1692$t) {
            case 0:
            case 3:
            case 4:
                z = true;
                break;
            case 1:
            case 2:
            default:
                z = false;
                break;
        }
        return Boolean.valueOf(z);
    }
}
