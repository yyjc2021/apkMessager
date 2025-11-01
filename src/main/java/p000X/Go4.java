package p000X;

import android.content.Context;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.groups.invitelink.join.model.GroupInviteLinkData;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.feature.threadpreview.params.ThreadPreviewParams;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* loaded from: classes7.dex */
public final class Go4 implements HQ7 {
    public final /* synthetic */ C34271dg A00;

    public Go4(C34271dg c34271dg) {
        this.A00 = c34271dg;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01a8  */
    @Override // p000X.HQ7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean Bxo(C32689FWt c32689FWt, GroupInviteLinkData groupInviteLinkData, ThreadSummary threadSummary, C51b c51b, EnumC28021Bz enumC28021Bz, User user, String str, int i, int i2) {
        String string;
        C141006ie c141006ie;
        FKV fkv;
        String strA06;
        C118315hS c118315hS;
        Long lA12;
        EnumC28201Db enumC28201Db;
        String str2;
        Long l;
        C34271dg c34271dg = this.A00;
        C0M4 c0m4 = c34271dg.A0J;
        UserFlowLogger userFlowLoggerA0y = ECF.A0y(c0m4);
        long j = c34271dg.A00;
        ThreadKey threadKey = c32689FWt.A00;
        userFlowLoggerA0y.flowAnnotate(j, "selected_thread_type", AbstractC1721982k.A00((threadKey == null || !threadKey.A15()) ? C0RG.A00 : C0RG.A0C));
        ECF.A0y(c0m4).flowEndSuccess(c34271dg.A00);
        Preconditions.checkNotNull(c34271dg.A05);
        Object obj = c32689FWt.A02;
        if (obj != null) {
            string = obj.toString();
            String str3 = string != null ? string : "";
            NavigationTrigger navigationTrigger = new NavigationTrigger(C51R.A9L, string != null ? ImmutableList.m411of((Object) "home") : ImmutableList.m412of((Object) "home", (Object) string), "thread_list", str3, null, "messenger_search:m4", null, null, null, false);
            if (user == null && c34271dg.A01 != null && c51b == C51b.A0V && C18N.A1X(C37601jo.A00((C37601jo) c34271dg.A0K.get()), 36324011596338281L)) {
                ((C27401CuO) AbstractC272018e.A05(66214)).A00(c34271dg.mFragmentManager, EnumC131656Hr.A0d, c34271dg.A02, threadKey, user);
                return false;
            }
            c141006ie = new C141006ie();
            AnonymousClass066.A00(threadKey);
            c141006ie.A00(threadKey);
            c141006ie.A02(enumC28021Bz);
            c141006ie.A09 = navigationTrigger;
            c141006ie.A0j = C34271dg.A01(c34271dg).A07;
            c141006ie.A0S = !C34271dg.A01(c34271dg).A0Q() ? String.valueOf(C34271dg.A01(c34271dg).A0G.A02) : null;
            if (threadSummary != null && (l = threadSummary.A1V) != null) {
                c141006ie.A03 = l.longValue();
            }
            if (C2TH.A08(threadSummary)) {
                if (C2TH.A07(threadSummary)) {
                    fkv = FKV.A02;
                }
                if (C2TH.A07(threadSummary)) {
                    G3L g3l = (G3L) c34271dg.A0H.get();
                    FbUserSession fbUserSession = c34271dg.A02;
                    C24750yX.A0G(fbUserSession, 0);
                    if (!C2TH.A07(threadSummary)) {
                        if ((groupInviteLinkData != null ? groupInviteLinkData.A04 : null) == FLX.A05) {
                        }
                    } else if (groupInviteLinkData != null) {
                        boolean z = groupInviteLinkData.A0L;
                        c118315hS = (C118315hS) C273418w.A0D(g3l.A00);
                        ThreadKey threadKey2 = groupInviteLinkData.A05;
                        if (z) {
                            lA12 = threadKey2 != null ? AbstractC165607oQ.A12(threadKey2) : null;
                            enumC28201Db = EnumC28201Db.A0O;
                            strA06 = "public_chats:messenger_search";
                            c118315hS.A0E(fbUserSession, enumC28201Db, enumC28021Bz, lA12, strA06);
                        } else {
                            c118315hS.A0D(fbUserSession, EnumC28201Db.A0O, enumC28021Bz, threadKey2 != null ? AbstractC165607oQ.A12(threadKey2) : null);
                        }
                    } else {
                        if (threadSummary == null) {
                            throw AnonymousClass001.A0O();
                        }
                        boolean z2 = threadSummary.A2W;
                        C0M4 c0m42 = g3l.A00.A00;
                        C118315hS c118315hS2 = (C118315hS) c0m42.get();
                        if (z2) {
                            strA06 = C118315hS.A06(enumC28021Bz);
                            c118315hS = (C118315hS) c0m42.get();
                            lA12 = AbstractC165607oQ.A12(threadSummary.A0i);
                            enumC28201Db = EnumC28201Db.A0O;
                            c118315hS.A0E(fbUserSession, enumC28201Db, enumC28021Bz, lA12, strA06);
                        } else {
                            c118315hS2.A0D(fbUserSession, EnumC28201Db.A0O, enumC28021Bz, AbstractC165607oQ.A12(threadSummary.A0i));
                        }
                    }
                }
                return C34271dg.A05(c34271dg, new ThreadViewParams(c141006ie));
            }
            fkv = FKV.A03;
            c141006ie.A0D = fkv;
            if (threadSummary != null) {
                Pj8 pj8 = enumC28021Bz == EnumC28021Bz.A2F ? Pj8.A0q : enumC28021Bz == EnumC28021Bz.A2E ? Pj8.A0p : Pj8.A0k;
                c141006ie.A0W = groupInviteLinkData != null ? groupInviteLinkData.A0K : false;
                if (groupInviteLinkData == null || (str2 = groupInviteLinkData.A09) == null) {
                    str2 = null;
                }
                c141006ie.A0G = str2;
                Parcelable.Creator creator = ThreadPreviewParams.CREATOR;
                boolean z3 = threadSummary.A2W;
                ECI.A1G(pj8, c141006ie, C2TH.A00(fkv, z3), z3);
            }
            if (C2TH.A07(threadSummary)) {
            }
            return C34271dg.A05(c34271dg, new ThreadViewParams(c141006ie));
        }
        string = null;
        NavigationTrigger navigationTrigger2 = new NavigationTrigger(C51R.A9L, string != null ? ImmutableList.m411of((Object) "home") : ImmutableList.m412of((Object) "home", (Object) string), "thread_list", str3, null, "messenger_search:m4", null, null, null, false);
        if (user == null) {
        }
        c141006ie = new C141006ie();
        AnonymousClass066.A00(threadKey);
        c141006ie.A00(threadKey);
        c141006ie.A02(enumC28021Bz);
        c141006ie.A09 = navigationTrigger2;
        c141006ie.A0j = C34271dg.A01(c34271dg).A07;
        c141006ie.A0S = !C34271dg.A01(c34271dg).A0Q() ? String.valueOf(C34271dg.A01(c34271dg).A0G.A02) : null;
        if (threadSummary != null) {
            c141006ie.A03 = l.longValue();
        }
        if (C2TH.A08(threadSummary)) {
        }
        c141006ie.A0D = fkv;
        if (threadSummary != null) {
        }
        if (C2TH.A07(threadSummary)) {
        }
        return C34271dg.A05(c34271dg, new ThreadViewParams(c141006ie));
    }

    @Override // p000X.HQ7
    public void C6Y(ThreadSummary threadSummary) {
        C69603Gm c69603Gm = this.A00.A0A;
        if (c69603Gm == null || threadSummary.A0i.A04 != -12) {
            return;
        }
        c69603Gm.A00.Cff(EnumC77733jJ.A02);
    }

    @Override // p000X.HQ7
    public void CfR(EnumC28021Bz enumC28021Bz, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, List list, List list2) {
        C34271dg c34271dg = this.A00;
        Long lA02 = ECF.A0u(c34271dg.A0I).A02(c34271dg.A02);
        Context context = c34271dg.getContext();
        if (lA02 == null && context != null) {
            lA02 = ((C2KY) C1C7.A04(c34271dg.A02, 68231)).A01();
        }
        C141006ie c141006ie = new C141006ie();
        Preconditions.checkNotNull(lA02);
        c141006ie.A00(ThreadKey.A0K(lA02.longValue(), AbstractC76803hP.A01(c34271dg.A02)));
        c141006ie.A02(enumC28021Bz);
        c141006ie.A0P = str;
        c141006ie.A0I = str2;
        c141006ie.A0J = str3;
        c141006ie.A0K = str4;
        c141006ie.A0M = str5;
        c141006ie.A0L = str6;
        c141006ie.A0N = str7;
        c141006ie.A0O = str8;
        c141006ie.A0U = list;
        c141006ie.A0T = list2;
        C34271dg.A05(c34271dg, new ThreadViewParams(c141006ie));
    }
}
