package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes6.dex */
public final class DTD implements MailboxCallback {

    /* renamed from: $t */
    public final int f1338$t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    public DTD(int i, long j, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f1338$t = i;
        this.A04 = obj3;
        this.A01 = obj;
        this.A00 = j;
        this.A03 = obj2;
        this.A02 = obj4;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) throws Exception {
        Mailbox mailbox;
        MailboxFutureImpl mailboxFutureImpl;
        int i;
        boolean z;
        C22420AlK c22420AlKA01;
        String str;
        String str2;
        int i2;
        ECS ecs;
        switch (this.f1338$t) {
            case 0:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i = 0;
                z = false;
                c22420AlKA01 = C22420AlK.A01(this, 11);
                str = "MCAMailboxCommunity";
                str2 = "IssueCommunitySubThreadListFetch";
                i2 = 1;
                L7B l7b = C52742Wq.A00;
                break;
            case 1:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i = 0;
                z = false;
                c22420AlKA01 = C22420AlK.A01(this, 30);
                str = "MCAMailboxContacts";
                str2 = "UpdateContactStoryRingColumns";
                i2 = 1;
                break;
            case 2:
                MaH maH = new MaH();
                ImmutableList immutableListM411of = ImmutableList.m411of((Object) Long.valueOf(this.A00));
                C1OB c1ob = (C1OB) this.A01;
                C4GJ c4gj = (C4GJ) this.A02;
                QuickPerformanceLogger quickPerformanceLogger = (QuickPerformanceLogger) this.A03;
                C24750yX.A0F(immutableListM411of);
                C24750yX.A0G(c4gj, 1);
                C18O.A1M(quickPerformanceLogger, 2, immutableListM411of);
                C22I c22iA00 = C22I.A00();
                quickPerformanceLogger.markerStart(1021655097);
                quickPerformanceLogger.markerAnnotate(1021655097, Property.SYMBOL_Z_ORDER_SOURCE, "security_keys_ux");
                quickPerformanceLogger.markerPoint(1021655097, "graphql_request_start");
                String strA0i = C18P.A0i();
                quickPerformanceLogger.markerAnnotate(1021655097, "request_uuid", strA0i);
                N05 n05 = new N05(maH, c22iA00, c4gj, quickPerformanceLogger);
                if (immutableListM411of.isEmpty()) {
                    n05.A00("At least one contact ID is required", -3);
                } else {
                    ArrayList arrayListA1R = AnonymousClass177.A1R(immutableListM411of);
                    Iterator<E> it = immutableListM411of.iterator();
                    while (it.hasNext()) {
                        C18N.A1L(it.next(), arrayListA1R);
                    }
                    C58472je c58472jeA0H = AbstractC22352AkD.A0H(159);
                    c58472jeA0H.A0B("contact_ids", arrayListA1R);
                    c58472jeA0H.A0A("use_case", "SPECIFIC_CONTACTS");
                    c58472jeA0H.A0A("request_uuid", strA0i);
                    try {
                        Object objA0n = AbstractC93754aD.A0n(N5Z.class);
                        C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.encryptedbackups.minos_sdk.graphql.MinosFetchMailboxPublicKeysQuery.BuilderForInput");
                        C49395NnM c49395NnM = (C49395NnM) objA0n;
                        c49395NnM.A01.A01(c58472jeA0H, "input");
                        c1ob.ASb(new C28014DIl(n05, 0), new C44962LEl(n05, 0), c49395NnM.ACR());
                    } catch (Exception e) {
                        if (!(e instanceof ClassNotFoundException) && !(e instanceof IllegalAccessException) && !(e instanceof InstantiationException) && !(e instanceof InvocationTargetException) && !(e instanceof NoSuchMethodException)) {
                            throw e;
                        }
                        throw AnonymousClass001.A0U(e);
                    }
                }
                C27991DHn.A00(c22iA00, this.A04, 27);
                return;
            case 3:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                Long lValueOf = (mailboxNullable == null || (ecs = (ECS) mailboxNullable.value) == null) ? null : Long.valueOf(ecs.mResultSet.getLong(0, 0));
                DZY dzy = (DZY) this.A04;
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                long j = this.A00;
                ThreadKey threadKey = (ThreadKey) this.A03;
                C273418w.A0J(dzy.A03, C28534DcO.A00(this.A02, 58), DZY.A00(fbUserSession, threadKey, dzy, String.valueOf(lValueOf), j));
                return;
            default:
                return;
        }
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, str, str2, c22420AlKA01);
    }
}
