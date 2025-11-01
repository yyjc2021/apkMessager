package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.enums.EnumHelper;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.base.Predicate;
import com.google.common.collect.ImmutableList;

/* renamed from: X.28X */
/* loaded from: classes2.dex */
public final class C28X {
    public static final Predicate A02 = C28Y.A00;
    public final C273418w A00 = C273518x.A00(98315);
    public final C273418w A01 = C273318u.A00(67362);

    public static final ImmutableList A00(ImmutableList immutableList, ImmutableList immutableList2) {
        C24750yX.A0G(immutableList2, 1);
        if (immutableList != immutableList2) {
            Predicate predicate = A02;
            int iA00 = AbstractC29311Iu.A00(predicate, immutableList.iterator());
            int iA002 = AbstractC29311Iu.A00(predicate, immutableList2.iterator());
            if (iA00 != -1 && iA002 != -1 && iA00 != iA002) {
                int iMax = (int) Math.max(0.0d, iA00 - iA002);
                int iMax2 = (int) Math.max(0.0d, iA002 - iA00);
                int i = iA002 - iMax2;
                ImmutableList.Builder builder = ImmutableList.builder();
                builder.addAll(AbstractC53412Zr.A03(immutableList2, i));
                int i2 = iA002 + 1;
                builder.addAll(AbstractC53412Zr.A03(AbstractC53412Zr.A02(immutableList2, i2), iMax));
                builder.add(immutableList2.get(iA002));
                builder.addAll(AbstractC53412Zr.A03(AbstractC53412Zr.A02(immutableList2, i), iMax2));
                builder.addAll(AbstractC53412Zr.A02(immutableList2, i2 + iMax));
                return C1C4.A01(builder);
            }
        }
        return immutableList2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00bf A[PHI: r1
      0x00bf: PHI (r1v2 int) = (r1v1 int), (r1v3 int) binds: [B:48:0x0062, B:61:0x00a2] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C477128c A01(FbUserSession fbUserSession, ImmutableList immutableList) {
        int iA08;
        int iA082;
        int iA083;
        long jA01;
        C24750yX.A0I(immutableList, fbUserSession);
        C0M4 c0m4 = this.A01.A00;
        String strA0v = C18N.A0v(C1CO.A09(c0m4), 36876073807446732L);
        EnumC476928a enumC476928a = EnumC476928a.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
        Object objA00 = EnumHelper.A00(strA0v, enumC476928a);
        C24750yX.A0C(objA00);
        if (objA00 != enumC476928a) {
            iA08 = C18N.A08(C1CO.A09(c0m4), 36594598830803336L);
            iA082 = C18N.A08(C1CO.A08(), C18N.A1X(C1CO.A09(c0m4), 36313123854818081L) ? 36594598831458702L : 36594598831065483L);
            c0m4.get();
            iA083 = C18N.A08(C1CO.A08(), C1CO.A0C(36313123854818081L) ? 36594598831589775L : 36594598830868873L);
        } else {
            objA00 = EnumC476928a.STALENESS_BASED;
            iA08 = 12;
            iA082 = 5;
            iA083 = 10;
        }
        int iA00 = 5;
        if (objA00 == EnumC476928a.STALENESS_BASED) {
            jA01 = C273418w.A00(this.A00) - (iA08 * 3600000);
            if (!immutableList.isEmpty()) {
                C51132Oa c51132Oa = C51132Oa.A00;
                if (immutableList.isEmpty()) {
                    throw C18N.A0k();
                }
                iA00 = C51132Oa.A00(c51132Oa, immutableList, 0, immutableList.size() - 1, jA01);
                if (iA00 < iA082) {
                    jA01 = C51132Oa.A01(immutableList, iA082);
                } else if (iA00 >= iA083) {
                    jA01 = C51132Oa.A01(immutableList, iA083);
                } else if (iA00 != immutableList.size() - 1) {
                    jA01 = C51132Oa.A01(immutableList, iA00);
                } else if (immutableList.isEmpty()) {
                    jA01 = 0;
                } else {
                    E e = immutableList.get(immutableList.size() - 1);
                    C24750yX.A0C(e);
                    jA01 = ((ThreadSummary) e).A0N;
                }
            }
        }
        return new C477128c(jA01);
    }
}
