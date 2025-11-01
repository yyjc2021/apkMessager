package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.contacts.graphql.Contact;
import com.facebook.contacts.server.FetchContactsResult;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.user.model.Name;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.SingletonImmutableSet;
import com.google.common.util.concurrent.ListenableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Executor;

/* renamed from: X.8LV */
/* loaded from: classes5.dex */
public final class C8LV implements CallerContextable {
    public static final String __redex_internal_original_name = "OrcaContactsFetcher";
    public long A00;
    public ListenableFuture A01;
    public final C1Ae A02;
    public final C273418w A03;
    public final CallerContext A05 = CallerContext.A06(C8LV.class);
    public final Executor A06 = (Executor) C272118f.A01(16398);
    public final Set A04 = new HashSet();

    public C8LV(C1Ae c1Ae) {
        this.A02 = c1Ae;
        this.A03 = C273318u.A03(c1Ae.A00.A00, 67645);
    }

    public static final void A00(final FbUserSession fbUserSession, EnumC28211Dd enumC28211Dd, final C8LV c8lv, final long j) {
        ListenableFuture listenableFuture = c8lv.A01;
        if (listenableFuture != null) {
            if (c8lv.A00 == j) {
                return;
            }
            listenableFuture.cancel(false);
            c8lv.A01 = null;
        }
        c8lv.A00 = j;
        C8LX c8lx = (C8LX) c8lv.A03.A00.get();
        UserKey userKey = new UserKey(EnumC27841Bf.FACEBOOK, String.valueOf(c8lv.A00));
        CallerContext callerContext = c8lv.A05;
        C24750yX.A0G(callerContext, 2);
        C1EZ c1ezA00 = C8LX.A00(callerContext, c8lx, enumC28211Dd, new SingletonImmutableSet(userKey), false);
        c8lv.A01 = c1ezA00;
        C1E6.A0E(new AbstractC45222La6() { // from class: X.8LZ
            /* JADX WARN: Multi-variable type inference failed */
            @Override // p000X.C45I
            public /* bridge */ /* synthetic */ void A02(Object obj) {
                EnumC94414bQ enumC94414bQ;
                Contact contact;
                OperationResult operationResult = (OperationResult) obj;
                C24750yX.A0G(operationResult, 0);
                C8LV c8lv2 = c8lv;
                c8lv2.A01 = null;
                FbUserSession fbUserSession2 = fbUserSession;
                FetchContactsResult fetchContactsResult = (FetchContactsResult) operationResult.A0A();
                if (fetchContactsResult != null) {
                    enumC94414bQ = fetchContactsResult.freshness;
                    ImmutableList immutableList = fetchContactsResult.A01;
                    if (immutableList.isEmpty()) {
                        C176728My c176728My = new C176728My();
                        c176728My.A0P = new Name(fetchContactsResult.A00);
                        contact = new Contact(c176728My);
                    } else {
                        contact = (Contact) immutableList.get(0);
                        if (contact == null) {
                            C24750yX.A0F(contact);
                        }
                    }
                    for (InterfaceC22021AeJ interfaceC22021AeJ : c8lv2.A04) {
                        Name name = contact.mName;
                        if (name != null) {
                            interfaceC22021AeJ.CGh(name);
                        }
                    }
                } else {
                    enumC94414bQ = null;
                }
                if (enumC94414bQ == EnumC94414bQ.A06 || enumC94414bQ == EnumC94414bQ.A05 || enumC94414bQ == EnumC94414bQ.A04) {
                    return;
                }
                C8LV.A00(fbUserSession2, EnumC28211Dd.A02, c8lv2, c8lv2.A00);
            }

            @Override // p000X.AbstractC30612EWe
            public void A05(ServiceException serviceException) {
                c8lv.A01 = null;
                C18960nH.A0O(C8LV.__redex_internal_original_name, "Failed to fetch contact %d", C18N.A1a(j));
            }
        }, c1ezA00, c8lv.A06);
    }

    public void A01(FbUserSession fbUserSession, long j) {
        C24750yX.A0G(fbUserSession, 1);
        Contact contact = (Contact) ((C8ND) C1C7.A03(this.A02.A00.A00, fbUserSession, 66355)).A00.AsH(new UserKey(EnumC27841Bf.FACEBOOK, String.valueOf(j)));
        if (contact == null) {
            A00(fbUserSession, EnumC28211Dd.A05, this, j);
            return;
        }
        for (InterfaceC22021AeJ interfaceC22021AeJ : this.A04) {
            Name name = contact.mName;
            if (name != null) {
                interfaceC22021AeJ.CGh(name);
            }
        }
    }

    @NeverInline
    public void A02(InterfaceC22021AeJ interfaceC22021AeJ) {
        ListenableFuture listenableFuture;
        Set set = this.A04;
        set.remove(interfaceC22021AeJ);
        if (!set.isEmpty() || (listenableFuture = this.A01) == null) {
            return;
        }
        listenableFuture.cancel(false);
        this.A01 = null;
    }
}
