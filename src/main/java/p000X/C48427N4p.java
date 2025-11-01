package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import java.io.File;
import java.util.Arrays;

/* renamed from: X.N4p */
/* loaded from: classes9.dex */
public final class C48427N4p {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v1, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r6v2, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v4, types: [X.0kr] */
    public static final ImmutableList A00(FbUserSession fbUserSession) {
        File file;
        File[] fileArrListFiles;
        ?? A0u;
        C24750yX.A0G(fbUserSession, 0);
        ImmutableList.Builder builder = ImmutableList.builder();
        if (C18P.A1P(114739)) {
            C96804g6 c96804g6 = (C96804g6) C1C7.A05(fbUserSession, 131780);
            synchronized (c96804g6) {
                if (!c96804g6.A07 || (file = c96804g6.A05) == null || (fileArrListFiles = file.listFiles()) == null) {
                    A0u = C17700kr.A00;
                } else {
                    Arrays.sort(fileArrListFiles, OGY.A00);
                    A0u = AnonymousClass001.A0u(fileArrListFiles.length);
                    for (File file2 : fileArrListFiles) {
                        C24750yX.A0C(file2.getName());
                        if (!"lock".equals(r1)) {
                            A0u.add(file2);
                        }
                    }
                }
            }
            builder.addAll(A0u.subList(0, Math.min(2, A0u.size())));
        }
        return C1C4.A01(builder);
    }
}
