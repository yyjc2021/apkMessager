package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.datasource.event.DataSourceComposerEvent;
import com.google.common.collect.ImmutableList;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes5.dex */
public final class AOU implements C4LW {
    public final /* synthetic */ int A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ AJd A02;
    public final /* synthetic */ ThreadKey A03;
    public final /* synthetic */ Capabilities A04;
    public final /* synthetic */ C137236bs A05;
    public final /* synthetic */ C1511871q A06;
    public final /* synthetic */ CharSequence A07;
    public final /* synthetic */ boolean A08;

    public AOU(FbUserSession fbUserSession, AJd aJd, ThreadKey threadKey, Capabilities capabilities, C137236bs c137236bs, C1511871q c1511871q, CharSequence charSequence, int i, boolean z) {
        this.A06 = c1511871q;
        this.A01 = fbUserSession;
        this.A03 = threadKey;
        this.A04 = capabilities;
        this.A07 = charSequence;
        this.A00 = i;
        this.A08 = z;
        this.A02 = aJd;
        this.A05 = c137236bs;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        C24750yX.A0G(th, 0);
    }

    @Override // p000X.C4LW
    public void onSuccess(Object obj) {
        if (obj == null) {
            throw AnonymousClass001.A0O();
        }
        AbstractCollection abstractCollection = (AbstractCollection) obj;
        ArrayList arrayListA1R = AnonymousClass177.A1R(abstractCollection);
        Iterator it = abstractCollection.iterator();
        while (it.hasNext()) {
            User userA0Z = C18N.A0Z(it);
            HashSet hashSetA0x = AnonymousClass001.A0x();
            String str = "";
            String str2 = userA0Z.A17;
            if (str2 != null) {
                String str3 = userA0Z.A0a.displayName;
                if (str3 == null) {
                    str3 = "";
                }
                if (str3 != null) {
                    String str4 = userA0Z.A1b;
                    String strA06 = userA0Z.A06();
                    if (strA06 != null) {
                        str = strA06;
                    }
                    arrayListA1R.add(new C5W0(null, null, null, null, null, null, null, str2, str3, str4, str, null, hashSetA0x, 0L, 0L, 0L));
                } else {
                    C2N6.A07(str3, "authorName");
                }
            } else {
                C2N6.A07(str2, "authorId");
            }
            throw C0RU.createAndThrow();
        }
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA1R);
        C24750yX.A0F(immutableListCopyOf);
        C186318pn c186318pn = new C186318pn(immutableListCopyOf, AbstractC167467sZ.A00(this.A01, this.A03, this.A04, this.A06, this.A07, this.A00, this.A08));
        this.A02.A00 = c186318pn;
        AbstractC167517se.A02(this.A05, new DataSourceComposerEvent(c186318pn, false, false));
    }
}
