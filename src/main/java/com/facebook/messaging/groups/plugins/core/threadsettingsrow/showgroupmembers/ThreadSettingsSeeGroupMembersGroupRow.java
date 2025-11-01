package com.facebook.messaging.groups.plugins.core.threadsettingsrow.showgroupmembers;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.orca.R;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;
import p000X.AbstractC165637oT;
import p000X.AbstractC22360AkL;
import p000X.AbstractC33248FmO;
import p000X.AbstractC52392Tx;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0RG;
import p000X.C18N;
import p000X.C22583Ao2;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C2KN;
import p000X.C2KO;
import p000X.C2TH;
import p000X.C2ZU;
import p000X.C31788EtO;
import p000X.C41321rL;
import p000X.ECF;
import p000X.EnumC34131dQ;
import p000X.EnumC81693qi;
import p000X.FND;

/* loaded from: classes7.dex */
public final class ThreadSettingsSeeGroupMembersGroupRow {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public ThreadSummary A03;
    public C41321rL A04;

    /* JADX WARN: Removed duplicated region for block: B:24:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C31788EtO A00() {
        EnumC34131dQ enumC34131dQ;
        int i;
        String strA0r;
        ThreadSummary threadSummary = this.A03;
        if (threadSummary == null) {
            throw AnonymousClass001.A0O();
        }
        boolean zA1b = ECF.A1b(threadSummary);
        boolean zA01 = AbstractC52392Tx.A01(threadSummary);
        boolean zA04 = C2TH.A04(threadSummary);
        boolean zA07 = C2TH.A07(threadSummary);
        if (zA1b || zA04) {
            enumC34131dQ = EnumC34131dQ.A47;
        } else {
            AbstractC33248FmO.A00();
            if (C18N.A1X(AbstractC165637oT.A0d(), 36318990781856553L)) {
                enumC34131dQ = EnumC34131dQ.A3e;
            }
        }
        if (!zA07 && !zA1b && this.A04.A0A(this.A01)) {
            ((C22583Ao2) C273418w.A0D(this.A02)).A04(EnumC81693qi.A0y, C2KN.A0X, C2KO.A1E, true);
        }
        C2ZU c2zu = new C2ZU(enumC34131dQ);
        Context context = this.A00;
        if (zA07) {
            i = 2132034412;
        } else if (zA1b) {
            i = 2132034327;
            if (zA01) {
                i = 2132034319;
            }
        } else {
            i = 2132034465;
        }
        String strA0t = C18N.A0t(context, i);
        if (ThreadKey.A0V(threadSummary.A0i)) {
            ImmutableList immutableList = threadSummary.A1B;
            C24750yX.A0C(immutableList);
            if (!(immutableList instanceof Collection) || !immutableList.isEmpty()) {
                Iterator<E> it = immutableList.iterator();
                while (it.hasNext()) {
                    if (AbstractC93734aB.A0j(it).A0H) {
                        strA0r = context.getString(2132034473);
                        break;
                    }
                }
                strA0r = !zA1b ? AbstractC22360AkL.A0r(context.getResources(), (int) threadSummary.A0E, R.plurals._name_removed__res_0x7f120110) : null;
            } else if (!zA1b) {
            }
        }
        return new C31788EtO(FND.A1I, c2zu, ECF.A12(), C0RG.A00, "see_group_members", strA0t, strA0r, null, false);
    }
}
