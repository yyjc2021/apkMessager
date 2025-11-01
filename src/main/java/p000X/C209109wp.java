package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.RegularImmutableSet;
import java.util.Collection;

/* renamed from: X.9wp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C209109wp {
    public ImmutableList A00;
    public final MessagesCollection A01;
    public final Context A02;
    public final FbUserSession A03;
    public final ThreadSummary A04;
    public final C6HM A05;

    public C209109wp(Context context, FbUserSession fbUserSession, MessagesCollection messagesCollection, ThreadSummary threadSummary) {
        C24750yX.A0G(context, 2);
        this.A03 = fbUserSession;
        this.A02 = context;
        this.A05 = (C6HM) AbstractC272018e.A07(context, 66811);
        this.A01 = messagesCollection;
        this.A04 = threadSummary;
    }

    public final ImmutableList A00(Context context, FbUserSession fbUserSession) {
        ImmutableList immutableListReverse;
        C6HM c6hm = this.A05;
        MessagesCollection messagesCollection = this.A01;
        ThreadSummary threadSummary = this.A04;
        ImmutableList immutableList = messagesCollection.A01;
        if (immutableList.isEmpty()) {
            immutableListReverse = ImmutableList.m410of();
        } else {
            C60Y c60y = new C60Y(messagesCollection, threadSummary, C60Q.A03, null, C33901cz.A01, null, 0, false, false);
            RegularImmutableSet regularImmutableSet = RegularImmutableSet.A05;
            C24750yX.A0C(regularImmutableSet);
            boolean z = messagesCollection.A03;
            ImmutableList immutableListA0c = C18N.A0c();
            immutableListReverse = ImmutableList.copyOf((Collection) c6hm.A05(context, fbUserSession, null, threadSummary, null, c60y, null, AbstractC84663wf.A02, C18N.A0c(), C18N.A0c(), immutableList, immutableListA0c, regularImmutableSet, regularImmutableSet, 0L, false, z, true, false, false, false, false, false, false)).reverse();
        }
        C24750yX.A0F(immutableListReverse);
        this.A00 = immutableListReverse;
        C24750yX.A0K(immutableListReverse, "null cannot be cast to non-null type com.google.common.collect.ImmutableList<com.facebook.messaging.threadview.rows.interfaces.RowItem>");
        return immutableListReverse;
    }
}
