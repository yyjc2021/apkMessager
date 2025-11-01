package p000X;

import android.graphics.Color;
import com.facebook.messaging.communitymessaging.model.MessengerJoinRequestApprovalSetting;
import com.facebook.messaging.model.threads.GroupApprovalInfo;
import com.facebook.messaging.model.threads.GroupThreadAssociatedObject;
import com.facebook.messaging.model.threads.GroupThreadData;
import com.facebook.messaging.model.threads.JoinableInfo;
import com.facebook.messaging.model.threads.SyncedGroupData;
import com.facebook.workshared.syncedgroups.model.WorkSyncGroupModelData;
import com.google.common.collect.ImmutableList;
import java.util.List;
import java.util.ListIterator;

/* renamed from: X.2Mt */
/* loaded from: classes2.dex */
public final class C50902Mt {
    public long A00;
    public long A01;
    public long A02;
    public GroupThreadAssociatedObject A04;
    public SyncedGroupData A07;
    public WorkSyncGroupModelData A08;
    public ImmutableList A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public JoinableInfo A06 = new JoinableInfo(null, null, new GroupApprovalInfo(ImmutableList.m410of()), EnumC50912Mu.A02, null, false, false);
    public C2Mz A05 = C2Mz.A03;
    public MessengerJoinRequestApprovalSetting A03 = MessengerJoinRequestApprovalSetting.A04;

    public final void A00(GroupThreadData groupThreadData) {
        C24750yX.A0G(groupThreadData, 0);
        this.A0B = groupThreadData.A0A;
        this.A04 = groupThreadData.A04;
        this.A0D = groupThreadData.A0G;
        this.A01 = groupThreadData.A01;
        this.A06 = groupThreadData.A06;
        this.A0C = groupThreadData.A0B;
        this.A0E = groupThreadData.A0D;
        this.A02 = groupThreadData.A02;
        this.A0F = groupThreadData.A0E;
        this.A05 = groupThreadData.A05;
        this.A03 = groupThreadData.A03;
        this.A07 = groupThreadData.A07;
        this.A08 = groupThreadData.A08;
        this.A0H = groupThreadData.A0H;
        this.A0G = groupThreadData.A0F;
        this.A09 = groupThreadData.A09;
        this.A0A = groupThreadData.A0C;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A01(String str) {
        List listA0p;
        ImmutableList immutableListBuild;
        if (str == null) {
            immutableListBuild = null;
        } else {
            List listA04 = new C03L("([,;])").A04(str, 0);
            if (listA04.isEmpty()) {
                listA0p = C17700kr.A00;
                String[] strArr = (String[]) listA0p.toArray(new String[0]);
                ImmutableList.Builder builder = new ImmutableList.Builder();
                while (i < r3) {
                }
                immutableListBuild = builder.build();
                C24750yX.A0C(immutableListBuild);
            } else {
                ListIterator listIterator = listA04.listIterator(listA04.size());
                while (listIterator.hasPrevious()) {
                    if (((String) listIterator.previous()).length() != 0) {
                        listA0p = AbstractC12100Xa.A0p(listA04, listIterator.nextIndex() + 1);
                        break;
                    }
                }
                listA0p = C17700kr.A00;
                String[] strArr2 = (String[]) listA0p.toArray(new String[0]);
                ImmutableList.Builder builder2 = new ImmutableList.Builder();
                for (String str2 : strArr2) {
                    String string = AbstractC29281Ij.A03(str2, true).toString();
                    try {
                        builder2.add((Object) Integer.valueOf(Color.parseColor(!AbstractC18140lj.A0d(string, "#", false) ? AbstractC10760Rg.A0N(string, '#') : string)));
                    } catch (IllegalArgumentException unused) {
                        C18960nH.A0N("GroupThreadData", "Could not convert '%s' to gradient string. Bad format. Returning empty gradient instead.", string);
                        immutableListBuild = C18N.A0c();
                    }
                }
                immutableListBuild = builder2.build();
                C24750yX.A0C(immutableListBuild);
            }
        }
        this.A09 = immutableListBuild;
    }
}
