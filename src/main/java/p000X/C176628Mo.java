package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.contacts.graphql.Contact;
import com.facebook.contacts.server.FetchContactsResult;
import com.facebook.contacts.server.FetchMultipleContactsByFbidParams;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.8Mo */
/* loaded from: classes5.dex */
public final class C176628Mo {
    public final FbUserSession A00;
    public final C8ND A02;
    public final C0M4 A08;
    public final InterfaceC17960lN A01 = (InterfaceC17960lN) C272118f.A01(131160);
    public final C8NJ A04 = (C8NJ) C272118f.A01(66356);
    public final C176638Mp A06 = (C176638Mp) AbstractC272018e.A05(66347);
    public final C1UK A07 = (C1UK) C272118f.A01(65733);
    public final C472926b A03 = (C472926b) AbstractC272018e.A05(16740);
    public final C59562n5 A05 = (C59562n5) AbstractC272018e.A05(67644);

    public C176628Mo(FbUserSession fbUserSession) {
        this.A00 = fbUserSession;
        this.A02 = (C8ND) C1C7.A04(fbUserSession, 66355);
        this.A08 = new C29931Lm(fbUserSession, 66432);
    }

    private FetchContactsResult A00(FetchMultipleContactsByFbidParams fetchMultipleContactsByFbidParams) {
        FetchContactsResult fetchContactsResult = (FetchContactsResult) this.A07.A08(this.A06, fetchMultipleContactsByFbidParams);
        ImmutableList immutableList = fetchContactsResult.A01;
        ((C176598Ml) this.A08.get()).A00(immutableList);
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            this.A02.A00((Contact) it.next());
        }
        return fetchContactsResult;
    }

    /* JADX WARN: Removed duplicated region for block: B:160:0x00f5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x00ef A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public FetchContactsResult A01(FetchMultipleContactsByFbidParams fetchMultipleContactsByFbidParams) {
        boolean z;
        Object objAsH;
        ImmutableSet immutableSet = fetchMultipleContactsByFbidParams.A01;
        C4GG it = immutableSet.iterator();
        while (it.hasNext()) {
            EnumC27841Bf enumC27841Bf = ((UserKey) it.next()).type;
            if (enumC27841Bf != EnumC27841Bf.FACEBOOK && enumC27841Bf != EnumC27841Bf.FACEBOOK_CONTACT) {
                throw new C198599Zt(AnonymousClass001.A0Z(enumC27841Bf, "Unsupported UserKey type: ", AnonymousClass001.A0k()));
            }
        }
        EnumC28211Dd enumC28211Dd = fetchMultipleContactsByFbidParams.A00;
        if (enumC28211Dd == EnumC28211Dd.A02) {
            return A00(fetchMultipleContactsByFbidParams);
        }
        HashSet hashSet = new HashSet(immutableSet);
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG it2 = immutableSet.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            C8ND c8nd = this.A02;
            if (next != null && (objAsH = c8nd.A00.AsH(next)) != null) {
                builder.add(objAsH);
                hashSet.remove(next);
            }
        }
        boolean zIsEmpty = hashSet.isEmpty();
        EnumC94414bQ enumC94414bQ = EnumC94414bQ.A05;
        if (zIsEmpty) {
            return new FetchContactsResult(enumC94414bQ, builder.build(), null, this.A01.now());
        }
        HashMap map = new HashMap(hashSet.size());
        Iterator it3 = hashSet.iterator();
        while (it3.hasNext()) {
            UserKey userKey = (UserKey) it3.next();
            map.put(userKey.f3830id, userKey);
        }
        C8NJ c8nj = this.A04;
        FbUserSession fbUserSession = this.A00;
        C473126d c473126dA00 = this.A03.A00("fetch multiple contacts handler");
        c473126dA00.A06 = hashSet;
        c473126dA00.A0H = true;
        C8N2 c8n2A00 = c8nj.A00(fbUserSession, c473126dA00);
        while (c8n2A00.hasNext()) {
            Contact contact = (Contact) c8n2A00.next();
            List list = C59562n5.A03;
            EnumC59572n6 enumC59572n6 = EnumC59572n6.A03;
            if (!list.contains(enumC59572n6) && !C59562n5.A02.contains(enumC59572n6)) {
                z = false;
                if (this.A01.now() - contact.mLastFetchTime >= 86400000) {
                    if (enumC28211Dd != EnumC28211Dd.A04) {
                        map.remove(contact.mProfileFbid);
                        builder.add((Object) contact);
                        if (z) {
                            enumC94414bQ = EnumC94414bQ.A04;
                        } else {
                            this.A02.A00(contact);
                        }
                    }
                }
            }
            z = true;
            map.remove(contact.mProfileFbid);
            builder.add((Object) contact);
            if (z) {
            }
        }
        return (map.isEmpty() || enumC28211Dd == EnumC28211Dd.A03) ? new FetchContactsResult(enumC94414bQ, builder.build(), null, this.A01.now()) : A00(fetchMultipleContactsByFbidParams);
    }
}
