package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.2W9 */
/* loaded from: classes2.dex */
public final class C2W9 {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final InterfaceC76223ei A07;
    public final Context A08;
    public final FbUserSession A09;

    public C2W9(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A09 = fbUserSession;
        this.A06 = C273518x.A00(66024);
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 82434);
        this.A04 = AbstractC29061Hl.A02(fbUserSession, 65713);
        this.A05 = C273318u.A00(131336);
        this.A00 = C273518x.A00(67028);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A08 = contextA00;
        C24750yX.A0C(contextA00);
        this.A02 = C27791Ba.A00(contextA00, 68519);
        Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA002);
        this.A03 = C273318u.A01(contextA002, 69498);
        this.A07 = new C62622sW(this, 11);
    }

    public static final void A00(C2W9 c2w9) {
        MailboxFeature mailboxFeature = (MailboxFeature) c2w9.A01.A00.get();
        C62232rt c62232rt = new C62232rt(c2w9, 11);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        mailboxFutureImpl.D4A(c62232rt);
        if (interfaceExecutorC879147rARm.CtE(new C56234Ryi(mailboxFeature, mailboxFutureImpl, 16))) {
            return;
        }
        mailboxFutureImpl.cancel(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:147:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x01d7 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(C2W9 c2w9, MailboxNullable mailboxNullable) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm;
        MailboxFutureImpl mailboxFutureImpl;
        MailboxCallback c56235Ryj;
        String strA00;
        boolean zAreEqual;
        ThreadKey threadKey;
        ECS ecs = (ECS) mailboxNullable.value;
        if (ecs != null) {
            ArrayList arrayList = new ArrayList();
            int count = ecs.mResultSet.getCount();
            for (int i = 0; i < count; i++) {
                long j = ecs.mResultSet.getLong(i, 0);
                int integer = ecs.mResultSet.getInteger(i, 2);
                Long nullableLong = ecs.mResultSet.getNullableLong(i, 4);
                Boolean nullableBoolean = ecs.mResultSet.getNullableBoolean(i, 5);
                Long nullableLong2 = ecs.mResultSet.getNullableLong(i, 6);
                if (nullableLong2 != null) {
                    c2w9.A05.A00.get();
                    Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                    C24750yX.A0C(contextA00);
                    InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
                    FbUserSession fbUserSession = C19p.A07;
                    C1BN.A06(interfaceC90234Iy);
                    if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36314743059522330L)) {
                        c2w9.A03.A00.get();
                        Resources resources = c2w9.A08.getResources();
                        C24750yX.A0C(resources);
                        strA00 = C1930098s.A00(resources, nullableLong2.longValue());
                    } else {
                        strA00 = null;
                    }
                }
                long j2 = ecs.mResultSet.getLong(i, 1);
                C0M4 c0m4 = c2w9.A05.A00;
                c0m4.get();
                Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                C24750yX.A0C(contextA002);
                InterfaceC90234Iy interfaceC90234Iy2 = (InterfaceC90234Iy) AbstractC272018e.A08(contextA002, null, 65552);
                FbUserSession fbUserSession2 = C19p.A07;
                C1BN.A06(interfaceC90234Iy2);
                String strA01 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36314743059456793L) ? C2VJ.A01((C2VJ) c2w9.A02.A00.get(), j2, true) : null;
                String string = ecs.mResultSet.getString(i, 3);
                if (ecs.mResultSet.getNullableBoolean(i, 8) != null) {
                    c0m4.get();
                    zAreEqual = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36314743059850014L) ? C24750yX.areEqual(ecs.mResultSet.getNullableBoolean(i, 8), false) : ThreadKey.A0W(((C40531pn) ((C49W) C273418w.A0D(c2w9.A04))).A05);
                }
                boolean z = true;
                EnumC125845w6 enumC125845w6 = C24750yX.areEqual(nullableBoolean, true) ? zAreEqual ? EnumC125845w6.A0U : EnumC125845w6.A0H : zAreEqual ? EnumC125845w6.A0V : EnumC125845w6.A0G;
                C5w7 c5w7 = (C5w7) c2w9.A06.A00.get();
                C0M4 c0m42 = c2w9.A04.A00;
                ThreadKey threadKey2 = ((C40531pn) ((C49W) c0m42.get())).A05;
                String strValueOf = String.valueOf(j2);
                Map mapA0D = C05A.A0D(new C03R("delivery_path", "omnistore"), new C03R("server_info_data", string == null ? "MISSING" : string));
                C62112rg c62112rgA00 = C1NF.A00((C1NF) ((InterfaceC12540aG) c5w7.A02.A00.get()), C1OD.A02, "xma_events_e2ee");
                if (c62112rgA00.isSampled()) {
                    c62112rgA00.A5q(EnumC125855w8.XMA_RECEIVED, "event");
                    c62112rgA00.A7f("thread_key", String.valueOf(threadKey2));
                    c62112rgA00.A7f("thread_id", threadKey2 != null ? C18O.A0g(threadKey2) : null);
                    c62112rgA00.A5q(AbstractC77253iK.A00(threadKey2), "thread_type");
                    c62112rgA00.A6Z("extra", mapA0D);
                    c62112rgA00.A5q(enumC125845w6, "click_target_type");
                    c62112rgA00.A7f("message_sent_time", strValueOf);
                    c62112rgA00.A6X("message_sender_id", nullableLong);
                    c62112rgA00.Beo();
                }
                if (integer != 0) {
                    if (zAreEqual) {
                        c0m4.get();
                        Context contextA003 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                        C24750yX.A0C(contextA003);
                        C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A08(contextA003, null, 65552));
                        zAreEqual = ((MobileConfigUnsafeContext) C1CO.A03()).AcD(C1DO.A0A, 72342663902602242L);
                        if (zAreEqual) {
                        }
                    }
                    threadKey = ((C40531pn) ((C49W) c0m42.get())).A05;
                    if (ThreadKey.A0V(threadKey)) {
                    }
                } else if (zAreEqual) {
                    threadKey = ((C40531pn) ((C49W) c0m42.get())).A05;
                    if (ThreadKey.A0V(threadKey)) {
                        c0m4.get();
                        if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36314743058473750L)) {
                            if (ThreadKey.A0V(threadKey)) {
                                c0m4.get();
                                C1BN.A0F(C18N.A0D(), null);
                                if (!C18N.A1X(C1CO.A08(), 36314743059391256L)) {
                                    z = false;
                                }
                            }
                        }
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("thread_id", Long.valueOf(j));
                        linkedHashMap.put("event_type", Integer.valueOf(integer));
                        if (nullableLong != null) {
                            linkedHashMap.put("event_actor_id", nullableLong);
                        }
                        if (nullableBoolean != null) {
                            linkedHashMap.put("is_video_call", nullableBoolean);
                        }
                        linkedHashMap.put("should_render_xma", Boolean.valueOf(z));
                        if (strA00 != null) {
                            linkedHashMap.put("call_duration_text", strA00);
                        }
                        if (strA01 != null) {
                            linkedHashMap.put("call_timestamp_text", strA01);
                        }
                        if (string != null) {
                            linkedHashMap.put("server_info_data", string);
                        }
                        linkedHashMap.put("call_timestamp_ms", Long.valueOf(j2));
                        arrayList.add(linkedHashMap);
                    }
                }
            }
            if (arrayList.isEmpty()) {
                return;
            }
            c2w9.A05.A00.get();
            boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36314743059718941L);
            MailboxFeature mailboxFeature = (MailboxFeature) c2w9.A01.A00.get();
            if (zAc4) {
                C62522sM c62522sM = new C62522sM(c2w9, 3);
                interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
                mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
                mailboxFutureImpl.D4A(c62522sM);
                c56235Ryj = new ENV(2, false, mailboxFeature, true, arrayList, mailboxFutureImpl);
            } else {
                C62522sM c62522sM2 = new C62522sM(c2w9, 4);
                interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
                mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
                mailboxFutureImpl.D4A(c62522sM2);
                c56235Ryj = new C56235Ryj(10, mailboxFeature, arrayList, mailboxFutureImpl);
            }
            if (interfaceExecutorC879147rARm.CtE(c56235Ryj)) {
                return;
            }
            mailboxFutureImpl.cancel(false);
        }
    }
}
