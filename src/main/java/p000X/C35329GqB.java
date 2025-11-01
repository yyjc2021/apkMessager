package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import kotlin.enums.EnumEntries;

/* renamed from: X.GqB, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35329GqB implements HNY {
    public int A00;
    public FbUserSession A01;

    @Override // p000X.HNY
    public ImmutableList Bkr(ImmutableList immutableList) {
        if (this.A00 == -1) {
            return immutableList;
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            EEv eEv = (EEv) it.next();
            eEv.A03(EEv.A07);
            Object objA03 = eEv.A03(EF1.A00);
            Preconditions.checkNotNull(objA03);
            EnumEntries enumEntries = ClientDataSourceIdentifier.A01;
            if (!AbstractC34257GFb.A00((DataSourceIdentifier) objA03)) {
                builder.add((Object) eEv);
            }
        }
        return builder.build();
    }
}
