package p000X;

import com.facebook.messaging.newfriendbump.plugins.inboxfolder.itemviewbinder.NewFriendBumpOverflowFolderItemViewBinderImplementation;
import com.facebook.messaging.support.plugins.inboxfolder.itemviewbinder.SupportInboxFolderItemViewBinderImpl;

/* renamed from: X.3Rk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C71753Rk implements C4ZQ {

    /* renamed from: $t */
    public final int f310$t;
    public final Object A00;

    public C71753Rk(Object obj, int i) {
        this.f310$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C4ZQ
    public void CAL(C77743jK c77743jK) {
        Long lA0g;
        if (this.f310$t == 0) {
            ((NewFriendBumpOverflowFolderItemViewBinderImplementation) this.A00).A07.C6a(EnumC77733jJ.A04, false);
            return;
        }
        SupportInboxFolderItemViewBinderImpl supportInboxFolderItemViewBinderImpl = (SupportInboxFolderItemViewBinderImpl) this.A00;
        C3JB c3jb = (C3JB) C273418w.A0D(supportInboxFolderItemViewBinderImpl.A04);
        C273418w.A0G(supportInboxFolderItemViewBinderImpl.A05);
        String str = c77743jK.A02.A21;
        long jLongValue = 0;
        if (str != null && (lA0g = AbstractC18180ln.A0g(C18N.A0w(C18O.A0w(str, " ", 0), 0))) != null) {
            jLongValue = lA0g.longValue();
        }
        c3jb.A00(jLongValue, supportInboxFolderItemViewBinderImpl.A09, 1L);
        supportInboxFolderItemViewBinderImpl.A08.C6a(EnumC77733jJ.A05, false);
    }

    @Override // p000X.C4ZQ
    public boolean CAW(C77743jK c77743jK) {
        if (this.f310$t != 0) {
            return false;
        }
        C77763jN.A00(null, c77743jK.A02, EnumC35341fo.A0A, ((NewFriendBumpOverflowFolderItemViewBinderImplementation) this.A00).A08);
        return true;
    }

    @Override // p000X.C4ZQ
    public void CAf(C77743jK c77743jK) {
        Long lA0g;
        if (this.f310$t != 0) {
            SupportInboxFolderItemViewBinderImpl supportInboxFolderItemViewBinderImpl = (SupportInboxFolderItemViewBinderImpl) this.A00;
            C3JB c3jb = (C3JB) C273418w.A0D(supportInboxFolderItemViewBinderImpl.A04);
            C273418w.A0G(supportInboxFolderItemViewBinderImpl.A05);
            String str = c77743jK.A02.A21;
            long jLongValue = 0;
            if (str != null && (lA0g = AbstractC18180ln.A0g(C18N.A0w(C18O.A0w(str, " ", 0), 0))) != null) {
                jLongValue = lA0g.longValue();
            }
            c3jb.A00(jLongValue, supportInboxFolderItemViewBinderImpl.A09, 3L);
        }
    }
}
