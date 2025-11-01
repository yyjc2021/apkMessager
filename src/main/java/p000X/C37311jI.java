package p000X;

import com.facebook.messaging.communitymessaging.plugins.communitieschatsdrawerfoldersection.secondarydataitemsupplier.CommunitiesChatsDrawerFolderSecondaryDataItemSupplier;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.base.Function;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* renamed from: X.1jI */
/* loaded from: classes2.dex */
public final class C37311jI {
    public C4DZ A00;
    public boolean A01;
    public final Function A03 = C37321jJ.A00;
    public final C0SN A02 = new C0SN(0);
    public final Set A04 = new LinkedHashSet();

    @NeverInline
    public static ImmutableSet A00(C37311jI c37311jI) {
        ImmutableSet immutableSetA08 = ImmutableSet.A08(c37311jI.A02);
        C24750yX.A0C(immutableSetA08);
        return immutableSetA08;
    }

    @NeverInline
    public static final void A01(C37311jI c37311jI) {
        C4DZ c4dz = c37311jI.A00;
        if (c4dz == null) {
            throw AnonymousClass001.A0P("setCallback() was not called.");
        }
        C24750yX.A0C(ImmutableSet.A08(c37311jI.A02));
        c4dz.CT8();
    }

    @NeverInline
    public final void A02(ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 0);
        this.A02.add(threadKey);
        A01(this);
    }

    public final void A03(boolean z) {
        this.A01 = z;
        for (C3GP c3gp : this.A04) {
            if (this.A01) {
                CommunitiesChatsDrawerFolderSecondaryDataItemSupplier communitiesChatsDrawerFolderSecondaryDataItemSupplier = c3gp.A00;
                C27616Cyg c27616Cyg = communitiesChatsDrawerFolderSecondaryDataItemSupplier.A03;
                Set set = c27616Cyg.A02;
                Set set2 = c27616Cyg.A01;
                ImmutableList.Builder builder = ImmutableList.builder();
                Iterator it = set2.iterator();
                while (it.hasNext()) {
                    String strA0h = AnonymousClass001.A0h(it);
                    if (!set.contains(strA0h)) {
                        builder.add((Object) ThreadKey.A09(Long.parseLong(strA0h)));
                    }
                }
                ImmutableList immutableListA01 = C1C4.A01(builder);
                C37311jI c37311jI = communitiesChatsDrawerFolderSecondaryDataItemSupplier.A07;
                c37311jI.A02.clear();
                A01(c37311jI);
                c37311jI.A02.addAll(C18N.A0d(immutableListA01));
                A01(c37311jI);
            }
        }
        A01(this);
    }
}
