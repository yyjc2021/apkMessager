package p000X;

import android.content.Context;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.mutators.DeleteThreadDialogFragment;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Locale;

/* renamed from: X.H8d */
/* loaded from: classes7.dex */
public final class C35939H8d implements C4LW {

    /* renamed from: $t */
    public final int f2043$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final String A05;

    public C35939H8d(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, String str, int i) {
        this.f2043$t = i;
        this.A00 = obj5;
        this.A04 = obj4;
        this.A01 = obj;
        this.A05 = str;
        this.A02 = obj3;
        this.A03 = obj2;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        if (this.f2043$t != 0) {
            C18960nH.A0F("MessageClickHandler", "Fetch users future for show dialog to delete thread and contact failed");
            return;
        }
        Object obj = this.A02;
        C137666ce c137666ce = (C137666ce) this.A00;
        if (obj == c137666ce.A00) {
            c137666ce.A00 = null;
        }
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        if (this.f2043$t == 0) {
            ImmutableList immutableList = (ImmutableList) obj;
            ListenableFuture listenableFuture = (ListenableFuture) this.A02;
            C137666ce c137666ce = (C137666ce) this.A00;
            if (listenableFuture == c137666ce.A00) {
                if (immutableList == null) {
                    c137666ce.A00 = null;
                    return;
                }
                ThreadSummary threadSummary = (ThreadSummary) this.A04;
                String str = this.A05;
                Locale locale = (Locale) this.A03;
                AnonymousClass473 anonymousClass473 = (AnonymousClass473) this.A01;
                ECH.A1I(c137666ce.A02);
                C18N.A14(c137666ce.A04).execute(new AVU((C2NJ) C1C7.A04(anonymousClass473, 16774), c137666ce, threadSummary, immutableList, listenableFuture, str, locale));
                return;
            }
            return;
        }
        User user = (User) obj;
        if (user != null) {
            ImmutableList immutableListM411of = ImmutableList.m411of((Object) ((ThreadSummary) this.A04).A0i);
            C24750yX.A0G(immutableListM411of, 0);
            Context context = (Context) this.A01;
            String strA0f = C18O.A0f(context, user.A0a.displayName, 2132029072);
            C24750yX.A0G(strA0f, 0);
            String strA0f2 = C18O.A0f(context, context.getString(2132018603), 2132029070);
            C24750yX.A0G(strA0f2, 0);
            String string = context.getString(2132029071);
            C24750yX.A0G(string, 0);
            DeleteThreadDialogFragment deleteThreadDialogFragmentA00 = DeleteThreadDialogFragment.A0L.A00(new C34103G5k(immutableListM411of, null, null, null, null, string, "MessageClickHandler", null, strA0f2, null, strA0f));
            deleteThreadDialogFragmentA00.A05 = new GnX(this, user, 1);
            deleteThreadDialogFragmentA00.A0x((C0X0) this.A03, "deleteThreadDialog");
        }
    }
}
