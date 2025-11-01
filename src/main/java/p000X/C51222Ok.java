package p000X;

import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.orca.R;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

/* renamed from: X.2Ok */
/* loaded from: classes2.dex */
public final class C51222Ok {
    public final FbUserSession A01;
    public final C0M4 A02;
    public final C0M4 A04;
    public final C48332Ba A07;
    public final C0M4 A06 = new C271818c(65574);
    public final C46M A05 = (C46M) C272118f.A01(65608);
    public final C0M4 A03 = new C271818c(66086);
    public UserKey A00 = null;

    public C51222Ok(FbUserSession fbUserSession) {
        this.A01 = fbUserSession;
        Integer num = C1C7.A00;
        this.A04 = new C29931Lm(fbUserSession, 16774);
        this.A02 = new C271918d(49381);
        this.A07 = (C48332Ba) C1C7.A04(fbUserSession, 65744);
    }

    public ImmutableList A00(ThreadSummary threadSummary) {
        User userA00;
        UserKey userKey = this.A00;
        if (userKey == null) {
            userKey = (UserKey) AbstractC272018e.A05(66272);
            this.A00 = userKey;
            if (userKey == null) {
                return ImmutableList.m410of();
            }
        }
        ArrayList arrayList = new ArrayList();
        C4GG it = threadSummary.A1B.iterator();
        while (it.hasNext()) {
            ThreadParticipant threadParticipant = (ThreadParticipant) it.next();
            if (!C2NN.A00(threadParticipant).equals(userKey) && (userA00 = this.A07.A00(C2NN.A00(threadParticipant))) != null && this.A05.BcN(userA00.A0n)) {
                arrayList.add(userA00);
            }
        }
        Collections.sort(arrayList, new C2PR());
        return ImmutableList.copyOf((Collection) arrayList);
    }

    public String A01(ImmutableList immutableList) {
        Resources resources;
        int i;
        Object[] objArr;
        String strA00;
        ArrayList arrayList = new ArrayList();
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            Name name = ((User) it.next()).A0a;
            if (!AbstractC29281Ij.A0A(name.firstName)) {
                strA00 = name.firstName;
            } else if (!AbstractC29281Ij.A0A(name.A00())) {
                strA00 = name.A00();
            }
            if (strA00 != null) {
                arrayList.add(strA00);
            }
        }
        int size = arrayList.size();
        if (size == 0) {
            return "";
        }
        if (size == 1) {
            resources = (Resources) this.A06.get();
            i = 2132017897;
            objArr = new Object[]{arrayList.get(0)};
        } else {
            if (size != 2) {
                int size2 = immutableList.size() - 2;
                return ((Resources) this.A06.get()).getQuantityString(R.plurals._name_removed__res_0x7f120005, size2, arrayList.get(0), arrayList.get(1), Integer.valueOf(size2));
            }
            resources = (Resources) this.A06.get();
            i = 2132017898;
            objArr = new Object[]{arrayList.get(0), arrayList.get(1)};
        }
        return resources.getString(i, objArr);
    }

    public boolean A02(ThreadSummary threadSummary) {
        C46M c46m = this.A05;
        if (!c46m.BZJ()) {
            return false;
        }
        UserKey userKey = this.A00;
        if (userKey == null) {
            userKey = (UserKey) AbstractC272018e.A05(66272);
            this.A00 = userKey;
        }
        if (userKey == null) {
            return false;
        }
        C4GG it = threadSummary.A1B.iterator();
        while (it.hasNext()) {
            UserKey userKeyA00 = C2NN.A00((ThreadParticipant) it.next());
            if (!userKey.equals(userKeyA00) && c46m.BcN(userKeyA00)) {
                return true;
            }
        }
        return false;
    }
}
