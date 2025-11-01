package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.3l3 */
/* loaded from: classes3.dex */
public final class C78643l3 {
    public Long A00;
    public final HashMap A01;
    public final FbUserSession A02;

    public C78643l3(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A02 = fbUserSession;
        this.A01 = new HashMap();
    }

    public static final List A00(ImmutableList immutableList) {
        ArrayList arrayListA1R = AnonymousClass177.A1R(immutableList);
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            String str = ((User) it.next()).A17;
            C24750yX.A0C(str);
            C18N.A1R(arrayListA1R, Long.parseLong(str));
        }
        return arrayListA1R;
    }

    public static final void A01(EnumC77263iL enumC77263iL, EnumC77263iL enumC77263iL2, FOW fow, C4SJ c4sj, FO5 fo5, FNk fNk, Boolean bool, Long l, Long l2, String str, String str2, List list, boolean z) {
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(1704));
        if (c62112rgA0A.isSampled()) {
            if (C18N.A1X(C1CO.A03(), 72340615202870895L) || C18N.A1X(C1CO.A08(), 36317929922770177L)) {
                c62112rgA0A.A5q(c4sj, TraceFieldType.AdhocEventName);
                c62112rgA0A.A5N("succeeded", Boolean.valueOf(z));
                c62112rgA0A.A6X("group_size_at_creation", Long.valueOf(list.size()));
                c62112rgA0A.A7u("participant_ids_at_creation", list);
                c62112rgA0A.A5q(enumC77263iL, "thread_type");
                c62112rgA0A.A5q(fow, "entry_point");
                c62112rgA0A.A6X("thread_fbid", l);
                c62112rgA0A.A6X("offline_threading_id", l2);
                c62112rgA0A.A5q(enumC77263iL2, "origin_thread_type");
                c62112rgA0A.A5q(fNk, AbstractC22351AkC.A00(193));
                c62112rgA0A.A5q(fo5, "surface_type");
                c62112rgA0A.A5N("user_entered_group_name", bool);
                c62112rgA0A.A7f(TraceFieldType.ErrorCode, str);
                c62112rgA0A.A7f(ECE.A00(495), str2);
                c62112rgA0A.Beo();
            }
        }
    }

    public final void A02(EnumC77263iL enumC77263iL, FOW fow, ImmutableList immutableList, Long l, Long l2, String str, Throwable th) {
        C24750yX.A0G(fow, 0);
        C18P.A1I(immutableList, enumC77263iL);
        C24750yX.A0G(th, 4);
        if (C18N.A1X(C1CO.A03(), 72340615203001969L)) {
            C4SJ c4sj = C4SJ.GROUP_THREAD_CREATED_OPTIMISTICALLY;
            List listA00 = A00(immutableList);
            boolean zA1S = AnonymousClass001.A1S(str);
            String string = C3K8.A01(th).toString();
            String message = th.getMessage();
            A01(enumC77263iL, EnumC77263iL.A0L, fow, c4sj, null, null, Boolean.valueOf(zA1S), l2, l, string, message, listA00, false);
        }
    }

    public final void A03(EnumC77263iL enumC77263iL, FOW fow, ImmutableList immutableList, String str, long j) {
        C24750yX.A0G(fow, 0);
        C24750yX.A0H(immutableList, 1, enumC77263iL);
        if (C18N.A1X(C1CO.A03(), 72340615203001969L)) {
            C4SJ c4sj = C4SJ.GROUP_THREAD_CREATED_OPTIMISTICALLY;
            List listA00 = A00(immutableList);
            Long lValueOf = Long.valueOf(j);
            A01(enumC77263iL, EnumC77263iL.A0L, fow, c4sj, null, null, Boolean.valueOf(AnonymousClass001.A1S(str)), null, lValueOf, null, null, listA00, true);
        }
    }

    public final void A04(FOW fow, long j) {
        C24750yX.A0G(fow, 1);
        Long lValueOf = Long.valueOf(j);
        this.A00 = lValueOf;
        this.A01.put(lValueOf, fow);
    }

    public final void A05(FOW fow, FO5 fo5, FNk fNk, ThreadKey threadKey) {
        if (C18N.A1X(C1CO.A03(), 72340615203067506L)) {
            C4SJ c4sj = C4SJ.GROUP_THREAD_IMPRESSION;
            A01(EnumC77263iL.A0L, AbstractC77253iK.A00(threadKey), fow, c4sj, fo5, fNk, null, null, null, null, null, C17700kr.A00, true);
        }
    }

    public final void A06(FOW fow, FO5 fo5, FNk fNk, ThreadKey threadKey, ImmutableList immutableList, String str) {
        if (C18N.A1X(C1CO.A03(), 72340615203133043L)) {
            C4SJ c4sj = C4SJ.GROUP_THREAD_CLICK;
            EnumC77263iL enumC77263iLA00 = AbstractC77253iK.A00(threadKey);
            if (immutableList == null) {
                immutableList = ImmutableList.m410of();
                C24750yX.A0C(immutableList);
            }
            List listA00 = A00(immutableList);
            A01(EnumC77263iL.A0L, enumC77263iLA00, fow, c4sj, fo5, fNk, Boolean.valueOf(AnonymousClass001.A1S(str)), null, null, null, null, listA00, true);
        }
    }

    public final boolean A07() {
        return (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340615202936432L) || C18N.A1X(C1CO.A08(), 36317929922835714L)) && ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36317929923097860L);
    }
}
