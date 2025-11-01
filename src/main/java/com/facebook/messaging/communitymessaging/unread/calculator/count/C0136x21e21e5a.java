package com.facebook.messaging.communitymessaging.unread.calculator.count;

import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.communitymessaging.model.CommunityNewBadgeStatus;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mci.CQLResultSet;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.collect.ImmutableMap;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import p000X.AbstractC066207a;
import p000X.AbstractC09700Me;
import p000X.AnonymousClass001;
import p000X.C066307b;
import p000X.C08Q;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C124495tZ;
import p000X.C124535tg;
import p000X.C124545ti;
import p000X.C124555tj;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C34821em;
import p000X.ECS;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC17470kT;

@DebugMetadata(m488c = "com.facebook.messaging.communitymessaging.unread.calculator.count.CommunityUnreadItemsDataFetcher$getUnreadCountForCommunityFolders$2", m489f = "CommunityUnreadItemsDataFetcher.kt", i = {}, m490l = {60, 88}, m491m = "invokeSuspend", n = {}, s = {})
/* renamed from: com.facebook.messaging.communitymessaging.unread.calculator.count.CommunityUnreadItemsDataFetcher$getUnreadCountForCommunityFolders$2 */
/* loaded from: classes4.dex */
public final class C0136x21e21e5a extends C0NU implements C08Q {
    public /* synthetic */ Object L$0;
    public /* synthetic */ Object L$1;
    public /* synthetic */ Object L$2;
    public int label;
    public final /* synthetic */ C124495tZ this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C0136x21e21e5a(C124495tZ c124495tZ, InterfaceC09350Kg interfaceC09350Kg) {
        super(4, interfaceC09350Kg);
        this.this$0 = c124495tZ;
    }

    @Override // p000X.C08Q
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        C0136x21e21e5a c0136x21e21e5a = new C0136x21e21e5a(this.this$0, (InterfaceC09350Kg) obj4);
        c0136x21e21e5a.L$0 = obj;
        c0136x21e21e5a.L$1 = obj2;
        c0136x21e21e5a.L$2 = obj3;
        return c0136x21e21e5a.invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00e7  */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object c124545ti;
        int integer;
        int integer2;
        boolean z;
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i == 0) {
            C0AX.A01(obj);
            InterfaceC17470kT interfaceC17470kT = (InterfaceC17470kT) this.L$0;
            MailboxNullable mailboxNullable = (MailboxNullable) this.L$1;
            List list = (List) this.L$2;
            ECS ecs = (ECS) mailboxNullable.value;
            if (ecs == null) {
                c124545ti = C124555tj.A00;
                this.L$0 = null;
                this.L$1 = null;
                this.label = 1;
            } else {
                ImmutableMap.Builder builder = new ImmutableMap.Builder(4);
                C066307b c066307bA09 = AbstractC066207a.A09(0, ecs.mResultSet.getCount());
                C124495tZ c124495tZ = this.this$0;
                Iterator it = c066307bA09.iterator();
                while (it.hasNext()) {
                    int iA00 = ((AbstractC09700Me) it).A00();
                    long j = ecs.mResultSet.getLong(iA00, 0);
                    c124495tZ.A02.A00.get();
                    boolean zA01 = C34821em.A01(c124495tZ.A00);
                    CQLResultSet cQLResultSet = ecs.mResultSet;
                    if (zA01) {
                        String string = cQLResultSet.getString(iA00, 10);
                        integer = C124495tZ.A00(list, string != null ? C18O.A0w(string, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0) : null);
                    } else {
                        integer = cQLResultSet.getInteger(iA00, 8);
                    }
                    c124495tZ.A02.A00.get();
                    boolean zA012 = C34821em.A01(c124495tZ.A00);
                    CQLResultSet cQLResultSet2 = ecs.mResultSet;
                    if (zA012) {
                        String string2 = cQLResultSet2.getString(iA00, 11);
                        integer2 = C124495tZ.A00(list, string2 != null ? C18O.A0w(string2, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0) : null);
                    } else {
                        integer2 = cQLResultSet2.getInteger(iA00, 9);
                    }
                    long j2 = ecs.mResultSet.getLong(iA00, 2);
                    CommunityNewBadgeStatus communityNewBadgeStatus = (CommunityNewBadgeStatus) CommunityNewBadgeStatus.A00.get(ecs.mResultSet.getNullableInteger(iA00, 4));
                    if (communityNewBadgeStatus == null) {
                        communityNewBadgeStatus = CommunityNewBadgeStatus.A03;
                    }
                    if (j2 == 0) {
                        z = true;
                        if (!C124535tg.A00((C124535tg) c124495tZ.A01.A00.get(), communityNewBadgeStatus, String.valueOf(j), ((FbUserSessionImpl) c124495tZ.A00).A02)) {
                            z = false;
                        }
                    }
                    builder.put(new Long(j), new CommunityItemsDataFetcherUnreadCounts(z, integer2, integer));
                }
                ImmutableMap immutableMapBuild = builder.build();
                C24750yX.A0C(immutableMapBuild);
                c124545ti = new C124545ti(immutableMapBuild);
                this.L$0 = null;
                this.L$1 = null;
                this.label = 2;
            }
            if (interfaceC17470kT.emit(c124545ti, this) == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1 && i != 2) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        return C0Es.A00;
    }
}
