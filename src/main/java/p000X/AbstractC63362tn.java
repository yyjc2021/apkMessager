package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mci.PrivacyContext;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: X.2tn */
/* loaded from: classes2.dex */
public abstract class AbstractC63362tn implements InterfaceC76223ei {
    public final Set A00;

    public AbstractC63362tn(Collection collection) {
        this.A00 = C18N.A0y(collection);
    }

    public void A01(Set set) {
        Long l;
        if (this instanceof C63472u6) {
            C63472u6 c63472u6 = (C63472u6) this;
            if (c63472u6.f229$t == 0) {
                C59792nY.A00((C59792nY) c63472u6.A00);
                return;
            }
            C2OI c2oi = (C2OI) c63472u6.A00;
            ((C2OJ) C273418w.A0D(c2oi.A02)).A02(new L8H(c2oi, 17), ((C48272Au) C273418w.A0D(c2oi.A04)).A00("681066249448173"), C18P.A1Z(c2oi.A07));
            return;
        }
        if (!(this instanceof C45271yo)) {
            C2Aq.A00(((C48252Ar) this).A00);
            return;
        }
        C45271yo c45271yo = (C45271yo) this;
        final C35421fw c35421fw = c45271yo.A02;
        C0M4 c0m4 = c45271yo.A01.A00;
        C78643l3 c78643l3 = (C78643l3) c0m4.get();
        final C3IC c3ic = null;
        if (c78643l3.A07() && (l = c78643l3.A00) != null) {
            if (c78643l3.A01.get(l) != null) {
                c3ic = new C3IC(r1.size(), l);
            }
        }
        Set setEntrySet = ((C78643l3) c0m4.get()).A01.entrySet();
        C24750yX.A0C(setEntrySet);
        final Context context = c45271yo.A00;
        Iterator it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(it);
            C24750yX.A0F(entryA13);
            Object key = entryA13.getKey();
            C24750yX.A0C(key);
            final Long l2 = (Long) key;
            Object value = entryA13.getValue();
            C24750yX.A0C(value);
            final FOW fow = (FOW) value;
            Set set2 = c35421fw.A03;
            if (!set2.contains(l2)) {
                set2.add(l2);
                final F86 f86 = (F86) AbstractC29061Hl.A06(c35421fw.A01, 99768);
                long jLongValue = l2.longValue();
                MailboxCallback mailboxCallback = new MailboxCallback() { // from class: X.3Sk
                    @Override // com.facebook.msys.mca.MailboxCallback
                    public /* bridge */ /* synthetic */ void onCompletion(Object obj) throws NumberFormatException {
                        final C35421fw c35421fw2 = c35421fw;
                        ECS ecs = (ECS) ((MailboxNullable) obj).value;
                        Long l3 = l2;
                        final long jLongValue2 = l3.longValue();
                        final FOW fow2 = fow;
                        F86 f862 = f86;
                        FbUserSession fbUserSession = c35421fw2.A01;
                        C3IC c3ic2 = c3ic;
                        if (ecs == null || C18N.A04(ecs) == 0) {
                            Set set3 = c35421fw2.A03;
                            set3.remove(l3);
                            if (c3ic2 != null) {
                                c3ic2.A00++;
                            }
                            C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 99855);
                            if (c3ic2 != null) {
                                Long l4 = c3ic2.A03;
                                if (c3ic2.A00 != c3ic2.A02 || c3ic2.A01 || set3.contains(l4) || !((C78643l3) C273418w.A0D(c273418wA02)).A07()) {
                                    return;
                                }
                                long jLongValue3 = l4.longValue();
                                set3.add(l4);
                                set3.remove(Long.valueOf(jLongValue3));
                                return;
                            }
                            return;
                        }
                        if (c3ic2 != null) {
                            c3ic2.A00++;
                            c3ic2.A01 = true;
                        }
                        Long nullableLong = ecs.mResultSet.getNullableLong(0, 0);
                        if (nullableLong != null) {
                            final long jLongValue4 = nullableLong.longValue();
                            long integer = ecs.mResultSet.getInteger(0, 2);
                            for (final EnumC77263iL enumC77263iL : EnumC77263iL.values()) {
                                Long lValueOf = Long.valueOf(enumC77263iL.mValue);
                                if (lValueOf != null && lValueOf.longValue() == integer) {
                                    int integer2 = ecs.mResultSet.getInteger(0, 3);
                                    final String string = ecs.mResultSet.getString(0, 1);
                                    long j = integer2 == 4096 ? jLongValue2 : jLongValue4;
                                    final C273418w c273418wA022 = AbstractC29061Hl.A02(fbUserSession, 99855);
                                    long j2 = Long.parseLong(((FbUserSessionImpl) fbUserSession).A00);
                                    PrivacyContext privacyContext = c35421fw2.A02;
                                    MailboxCallback mailboxCallback2 = new MailboxCallback() { // from class: X.4Wt
                                        @Override // com.facebook.msys.mca.MailboxCallback
                                        public /* bridge */ /* synthetic */ void onCompletion(Object obj2) {
                                            ECS ecs2 = (ECS) obj2;
                                            if (ecs2.mResultSet.getCount() == 0) {
                                                c35421fw2.A03.remove(Long.valueOf(jLongValue2));
                                                return;
                                            }
                                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                                            int count = ecs2.mResultSet.getCount();
                                            for (int i = 0; i < count; i++) {
                                                Long nullableLong2 = ecs2.mResultSet.getNullableLong(i, 35);
                                                if (nullableLong2 == null) {
                                                    return;
                                                }
                                                arrayListA0t.add(nullableLong2);
                                            }
                                            C0M4 c0m42 = c273418wA022.A00;
                                            c0m42.get();
                                            FOW fow3 = fow2;
                                            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA0t);
                                            C24750yX.A0C(immutableListCopyOf);
                                            EnumC77263iL enumC77263iL2 = enumC77263iL;
                                            long j3 = jLongValue4;
                                            long j4 = jLongValue2;
                                            String str = string;
                                            if (C18N.A1X(C1CO.A05(fow3), 72340615202936432L) || C18N.A1X(C1CO.A08(), 36317929922835714L)) {
                                                C4SJ c4sj = C4SJ.GROUP_THREAD_CREATED_AUTHORITATIVELY;
                                                Long lValueOf2 = Long.valueOf(j3);
                                                Long lValueOf3 = Long.valueOf(j4);
                                                C78643l3.A01(enumC77263iL2, EnumC77263iL.A0L, fow3, c4sj, null, null, Boolean.valueOf(AnonymousClass001.A1S(str)), lValueOf2, lValueOf3, null, null, immutableListCopyOf, true);
                                            }
                                            C78643l3 c78643l32 = (C78643l3) c0m42.get();
                                            c78643l32.A00 = null;
                                            c78643l32.A01.remove(Long.valueOf(j4));
                                        }
                                    };
                                    InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(f862, 0);
                                    MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, mailboxCallback2);
                                    if (interfaceExecutorC879147rA0P.CtE(new GxL(mailboxFutureImplA06, privacyContext, f862, integer2, j, j2))) {
                                        return;
                                    }
                                    mailboxFutureImplA06.cancel(false);
                                    return;
                                }
                            }
                        }
                    }
                };
                InterfaceExecutorC879147r interfaceExecutorC879147rARm = f86.mMailboxApiHandleMetaProvider.ARm(0);
                MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, mailboxCallback);
                C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rARm, new C35636Gwl(3, jLongValue, f86, mailboxFutureImplA06), false);
            } else if (c3ic != null) {
                c3ic.A00++;
            }
        }
    }

    @Override // p000X.InterfaceC76223ei
    public final void CXC(Set set) {
        HashSet hashSet = new HashSet(this.A00);
        hashSet.retainAll(set);
        if (hashSet.isEmpty()) {
            return;
        }
        A01(hashSet);
    }

    @Override // p000X.InterfaceC76223ei
    public /* synthetic */ void CXD(Set set, Map map) {
    }

    public AbstractC63362tn(String str) {
        this(Collections.singleton(str));
    }
}
