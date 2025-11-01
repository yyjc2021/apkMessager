package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.User;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GKE {
    public FbUserSession A00;
    public C0M4 A01;
    public C1OF A02;
    public User A03;
    public Map A04;

    /* JADX WARN: Multi-variable type inference failed */
    public static ThreadKey A00(GKE gke, ImmutableList immutableList, String str, String str2) {
        ImmutableList.Builder builder = ImmutableList.builder();
        int size = immutableList.size();
        for (int i = 0; i < size; i++) {
            builder.add((Object) new ParticipantInfo((User) immutableList.get(i)));
        }
        ImmutableList immutableListBuild = builder.build();
        Map map = gke.A04;
        Iterator itA0u = C18O.A0u(map);
        while (itA0u.hasNext()) {
            FZw fZw = (FZw) itA0u.next();
            if (Objects.equal(immutableListBuild, fZw.A01) && Objects.equal(str2, fZw.A03)) {
                return fZw.A00;
            }
        }
        boolean zA0A = AbstractC29281Ij.A0A(str2);
        gke.A01.get();
        ThreadKey threadKey = zA0A ? new ThreadKey(C2M9.A0P, -1L, -1L, -1L, AbstractC09130Jc.A00(), -1L, false) : ThreadKey.A0I(AbstractC09130Jc.A00());
        FZw fZw2 = new FZw();
        fZw2.A00 = threadKey;
        fZw2.A01 = immutableListBuild;
        fZw2.A02 = str;
        fZw2.A03 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        map.put(threadKey, fZw2);
        return threadKey;
    }

    @NeverInline
    public static FZw A01(ThreadKey threadKey, GKE gke) throws C79293mL {
        Preconditions.checkArgument(ThreadKey.A0t(threadKey));
        FZw fZw = (FZw) gke.A04.get(threadKey);
        if (fZw != null) {
            return fZw;
        }
        throw new C79293mL(StringFormatUtil.formatStrLocaleSafe("Pending thread with the following id does not exist: %s", threadKey.toString()));
    }

    public void A02(ThreadKey threadKey) {
        Preconditions.checkArgument(ThreadKey.A0t(threadKey));
        Map map = this.A04;
        if (!map.containsKey(threadKey)) {
            throw new C79293mL(StringFormatUtil.formatStrLocaleSafe("Pending thread with the following id does not exist: %s", threadKey.toString()));
        }
        map.remove(threadKey);
    }
}
