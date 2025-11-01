package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.data.viewdata.threadsettings.groupmembers.model.GroupMembersThreadSummary;
import com.facebook.orca.R;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.Collection;

/* renamed from: X.DQs */
/* loaded from: classes6.dex */
public final class C28220DQs implements InterfaceC50463OTx {

    /* renamed from: $t */
    public final int f1276$t;
    public final Object A00;

    public C28220DQs(Object obj, int i) {
        this.f1276$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x00e3  */
    @Override // p000X.InterfaceC50463OTx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ImmutableList Az2() {
        ImmutableList immutableListM410of;
        EnumC28011By enumC28011By;
        ImmutableList immutableListCopyOf;
        ImmutableMap immutableMap;
        switch (this.f1276$t) {
            case 0:
                B6A b6a = (B6A) this.A00;
                ImmutableList immutableList = B6A.A0Z;
                CZR czr = b6a.A06;
                String str = "groupMembersViewData";
                if (czr != null) {
                    GroupMembersThreadSummary groupMembersThreadSummaryA00 = czr.A00();
                    CZR czr2 = b6a.A06;
                    if (czr2 != null) {
                        CSR csr = (CSR) czr2.A01.getValue();
                        Object objA0w = (csr == null || (immutableMap = csr.A01) == null) ? AnonymousClass001.A0w() : C05A.A0A(immutableMap);
                        Capabilities capabilities = b6a.A0D;
                        if (capabilities != null) {
                            FbUserSession fbUserSession = b6a.A02;
                            if (fbUserSession != null) {
                                Context contextRequireContext = b6a.requireContext();
                                CZR czr3 = b6a.A06;
                                if (czr3 != null) {
                                    TEU teu = (TEU) C1Y5.A00("com_facebook_messaging_groups_plugins_interfaces_memberlistactionitem_MemberListActionItemInterfaceSpec", "All", new Object[]{fbUserSession, contextRequireContext, capabilities, czr3.A01(), b6a.getParentFragmentManager(), b6a.A08});
                                    if (!teu.A00().isEmpty()) {
                                        immutableListCopyOf = ImmutableList.copyOf((Collection) teu.A00());
                                        break;
                                    }
                                }
                            } else {
                                str = "fbUserSession";
                            }
                        }
                        Capabilities capabilities2 = b6a.A0D;
                        if (capabilities2 == null || !capabilities2.A00(27) || groupMembersThreadSummaryA00 == null || (enumC28011By = groupMembersThreadSummaryA00.A00.A0c) == null || enumC28011By.A03()) {
                            immutableListM410of = ImmutableList.m410of();
                        } else {
                            if (b6a.A08 != null) {
                                if (((C4IH) C272118f.A01(67605)).A03(C5T5.A02(b6a.A08))) {
                                }
                            }
                            immutableListM410of = ImmutableList.m411of((Object) new C22805Ary(null, new C28222DQu(1, b6a, groupMembersThreadSummaryA00, objA0w), 1, 2132023376, 0, 2132023377, true));
                        }
                        C24750yX.A0F(immutableListM410of);
                        return immutableListM410of;
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 1:
                return ImmutableList.m411of((Object) new C22805Ary(null, new C35528Gtr(this, 3), 1, 2132018702, 0, 0, false));
            default:
                immutableListCopyOf = ImmutableList.m411of((Object) new C22805Ary(null, new C35528Gtr(this.A00, 4), R.id._name_removed__res_0x7f0b141c, 2132033064, 0, 0, true));
                break;
        }
        C24750yX.A0C(immutableListCopyOf);
        return immutableListCopyOf;
    }
}
