package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.lang.reflect.InvocationTargetException;

/* renamed from: X.Gqb */
/* loaded from: classes7.dex */
public final class C35354Gqb implements HQE {
    public FbUserSession A00;
    public C0M4 A01;

    @Override // p000X.HQE
    public DataSourceIdentifier Aie() {
        return null;
    }

    @Override // p000X.HQE
    public /* bridge */ /* synthetic */ ImmutableList BAs(G65 g65, Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        String str = (String) obj;
        if (AbstractC29281Ij.A09(str)) {
            return ImmutableList.m410of();
        }
        EWX ewxA00 = ((GK9) this.A01.get()).A00(this.A00, str.trim());
        try {
            ImmutableList.Builder builder = ImmutableList.builder();
            while (true) {
                User user = (User) ewxA00.next();
                if (user == null) {
                    ImmutableList immutableListA00 = AbstractC33283Fmx.A00((C35403GrT) AbstractC272018e.A05(98622), builder.build());
                    ewxA00.close();
                    return immutableListA00;
                }
                builder.add((Object) C30246EEu.A03(null, ClientDataSourceIdentifier.A0y, C51b.A0R, user));
            }
        } catch (Throwable th) {
            try {
                ewxA00.close();
                throw th;
            } catch (Throwable th2) {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                throw th;
            }
        }
    }

    @Override // p000X.HQE
    public String getFriendlyName() {
        return "GroupParticipantsSearchItemDataSource";
    }
}
